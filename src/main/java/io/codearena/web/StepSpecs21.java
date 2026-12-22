package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs21 {

    private StepSpecs21() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("obj-completable-future", List.of(
            new StepSpec("Создать CompletableFuture",
                "Создайте CompletableFuture.completedFuture с обрезанным текстом и верните join().", """
                public static String asyncChain(String text) {
                    CompletableFuture<String> future = CompletableFuture.completedFuture(text.trim());
                    return future.join();
                }
                """),
            new StepSpec("Добавить supplyAsync и thenApply",
                "Замените на supplyAsync с trim/toUpperCase и добавьте thenApply с длиной.", """
                public static String asyncChain(String text) {
                    return CompletableFuture.supplyAsync(() -> text.trim().toUpperCase())
                        .thenApply(value -> value + ":" + value.length())
                        .join();
                }
                """)));

        specs.put("obj-executor-service", List.of(
            new StepSpec("Отправить задачи через submit",
                "Создайте пул, отправьте задачи через submit, соберите Future.get и завершите пул.", """
                public static String runTasks(List<String> values) {
                    ExecutorService executor = Executors.newFixedThreadPool(2);
                    List<String> result = new ArrayList<>();
                    try {
                        for (String value : values) {
                            Future<String> future = executor.submit(() -> value.toUpperCase());
                            result.add(future.get());
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    } finally {
                        executor.shutdown();
                    }
                    return String.join(",", result);
                }
                """),
            new StepSpec("Собрать результаты через invokeAll",
                "Замените отправку на invokeAll и соберите результаты в исходном порядке.", """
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
                """)));

        specs.put("obj-concurrenthashmap", List.of(
            new StepSpec("Посчитать частоты",
                "Посчитайте частоты через merge и верните отсортированные ключи через запятую.", """
                public static String wordFrequencies(String[] words) {
                    ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
                    for (String word : words) {
                        counts.merge(word, 1, Integer::sum);
                    }
                    List<String> keys = new ArrayList<>(counts.keySet());
                    Collections.sort(keys);
                    return String.join(", ", keys);
                }
                """),
            new StepSpec("Добавить количества к ключам",
                "Добавьте к ключам значения `=количество` и верните пары.", """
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
                """)));

        specs.put("obj-atomic-integer", List.of(
            new StepSpec("Создать AtomicInteger",
                "Создайте AtomicInteger и верните 0 через get() — подсчёт добавим дальше.", """
                public static int countPositive(int[] values) {
                    AtomicInteger counter = new AtomicInteger();
                    return counter.get();
                }
                """),
            new StepSpec("Считать положительные",
                "Увеличивайте счётчик через incrementAndGet для положительных значений и верните get().", """
                public static int countPositive(int[] values) {
                    AtomicInteger counter = new AtomicInteger();
                    for (int value : values) {
                        if (value > 0) {
                            counter.incrementAndGet();
                        }
                    }
                    return counter.get();
                }
                """)));

        specs.put("obj-threadlocal-context", List.of(
            new StepSpec("Сохранить контекст в ThreadLocal",
                "Сохраните requestId в ThreadLocal и верните before=<значение> без remove.", """
                public static String threadLocalDemo(String requestId) {
                    ThreadLocal<String> context = new ThreadLocal<>();
                    context.set(requestId);
                    return "before=" + context.get();
                }
                """),
            new StepSpec("Очистить через remove",
                "Удалите значение через remove и верните before и after.", """
                public static String threadLocalDemo(String requestId) {
                    ThreadLocal<String> context = new ThreadLocal<>();
                    context.set(requestId);
                    String before = context.get();
                    context.remove();
                    String after = context.get();
                    return "before=" + before + ", after=" + after;
                }
                """)));

        specs.put("obj-mdc-context", List.of(
            new StepSpec("Положить requestId в MDC",
                "Положите requestId в MDC и верните before=<значение> без clear.", """
                public static String mdcDemo(String requestId) {
                    MDC.put("requestId", requestId);
                    return "before=" + MDC.get("requestId");
                }
                """),
            new StepSpec("Очистить MDC",
                "Очистите MDC через clear и верните before и after.", """
                public static String mdcDemo(String requestId) {
                    MDC.put("requestId", requestId);
                    String before = MDC.get("requestId");
                    MDC.clear();
                    String after = MDC.get("requestId");
                    return "before=" + before + ", after=" + after;
                }
                """)));

        specs.put("obj-slf4j-logger", List.of(
            new StepSpec("Залогировать сообщение с плейсхолдерами",
                "Залогируйте сообщение через log.info с плейсхолдерами и верните formattedMessage.", """
                public static String logMessage(String name, int age) {
                    Logger log = LoggerFactory.getLogger(Solution.class);
                    ListAppender<ILoggingEvent> appender = new ListAppender<>();
                    appender.start();
                    ch.qos.logback.classic.Logger logger = (ch.qos.logback.classic.Logger) log;
                    logger.addAppender(appender);
                    try {
                        log.info("user={} age={}", name, age);
                        return appender.list.isEmpty() ? "" : appender.list.get(0).getFormattedMessage();
                    } finally {
                        logger.detachAppender(appender);
                    }
                }
                """),
            new StepSpec("Вернуть количество аргументов",
                "Добавьте к сообщению `|args=<количество аргументов>` из события.", """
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
                """)));
    }
}
