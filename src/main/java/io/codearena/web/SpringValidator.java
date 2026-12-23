package io.codearena.web;

import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TestCaseResultDto;
import org.springframework.stereotype.Service;

/**
 * Проверяет Spring-задачи без поднятия контекста: компилирует класс
 * и проверяет аннотации, поля, методы и конструкторы через reflection.
 */
@Service
public class SpringValidator {

    private static final JavaCompiler COMPILER = ToolProvider.getSystemJavaCompiler();
    private static final long TEST_TIMEOUT_MS = 8_000;
    private static final long PROCESS_WAIT_TIMEOUT_MS = 20_000;
    private static final String PASS_PREFIX = "PASS\t";
    private static final String FAIL_PREFIX = "FAIL\t";
    private static final ObjectMapper JSON = new ObjectMapper();

    public RunResultDto runTask(TaskDef task, String userCode) {
        long start = System.currentTimeMillis();
        if (userCode == null || userCode.isBlank()) {
            return error(task, start, "Код пустой");
        }
        List<String> safetyErrors = InfiniteCodeDetector.check(task.getClassName(), userCode);
        if (!safetyErrors.isEmpty()) {
            return error(task, start, String.join("\n", safetyErrors));
        }

        Path tempDir = null;
        try {
            tempDir = Files.createTempDirectory("tc_spring_");
            if (task.getSpringTest() != null && !task.getSpringTest().isBlank()) {
                return runBehaviorTest(task, userCode, tempDir, start);
            }

            List<String> errors = compile(task.getClassName(), java.util.Map.of(task.getClassName(), userCode), tempDir);
            if (!errors.isEmpty()) {
                return RunResultDto.builder()
                    .compiled(false)
                    .compileErrors(errors)
                    .results(List.of())
                    .passed(0)
                    .total(task.getSpringChecks() == null ? 0 : task.getSpringChecks().size())
                    .elapsedMs(System.currentTimeMillis() - start)
                    .build();
            }

            Path classesDir = tempDir.resolve("classes");
            List<TestCaseResultDto> results = new ArrayList<>();
            int passed = 0;
            try (URLClassLoader loader = new URLClassLoader(
                new URL[] {classesDir.toUri().toURL()}, SpringValidator.class.getClassLoader())) {
                Class<?> solution = loader.loadClass(task.getClassName());
                for (String check : task.getSpringChecks()) {
                    TestCaseResultDto result = runCheck(solution, check);
                    results.add(result);
                    if (result.isPassed()) {
                        passed++;
                    }
                }
            }

            return RunResultDto.builder()
                .compiled(true)
                .compileErrors(List.of())
                .results(results)
                .passed(passed)
                .total(results.size())
                .elapsedMs(System.currentTimeMillis() - start)
                .build();
        } catch (Exception e) {
            return error(task, start, "Внутренняя ошибка: " + e.getMessage());
        } finally {
            if (tempDir != null) {
                deleteRecursively(tempDir.toFile());
            }
        }
    }

    private RunResultDto runBehaviorTest(TaskDef task, String userCode, Path tempDir, long start) throws Exception {
        List<String> errors = compile(task.getClassName(),
            java.util.Map.of(task.getClassName(), userCode, "SpringTaskTest", task.getSpringTest()), tempDir);
        if (!errors.isEmpty()) {
            return RunResultDto.builder()
                .compiled(false)
                .compileErrors(errors)
                .results(List.of())
                .passed(0)
                .total(expectedTotal(task))
                .elapsedMs(System.currentTimeMillis() - start)
                .build();
        }

        Path classesDir = tempDir.resolve("classes");
        Path resultFile = tempDir.resolve("result.json");
        Process process = null;
        try {
            process = IsolatedProcess.start(SpringTaskProcess.class.getName(),
                List.of(classesDir.toString(), resultFile.toString()));
            boolean finished = process.waitFor(PROCESS_WAIT_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            if (!finished) {
                IsolatedProcess.destroy(process);
                process.waitFor(5, TimeUnit.SECONDS);
            }
            if (!finished || !Files.exists(resultFile)) {
                String error = finished
                    ? "Процесс проверки завершился аварийно"
                    : "Тест превысил лимит " + TEST_TIMEOUT_MS + " мс (возможно, бесконечный цикл)";
                TestCaseResultDto result = behaviorResult(
                    "сценарий · " + task.getTitle(), "Timeout", error, false);
                return behaviorResponse(List.of(result), start);
            }
            JsonNode data = JSON.readTree(resultFile.toFile());
            if (data.path("timedOut").asBoolean(false)) {
                TestCaseResultDto result = behaviorResult(
                    "сценарий · " + task.getTitle(), "Timeout",
                    "Тест превысил лимит " + TEST_TIMEOUT_MS + " мс (возможно, бесконечный цикл)", false);
                return behaviorResponse(List.of(result), start);
            }
            if (data.hasNonNull("error")) {
                TestCaseResultDto result = behaviorResult(
                    "сценарий · " + task.getTitle(), "Ошибка", data.get("error").asText(), false);
                return behaviorResponse(List.of(result), start);
            }
            String value = data.hasNonNull("value") ? data.get("value").asText() : "";
            List<TestCaseResultDto> results = parseBehaviorResults(value);
            if (results.isEmpty()) {
                boolean passed = !value.isBlank() && !value.startsWith("FAIL:");
                String actual = value.replaceFirst("^FAIL:\\s*", "");
                TestCaseResultDto result = TestCaseResultDto.builder()
                    .name("сценарий · " + task.getTitle())
                    .input("")
                    .expected("запрос выполнен, данные получены")
                    .actual(actual)
                    .passed(passed)
                    .error(passed ? null : actual)
                    .elapsedMs(System.currentTimeMillis() - start)
                    .build();
                return behaviorResponse(List.of(result), start);
            }
            return behaviorResponse(results, start);
        } finally {
            if (process != null && process.isAlive()) {
                IsolatedProcess.destroy(process);
            }
        }
    }

    private List<TestCaseResultDto> parseBehaviorResults(String value) {
        List<TestCaseResultDto> results = new ArrayList<>();
        if (value == null || value.isBlank()) {
            return results;
        }
        for (String rawLine : value.split("\n")) {
            String line = rawLine.strip();
            if (line.startsWith(PASS_PREFIX)) {
                String name = line.substring(PASS_PREFIX.length()).strip();
                results.add(behaviorResult(name, "ок", null, true));
            } else if (line.startsWith(FAIL_PREFIX)) {
                String[] parts = line.split("\t", 3);
                String name = parts.length > 1 ? parts[1].strip() : "проверка";
                String message = parts.length > 2 ? parts[2].strip() : "проверка не пройдена";
                results.add(behaviorResult(name, "не пройдено", message, false));
            }
        }
        return results;
    }

    private TestCaseResultDto behaviorResult(String name, String actual, String error, boolean passed) {
        return TestCaseResultDto.builder()
            .name(name == null || name.isBlank() ? "проверка сценария" : name)
            .input("")
            .expected("проверка пройдена")
            .actual(actual)
            .passed(passed)
            .error(passed ? null : error)
            .build();
    }

    private RunResultDto behaviorResponse(List<TestCaseResultDto> results, long start) {
        int passed = (int) results.stream().filter(TestCaseResultDto::isPassed).count();
        return RunResultDto.builder()
            .compiled(true)
            .compileErrors(List.of())
            .results(results)
            .passed(passed)
            .total(results.size())
            .elapsedMs(System.currentTimeMillis() - start)
            .build();
    }

    private int expectedTotal(TaskDef task) {
        int checks = task.getSpringChecks() == null ? 0 : task.getSpringChecks().size();
        boolean hasTest = task.getSpringTest() != null && !task.getSpringTest().isBlank();
        if (hasTest) {
            return Math.max(1, checks);
        }
        return checks;
    }

    private TestCaseResultDto runCheck(Class<?> solution, String check) {
        try {
            boolean passed = evaluate(solution, check);
            return TestCaseResultDto.builder()
                .name(describe(check))
                .input("")
                .expected("структура соответствует")
                .actual(passed ? "ок" : "не найдено")
                .passed(passed)
                .error(passed ? null : "Не выполнено требование: " + describe(check))
                .build();
        } catch (Exception e) {
            return TestCaseResultDto.builder()
                .name(describe(check))
                .input("")
                .expected("структура соответствует")
                .actual("ошибка проверки")
                .passed(false)
                .error(e.getMessage())
                .build();
        }
    }

    private boolean evaluate(Class<?> solution, String check) throws Exception {
        String[] parts = check.split("\\|");
        Class<?> clazz = findClass(solution, value(parts[0]));
        if (clazz == null) {
            return false;
        }

        int separator = parts[1].indexOf(':');
        String operation = separator >= 0 ? parts[1].substring(0, separator) : parts[1];
        String argument = separator >= 0 ? value(parts[1]) : "";
        return switch (operation) {
            case "annotation" -> hasAnnotation(clazz, argument);
            case "interface" -> clazz.isInterface();
            case "implements" -> implementsType(clazz, argument);
            case "extends" -> extendsType(clazz, argument);
            case "hasField" -> findField(clazz, argument) != null;
            case "hasMethod" -> findMethod(clazz, argument) != null;
            case "field" -> checkField(clazz, parts);
            case "method" -> checkMethod(clazz, parts);
            case "constructor" -> checkConstructor(clazz, parts);
            default -> false;
        };
    }

    private boolean checkField(Class<?> clazz, String[] parts) {
        Field field = findField(clazz, value(parts[1]));
        if (field == null) {
            return false;
        }
        if (parts.length < 3) {
            return true;
        }
        String operation = parts[2].substring(0, parts[2].indexOf(':'));
        String argument = value(parts[2]);
        return switch (operation) {
            case "type" -> simple(field.getType()).equals(argument);
            case "annotation" -> hasAnnotation(field, argument);
            default -> false;
        };
    }

    private boolean checkMethod(Class<?> clazz, String[] parts) {
        Method method = findMethod(clazz, value(parts[1]));
        if (method == null) {
            return false;
        }
        if (parts.length < 3) {
            return true;
        }
        String operation = parts[2].substring(0, parts[2].indexOf(':'));
        String argument = value(parts[2]);
        return switch (operation) {
            case "annotation" -> hasAnnotation(method, argument);
            case "return" -> returnMatches(method, argument);
            case "paramCount" -> method.getParameterCount() == Integer.parseInt(argument);
            case "paramType" -> Arrays.stream(method.getParameterTypes())
                .anyMatch(type -> simple(type).equals(argument));
            case "paramAnnotation" -> Arrays.stream(method.getParameters())
                .anyMatch(parameter -> hasAnnotation(parameter, argument));
            default -> false;
        };
    }

    private boolean checkConstructor(Class<?> clazz, String[] parts) {
        String operation = parts[2].substring(0, parts[2].indexOf(':'));
        String argument = value(parts[2]);
        for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
            if (operation.equals("paramType")
                && Arrays.stream(constructor.getParameterTypes())
                    .anyMatch(type -> simple(type).equals(argument))) {
                return true;
            }
            if (operation.equals("paramAnnotation")
                && Arrays.stream(constructor.getParameters())
                    .anyMatch(parameter -> hasAnnotation(parameter, argument))) {
                return true;
            }
        }
        return false;
    }

    private Class<?> findClass(Class<?> root, String simpleName) {
        if (root.getSimpleName().equals(simpleName)) {
            return root;
        }
        for (Class<?> nested : root.getDeclaredClasses()) {
            Class<?> found = findClass(nested, simpleName);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private Field findField(Class<?> clazz, String name) {
        try {
            return clazz.getDeclaredField(name);
        } catch (NoSuchFieldException e) {
            return null;
        }
    }

    private Method findMethod(Class<?> clazz, String name) {
        return Arrays.stream(clazz.getDeclaredMethods())
            .filter(method -> method.getName().equals(name))
            .findFirst()
            .orElse(null);
    }

    private boolean hasAnnotation(java.lang.reflect.AnnotatedElement element, String simpleName) {
        for (Annotation annotation : element.getAnnotations()) {
            if (annotation.annotationType().getSimpleName().equals(simpleName)) {
                return true;
            }
        }
        return false;
    }

    private boolean implementsType(Class<?> clazz, String simpleName) {
        for (Class<?> type : clazz.getInterfaces()) {
            if (type.getSimpleName().equals(simpleName)) {
                return true;
            }
        }
        return clazz.getSuperclass() != null && implementsType(clazz.getSuperclass(), simpleName);
    }

    private boolean extendsType(Class<?> clazz, String simpleName) {
        Class<?> parent = clazz.getSuperclass();
        return parent != null && parent.getSimpleName().equals(simpleName);
    }

    private String value(String part) {
        return part.substring(part.indexOf(':') + 1);
    }

    private boolean returnMatches(Method method, String expected) {
        if (simple(method.getReturnType()).equals(expected)) {
            return true;
        }
        Type generic = method.getGenericReturnType();
        if (generic instanceof ParameterizedType parameterized
            && parameterized.getRawType() instanceof Class<?> raw
            && raw.getSimpleName().equals("Optional")) {
            Type argument = parameterized.getActualTypeArguments()[0];
            String name = argument.getTypeName();
            return name.equals(expected) || name.endsWith("." + expected) || name.endsWith("$" + expected);
        }
        return false;
    }

    private String simple(Class<?> type) {
        return type == null ? "null" : type.getSimpleName();
    }

    private String describe(String check) {
        return check.replace('|', ' ').replace(':', ' ');
    }

    private List<String> compile(String primaryClassName, java.util.Map<String, String> sources, Path tempDir)
        throws Exception {
        Path outDir = tempDir.resolve("classes");
        Files.createDirectories(outDir);
        List<JavaFileObject> sourceFiles = new ArrayList<>();
        for (var entry : sources.entrySet()) {
            Path srcFile = tempDir.resolve(entry.getKey() + ".java");
            Files.writeString(srcFile, entry.getValue());
            String source = entry.getValue();
            sourceFiles.add(new SimpleJavaFileObject(srcFile.toUri(), JavaFileObject.Kind.SOURCE) {
                @Override
                public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                    return source;
                }
            });
        }

        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        String classpath = RuntimeClasspath.forCompilation();
        boolean ok = COMPILER.getTask(null, null, diagnostics,
            List.of("-d", outDir.toString(), "-encoding", "UTF-8", "-parameters", "-classpath", classpath),
            null, sourceFiles).call();

        List<String> errors = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            if (diagnostic.getKind() == Diagnostic.Kind.ERROR) {
                String source = sourceLabel(diagnostic.getSource(), primaryClassName);
                errors.add(source + "строка " + diagnostic.getLineNumber() + ": " + diagnostic.getMessage(null));
            }
        }
        if (ok && errors.isEmpty()) {
            return List.of();
        }
        return errors.isEmpty() ? List.of("Компиляция завершилась без явных ошибок") : errors;
    }

    private String sourceLabel(JavaFileObject source, String primaryClassName) {
        if (source == null) {
            return "";
        }
        String name = source.getName().replace('\\', '/');
        int slash = name.lastIndexOf('/');
        String file = slash >= 0 ? name.substring(slash + 1) : name;
        if (file.equals(primaryClassName + ".java")) {
            return "";
        }
        return file + ", ";
    }

    private RunResultDto error(TaskDef task, long start, String message) {
        return RunResultDto.builder()
            .compiled(false)
            .compileErrors(List.of(message))
            .results(List.of())
            .passed(0)
            .total(expectedTotal(task))
            .elapsedMs(System.currentTimeMillis() - start)
            .build();
    }

    private void deleteRecursively(File file) {
        File[] children = file.listFiles();
        if (children != null) {
            for (File child : children) {
                deleteRecursively(child);
            }
        }
        if (!file.delete()) {
            file.deleteOnExit();
        }
    }
}
