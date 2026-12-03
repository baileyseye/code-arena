package io.codearena.web;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TestCaseResultDto;
import io.codearena.web.dto.TaskDef;
import org.springframework.stereotype.Service;

/**
 * Компилирует пользовательский код через javax.tools.JavaCompiler во временную директорию,
 * загружает класс изолированным URLClassLoader и прогоняет тест-кейсы рефлексией.
 */
@Service
public class CompileService {

    private static final JavaCompiler COMPILER = ToolProvider.getSystemJavaCompiler();
    private static final long TEST_TIMEOUT_MS = 5_000;

    private final ExecutorService executor = Executors.newCachedThreadPool(runnable -> {
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        return thread;
    });

    public RunResultDto runTask(TaskDef task, String userCode) {
        long start = System.currentTimeMillis();

        if (COMPILER == null) {
            return errorResult(List.of("JavaCompiler недоступен: приложение должно работать на JDK, а не JRE"), task, start);
        }
        if (userCode == null || userCode.isBlank()) {
            return errorResult(List.of("Код пустой"), task, start);
        }

        Path tempDir = null;
        try {
            tempDir = Files.createTempDirectory("tc_compile_");
            List<String> compileErrors = compile(userCode, task.getClassName(), tempDir);
            if (!compileErrors.isEmpty()) {
                return errorResult(compileErrors, task, start);
            }

            Path classesDir = tempDir.resolve("classes");
            if (!Files.exists(classesDir)) {
                return errorResult(List.of("Не удалось загрузить класс " + task.getClassName()), task, start);
            }

            List<TestCaseResultDto> results;
            // Загрузчик остаётся открытым на время рефлексии, иначе вложенные классы
            // (например, Solution$TreeNode) не смогут загрузиться при чтении сигнатур.
            try (URLClassLoader loader = new URLClassLoader(
                new URL[] {classesDir.toUri().toURL()}, CompileService.class.getClassLoader())) {
                Class<?> userClass = loader.loadClass(task.getClassName());
                results = runAllTests(task, userClass);
            }
            int passed = (int) results.stream().filter(TestCaseResultDto::isPassed).count();

            return RunResultDto.builder()
                .compiled(true)
                .compileErrors(List.of())
                .results(results)
                .passed(passed)
                .total(results.size())
                .elapsedMs(System.currentTimeMillis() - start)
                .build();
        } catch (Exception e) {
            return errorResult(List.of("Внутренняя ошибка: " + e), task, start);
        } finally {
            if (tempDir != null) {
                deleteRecursively(tempDir.toFile());
            }
        }
    }

    /**
     * Компилирует исходник в tempDir/classes. Пустой список — успех.
     */
    private List<String> compile(String source, String className, Path tempDir) throws Exception {
        Path outDir = tempDir.resolve("classes");
        Files.createDirectories(outDir);
        Path srcFile = tempDir.resolve(className + ".java");
        Files.writeString(srcFile, source);

        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavaFileObject sourceFile = new SimpleJavaFileObject(srcFile.toUri(), JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return source;
            }
        };

        String classpath = System.getProperty("java.class.path", "");
        boolean ok = COMPILER.getTask(null, null, diagnostics,
            List.of("-d", outDir.toString(), "-encoding", "UTF-8", "-classpath", classpath),
            null, List.of(sourceFile)).call();

        List<String> errors = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                errors.add("Строка " + d.getLineNumber() + ": " + d.getMessage(null));
            }
        }
        if (ok && errors.isEmpty()) {
            return List.of();
        }
        if (errors.isEmpty()) {
            return List.of("Компиляция завершилась без явных ошибок");
        }
        return errors;
    }

    private List<TestCaseResultDto> runAllTests(TaskDef task, Class<?> userClass) {
        List<String> paramTypes = task.getParamTypes();
        Method method = findMethod(userClass, task.getMethodName(), paramTypes.size());

        if (method == null) {
            return task.getTests().stream()
                .map(tc -> TestCaseResultDto.builder()
                    .name(tc.getName())
                    .input(formatInput(tc))
                    .expected(tc.getExpected())
                    .actual("Метод не найден")
                    .passed(false)
                    .error("Метод " + task.getMethodName() + "(" + paramTypes.size()
                        + " параметров) не найден в классе " + task.getClassName())
                    .build())
                .toList();
        }
        method.setAccessible(true);

        List<TestCaseResultDto> results = new ArrayList<>();
        for (TaskDef.TestCase tc : task.getTests()) {
            results.add(runSingleTest(tc, method, paramTypes, userClass));
        }
        return results;
    }

    private TestCaseResultDto runSingleTest(TaskDef.TestCase tc, Method method,
                                            List<String> paramTypes, Class<?> userClass) {
        String input = formatInput(tc);
        Object[] parsedArgs;
        try {
            List<String> args = tc.getArgs();
            parsedArgs = new Object[paramTypes.size()];
            for (int i = 0; i < paramTypes.size(); i++) {
                String arg = i < args.size() ? args.get(i) : "null";
                parsedArgs[i] = ArgumentParser.parse(arg, paramTypes.get(i), userClass);
            }
        } catch (Exception e) {
            return TestCaseResultDto.builder()
                .name(tc.getName())
                .input(input)
                .expected(tc.getExpected())
                .actual("Ошибка подготовки аргументов")
                .passed(false)
                .error(String.valueOf(e.getMessage()))
                .build();
        }

        Future<Object> future = executor.submit(() -> method.invoke(null, parsedArgs));
        try {
            long testStart = System.currentTimeMillis();
            Object raw = future.get(TEST_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            long elapsed = System.currentTimeMillis() - testStart;

            String actual = formatResult(raw);
            boolean passed = resultsEqual(tc.getExpected(), actual);

            return TestCaseResultDto.builder()
                .name(tc.getName())
                .input(input)
                .expected(tc.getExpected())
                .actual(actual)
                .passed(passed)
                .error(passed ? null : "Ожидалось: " + tc.getExpected() + ", получено: " + actual)
                .elapsedMs(elapsed)
                .build();
        } catch (TimeoutException e) {
            future.cancel(true);
            return failedTest(tc, input, "Timeout", "Тест превысил лимит " + TEST_TIMEOUT_MS + " мс (возможно, бесконечный цикл)");
        } catch (Exception e) {
            Throwable cause = unwrap(e);
            return failedTest(tc, input, "Исключение: " + cause.getClass().getSimpleName(),
                cause.getMessage() == null ? String.valueOf(cause) : cause.getMessage());
        }
    }

    private Throwable unwrap(Exception e) {
        Throwable current = e;
        while (current instanceof InvocationTargetException && current.getCause() != null) {
            current = current.getCause();
        }
        return current;
    }

    private TestCaseResultDto failedTest(TaskDef.TestCase tc, String input, String actual, String error) {
        return TestCaseResultDto.builder()
            .name(tc.getName())
            .input(input)
            .expected(tc.getExpected())
            .actual(actual)
            .passed(false)
            .error(error)
            .build();
    }

    private Method findMethod(Class<?> clazz, String methodName, int paramCount) {
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.getName().equals(methodName) && m.getParameterCount() == paramCount) {
                return m;
            }
        }
        return null;
    }

    private String formatInput(TaskDef.TestCase tc) {
        return String.join(" | ", tc.getArgs());
    }

    private String formatResult(Object result) {
        if (result == null) {
            return "null";
        }
        if (result instanceof Optional<?> optional) {
            return optional.map(this::formatResult).orElse("null");
        }
        if (result instanceof int[] array) {
            return Arrays.toString(array);
        }
        if (result instanceof long[] array) {
            return Arrays.toString(array);
        }
        if (result instanceof double[] array) {
            return Arrays.toString(array);
        }
        if (result instanceof boolean[] array) {
            return Arrays.toString(array);
        }
        if (result instanceof Object[] array) {
            return Arrays.deepToString(array);
        }
        if (result instanceof Map<?, ?>) {
            return result.toString();
        }
        return String.valueOf(result);
    }

    /**
     * Сравнение: сначала нормализованное совпадение строк, затем числовое (для double).
     */
    private boolean resultsEqual(String expected, String actual) {
        if (normalize(expected).equals(normalize(actual))) {
            return true;
        }
        try {
            double expectedValue = Double.parseDouble(expected.trim());
            double actualValue = Double.parseDouble(actual.trim());
            return Math.abs(expectedValue - actualValue) < 1e-9;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String normalize(String s) {
        return s == null ? "" : s.replaceAll("\\s+", "");
    }

    private RunResultDto errorResult(List<String> errors, TaskDef task, long start) {
        return RunResultDto.builder()
            .compiled(false)
            .compileErrors(errors)
            .results(List.of())
            .passed(0)
            .total(task.getTests().size())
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