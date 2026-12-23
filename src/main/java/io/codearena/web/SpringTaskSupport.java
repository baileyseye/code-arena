package io.codearena.web;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.support.AbstractPlatformTransactionManager;
import org.springframework.transaction.support.DefaultTransactionStatus;

/**
 * Помощник для поведенческих тестов Spring-задач. Компилируется вместе с тестом
 * в дочернем процессе и собирает результат по независимым проверкам сценария.
 */
public final class SpringTaskSupport {

    private static final String PASS_PREFIX = "PASS\t";
    private static final String FAIL_PREFIX = "FAIL\t";

    @FunctionalInterface
    public interface Check {
        void run() throws Exception;
    }

    private final List<String> lines = new ArrayList<>();
    private int passed;
    private int failed;

    public void check(String name, Check body) {
        try {
            body.run();
            passed++;
            lines.add(PASS_PREFIX + clean(name));
        } catch (Throwable error) {
            Throwable cause = unwrap(error);
            failed++;
            lines.add(FAIL_PREFIX + clean(name) + "\t" + clean(describe(cause)));
        }
    }

    public int passed() {
        return passed;
    }

    public int failed() {
        return failed;
    }

    public String result() {
        if (lines.isEmpty()) {
            return FAIL_PREFIX + "Сценарий\tНи одна проверка не выполнена";
        }
        return String.join("\n", lines);
    }

    public static void ok(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void notNull(Object value, String message) {
        if (value == null) {
            throw new AssertionError(message);
        }
    }

    public static void eq(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(message + ": ожидалось <" + expected + ">, получено <" + actual + ">");
        }
    }

    public static <T extends Throwable> T expectThrows(Class<T> type, Check body, String message) {
        try {
            body.run();
        } catch (Throwable error) {
            Throwable cause = unwrap(error);
            if (type.isInstance(cause)) {
                return type.cast(cause);
            }
            throw new AssertionError(message + ": ожидалось " + type.getSimpleName()
                + ", получено " + cause.getClass().getSimpleName());
        }
        throw new AssertionError(message + ": исключение " + type.getSimpleName() + " не выброшено");
    }

    public static Object construct(Class<?> type, Object... dependencies) {
        Constructor<?> best = null;
        int bestScore = -1;
        for (Constructor<?> constructor : type.getDeclaredConstructors()) {
            Class<?>[] parameters = constructor.getParameterTypes();
            if (parameters.length != dependencies.length) {
                continue;
            }
            int score = matchScore(parameters, dependencies);
            if (score >= 0 && score > bestScore) {
                best = constructor;
                bestScore = score;
            }
        }
        if (best == null) {
            StringBuilder names = new StringBuilder();
            for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                if (names.length() > 0) {
                    names.append(", ");
                }
                names.append(type.getSimpleName()).append('(');
                Class<?>[] parameters = constructor.getParameterTypes();
                for (int i = 0; i < parameters.length; i++) {
                    if (i > 0) {
                        names.append(", ");
                    }
                    names.append(parameters[i].getSimpleName());
                }
                names.append(')');
            }
            throw new AssertionError("Не найден подходящий конструктор " + type.getSimpleName()
                + " (ожидалось параметров: " + dependencies.length + "; есть: " + names + ")");
        }
        try {
            best.setAccessible(true);
            return best.newInstance(dependencies);
        } catch (InvocationTargetException e) {
            throw propagate(e.getCause());
        } catch (Exception e) {
            throw new AssertionError("Не удалось создать " + type.getSimpleName() + ": " + describe(e));
        }
    }

    public static Method method(Class<?> type, String name, Class<?>... parameterTypes) {
        Class<?> current = type;
        while (current != null && current != Object.class) {
            try {
                Method method = current.getDeclaredMethod(name, parameterTypes);
                method.setAccessible(true);
                return method;
            } catch (NoSuchMethodException ignored) {
                current = current.getSuperclass();
            }
        }
        throw new AssertionError("Не найден метод " + type.getSimpleName() + "." + name);
    }

    public static Object call(Object target, String name, Object... arguments) {
        return invoke(target, target.getClass(), name, arguments);
    }

    public static Object callStatic(Class<?> type, String name, Object... arguments) {
        return invoke(null, type, name, arguments);
    }

    public static Object fieldValue(Object target, String name) {
        Class<?> current = target.getClass();
        while (current != null && current != Object.class) {
            try {
                var field = current.getDeclaredField(name);
                field.setAccessible(true);
                return field.get(target);
            } catch (NoSuchFieldException ignored) {
                current = current.getSuperclass();
            } catch (IllegalAccessException e) {
                throw new AssertionError("Не удалось прочитать поле " + name + ": " + describe(e));
            }
        }
        throw new AssertionError("Не найдено поле " + name + " в " + target.getClass().getSimpleName());
    }

    public static <T> T proxy(Class<T> type, InvocationHandler handler) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] {type}, handler));
    }

    public static java.util.Set<String> violationPaths(
        java.util.Set<? extends jakarta.validation.ConstraintViolation<?>> violations) {
        java.util.Set<String> paths = new java.util.TreeSet<>();
        for (jakarta.validation.ConstraintViolation<?> violation : violations) {
            paths.add(violation.getPropertyPath().toString());
        }
        return paths;
    }

    public static void registerUserBeans(AnnotationConfigApplicationContext ctx, Class<?> root) {
        for (Class<?> nested : root.getDeclaredClasses()) {
            if (nested.isAnnotationPresent(Service.class)
                || nested.isAnnotationPresent(Component.class)
                || nested.isAnnotationPresent(Repository.class)
                || nested.isAnnotationPresent(Controller.class)
                || nested.isAnnotationPresent(Configuration.class)) {
                ctx.register(nested);
            }
        }
    }

    /**
     * Конфигурация для проверки транзакций без реальной БД: подменяет
     * PlatformTransactionManager и записывает границы транзакций.
     */
    @Configuration
    @EnableTransactionManagement
    public static class TxTestConfig {

        @Bean
        public RecordingTransactionManager recordingTransactionManager() {
            return new RecordingTransactionManager();
        }
    }

    public static class RecordingTransactionManager extends AbstractPlatformTransactionManager {

        private final List<String> events = new ArrayList<>();
        private final ThreadLocal<Boolean> active = new ThreadLocal<>();

        @Override
        protected Object doGetTransaction() {
            return new Object();
        }

        @Override
        protected boolean isExistingTransaction(Object transaction) {
            return active.get() != null;
        }

        @Override
        protected void doBegin(Object transaction, TransactionDefinition definition) {
            active.set(Boolean.TRUE);
            int propagation = definition == null
                ? TransactionDefinition.PROPAGATION_REQUIRED
                : definition.getPropagationBehavior();
            boolean readOnly = definition != null && definition.isReadOnly();
            events.add("begin:" + propagationName(propagation) + ":" + (readOnly ? "readOnly" : "write"));
        }

        @Override
        protected Object doSuspend(Object transaction) {
            Boolean previous = active.get();
            active.remove();
            return previous;
        }

        @Override
        protected void doResume(Object transaction, Object suspendedResources) {
            if (suspendedResources != null) {
                active.set((Boolean) suspendedResources);
            }
        }

        @Override
        protected void doCleanupAfterCompletion(Object transaction) {
            active.remove();
        }

        @Override
        protected void doCommit(DefaultTransactionStatus status) {
            events.add("commit");
        }

        @Override
        protected void doRollback(DefaultTransactionStatus status) {
            events.add("rollback");
        }

        public List<String> events() {
            return List.copyOf(events);
        }

        public void clear() {
            events.clear();
        }

        private static String propagationName(int propagation) {
            return switch (propagation) {
                case TransactionDefinition.PROPAGATION_REQUIRED -> "REQUIRED";
                case TransactionDefinition.PROPAGATION_REQUIRES_NEW -> "REQUIRES_NEW";
                case TransactionDefinition.PROPAGATION_SUPPORTS -> "SUPPORTS";
                case TransactionDefinition.PROPAGATION_NOT_SUPPORTED -> "NOT_SUPPORTED";
                case TransactionDefinition.PROPAGATION_MANDATORY -> "MANDATORY";
                case TransactionDefinition.PROPAGATION_NEVER -> "NEVER";
                case TransactionDefinition.PROPAGATION_NESTED -> "NESTED";
                default -> "UNKNOWN_" + propagation;
            };
        }
    }

    public static boolean isFinalField(Class<?> type, Class<?> fieldType) {
        for (var field : type.getDeclaredFields()) {
            if (fieldType.isAssignableFrom(field.getType())
                && Modifier.isFinal(field.getModifiers())
                && !Modifier.isStatic(field.getModifiers())) {
                return true;
            }
        }
        return false;
    }

    private static Object invoke(Object target, Class<?> type, String name, Object[] arguments) {
        Method candidate = findCallable(type, name, arguments);
        if (candidate == null) {
            throw new AssertionError("Не найден метод " + type.getSimpleName() + "." + name
                + " с параметрами: " + arguments.length);
        }
        try {
            candidate.setAccessible(true);
            return candidate.invoke(target, arguments);
        } catch (InvocationTargetException e) {
            throw propagate(e.getCause());
        } catch (Exception e) {
            throw new AssertionError("Не удалось вызвать " + name + ": " + describe(e));
        }
    }

    private static Method findCallable(Class<?> type, String name, Object[] arguments) {
        Method best = null;
        int bestScore = -1;
        for (Method candidate : type.getMethods()) {
            if (!candidate.getName().equals(name) || candidate.getParameterCount() != arguments.length) {
                continue;
            }
            int score = matchScore(candidate.getParameterTypes(), arguments);
            if (score >= 0 && score > bestScore) {
                best = candidate;
                bestScore = score;
            }
        }
        if (best == null) {
            Class<?> current = type;
            while (current != null && current != Object.class && best == null) {
                for (Method candidate : current.getDeclaredMethods()) {
                    if (!candidate.getName().equals(name) || candidate.getParameterCount() != arguments.length) {
                        continue;
                    }
                    int score = matchScore(candidate.getParameterTypes(), arguments);
                    if (score >= 0 && score > bestScore) {
                        best = candidate;
                        bestScore = score;
                    }
                }
                current = current.getSuperclass();
            }
        }
        return best;
    }

    private static int matchScore(Class<?>[] parameters, Object[] arguments) {
        int score = 0;
        for (int i = 0; i < parameters.length; i++) {
            Object argument = arguments[i];
            Class<?> parameter = box(parameters[i]);
            if (argument == null) {
                if (parameters[i].isPrimitive()) {
                    return -1;
                }
                continue;
            }
            if (parameter == argument.getClass()) {
                score += 2;
            } else if (parameter.isInstance(argument)) {
                score += 1;
            } else {
                return -1;
            }
        }
        return score;
    }

    private static Class<?> box(Class<?> type) {
        if (!type.isPrimitive()) {
            return type;
        }
        if (type == int.class) {
            return Integer.class;
        }
        if (type == long.class) {
            return Long.class;
        }
        if (type == boolean.class) {
            return Boolean.class;
        }
        if (type == double.class) {
            return Double.class;
        }
        if (type == float.class) {
            return Float.class;
        }
        if (type == short.class) {
            return Short.class;
        }
        if (type == byte.class) {
            return Byte.class;
        }
        if (type == char.class) {
            return Character.class;
        }
        return type;
    }

    private static RuntimeException propagate(Throwable cause) {
        if (cause instanceof RuntimeException runtime) {
            return runtime;
        }
        if (cause instanceof Error error) {
            throw error;
        }
        return new RuntimeException(cause);
    }

    private static Throwable unwrap(Throwable error) {
        Throwable current = error;
        while (current instanceof InvocationTargetException && current.getCause() != null) {
            current = current.getCause();
        }
        return current;
    }

    private static String describe(Throwable cause) {
        if (cause instanceof AssertionError) {
            return cause.getMessage() == null ? "проверка не пройдена" : cause.getMessage();
        }
        String message = cause.getMessage();
        return cause.getClass().getSimpleName() + (message == null || message.isBlank() ? "" : ": " + message);
    }

    private static String clean(String value) {
        if (value == null) {
            return "";
        }
        return value.replace('\t', ' ').replace('\r', ' ').replace('\n', ' ').trim();
    }
}
