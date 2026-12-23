package io.codearena.web;

import java.util.List;

/** Блок Spring Core: DI через конструктор, выбор бина, Java Config, свойства, @Lazy. */
final class SpringCoreTasks {

    private SpringCoreTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        constructorDi(specs);
        qualifier(specs);
        javaConfig(specs);
        configProperties(specs);
        lazyCycle(specs);
    }

    private static void constructorDi(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-core-constructor-di", SpringTasks.BLOCK_CORE,
            "Внедрение зависимостей через конструктор", "easy",
            """
                Соберите два бина сервисного слоя и свяжите их внедрением зависимости через конструктор.

                **Что дано:** класс `GreetingFormatter` с методом `format(String)` и класс `GreetingService` с методом `greet(String)`, который пока возвращает заглушку.

                **Что нужно сделать:**
                1. Пометьте `GreetingFormatter` аннотацией `@Component`, а `GreetingService` — `@Service`.
                2. Объявите в `GreetingService` `final`-поле типа `GreetingFormatter` и конструктор с этим параметром.
                3. В методе `greet(String name)` делегируйте вызов `formatter.format(name)`, чтобы результат был `"Привет, <имя>!"`.

                **Что проверит проверка:**
                1. Оба класса помечены нужными стереотипными аннотациями.
                2. Зависимость внедрена через конструктор и хранится в `final`-поле, без `@Autowired` на поле.
                3. В реальном Spring-контексте `GreetingService` получает `GreetingFormatter` и возвращает приветствие.
                4. Сервис можно создать вручную через `new` без поднятия контекста.

                **Пример:** `greet("Анна")` → `"Привет, Анна!"`.
                """,
            """
                public class Solution {
                    public static class GreetingFormatter {
                        public String format(String name) {
                            return "Привет, " + name + "!";
                        }
                    }

                    public static class GreetingService {
                        private GreetingFormatter formatter;

                        public String greet(String name) {
                            return "TODO";
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @Component
                    public static class GreetingFormatter {
                        public String format(String name) {
                            return "Привет, " + name + "!";
                        }
                    }

                    @Service
                    public static class GreetingService {
                        private final GreetingFormatter formatter;

                        public GreetingService(GreetingFormatter formatter) {
                            this.formatter = formatter;
                        }

                        public String greet(String name) {
                            return formatter.format(name);
                        }
                    }
                }
                """,
            "constructor injection",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("Стереотипы @Component и @Service расставлены", () -> {
                    ok(Solution.GreetingFormatter.class.isAnnotationPresent(Component.class),
                        "GreetingFormatter должен быть помечен @Component");
                    ok(Solution.GreetingService.class.isAnnotationPresent(Service.class),
                        "GreetingService должен быть помечен @Service");
                });

                s.check("Зависимость внедрена через конструктор в final-поле", () -> {
                    ok(isFinalField(Solution.GreetingService.class, Solution.GreetingFormatter.class),
                        "нужно final-поле типа GreetingFormatter");
                    for (Field field : Solution.GreetingService.class.getDeclaredFields()) {
                        ok(!field.isAnnotationPresent(Autowired.class),
                            "внедряйте зависимость через конструктор, а не @Autowired на поле");
                    }
                });

                s.check("В Spring-контексте сервис получает форматтер", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.GreetingFormatter.class, Solution.GreetingService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.GreetingService.class);
                        eq("Привет, Анна!", call(service, "greet", "Анна"), "greet(\\"Анна\\")");
                    }
                });

                s.check("Сервис работает без Spring-контекста через new", () -> {
                    Object formatter = construct(Solution.GreetingFormatter.class);
                    Object service = construct(Solution.GreetingService.class, formatter);
                    eq("Привет, Иван!", call(service, "greet", "Иван"), "greet(\\"Иван\\")");
                });

                return s.result();
                """,
            "Стереотипы @Component и @Service расставлены",
            "Зависимость внедрена через конструктор в final-поле",
            "В Spring-контексте сервис получает форматтер",
            "Сервис работает без Spring-контекста через new"));
    }

    private static void qualifier(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-core-qualifier", SpringTasks.BLOCK_CORE,
            "Выбор реализации через @Qualifier", "easy",
            """
                В приложении две реализации оплаты, и кассе нужна конкретная — карточная.

                **Что дано:** интерфейс `PaymentGateway`, реализации `CardPaymentGateway` и `CashPaymentGateway`, а также `CheckoutService`, который получает `PaymentGateway` через конструктор.

                **Что нужно сделать:**
                1. Пометьте `CardPaymentGateway` как `@Service("cardGateway")`, а `CashPaymentGateway` — как `@Service("cashGateway")`.
                2. На параметре конструктора `CheckoutService` добавьте `@Qualifier("cardGateway")`, чтобы при наличии двух кандидатов выбиралась карточная оплата.
                3. Убедитесь, что `checkout(amount)` возвращает строку выбранной реализации.

                **Что проверит проверка:**
                1. Обе реализации — бины с именами `cardGateway` и `cashGateway`.
                2. На параметре конструктора `CheckoutService` стоит `@Qualifier("cardGateway")`.
                3. В Spring-контексте `checkout(500)` возвращает `"card:500"`.
                4. Бин `cashGateway` доступен по имени и возвращает `"cash:300"`.
                5. Зависимость хранится в `final`-поле и приходит через конструктор.

                **Пример:** `checkout(500)` → `"card:500"`; `ctx.getBean("cashGateway", PaymentGateway.class).pay(300)` → `"cash:300"`.
                """,
            """
                public class Solution {
                    public interface PaymentGateway {
                        String pay(long amount);
                    }

                    public static class CardPaymentGateway implements PaymentGateway {
                        public String pay(long amount) {
                            return "card:" + amount;
                        }
                    }

                    public static class CashPaymentGateway implements PaymentGateway {
                        public String pay(long amount) {
                            return "cash:" + amount;
                        }
                    }

                    public static class CheckoutService {
                        private final PaymentGateway gateway;

                        public CheckoutService(PaymentGateway gateway) {
                            this.gateway = gateway;
                        }

                        public String checkout(long amount) {
                            return gateway.pay(amount);
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public interface PaymentGateway {
                        String pay(long amount);
                    }

                    @Service("cardGateway")
                    public static class CardPaymentGateway implements PaymentGateway {
                        public String pay(long amount) {
                            return "card:" + amount;
                        }
                    }

                    @Service("cashGateway")
                    public static class CashPaymentGateway implements PaymentGateway {
                        public String pay(long amount) {
                            return "cash:" + amount;
                        }
                    }

                    public static class CheckoutService {
                        private final PaymentGateway gateway;

                        public CheckoutService(@Qualifier("cardGateway") PaymentGateway gateway) {
                            this.gateway = gateway;
                        }

                        public String checkout(long amount) {
                            return gateway.pay(amount);
                        }
                    }
                }
                """,
            "DI + @Qualifier",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("Обе реализации — @Service с именами cardGateway и cashGateway", () -> {
                    Service card = Solution.CardPaymentGateway.class.getAnnotation(Service.class);
                    ok(card != null && "cardGateway".equals(card.value()),
                        "CardPaymentGateway должен быть @Service(\\"cardGateway\\")");
                    Service cash = Solution.CashPaymentGateway.class.getAnnotation(Service.class);
                    ok(cash != null && "cashGateway".equals(cash.value()),
                        "CashPaymentGateway должен быть @Service(\\"cashGateway\\")");
                });

                s.check("На параметре конструктора стоит @Qualifier(\\"cardGateway\\")", () -> {
                    boolean found = false;
                    for (Constructor<?> constructor : Solution.CheckoutService.class.getDeclaredConstructors()) {
                        if (constructor.getParameterCount() != 1
                            || !constructor.getParameterTypes()[0].equals(Solution.PaymentGateway.class)) {
                            continue;
                        }
                        Qualifier qualifier = constructor.getParameters()[0].getAnnotation(Qualifier.class);
                        found = qualifier != null && "cardGateway".equals(qualifier.value());
                    }
                    ok(found, "нужен конструктор CheckoutService(@Qualifier(\\"cardGateway\\") PaymentGateway)");
                });

                s.check("В контексте CheckoutService выбирает карточную оплату", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.CardPaymentGateway.class, Solution.CashPaymentGateway.class,
                            Solution.CheckoutService.class);
                        ctx.refresh();
                        Object checkout = ctx.getBean(Solution.CheckoutService.class);
                        eq("card:500", call(checkout, "checkout", 500L), "checkout(500)");
                    }
                });

                s.check("Бин cashGateway доступен по имени", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.CardPaymentGateway.class, Solution.CashPaymentGateway.class);
                        ctx.refresh();
                        Object cash = ctx.getBean("cashGateway");
                        eq("cash:300", call(cash, "pay", 300L), "cashGateway.pay(300)");
                    }
                });

                s.check("Зависимость хранится в final-поле и приходит через конструктор", () -> {
                    ok(isFinalField(Solution.CheckoutService.class, Solution.PaymentGateway.class),
                        "нужно final-поле типа PaymentGateway");
                    Object service = construct(Solution.CheckoutService.class,
                        (Solution.PaymentGateway) amount -> "manual:" + amount);
                    eq("manual:10", call(service, "checkout", 10L), "checkout(10)");
                });

                return s.result();
                """,
            "Обе реализации — @Service с именами cardGateway и cashGateway",
            "На параметре конструктора стоит @Qualifier(\"cardGateway\")",
            "В контексте CheckoutService выбирает карточную оплату",
            "Бин cashGateway доступен по имени",
            "Зависимость хранится в final-поле и приходит через конструктор"));
    }

    private static void javaConfig(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-core-java-config", SpringTasks.BLOCK_CORE,
            "Java Config и @Bean", "easy",
            """
                Настройте создание бинов через `@Configuration` и `@Bean`, связав два бина между собой.

                **Что дано:** `OrderNumberGenerator`, которому нужен `java.time.Clock`, и `OrderService`, которому нужен генератор номеров. `AppConfig` пока пустой, `OrderService` возвращает заглушку.

                **Что нужно сделать:**
                1. Пометьте `AppConfig` аннотацией `@Configuration`.
                2. Добавьте `@Bean`-метод `clock()`, возвращающий фиксированные часы `Clock.fixed(Instant.parse("2026-01-15T10:00:00Z"), ZoneOffset.UTC)`.
                3. Добавьте `@Bean`-метод `orderNumberGenerator(Clock clock)`, создающий `new OrderNumberGenerator(clock)`.
                4. Пометьте `OrderService` как `@Service`, внедрите `OrderNumberGenerator` через конструктор и возвращайте из `createOrder()` очередной номер генератора.

                **Что проверит проверка:**
                1. `AppConfig` помечен `@Configuration`, оба метода — `@Bean`.
                2. `orderNumberGenerator` принимает `Clock` параметром.
                3. В контексте есть бины `Clock` и `OrderNumberGenerator`.
                4. `OrderService.createOrder()` дважды возвращает `"ORD-2026-1"` и `"ORD-2026-2"` (генератор — singleton).
                5. `OrderService` получает генератор через конструктор и хранит в `final`-поле.

                **Пример:** первый вызов `createOrder()` → `"ORD-2026-1"`, второй → `"ORD-2026-2"`.
                """,
            """
                public class Solution {
                    public static class OrderNumberGenerator {
                        private final Clock clock;
                        private final AtomicInteger counter = new AtomicInteger();

                        public OrderNumberGenerator(Clock clock) {
                            this.clock = clock;
                        }

                        public String next() {
                            int year = clock.instant().atZone(ZoneOffset.UTC).getYear();
                            return "ORD-" + year + "-" + counter.incrementAndGet();
                        }
                    }

                    public static class AppConfig {
                    }

                    public static class OrderService {
                        private OrderNumberGenerator generator;

                        public String createOrder() {
                            return "TODO";
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class OrderNumberGenerator {
                        private final Clock clock;
                        private final AtomicInteger counter = new AtomicInteger();

                        public OrderNumberGenerator(Clock clock) {
                            this.clock = clock;
                        }

                        public String next() {
                            int year = clock.instant().atZone(ZoneOffset.UTC).getYear();
                            return "ORD-" + year + "-" + counter.incrementAndGet();
                        }
                    }

                    @Configuration
                    public static class AppConfig {
                        @Bean
                        public Clock clock() {
                            return Clock.fixed(Instant.parse("2026-01-15T10:00:00Z"), ZoneOffset.UTC);
                        }

                        @Bean
                        public OrderNumberGenerator orderNumberGenerator(Clock clock) {
                            return new OrderNumberGenerator(clock);
                        }
                    }

                    @Service
                    public static class OrderService {
                        private final OrderNumberGenerator generator;

                        public OrderService(OrderNumberGenerator generator) {
                            this.generator = generator;
                        }

                        public String createOrder() {
                            return generator.next();
                        }
                    }
                }
                """,
            "Java Config + @Bean",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("AppConfig помечен @Configuration, методы — @Bean", () -> {
                    ok(Solution.AppConfig.class.isAnnotationPresent(Configuration.class),
                        "AppConfig должен быть @Configuration");
                    ok(method(Solution.AppConfig.class, "clock").isAnnotationPresent(Bean.class),
                        "метод clock() должен быть @Bean");
                    ok(method(Solution.AppConfig.class, "orderNumberGenerator", Clock.class)
                        .isAnnotationPresent(Bean.class), "метод orderNumberGenerator(Clock) должен быть @Bean");
                });

                s.check("Bean-метод генератора принимает Clock", () -> {
                    Method method = method(Solution.AppConfig.class, "orderNumberGenerator", Clock.class);
                    eq(Clock.class, method.getParameterTypes()[0], "тип параметра orderNumberGenerator");
                });

                s.check("В контексте создаются оба бина", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.AppConfig.class);
                        ctx.refresh();
                        notNull(ctx.getBean(Clock.class), "в контексте должен быть бин Clock");
                        notNull(ctx.getBean(Solution.OrderNumberGenerator.class),
                            "в контексте должен быть бин OrderNumberGenerator");
                    }
                });

                s.check("OrderService возвращает последовательные номера", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.AppConfig.class, Solution.OrderService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.OrderService.class);
                        eq("ORD-2026-1", call(service, "createOrder"), "первый номер");
                        eq("ORD-2026-2", call(service, "createOrder"), "второй номер");
                    }
                });

                s.check("OrderService внедряет генератор через конструктор", () -> {
                    ok(Solution.OrderService.class.isAnnotationPresent(Service.class), "OrderService должен быть @Service");
                    ok(isFinalField(Solution.OrderService.class, Solution.OrderNumberGenerator.class),
                        "нужно final-поле OrderNumberGenerator");
                    Clock clock = Clock.fixed(Instant.parse("2026-01-15T10:00:00Z"), ZoneOffset.UTC);
                    Object generator = construct(Solution.OrderNumberGenerator.class, clock);
                    Object service = construct(Solution.OrderService.class, generator);
                    eq("ORD-2026-1", call(service, "createOrder"), "createOrder()");
                });

                return s.result();
                """,
            "AppConfig помечен @Configuration, методы — @Bean",
            "Bean-метод генератора принимает Clock",
            "В контексте создаются оба бина",
            "OrderService возвращает последовательные номера",
            "OrderService внедряет генератор через конструктор"));
    }

    private static void configProperties(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-core-config-properties", SpringTasks.BLOCK_CORE,
            "Настройки приложения через @ConfigurationProperties", "middle",
            """
                Подключите настройки магазина из `application.properties` к обычному Java-классу.

                **Что дано:** `ShopProperties` с полями `name` и `maxItems` и готовыми геттерами/сеттерами, пустой `AppConfig` и `CatalogService`, который должен описывать магазин.

                **Что нужно сделать:**
                1. Пометьте `ShopProperties` аннотацией `@ConfigurationProperties(prefix = "shop")`.
                2. Пометьте `AppConfig` как `@Configuration` и добавьте `@EnableConfigurationProperties(ShopProperties.class)`.
                3. Пометьте `CatalogService` как `@Service`, внедрите `ShopProperties` через конструктор в `final`-поле.
                4. Реализуйте `describe()`: верните `<name> (max <maxItems>)`.

                **Что проверит проверка:**
                1. На `ShopProperties` стоит `@ConfigurationProperties(prefix = "shop")`.
                2. `AppConfig` включает свойства через `@EnableConfigurationProperties`.
                3. `Binder` привязывает `shop.name` и `shop.max-items` к полям объекта.
                4. В Spring-контексте `CatalogService` получает связанные свойства и возвращает `"Книги (max 25)"`.
                5. Зависимость хранится в `final`-поле и приходит через конструктор.

                **Пример:** при `shop.name=Книги` и `shop.max-items=25` вызов `describe()` → `"Книги (max 25)"`.
                """,
            """
                public class Solution {
                    public static class ShopProperties {
                        private String name = "Магазин";
                        private int maxItems = 5;

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public int getMaxItems() {
                            return maxItems;
                        }

                        public void setMaxItems(int maxItems) {
                            this.maxItems = maxItems;
                        }
                    }

                    public static class AppConfig {
                    }

                    public static class CatalogService {
                        private ShopProperties properties;

                        public String describe() {
                            return "TODO";
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @ConfigurationProperties(prefix = "shop")
                    public static class ShopProperties {
                        private String name = "Магазин";
                        private int maxItems = 5;

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public int getMaxItems() {
                            return maxItems;
                        }

                        public void setMaxItems(int maxItems) {
                            this.maxItems = maxItems;
                        }
                    }

                    @Configuration
                    @EnableConfigurationProperties(ShopProperties.class)
                    public static class AppConfig {
                    }

                    @Service
                    public static class CatalogService {
                        private final ShopProperties properties;

                        public CatalogService(ShopProperties properties) {
                            this.properties = properties;
                        }

                        public String describe() {
                            return properties.getName() + " (max " + properties.getMaxItems() + ")";
                        }
                    }
                }
                """,
            "@ConfigurationProperties",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("ShopProperties помечен @ConfigurationProperties(prefix = \\"shop\\")", () -> {
                    ConfigurationProperties annotation =
                        Solution.ShopProperties.class.getAnnotation(ConfigurationProperties.class);
                    ok(annotation != null && "shop".equals(annotation.prefix()),
                        "нужна аннотация @ConfigurationProperties(prefix = \\"shop\\")");
                });

                s.check("AppConfig включает свойства через @EnableConfigurationProperties", () -> {
                    ok(Solution.AppConfig.class.isAnnotationPresent(Configuration.class),
                        "AppConfig должен быть @Configuration");
                    EnableConfigurationProperties annotation =
                        Solution.AppConfig.class.getAnnotation(EnableConfigurationProperties.class);
                    ok(annotation != null && Arrays.asList(annotation.value()).contains(Solution.ShopProperties.class),
                        "нужна аннотация @EnableConfigurationProperties(ShopProperties.class)");
                });

                s.check("Binder привязывает shop.name и shop.max-items", () -> {
                    StandardEnvironment environment = new StandardEnvironment();
                    environment.getPropertySources().addFirst(new MapPropertySource("test", Map.of(
                        "shop.name", "Книги",
                        "shop.max-items", "25")));
                    Solution.ShopProperties properties = Binder.get(environment)
                        .bind("shop", Solution.ShopProperties.class)
                        .orElse(null);
                    notNull(properties, "Binder не смог связать свойства shop");
                    eq("Книги", properties.getName(), "shop.name");
                    eq(25, properties.getMaxItems(), "shop.max-items");
                });

                s.check("В контексте CatalogService получает связанные свойства", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", Map.of(
                            "shop.name", "Книги",
                            "shop.max-items", "25")));
                        ctx.register(Solution.AppConfig.class, Solution.CatalogService.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.CatalogService.class);
                        eq("Книги (max 25)", call(service, "describe"), "describe()");
                    }
                });

                s.check("CatalogService — @Service с внедрением через конструктор", () -> {
                    ok(Solution.CatalogService.class.isAnnotationPresent(Service.class),
                        "CatalogService должен быть @Service");
                    ok(isFinalField(Solution.CatalogService.class, Solution.ShopProperties.class),
                        "нужно final-поле ShopProperties");
                    Solution.ShopProperties properties = new Solution.ShopProperties();
                    properties.setName("Книги");
                    properties.setMaxItems(25);
                    Object service = construct(Solution.CatalogService.class, properties);
                    eq("Книги (max 25)", call(service, "describe"), "describe()");
                });

                return s.result();
                """,
            "ShopProperties помечен @ConfigurationProperties(prefix = \"shop\")",
            "AppConfig включает свойства через @EnableConfigurationProperties",
            "Binder привязывает shop.name и shop.max-items",
            "В контексте CatalogService получает связанные свойства",
            "CatalogService — @Service с внедрением через конструктор"));
    }

    private static void lazyCycle(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-core-lazy-cycle", SpringTasks.BLOCK_CORE,
            "Разрыв циклической зависимости через @Lazy", "middle",
            """
                Два сервиса зависят друг от друга через конструкторы, и контейнер не может их создать.

                **Что дано:** `OrderService` зависит от `PaymentService`, а `PaymentService` — от `OrderService`; оба бина уже помечены `@Service`, методы `order()`, `pay()` и `refund()` реализованы.

                **Что нужно сделать:**
                1. Разорвите цикл с помощью `@Lazy` на одном из параметров конструктора (или на поле, если перейдёте на внедрение полем).
                2. Не удаляйте зависимость: `PaymentService.refund()` должен по-прежнему вызывать `OrderService.order()`.
                3. Добейтесь, чтобы Spring-контекст поднимался и оба метода возвращали корректный результат.

                **Что проверит проверка:**
                1. В одном из классов есть `@Lazy` на параметре конструктора или поле.
                2. Контекст Spring поднимается без ошибки циклической зависимости.
                3. `OrderService.order()` возвращает `"order:paid"`.
                4. `PaymentService.refund()` возвращает `"refund:order:paid"`.
                5. Оба класса остаются `@Service` и сохраняют зависимости в конструкторах.

                **Пример:** `order()` → `"order:paid"`, `refund()` → `"refund:order:paid"`.
                """,
            """
                public class Solution {
                    @Service
                    public static class OrderService {
                        private final PaymentService paymentService;

                        public OrderService(PaymentService paymentService) {
                            this.paymentService = paymentService;
                        }

                        public String order() {
                            return "order:" + paymentService.pay();
                        }
                    }

                    @Service
                    public static class PaymentService {
                        private final OrderService orderService;

                        public PaymentService(OrderService orderService) {
                            this.orderService = orderService;
                        }

                        public String pay() {
                            return "paid";
                        }

                        public String refund() {
                            return "refund:" + orderService.order();
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @Service
                    public static class OrderService {
                        private final PaymentService paymentService;

                        public OrderService(PaymentService paymentService) {
                            this.paymentService = paymentService;
                        }

                        public String order() {
                            return "order:" + paymentService.pay();
                        }
                    }

                    @Service
                    public static class PaymentService {
                        private final OrderService orderService;

                        public PaymentService(@Lazy OrderService orderService) {
                            this.orderService = orderService;
                        }

                        public String pay() {
                            return "paid";
                        }

                        public String refund() {
                            return "refund:" + orderService.order();
                        }
                    }
                }
                """,
            "@Lazy для циклической зависимости",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("@Lazy стоит на зависимости, участвующей в цикле", () -> {
                    boolean lazyOnParameter = false;
                    for (Class<?> type : List.of(Solution.OrderService.class, Solution.PaymentService.class)) {
                        for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                            for (Parameter parameter : constructor.getParameters()) {
                                if (parameter.isAnnotationPresent(Lazy.class)) {
                                    lazyOnParameter = true;
                                }
                            }
                        }
                        for (Field field : type.getDeclaredFields()) {
                            if (field.isAnnotationPresent(Lazy.class)) {
                                lazyOnParameter = true;
                            }
                        }
                    }
                    ok(lazyOnParameter, "добавьте @Lazy на параметр конструктора или поле с циклической зависимостью");
                });

                s.check("Spring-контекст поднимается без ошибки цикла", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.OrderService.class, Solution.PaymentService.class);
                        ctx.refresh();
                        notNull(ctx.getBean(Solution.OrderService.class), "OrderService не создан");
                        notNull(ctx.getBean(Solution.PaymentService.class), "PaymentService не создан");
                    }
                });

                s.check("OrderService.order() возвращает order:paid", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.OrderService.class, Solution.PaymentService.class);
                        ctx.refresh();
                        eq("order:paid", call(ctx.getBean(Solution.OrderService.class), "order"), "order()");
                    }
                });

                s.check("PaymentService.refund() использует OrderService через прокси", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.register(Solution.OrderService.class, Solution.PaymentService.class);
                        ctx.refresh();
                        eq("refund:order:paid", call(ctx.getBean(Solution.PaymentService.class), "refund"),
                            "refund()");
                    }
                });

                s.check("Оба класса остаются @Service с внедрением через конструктор", () -> {
                    ok(Solution.OrderService.class.isAnnotationPresent(Service.class), "OrderService должен быть @Service");
                    ok(Solution.PaymentService.class.isAnnotationPresent(Service.class),
                        "PaymentService должен быть @Service");
                    ok(isFinalField(Solution.OrderService.class, Solution.PaymentService.class),
                        "OrderService должен получать PaymentService через конструктор");
                    ok(isFinalField(Solution.PaymentService.class, Solution.OrderService.class),
                        "PaymentService должен получать OrderService через конструктор");
                });

                return s.result();
                """,
            "@Lazy стоит на зависимости, участвующей в цикле",
            "Spring-контекст поднимается без ошибки цикла",
            "OrderService.order() возвращает order:paid",
            "PaymentService.refund() использует OrderService через прокси",
            "Оба класса остаются @Service с внедрением через конструктор"));
    }
}
