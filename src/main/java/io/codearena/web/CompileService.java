package io.codearena.web;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TestCaseResultDto;
import org.springframework.stereotype.Service;

/**
 * Компилирует пользовательский код через javax.tools.JavaCompiler во временную директорию
 * и запускает тесты в изолированном дочернем процессе с таймаутом и ограничением памяти.
 */
@Service
public class CompileService {

    private static final JavaCompiler COMPILER = ToolProvider.getSystemJavaCompiler();
    private static final long TEST_TIMEOUT_MS = 5_000;
    private static final long PROCESS_START_TIMEOUT_MS = 15_000;
    private static final ObjectMapper JSON = new ObjectMapper();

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

            List<String> safetyErrors = InfiniteCodeDetector.check(task.getClassName(), userCode);
            if (!safetyErrors.isEmpty()) {
                return errorResult(safetyErrors, task, start);
            }

            List<TestCaseResultDto> results = runIsolatedTests(task, classesDir, tempDir);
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

    private List<TestCaseResultDto> runIsolatedTests(TaskDef task, Path classesDir, Path tempDir)
        throws Exception {
        Path specFile = tempDir.resolve("spec.json");
        Path resultFile = tempDir.resolve("result.json");
        TaskDef spec = TaskDef.builder()
            .className(task.getClassName())
            .methodName(task.getMethodName())
            .paramTypes(task.getParamTypes())
            .tests(task.getTests())
            .build();
        JSON.writeValue(specFile.toFile(), spec);

        Process process = null;
        boolean finished = false;
        try {
            process = IsolatedProcess.start(JavaTaskProcess.class.getName(),
                List.of(classesDir.toString(), specFile.toString(), resultFile.toString()));
            long timeoutMs = TEST_TIMEOUT_MS * Math.max(1, task.getTests().size()) + PROCESS_START_TIMEOUT_MS;
            finished = process.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
            if (!finished) {
                IsolatedProcess.destroy(process);
                process.waitFor(5, TimeUnit.SECONDS);
            }
            List<TestCaseResultDto> partial = readResults(resultFile);
            int exitCode = finished ? process.exitValue() : -1;
            return completeResults(task, partial, exitCode, finished);
        } finally {
            if (process != null && process.isAlive()) {
                IsolatedProcess.destroy(process);
            }
        }
    }

    private List<TestCaseResultDto> readResults(Path resultFile) {
        if (!Files.exists(resultFile)) {
            return new ArrayList<>();
        }
        try {
            return new ArrayList<>(JSON.readValue(resultFile.toFile(),
                new TypeReference<List<TestCaseResultDto>>() {
                }));
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private List<TestCaseResultDto> completeResults(TaskDef task, List<TestCaseResultDto> partial,
                                                    int exitCode, boolean finished) {
        List<TestCaseResultDto> results = new ArrayList<>(partial);
        boolean timeoutExit = finished && exitCode == 2;
        for (int i = results.size(); i < task.getTests().size(); i++) {
            TaskDef.TestCase tc = task.getTests().get(i);
            String actual;
            String error;
            if (!finished || (timeoutExit && results.isEmpty())) {
                actual = "Timeout";
                error = "Тест превысил лимит " + TEST_TIMEOUT_MS + " мс (возможно, бесконечный цикл)";
            } else if (timeoutExit) {
                actual = "Не выполнялся";
                error = "Проверка остановлена: предыдущий тест превысил лимит времени";
            } else if (exitCode != 0) {
                actual = "Процесс остановлен";
                error = "Выполнение аварийно завершено (код " + exitCode
                    + "): возможно, превышен лимит памяти или времени";
            } else {
                actual = "Нет результата";
                error = "Процесс не вернул результат теста";
            }
            results.add(TestCaseResultDto.builder()
                .name(tc.getName())
                .input(String.join(" | ", tc.getArgs()))
                .expected(tc.getExpected())
                .actual(actual)
                .passed(false)
                .error(error)
                .build());
        }
        return results;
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
