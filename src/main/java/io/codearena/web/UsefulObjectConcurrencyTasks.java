package io.codearena.web;

import static io.codearena.web.UsefulObjectTasks.task;
import static io.codearena.web.UsefulObjectTasks.test;

import java.util.List;
import io.codearena.web.dto.TaskDef;

/** Задачи про многопоточность, ThreadLocal и логирование (MDC, SLF4J). */
final class UsefulObjectConcurrencyTasks {

    private UsefulObjectConcurrencyTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(
            completableFutureTask(),
            executorServiceTask(),
            concurrentHashMapTask(),
            atomicIntegerTask(),
            threadLocalTask(),
            mdcTask(),
            loggerTask());
    }

    private static TaskDef completableFutureTask() {
        return task("obj-completable-future",
            "CompletableFuture: цепочка асинхронных шагов",
            "middle",
            "String asyncChain(String text)",
            "asyncChain",
            List.of("String"),
            "Запустите асинхронное преобразование текста: обрежьте пробелы, переведите в верхний регистр "
                + "(supplyAsync), затем через thenApply добавьте `:<длина>` и верните результат через join().",
            """
                import java.util.concurrent.CompletableFuture;

                public class Solution {
                    public static String asyncChain(String text) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.concurrent.CompletableFuture;

                public class Solution {
                    public static String asyncChain(String text) {
                        return CompletableFuture.supplyAsync(() -> text.trim().toUpperCase())
                            .thenApply(value -> value + ":" + value.length())
                            .join();
                    }
                }
                """,
            List.of(
                test("с пробелами", "HELLO:5", "\"  hello  \""),
                test("обычное слово", "WORLD:5", "\"world\""),
                test("пустая строка", ":0", "\"\""),
                test("два слова", "A B:3", "\"  a b \""),
                test("другое слово", "TEST:4", "\"test\"")));
    }

    private static TaskDef executorServiceTask() {
        return task("obj-executor-service",
            "ExecutorService: параллельные задачи",
            "middle",
            "String runTasks(List<String> values)",
            "runTasks",
            List.of("List<String>"),
            "Создайте ExecutorService через Executors.newFixedThreadPool(2), отправьте по задаче на "
                + "каждый элемент values, которая возвращает элемент в верхнем регистре, дождитесь всех "
                + "результатов и завершите пул через shutdown. Верните результаты в исходном порядке "
                + "через запятую.",
            """
                import java.util.ArrayList;
                import java.util.List;
                import java.util.concurrent.Callable;
                import java.util.concurrent.ExecutorService;
                import java.util.concurrent.Executors;
                import java.util.concurrent.Future;

                public class Solution {
                    public static String runTasks(List<String> values) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.List;
                import java.util.concurrent.Callable;
                import java.util.concurrent.ExecutorService;
                import java.util.concurrent.Executors;
                import java.util.concurrent.Future;

                public class Solution {
                    public static String runTasks(List<String> values) {
                        ExecutorService executor = Executors.newFixedThreadPool(2);
                        try {
                            List<Callable<String>> tasks = new ArrayList<>();
                            for (String value : values) {
                                tasks.add(() -> value.toUpperCase());
                            }
                            List<Future<String>> futures = executor.invokeAll(tasks);
                            List<String> result = new ArrayList<>();
                            for (Future<String> future : futures) {
                                result.add(future.get());
                            }
                            return String.join(",", result);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        } finally {
                            executor.shutdown();
                        }
                    }
                }
                """,
            List.of(
                test("три задачи", "A,B,C", "[\"a\", \"b\", \"c\"]"),
                test("пустой список", "", "[]"),
                test("одна задача", "ONE", "[\"one\"]"),
                test("четыре задачи", "X,Y,Z,W", "[\"x\", \"y\", \"z\", \"w\"]")));
    }

    private static TaskDef concurrentHashMapTask() {
        return task("obj-concurrenthashmap",
            "ConcurrentHashMap: частоты слов",
            "middle",
            "String wordFrequencies(String[] words)",
            "wordFrequencies",
            List.of("String[]"),
            "Посчитайте частоты слов в ConcurrentHashMap через merge, затем верните пары "
                + "`слово=количество`, отсортированные по алфавиту через запятую с пробелом.",
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.List;
                import java.util.concurrent.ConcurrentHashMap;

                public class Solution {
                    public static String wordFrequencies(String[] words) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.List;
                import java.util.concurrent.ConcurrentHashMap;

                public class Solution {
                    public static String wordFrequencies(String[] words) {
                        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
                        for (String word : words) {
                            counts.merge(word, 1, Integer::sum);
                        }
                        List<String> keys = new ArrayList<>(counts.keySet());
                        Collections.sort(keys);
                        List<String> parts = new ArrayList<>();
                        for (String key : keys) {
                            parts.add(key + "=" + counts.get(key));
                        }
                        return String.join(", ", parts);
                    }
                }
                """,
            List.of(
                test("повтор слова", "apple=2, banana=1", "[\"apple\", \"banana\", \"apple\"]"),
                test("порядок сортировки", "a=1, b=1", "[\"b\", \"a\"]"),
                test("пустой массив", "", "[]"),
                test("три раза", "x=3", "[\"x\", \"x\", \"x\"]"),
                test("четыре слова", "a=1, b=2, c=1", "[\"c\", \"b\", \"a\", \"b\"]")));
    }

    private static TaskDef atomicIntegerTask() {
        return task("obj-atomic-integer",
            "AtomicInteger: счётчик положительных чисел",
            "easy",
            "int countPositive(int[] values)",
            "countPositive",
            List.of("int[]"),
            "Пройдите массив и посчитайте положительные числа с помощью AtomicInteger "
                + "(incrementAndGet), затем верните значение из get().",
            """
                import java.util.concurrent.atomic.AtomicInteger;

                public class Solution {
                    public static int countPositive(int[] values) {
                        // ваш код
                        return 0;
                    }
                }
                """,
            """
                import java.util.concurrent.atomic.AtomicInteger;

                public class Solution {
                    public static int countPositive(int[] values) {
                        AtomicInteger counter = new AtomicInteger();
                        for (int value : values) {
                            if (value > 0) {
                                counter.incrementAndGet();
                            }
                        }
                        return counter.get();
                    }
                }
                """,
            List.of(
                test("смешанный массив", "3", "[1, -2, 3, 0, 5]"),
                test("только отрицательные", "0", "[-1, -2]"),
                test("пустой массив", "0", "[]"),
                test("один положительный", "1", "[10]"),
                test("все положительные", "4", "[1, 2, 3, 4]")));
    }

    private static TaskDef threadLocalTask() {
        return task("obj-threadlocal-context",
            "ThreadLocal: контекст запроса",
            "easy",
            "String threadLocalDemo(String requestId)",
            "threadLocalDemo",
            List.of("String"),
            "Сохраните requestId в ThreadLocal, прочитайте его, затем удалите через remove() и верните "
                + "строку `before=<значение>, after=<значение после remove>`; отсутствующее значение "
                + "отображается как null.",
            """
                public class Solution {
                    public static String threadLocalDemo(String requestId) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                public class Solution {
                    public static String threadLocalDemo(String requestId) {
                        ThreadLocal<String> context = new ThreadLocal<>();
                        context.set(requestId);
                        String before = context.get();
                        context.remove();
                        String after = context.get();
                        return "before=" + before + ", after=" + after;
                    }
                }
                """,
            List.of(
                test("обычный requestId", "before=req-1, after=null", "\"req-1\""),
                test("другой requestId", "before=abc, after=null", "\"abc\""),
                test("нулевой requestId", "before=0, after=null", "\"0\""),
                test("длинный requestId", "before=request-42, after=null", "\"request-42\"")));
    }

    private static TaskDef mdcTask() {
        return task("obj-mdc-context",
            "MDC: requestId в логах",
            "easy",
            "String mdcDemo(String requestId)",
            "mdcDemo",
            List.of("String"),
            "Положите requestId в MDC под ключом requestId, прочитайте значение через MDC.get, затем "
                + "очистите контекст через MDC.clear() и верните строку "
                + "`before=<значение>, after=<значение после очистки>`.",
            """
                import org.slf4j.MDC;

                public class Solution {
                    public static String mdcDemo(String requestId) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import org.slf4j.MDC;

                public class Solution {
                    public static String mdcDemo(String requestId) {
                        MDC.put("requestId", requestId);
                        String before = MDC.get("requestId");
                        MDC.clear();
                        String after = MDC.get("requestId");
                        return "before=" + before + ", after=" + after;
                    }
                }
                """,
            List.of(
                test("обычный requestId", "before=req-1, after=null", "\"req-1\""),
                test("другой requestId", "before=abc, after=null", "\"abc\""),
                test("цифровой requestId", "before=0, after=null", "\"0\""),
                test("длинный requestId", "before=request-42, after=null", "\"request-42\"")));
    }

    private static TaskDef loggerTask() {
        return task("obj-slf4j-logger",
            "SLF4J Logger: логирование с плейсхолдерами",
            "middle",
            "String logMessage(String name, int age)",
            "logMessage",
            List.of("String", "int"),
            "Залогируйте сообщение уровня info через SLF4J Logger с шаблоном `user={} age={}` и "
                + "аргументами name, age. Метод перехватывает событие через ListAppender и должен вернуть "
                + "`<отформатированное сообщение>|args=<количество аргументов>`.",
            """
                import ch.qos.logback.classic.spi.ILoggingEvent;
                import ch.qos.logback.core.read.ListAppender;
                import org.slf4j.Logger;
                import org.slf4j.LoggerFactory;

                public class Solution {
                    public static String logMessage(String name, int age) {
                        Logger log = LoggerFactory.getLogger(Solution.class);
                        ListAppender<ILoggingEvent> appender = new ListAppender<>();
                        appender.start();
                        ch.qos.logback.classic.Logger logger = (ch.qos.logback.classic.Logger) log;
                        logger.addAppender(appender);
                        try {
                            // ваш код: залогируйте сообщение через log.info
                            return appender.list.isEmpty() ? "" : appender.list.get(0).getFormattedMessage();
                        } finally {
                            logger.detachAppender(appender);
                        }
                    }
                }
                """,
            """
                import ch.qos.logback.classic.spi.ILoggingEvent;
                import ch.qos.logback.core.read.ListAppender;
                import org.slf4j.Logger;
                import org.slf4j.LoggerFactory;

                public class Solution {
                    public static String logMessage(String name, int age) {
                        Logger log = LoggerFactory.getLogger(Solution.class);
                        ListAppender<ILoggingEvent> appender = new ListAppender<>();
                        appender.start();
                        ch.qos.logback.classic.Logger logger = (ch.qos.logback.classic.Logger) log;
                        logger.addAppender(appender);
                        try {
                            log.info("user={} age={}", name, age);
                            if (appender.list.isEmpty()) {
                                return "";
                            }
                            ILoggingEvent event = appender.list.get(0);
                            Object[] arguments = event.getArgumentArray();
                            int count = arguments == null ? 0 : arguments.length;
                            return event.getFormattedMessage() + "|args=" + count;
                        } finally {
                            logger.detachAppender(appender);
                        }
                    }
                }
                """,
            List.of(
                test("обычные данные", "user=Anna age=30|args=2", "\"Anna\"", "30"),
                test("нулевой возраст", "user=Ivan age=0|args=2", "\"Ivan\"", "0"),
                test("пустое имя", "user= age=18|args=2", "\"\"", "18"),
                test("длинное имя", "user=Alexander age=45|args=2", "\"Alexander\"", "45")));
    }
}
