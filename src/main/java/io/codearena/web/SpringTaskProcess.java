package io.codearena.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/**
 * Дочерний процесс для поведенческих Spring-тестов: пользовательский сценарий
 * выполняется в изолированной JVM и завершается вместе с процессом по таймауту.
 */
public final class SpringTaskProcess {

    private static final long TEST_TIMEOUT_MS = 8_000;
    private static final ObjectMapper JSON = new ObjectMapper();

    private SpringTaskProcess() {
    }

    public static void main(String[] args) {
        int exitCode = 0;
        try {
            System.setOut(new PrintStream(OutputStream.nullOutputStream()));
            System.setErr(new PrintStream(OutputStream.nullOutputStream()));
            Path classesDir = Path.of(args[0]);
            Path resultFile = Path.of(args[1]);
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("timedOut", false);
            result.put("value", null);
            result.put("error", null);
            try (URLClassLoader loader = new URLClassLoader(
                new URL[] {classesDir.toUri().toURL()}, SpringTaskProcess.class.getClassLoader())) {
                Class<?> testClass = loader.loadClass("SpringTaskTest");
                CallOutcome outcome = new CallOutcome();
                Thread worker = new Thread(() -> {
                    try {
                        Method run = testClass.getMethod("run");
                        outcome.value = run.invoke(null);
                    } catch (Throwable e) {
                        outcome.error = e;
                    }
                }, "code-arena-spring-test");
                worker.setDaemon(true);
                worker.setContextClassLoader(testClass.getClassLoader());
                worker.start();
                worker.join(TEST_TIMEOUT_MS);
                if (worker.isAlive()) {
                    result.put("timedOut", true);
                } else if (outcome.error != null) {
                    Throwable cause = unwrap(outcome.error);
                    result.put("error", cause.getMessage() == null ? String.valueOf(cause) : cause.getMessage());
                } else {
                    result.put("value", outcome.value == null ? null : String.valueOf(outcome.value));
                }
            }
            JSON.writeValue(resultFile.toFile(), result);
            exitCode = Boolean.TRUE.equals(result.get("timedOut")) ? 2 : 0;
        } catch (Throwable e) {
            exitCode = 3;
        } finally {
            Runtime.getRuntime().halt(exitCode);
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

    private static final class CallOutcome {
        Object value;
        Throwable error;
    }
}
