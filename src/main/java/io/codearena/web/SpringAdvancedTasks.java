package io.codearena.web;

import java.util.List;

/** Блок «Продвинутое»: @Async, @Scheduled, события Spring и кэширование. */
final class SpringAdvancedTasks {

    private SpringAdvancedTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        async(specs);
        scheduled(specs);
        events(specs);
        cache(specs);
    }

    private static void async(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-advanced-async", SpringTasks.BLOCK_ADVANCED,
            "Асинхронная отправка через @Async", "middle",
            """
                Настройте асинхронное выполнение метода так, чтобы он реально выполнялся в отдельном потоке Spring.

                **Что дано:** пустой класс `AsyncConfig` и `NotificationService` с методом `send(String email)`.

                **Что нужно сделать:**
                1. Пометьте `AsyncConfig` как `@Configuration` и `@EnableAsync`.
                2. Пометьте `NotificationService` как `@Service`, а метод `send(String email)` — `@Async`.
                3. Метод должен возвращать `CompletableFuture<String>` с результатом `"sent:<email>:<имя текущего потока>"`, например `"sent:a@b.ru:SimpleAsyncTaskExecutor-1"`.

                **Что проверит проверка:**
                1. `AsyncConfig` помечен `@Configuration` и `@EnableAsync`.
                2. `NotificationService` помечен `@Service`, `send` — `@Async` и возвращает `CompletableFuture`.
                3. В Spring-контексте `send("a@b.ru")` возвращает future с результатом, начинающимся с `"sent:a@b.ru:"`.
                4. Метод выполняется не в потоке вызывающего кода.

                **Пример:** результат `future.get()` → `"sent:a@b.ru:SimpleAsyncTaskExecutor-1"`, где имя потока отличается от `main`.
                """,
            """
                public class Solution {
                    public static class AsyncConfig {
                    }

                    public static class NotificationService {
                        public CompletableFuture<String> send(String email) {
                            return CompletableFuture.completedFuture("TODO");
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @Configuration
                    @EnableAsync
                    public static class AsyncConfig {
                    }

                    @Service
                    public static class NotificationService {
                        @Async
                        public CompletableFuture<String> send(String email) {
                            return CompletableFuture.completedFuture(
                                "sent:" + email + ":" + Thread.currentThread().getName());
                        }
                    }
                }
                """,
            "@EnableAsync + @Async CompletableFuture",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("AsyncConfig помечен @Configuration и @EnableAsync", () -> {
                    ok(Solution.AsyncConfig.class.isAnnotationPresent(Configuration.class),
                        "AsyncConfig должен быть @Configuration");
                    ok(Solution.AsyncConfig.class.isAnnotationPresent(EnableAsync.class),
                        "AsyncConfig должен быть @EnableAsync");
                });

                s.check("NotificationService.send — @Async с CompletableFuture", () -> {
                    ok(Solution.NotificationService.class.isAnnotationPresent(Service.class),
                        "NotificationService должен быть @Service");
                    Method method = method(Solution.NotificationService.class, "send", String.class);
                    ok(method.isAnnotationPresent(Async.class), "send должен быть @Async");
                    eq("CompletableFuture", method.getReturnType().getSimpleName(),
                        "send должен возвращать CompletableFuture");
                });

                s.check("В контексте send возвращает результат отправки", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.AsyncConfig.class, Solution.NotificationService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.NotificationService.class);
                        CompletableFuture<?> future = (CompletableFuture<?>) call(service, "send", "a@b.ru");
                        String value = String.valueOf(future.get(3, TimeUnit.SECONDS));
                        ok(value.startsWith("sent:a@b.ru:"), "ожидался результат sent:a@b.ru:<thread>, получено: " + value);
                    }
                });

                s.check("Метод выполняется не в потоке вызывающего кода", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.AsyncConfig.class, Solution.NotificationService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.NotificationService.class);
                        CompletableFuture<?> future = (CompletableFuture<?>) call(service, "send", "x@y.ru");
                        String value = String.valueOf(future.get(3, TimeUnit.SECONDS));
                        int colon = value.lastIndexOf(':');
                        String thread = colon >= 0 ? value.substring(colon + 1) : "";
                        ok(!thread.isBlank(), "в результате должно быть имя потока: " + value);
                        ok(!thread.equals(Thread.currentThread().getName()),
                            "send должен выполняться асинхронно, а не в потоке " + thread);
                    }
                });

                return s.result();
                """,
            "AsyncConfig помечен @Configuration и @EnableAsync",
            "NotificationService.send — @Async с CompletableFuture",
            "В контексте send возвращает результат отправки",
            "Метод выполняется не в потоке вызывающего кода"));
    }

    private static void scheduled(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-advanced-scheduled", SpringTasks.BLOCK_ADVANCED,
            "Плановые задачи @Scheduled", "middle",
            """
                Включите планировщик и настройте два плановых метода: периодическое обновление кэша и ночную очистку.

                **Что дано:** пустой `SchedulingConfig` и `ReportScheduler` со счётчиками и пустыми методами `refreshCache()` и `cleanOldReports()`.

                **Что нужно сделать:**
                1. Пометьте `SchedulingConfig` как `@Configuration` и `@EnableScheduling`.
                2. Пометьте `ReportScheduler` как `@Component`.
                3. Для `refreshCache()` поставьте `@Scheduled(fixedRate = 60_000)` и увеличивайте `refreshCount` на 1.
                4. Для `cleanOldReports()` поставьте `@Scheduled(cron = "0 0 3 * * *")` и увеличивайте `cleanupCount` на 1.
                5. Оба метода должны быть `public void` без параметров.

                **Что проверит проверка:**
                1. `SchedulingConfig` помечен `@Configuration` и `@EnableScheduling`.
                2. `ReportScheduler` помечен `@Component`, оба метода — `@Scheduled`, без параметров и с возвратом `void`.
                3. У `refreshCache` `fixedRate = 60000`.
                4. У `cleanOldReports` `cron = "0 0 3 * * *"`.
                5. Прямой вызов методов увеличивает соответствующие счётчики.

                **Пример:** два вызова `refreshCache()` и один `cleanOldReports()` дают `refreshCount = 2`, `cleanupCount = 1`.
                """,
            """
                public class Solution {
                    public static class SchedulingConfig {
                    }

                    public static class ReportScheduler {
                        private final AtomicInteger refreshCount = new AtomicInteger();
                        private final AtomicInteger cleanupCount = new AtomicInteger();

                        public void refreshCache() {
                        }

                        public void cleanOldReports() {
                        }

                        public int getRefreshCount() {
                            return refreshCount.get();
                        }

                        public int getCleanupCount() {
                            return cleanupCount.get();
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @Configuration
                    @EnableScheduling
                    public static class SchedulingConfig {
                    }

                    @Component
                    public static class ReportScheduler {
                        private final AtomicInteger refreshCount = new AtomicInteger();
                        private final AtomicInteger cleanupCount = new AtomicInteger();

                        @Scheduled(fixedRate = 60_000)
                        public void refreshCache() {
                            refreshCount.incrementAndGet();
                        }

                        @Scheduled(cron = "0 0 3 * * *")
                        public void cleanOldReports() {
                            cleanupCount.incrementAndGet();
                        }

                        public int getRefreshCount() {
                            return refreshCount.get();
                        }

                        public int getCleanupCount() {
                            return cleanupCount.get();
                        }
                    }
                }
                """,
            "@EnableScheduling + @Scheduled",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("SchedulingConfig помечен @Configuration и @EnableScheduling", () -> {
                    ok(Solution.SchedulingConfig.class.isAnnotationPresent(Configuration.class),
                        "SchedulingConfig должен быть @Configuration");
                    ok(Solution.SchedulingConfig.class.isAnnotationPresent(EnableScheduling.class),
                        "SchedulingConfig должен быть @EnableScheduling");
                });

                s.check("ReportScheduler — @Component, оба метода @Scheduled без параметров", () -> {
                    ok(Solution.ReportScheduler.class.isAnnotationPresent(Component.class),
                        "ReportScheduler должен быть @Component");
                    Method refresh = method(Solution.ReportScheduler.class, "refreshCache");
                    Method clean = method(Solution.ReportScheduler.class, "cleanOldReports");
                    ok(refresh.isAnnotationPresent(Scheduled.class), "refreshCache должен быть @Scheduled");
                    ok(clean.isAnnotationPresent(Scheduled.class), "cleanOldReports должен быть @Scheduled");
                    eq(0, refresh.getParameterCount(), "refreshCache: параметров");
                    eq(void.class, refresh.getReturnType(), "refreshCache: return");
                    eq(0, clean.getParameterCount(), "cleanOldReports: параметров");
                    eq(void.class, clean.getReturnType(), "cleanOldReports: return");
                });

                s.check("refreshCache запускается с fixedRate = 60000", () -> {
                    Method refresh = method(Solution.ReportScheduler.class, "refreshCache");
                    Scheduled scheduled = refresh.getAnnotation(Scheduled.class);
                    ok(scheduled != null && scheduled.fixedRate() == 60_000L,
                        "ожидалось @Scheduled(fixedRate = 60_000)");
                });

                s.check("cleanOldReports запускается по cron \\"0 0 3 * * *\\"", () -> {
                    Method clean = method(Solution.ReportScheduler.class, "cleanOldReports");
                    Scheduled scheduled = clean.getAnnotation(Scheduled.class);
                    ok(scheduled != null && "0 0 3 * * *".equals(scheduled.cron()),
                        "ожидалось @Scheduled(cron = \\"0 0 3 * * *\\")");
                });

                s.check("Вызовы методов увеличивают счётчики", () -> {
                    Object scheduler = construct(Solution.ReportScheduler.class);
                    call(scheduler, "refreshCache");
                    call(scheduler, "refreshCache");
                    call(scheduler, "cleanOldReports");
                    eq(2, call(scheduler, "getRefreshCount"), "refreshCount");
                    eq(1, call(scheduler, "getCleanupCount"), "cleanupCount");
                });

                return s.result();
                """,
            "SchedulingConfig помечен @Configuration и @EnableScheduling",
            "ReportScheduler — @Component, оба метода @Scheduled без параметров",
            "refreshCache запускается с fixedRate = 60000",
            "cleanOldReports запускается по cron \"0 0 3 * * *\"",
            "Вызовы методов увеличивают счётчики"));
    }

    private static void events(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-advanced-events", SpringTasks.BLOCK_ADVANCED,
            "События Spring и @EventListener", "middle",
            """
                Реализуйте публикацию доменного события при регистрации пользователя и его обработку слушателем.

                **Что дано:** запись `UserCreatedEvent(Long userId, String email)`, `UserService` с внедрённым `ApplicationEventPublisher` и счётчиком id, `AuditListener` с методом `onUserCreated(UserCreatedEvent)` и списком записей.

                **Что нужно сделать:**
                1. Пометьте `UserService` как `@Service`; в `register(String email)` получите новый id через `ids.incrementAndGet()`, опубликуйте `new UserCreatedEvent(id, email)` через `publisher.publishEvent(...)` и верните id.
                2. Пометьте `AuditListener` как `@Component`, а `onUserCreated` — `@EventListener`.
                3. В слушателе добавляйте в `entries` строку `"<userId>:<email>"`.

                **Что проверит проверка:**
                1. `UserService` — `@Service`, `ApplicationEventPublisher` внедрён через конструктор.
                2. `AuditListener` — `@Component`, метод `onUserCreated` помечен `@EventListener` и принимает `UserCreatedEvent`.
                3. В Spring-контексте `register("a@b.ru")` возвращает `1` и добавляет `"1:a@b.ru"` в `entries`.
                4. Повторный `register` возвращает `2` и добавляет вторую запись.
                5. `UserCreatedEvent` — record с компонентами `userId` и `email`.

                **Пример:** после двух вызовов `register("a@b.ru")` и `register("b@c.ru")` список `entries` содержит `["1:a@b.ru", "2:b@c.ru"]`.
                """,
            """
                public class Solution {
                    public record UserCreatedEvent(Long userId, String email) {
                    }

                    public static class UserService {
                        private final ApplicationEventPublisher publisher;
                        private final AtomicLong ids = new AtomicLong();

                        public UserService(ApplicationEventPublisher publisher) {
                            this.publisher = publisher;
                        }

                        public long register(String email) {
                            return 0L;
                        }
                    }

                    public static class AuditListener {
                        private final List<String> entries = new CopyOnWriteArrayList<>();

                        public void onUserCreated(UserCreatedEvent event) {
                        }

                        public List<String> entries() {
                            return entries;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public record UserCreatedEvent(Long userId, String email) {
                    }

                    @Service
                    public static class UserService {
                        private final ApplicationEventPublisher publisher;
                        private final AtomicLong ids = new AtomicLong();

                        public UserService(ApplicationEventPublisher publisher) {
                            this.publisher = publisher;
                        }

                        public long register(String email) {
                            long id = ids.incrementAndGet();
                            publisher.publishEvent(new UserCreatedEvent(id, email));
                            return id;
                        }
                    }

                    @Component
                    public static class AuditListener {
                        private final List<String> entries = new CopyOnWriteArrayList<>();

                        @EventListener
                        public void onUserCreated(UserCreatedEvent event) {
                            entries.add(event.userId() + ":" + event.email());
                        }

                        public List<String> entries() {
                            return entries;
                        }
                    }
                }
                """,
            "ApplicationEventPublisher + @EventListener",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("UserService — @Service с внедрённым ApplicationEventPublisher", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(isFinalField(Solution.UserService.class, ApplicationEventPublisher.class),
                        "нужно final-поле ApplicationEventPublisher");
                    notNull(construct(Solution.UserService.class, (ApplicationEventPublisher) event -> { }),
                        "UserService должен принимать ApplicationEventPublisher");
                });

                s.check("AuditListener — @Component с @EventListener", () -> {
                    ok(Solution.AuditListener.class.isAnnotationPresent(Component.class),
                        "AuditListener должен быть @Component");
                    Method method = method(Solution.AuditListener.class, "onUserCreated",
                        Solution.UserCreatedEvent.class);
                    ok(method.isAnnotationPresent(EventListener.class),
                        "onUserCreated должен быть @EventListener");
                    eq(void.class, method.getReturnType(), "onUserCreated: return");
                });

                s.check("Событие доставляется слушателю в Spring-контексте", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.UserService.class, Solution.AuditListener.class);
                        ctx.refresh();
                        long id = (Long) call(ctx.getBean(Solution.UserService.class), "register", "a@b.ru");
                        eq(1L, id, "первый id");
                        List<?> entries = (List<?>) call(ctx.getBean(Solution.AuditListener.class), "entries");
                        eq(List.of("1:a@b.ru"), entries, "записи аудита");
                    }
                });

                s.check("Повторная регистрация публикует второе событие", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.UserService.class, Solution.AuditListener.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.UserService.class);
                        eq(1L, call(service, "register", "a@b.ru"), "первый id");
                        eq(2L, call(service, "register", "b@c.ru"), "второй id");
                        List<?> entries = (List<?>) call(ctx.getBean(Solution.AuditListener.class), "entries");
                        eq(List.of("1:a@b.ru", "2:b@c.ru"), entries, "записи аудита");
                    }
                });

                s.check("UserCreatedEvent — record с userId и email", () -> {
                    ok(Solution.UserCreatedEvent.class.isRecord(), "UserCreatedEvent должен быть record");
                    RecordComponent[] components = Solution.UserCreatedEvent.class.getRecordComponents();
                    eq(2, components.length, "количество компонентов");
                    eq("userId", components[0].getName(), "первый компонент");
                    eq("email", components[1].getName(), "второй компонент");
                });

                return s.result();
                """,
            "UserService — @Service с внедрённым ApplicationEventPublisher",
            "AuditListener — @Component с @EventListener",
            "Событие доставляется слушателю в Spring-контексте",
            "Повторная регистрация публикует второе событие",
            "UserCreatedEvent — record с userId и email"));
    }

    private static void cache(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-advanced-cache", SpringTasks.BLOCK_ADVANCED,
            "Кэширование @Cacheable и @CacheEvict", "middle",
            """
                Включите кэширование чтения пользователей и сброс кэша при переименовании.

                **Что дано:** `CacheConfig`, `UserRepository` (считает загрузки в `loads`, методы `findById` и `updateName`), `UserService` с внедрённым репозиторием и методы `getUser(Long id)` / `rename(Long id, String name)`.

                **Что нужно сделать:**
                1. Пометьте `CacheConfig` как `@Configuration` и `@EnableCaching`; добавьте `@Bean`-метод `cacheManager()`, возвращающий `new ConcurrentMapCacheManager("users")`.
                2. Пометьте `UserService` как `@Service`.
                3. На `getUser(Long id)` поставьте `@Cacheable(cacheNames = "users", key = "#id")` и возвращайте `repository.findById(id)`.
                4. На `rename(Long id, String name)` поставьте `@CacheEvict(cacheNames = "users", key = "#id")` и вызывайте `repository.updateName(id, name)`.

                **Что проверит проверка:**
                1. `CacheConfig` помечен `@Configuration`, `@EnableCaching`, и в контексте есть бин `CacheManager`.
                2. `UserService` — `@Service`, `getUser` — `@Cacheable(cacheNames = "users", key = "#id")`, `rename` — `@CacheEvict(cacheNames = "users", key = "#id")`.
                3. Два вызова `getUser(1)` возвращают `"Анна"` и загружают из репозитория только один раз.
                4. После `rename(1, "Мария")` кэш очищен: `getUser(1)` возвращает `"Мария"` и счётчик загрузок становится 2.
                5. `getUser(2)` использует отдельный ключ кэша и увеличивает счётчик загрузок до 3.

                **Пример:** `getUser(1)` дважды → `repo.getLoads() == 1`; затем `rename(1, "Мария")` и `getUser(1)` → `"Мария"`, `loads == 2`.
                """,
            """
                public class Solution {
                    public static class User {
                        private final Long id;
                        private final String name;

                        public User(Long id, String name) {
                            this.id = id;
                            this.name = name;
                        }

                        public Long getId() {
                            return id;
                        }

                        public String getName() {
                            return name;
                        }
                    }

                    public static class CacheConfig {
                    }

                    @Component
                    public static class UserRepository {
                        private final Map<Long, String> names = new HashMap<>();
                        private final AtomicInteger loads = new AtomicInteger();

                        public UserRepository() {
                            names.put(1L, "Анна");
                            names.put(2L, "Иван");
                        }

                        public User findById(Long id) {
                            loads.incrementAndGet();
                            return new User(id, names.get(id));
                        }

                        public void updateName(Long id, String name) {
                            names.put(id, name);
                        }

                        public int getLoads() {
                            return loads.get();
                        }
                    }

                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public User getUser(Long id) {
                            return null;
                        }

                        public void rename(Long id, String name) {
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class User {
                        private final Long id;
                        private final String name;

                        public User(Long id, String name) {
                            this.id = id;
                            this.name = name;
                        }

                        public Long getId() {
                            return id;
                        }

                        public String getName() {
                            return name;
                        }
                    }

                    @Configuration
                    @EnableCaching
                    public static class CacheConfig {
                        @Bean
                        public CacheManager cacheManager() {
                            return new ConcurrentMapCacheManager("users");
                        }
                    }

                    @Component
                    public static class UserRepository {
                        private final Map<Long, String> names = new HashMap<>();
                        private final AtomicInteger loads = new AtomicInteger();

                        public UserRepository() {
                            names.put(1L, "Анна");
                            names.put(2L, "Иван");
                        }

                        public User findById(Long id) {
                            loads.incrementAndGet();
                            return new User(id, names.get(id));
                        }

                        public void updateName(Long id, String name) {
                            names.put(id, name);
                        }

                        public int getLoads() {
                            return loads.get();
                        }
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        @Cacheable(cacheNames = "users", key = "#id")
                        public User getUser(Long id) {
                            return repository.findById(id);
                        }

                        @CacheEvict(cacheNames = "users", key = "#id")
                        public void rename(Long id, String name) {
                            repository.updateName(id, name);
                        }
                    }
                }
                """,
            "@EnableCaching + @Cacheable + @CacheEvict",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("CacheConfig включает кэширование и объявляет CacheManager", () -> {
                    ok(Solution.CacheConfig.class.isAnnotationPresent(Configuration.class),
                        "CacheConfig должен быть @Configuration");
                    ok(Solution.CacheConfig.class.isAnnotationPresent(EnableCaching.class),
                        "CacheConfig должен быть @EnableCaching");
                    Method method = method(Solution.CacheConfig.class, "cacheManager");
                    ok(method.isAnnotationPresent(Bean.class), "cacheManager должен быть @Bean");
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.CacheConfig.class);
                        ctx.refresh();
                        notNull(ctx.getBean(CacheManager.class), "в контексте должен быть CacheManager");
                    }
                });

                s.check("getUser помечен @Cacheable, rename — @CacheEvict с одним кэшем и ключом", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    Method get = method(Solution.UserService.class, "getUser", Long.class);
                    Cacheable cacheable = get.getAnnotation(Cacheable.class);
                    ok(cacheable != null && Arrays.asList(cacheable.cacheNames()).contains("users")
                            && "#id".equals(cacheable.key()),
                        "getUser: @Cacheable(cacheNames = \\"users\\", key = \\"#id\\")");
                    Method rename = method(Solution.UserService.class, "rename", Long.class, String.class);
                    CacheEvict evict = rename.getAnnotation(CacheEvict.class);
                    ok(evict != null && Arrays.asList(evict.cacheNames()).contains("users")
                            && "#id".equals(evict.key()),
                        "rename: @CacheEvict(cacheNames = \\"users\\", key = \\"#id\\")");
                });

                s.check("Повторное чтение берётся из кэша", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.CacheConfig.class, Solution.UserRepository.class,
                            Solution.UserService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.UserService.class);
                        Object repository = ctx.getBean(Solution.UserRepository.class);
                        eq("Анна", call(call(service, "getUser", 1L), "getName"), "первое чтение");
                        eq("Анна", call(call(service, "getUser", 1L), "getName"), "повторное чтение");
                        eq(1, call(repository, "getLoads"), "репозиторий должен загрузить пользователя 1 раз");
                    }
                });

                s.check("@CacheEvict сбрасывает запись после переименования", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.CacheConfig.class, Solution.UserRepository.class,
                            Solution.UserService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.UserService.class);
                        Object repository = ctx.getBean(Solution.UserRepository.class);
                        call(service, "getUser", 1L);
                        call(service, "rename", 1L, "Мария");
                        eq("Мария", call(call(service, "getUser", 1L), "getName"), "новое имя после сброса кэша");
                        eq(2, call(repository, "getLoads"), "после сброса кэша должна быть повторная загрузка");
                    }
                });

                s.check("Разные id используют разные ключи кэша", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.CacheConfig.class, Solution.UserRepository.class,
                            Solution.UserService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.UserService.class);
                        Object repository = ctx.getBean(Solution.UserRepository.class);
                        call(service, "getUser", 1L);
                        call(service, "getUser", 2L);
                        eq(2, call(repository, "getLoads"), "для id=2 должна быть отдельная загрузка");
                        eq("Иван", call(call(service, "getUser", 2L), "getName"), "повторное чтение id=2 из кэша");
                        eq(2, call(repository, "getLoads"), "повторный getUser(2) не должен идти в репозиторий");
                    }
                });

                return s.result();
                """,
            "CacheConfig включает кэширование и объявляет CacheManager",
            "getUser помечен @Cacheable, rename — @CacheEvict с одним кэшем и ключом",
            "Повторное чтение берётся из кэша",
            "@CacheEvict сбрасывает запись после переименования",
            "Разные id используют разные ключи кэша"));
    }
}
