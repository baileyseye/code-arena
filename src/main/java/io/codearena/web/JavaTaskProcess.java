package io.codearena.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TestCaseResultDto;

/**
 * Дочерний процесс для выполнения Java-задач. Пользовательский класс загружается
 * в изолированной JVM, а при таймауте теста процесс завершается через halt,
 * чтобы бесконечный цикл не продолжил работать после ответа сервера.
 */
public final class JavaTaskProcess {

    private static final long TEST_TIMEOUT_MS = 5_000;
    private static final int EXIT_TIMEOUT = 2;
    private static final int EXIT_ERROR = 3;
    private static final ObjectMapper JSON = new ObjectMapper();

    private JavaTaskProcess() {
    }

    public static void main(String[] args) {
        int exitCode = 0;
        try {
            System.setOut(new PrintStream(OutputStream.nullOutputStream()));
            System.setErr(new PrintStream(OutputStream.nullOutputStream()));
            Path classesDir = Path.of(args[0]);
            Path specFile = Path.of(args[1]);
            Path resultFile = Path.of(args[2]);
            TaskDef task = JSON.readValue(specFile.toFile(), TaskDef.class);
            List<TestCaseResultDto> results = new ArrayList<>();
            boolean timedOut = runTests(task, classesDir, results);
            JSON.writeValue(resultFile.toFile(), results);
            exitCode = timedOut ? EXIT_TIMEOUT : 0;
        } catch (Throwable e) {
            exitCode = EXIT_ERROR;
        } finally {
            Runtime.getRuntime().halt(exitCode);
        }
    }

    private static boolean runTests(TaskDef task, Path classesDir, List<TestCaseResultDto> results)
        throws Exception {
        List<String> paramTypes = task.getParamTypes() == null ? List.of() : task.getParamTypes();
        try (URLClassLoader loader = new URLClassLoader(
            new URL[] {classesDir.toUri().toURL()}, JavaTaskProcess.class.getClassLoader())) {
            Class<?> userClass = loader.loadClass(task.getClassName());
            Method method = findMethod(userClass, task.getMethodName(), paramTypes.size());
            if (method == null) {
                for (TaskDef.TestCase tc : task.getTests()) {
                    results.add(failedTest(tc, formatInput(tc), "Метод не найден",
                        "Метод " + task.getMethodName() + "(" + paramTypes.size()
                            + " параметров) не найден в классе " + task.getClassName()));
                }
                return false;
            }
            method.setAccessible(true);
            for (TaskDef.TestCase tc : task.getTests()) {
                TestRun run = runSingleTest(tc, method, paramTypes, userClass);
                results.add(run.result());
                if (run.timedOut()) {
                    return true;
                }
            }
            return false;
        }
    }

    private static TestRun runSingleTest(TaskDef.TestCase tc, Method method,
                                         List<String> paramTypes, Class<?> userClass) {
        String input = formatInput(tc);
        CallOutcome outcome = new CallOutcome();
        Thread worker = new Thread(() -> executeCall(outcome, tc, method, paramTypes, userClass),
            "code-arena-user-code");
        worker.setDaemon(true);
        long start = System.currentTimeMillis();
        worker.start();
        try {
            worker.join(TEST_TIMEOUT_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new TestRun(failedTest(tc, input, "Timeout", "Проверка была прервана"), true);
        }
        long elapsed = System.currentTimeMillis() - start;
        if (worker.isAlive()) {
            return new TestRun(failedTest(tc, input, "Timeout",
                "Тест превысил лимит " + TEST_TIMEOUT_MS + " мс (возможно, бесконечный цикл)"), true);
        }
        if (outcome.parseError != null) {
            return new TestRun(failedTest(tc, input, "Ошибка подготовки аргументов",
                String.valueOf(outcome.parseError.getMessage())), false);
        }
        if (outcome.invokeError != null) {
            Throwable cause = unwrap(outcome.invokeError);
            String error = cause.getMessage() == null ? String.valueOf(cause) : cause.getMessage();
            if (cause instanceof StackOverflowError) {
                error = "Переполнение стека: проверьте рекурсию без условия выхода";
            }
            return new TestRun(failedTest(tc, input,
                "Исключение: " + cause.getClass().getSimpleName(), error), false);
        }

        String actual = formatResult(outcome.raw);
        boolean passed = resultsEqual(tc.getExpected(), actual);
        return new TestRun(TestCaseResultDto.builder()
            .name(tc.getName())
            .input(input)
            .expected(tc.getExpected())
            .actual(actual)
            .passed(passed)
            .error(passed ? null : "Ожидалось: " + tc.getExpected() + ", получено: " + actual)
            .elapsedMs(elapsed)
            .build(), false);
    }

    private static void executeCall(CallOutcome outcome, TaskDef.TestCase tc, Method method,
                                    List<String> paramTypes, Class<?> userClass) {
        List<String> args = tc.getArgs();
        Object[] parsedArgs = new Object[paramTypes.size()];
        for (int i = 0; i < paramTypes.size(); i++) {
            String arg = i < args.size() ? args.get(i) : "null";
            try {
                parsedArgs[i] = ArgumentParser.parse(arg, paramTypes.get(i), userClass);
            } catch (Throwable e) {
                outcome.parseError = e;
                return;
            }
        }
        try {
            outcome.raw = method.invoke(null, parsedArgs);
        } catch (Throwable e) {
            outcome.invokeError = e;
        }
    }

    private static Throwable unwrap(Throwable error) {
        Throwable current = error;
        while ((current instanceof InvocationTargetException || current instanceof ExecutionException)
            && current.getCause() != null) {
            current = current.getCause();
        }
        return current;
    }

    private static TestCaseResultDto failedTest(TaskDef.TestCase tc, String input, String actual, String error) {
        return TestCaseResultDto.builder()
            .name(tc.getName())
            .input(input)
            .expected(tc.getExpected())
            .actual(actual)
            .passed(false)
            .error(error)
            .build();
    }

    private static Method findMethod(Class<?> clazz, String methodName, int paramCount) {
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.getName().equals(methodName) && m.getParameterCount() == paramCount) {
                return m;
            }
        }
        return null;
    }

    private static String formatInput(TaskDef.TestCase tc) {
        return String.join(" | ", tc.getArgs());
    }

    private static String formatResult(Object result) {
        if (result == null) {
            return "null";
        }
        if (result instanceof Optional<?> optional) {
            return optional.map(JavaTaskProcess::formatResult).orElse("null");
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

    private static boolean resultsEqual(String expected, String actual) {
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

    private static String normalize(String s) {
        return s == null ? "" : s.replaceAll("\\s+", "");
    }

    private static final class CallOutcome {
        Object raw;
        Throwable parseError;
        Throwable invokeError;
    }

    private record TestRun(TestCaseResultDto result, boolean timedOut) {
    }
}
