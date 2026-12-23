package io.codearena.web;

import java.util.LinkedHashMap;
import java.util.Map;

/** Подсказки к сценарным Spring-задачам: направление, принцип, альтернатива и шаги. */
final class SpringGuides {

    private SpringGuides() {
    }

    private record Guide(String direction, String complexity, String explanation, String alternative,
                         String... steps) {
    }

    private static final Map<String, Guide> GUIDES = new LinkedHashMap<>();

    static {
        // ======================== SPRING CORE ========================

        guide("spring-core-constructor-di",
            "Подумайте, кто в Spring создаёт объекты и как один бин получает другой без вызова new. "
                + "Что должно быть неизменяемым после создания сервиса и почему такой класс проще тестировать?",
            "один конструктор · один бин",
            "Spring создаёт бин по единственному конструктору и сам передаёт в него подходящие по типу бины. "
                + "Если зависимость хранится в final-поле, объект нельзя перевести в невалидное состояние после создания, "
                + "а в тесте сервис можно собрать вручную через new без поднятия контекста.",
            "Можно было бы внедрить зависимость через поле с @Autowired, но тогда поле нельзя сделать final, "
                + "а без Spring-контекста объект останется с null. Внедрение через конструктор — предпочтительный вариант.",
            "Пометьте оба класса стереотипными аннотациями: форматтер — @Component, сервис — @Service.",
            "Добавьте в сервис final-поле типа GreetingFormatter и удалите неявный конструктор без параметров.",
            "Свяжите метод greet с вызовом formatter.format(name), не создавая форматтер внутри метода.",
            "Проверьте, что классы создаются и в Spring-контексте, и вручную через new GreetingService(new GreetingFormatter()).");

        guide("spring-core-qualifier",
            "Почему Spring не может выбрать один бин, если интерфейсу соответствуют две реализации? "
                + "Как точке внедрения подсказать, какая реализация нужна, не переименовывая классы?",
            "1 интерфейс · 2 бина · @Qualifier",
            "Когда кандидатов на внедрение несколько, Spring бросает NoUniqueBeanDefinitionException. "
                + "Аннотация @Qualifier на параметре конструктора сужает выбор до бина с указанным именем, "
                + "а @Service(\"cardGateway\") задаёт это имя явно.",
            "Вместо @Qualifier можно пометить одну реализацию @Primary и получать её по умолчанию, "
                + "а @Qualifier оставить для редких мест, где нужна другая реализация.",
            "Задайте реализации карточной оплаты имя cardGateway, а наличной — cashGateway через @Service(\"...\").",
            "На параметре конструктора CheckoutService поставьте @Qualifier(\"cardGateway\").",
            "Проверьте в контексте, что checkout(500) возвращает card:500, а бин cashGateway доступен по имени.",
            "Убедитесь, что зависимость по-прежнему приходит через конструктор в final-поле.");

        guide("spring-core-java-config",
            "Где Spring берёт описание бинов, если над классом нельзя поставить @Component? "
                + "Как один @Bean-метод получает другой бин в качестве параметра?",
            "Java Config · @Bean · singleton",
            "@Configuration — это класс-фабрика бинов. Каждый @Bean-метод возвращает объект, который Spring регистрирует "
                + "в контексте и по умолчанию создаёт один раз (singleton). Параметр @Bean-метода Spring заполняет из "
                + "других бинов контекста, поэтому orderNumberGenerator(Clock) автоматически получает бин clock.",
            "Те же бины можно объявить через @Component/@Service, если у класса есть исходник и нет сложной логики "
                + "создания. @Bean обычно оставляют для сторонних классов вроде Clock или объектов с параметрами.",
            "Пометьте AppConfig как @Configuration, добавьте @Bean-метод clock с фиксированным временем.",
            "Объявите @Bean-метод orderNumberGenerator(Clock clock), возвращающий new OrderNumberGenerator(clock).",
            "Пометьте OrderService как @Service и получите генератор через единственный конструктор в final-поле.",
            "Верните в createOrder результат generator.next() и проверьте, что два вызова дают номера 1 и 2.");

        guide("spring-core-config-properties",
            "Какие имена свойств соответствуют полям name и maxItems в prefix = \"shop\"? "
                + "Кто должен сообщить Spring, что класс со свойствами нужно создать как бин?",
            "внешние свойства · Binder · kebab-case",
            "@ConfigurationProperties связывает свойства окружения с полями класса по правилам relaxed binding: "
                + "shop.max-items попадает в maxItems. Чтобы Spring создал такой бин, класс регистрируют через "
                + "@EnableConfigurationProperties(ShopProperties.class) или @ConfigurationPropertiesScan, а затем "
                + "внедряют как обычную зависимость.",
            "Вместо @ConfigurationProperties можно читать отдельные значения через @Value(\"${shop.name}\"), "
                + "но при нескольких связанных полях класс свойств удобнее и легче тестируется через Binder.",
            "Поставьте @ConfigurationProperties(prefix = \"shop\") на ShopProperties.",
            "На AppConfig добавьте @Configuration и @EnableConfigurationProperties(ShopProperties.class).",
            "В CatalogService внедрите ShopProperties через конструктор в final-поле и соберите строку describe().",
            "Проверьте привязку через Binder или контекст: shop.name=Книги и shop.max-items=25 дают «Книги (max 25)».");

        guide("spring-core-lazy-cycle",
            "Почему контейнер не может создать два бина, которые передаются друг другу через конструкторы? "
                + "Как попросить Spring внедрить не сам объект сразу, а отложенный прокси?",
            "циклическая зависимость · @Lazy-прокси",
            "При конструкторном внедрении Spring сначала создаёт зависимость, а потом владельца — при взаимной "
                + "зависимости цикл негде разорвать. @Lazy на одном из параметров просит внедрить прокси, который "
                + "обратится к реальному бину только при первом вызове метода; тогда порядок создания становится возможным.",
            "Альтернатива — вынести общую логику в третий сервис, чтобы убрать цикл архитектурно. @Lazy — "
                + "прагматичный способ сохранить существующую структуру, если зависимости действительно нужны обеим сторонам.",
            "Найдите в двух конструкторах параметр с встречным типом.",
            "Пометьте один параметр (например, OrderService в PaymentService) аннотацией @Lazy.",
            "Не удаляйте зависимость и второй конструктор: метод refund() должен продолжать вызывать order().",
            "Поднимите контекст вручную и проверьте order() → order:paid и refund() → refund:order:paid.");

        // ======================== SPRING WEB ========================

        guide("spring-web-crud-controller",
            "Какие HTTP-методы и пути соответствуют операциям чтения, создания, обновления и удаления? "
                + "Где должно стоять @PathVariable, а где @RequestBody, и во что контроллер превращает вызов сервиса?",
            "@RestController · 5 маппингов · делегирование",
            "Аннотации @GetMapping/@PostMapping/@PutMapping/@DeleteMapping связывают HTTP-метод и путь с Java-методом. "
                + "Контроллер должен оставаться тонким: принять параметры, вызвать сервис и вернуть его результат — "
                + "именно делегирование проверяет поведенческий тест через подменённый UserService.",
            "Вместо пяти конкретных аннотаций можно использовать @RequestMapping(method = ...), но конкретные "
                + "аннотации короче и читаемее. Данные формы можно было бы принимать без @RequestBody, но для JSON "
                + "нужен именно @RequestBody.",
            "Поставьте @RestController и @RequestMapping(\"/users\") над классом UserController.",
            "Расставьте маппинги методов: get — /{id}, list — без пути, post — без пути, put и delete — /{id}.",
            "Отметьте параметры аннотациями @PathVariable и @RequestBody в соответствии с их ролью.",
            "В каждом методе верните результат вызова userService, а deleteUser просто вызовите без возврата.",
            "Сверьте пути и аннотации по сообщениям проверок, если какая-то операция не прошла.");

        guide("spring-web-request-params",
            "Откуда каждый параметр метода приходит в HTTP-запросе: из пути, из query-строки, из заголовка или из JSON-тела? "
                + "Какое значение должно подставляться, если необязательный параметр не передан?",
            "PathVariable / RequestParam / RequestHeader / RequestBody",
            "Spring связывает элементы запроса с параметрами контроллера по аннотациям. @PathVariable берёт сегмент "
                + "пути, @RequestParam — query-параметр с возможным defaultValue, @RequestHeader — заголовок, "
                + "@RequestBody — тело запроса (обычно JSON через Jackson).",
            "Те же данные можно передать иначе, но это меняет контракт API: например, все поля можно было бы "
                + "передавать в одном теле запроса, однако путь /orders/{id} и заголовок X-Tenant выглядят естественнее для REST.",
            "Пометьте класс OrderController как @RestController с @RequestMapping(\"/orders\").",
            "Для getOrder укажите @GetMapping(\"/{id}\") и распределите аннотации между id, details и tenant.",
            "Задайте defaultValue = \"false\" у details и имя заголовка X-Tenant у tenant.",
            "Для createOrder поставьте @PostMapping, @RequestBody на DTO и @RequestHeader с defaultValue \"public\".",
            "Соберите строки ответа точно по условию и проверьте оба значения details и tenant.");

        guide("spring-web-response-entity",
            "Чем ResponseEntity отличается от простого возврата DTO? В каких случаях клиент должен получить 200, 201, 204 или 404? "
                + "Как сообщить клиенту адрес созданного ресурса?",
            "ResponseEntity · 200/201/204/404 · Location",
            "ResponseEntity объединяет статус, заголовки и тело ответа. Фабрики ok(), created(URI), noContent() и "
                + "notFound() помогают не собирать объект вручную, а Optional от сервиса естественно превращается в "
                + "200 или 404 через map/orElseGet.",
            "Можно было бы бросать доменные исключения и обрабатывать их в advice, но для простых исходов "
                + "«найдено/не найдено» ResponseEntity явно показывает намерение прямо в сигнатуре метода.",
            "Проверьте, что UserController помечен @RestController и @RequestMapping(\"/users\").",
            "Для getUser верните 200 с телом для Optional.of и 404 для Optional.empty.",
            "Для createUser сохраните результат сервиса и верните ResponseEntity.created с Location /users/<id>.",
            "Для deleteUser выберите 204 при true и 404 при false.",
            "Сверьте статус, тело и заголовок Location в каждой ветке.");

        // ======================== ВАЛИДАЦИЯ И DTO ========================

        guide("spring-valid-user-dto",
            "Какие поля DTO обязательны, какие ограничения на длину и формат нужно навесить? "
                + "Чем WRITE_ONLY отличается от @JsonIgnore при чтении и записи JSON?",
            "Bean Validation + Jackson-аннотации",
            "Аннотации jakarta.validation.constraints описывают допустимые значения, а Validator проверяет объект "
                + "без запуска HTTP-сервера. Jackson-аннотации управляют JSON-контрактом: @JsonProperty переименовывает "
                + "поле, а Access.WRITE_ONLY позволяет принять пароль в запросе, но никогда не отдавать его в ответе.",
            "@JsonIgnore тоже скрыл бы пароль при сериализации, но заодно перестал бы принимать его из JSON. "
                + "WRITE_ONLY точнее выражает намерение: пароль только на вход.",
            "Поставьте @NotBlank и @Size(min = 2, max = 50) на name, добавьте @JsonProperty(\"user_name\").",
            "На email поставьте @NotBlank и @Email.",
            "На password поставьте @NotBlank, @Size(min = 8) и WRITE_ONLY.",
            "Проверьте через Validator пустой DTO, короткое имя, плохой email и полностью валидные данные.",
            "Через ObjectMapper проверьте, что сериализованный JSON содержит user_name и не содержит password.");

        guide("spring-valid-mapper",
            "Кто отвечает за перевод сущности в DTO и обратно? Как обновить существующую сущность, "
                + "не затёрв её поля значениями null из частичного DTO?",
            "ручной @Component-маппер",
            "Маппер изолирует преобразование между слоями: сервис не занимается перекладыванием полей, а контроллер "
                + "не видит сущность. Для update важно обновлять только непустые поля DTO и не трогать идентификатор, "
                + "иначе частичное обновление затрёт данные.",
            "В больших проектах то же преобразование генерирует MapStruct, но ручной маппер нагляднее для небольших "
                + "объектов и не требует подключения процессора аннотаций.",
            "Пометьте UserMapper как @Component.",
            "Реализуйте toDto и toEntity, копируя все три поля.",
            "В update проверяйте name и email на null перед присваиванием и не меняйте id.",
            "В toDtoList пройдите по списку через stream/map; пустой вход должен давать пустой список.",
            "Убедитесь, что маппер можно создать без параметров.");

        guide("spring-valid-nested",
            "Как Validator узнаёт, что нужно проверить поля вложенного объекта и элементы списка? "
                + "Где должно стоять @Valid, а где — ограничения на сам список?",
            "@Valid-каскад + ограничения коллекции",
            "По умолчанию Validator проверяет только поля самого объекта. @Valid на поле включает каскадную проверку "
                + "вложенного объекта, а для списка — проверку каждого элемента. Ограничения @NotNull/@NotEmpty/@Size "
                + "на самом поле списка проверяют его существование, непустоту и размер.",
            "Можно было бы проверять вложенные объекты вручную в сервисе, но декларативные аннотации "
                + "и каскадный @Valid дают единый механизм и точные пути ошибок вроде items[0].title.",
            "Расставьте @NotBlank на city и street в AddressDto.",
            "В ItemDto поставьте @NotBlank на title и @Positive на price.",
            "В OrderDto проверьте customer, добавьте @NotNull @Valid на address и @NotEmpty @Size(max = 5) @Valid на items.",
            "Проверьте валидный заказ, пустые поля, null-адрес, пустой список, плохой товар и список из 6 элементов.");

        // ======================== SPRING DATA JPA ========================

        guide("spring-jpa-entity",
            "Как таблица и её колонки отображаются на класс и поля? Где указывается первичный ключ, "
                + "стратегия его генерации и правила хранения enum-значений?",
            "@Entity · @Table · @Column · @Enumerated",
            "JPA-сущность должна иметь конструктор без аргументов и аннотацию @Entity; @Table и @Column задают имена "
                + "в БД и ограничения. @GeneratedValue(IDENTITY) перекладывает генерацию id на базу, @Enumerated(STRING) "
                + "хранит имя константы вместо порядкового номера, а @Version включает оптимистичную блокировку.",
            "Без @Enumerated enum по умолчанию сохраняется как ordinal — это ломается при перестановке констант. "
                + "STRING безопаснее и читабельнее в БД.",
            "Поставьте @Entity и @Table(name = \"users\") над классом User.",
            "Настройте id с @Id и GenerationType.IDENTITY.",
            "Задайте @Column для email и name с именами, длинами, nullable и unique из условия.",
            "Добавьте @Enumerated(EnumType.STRING) и @Column(nullable = false) на role, @Version на version.",
            "Проверьте, что обычное создание объекта и геттеры/сеттеры продолжают работать.");

        guide("spring-jpa-relations",
            "Какая сторона связи «один ко многим» владеет внешним ключом? Что означает mappedBy и зачем "
                + "синхронизировать обе стороны в addOrder/removeOrder?",
            "двусторонняя связь · mappedBy · orphanRemoval",
            "Внешний ключ user_id хранится в таблице orders, поэтому владелец связи — Order.user с @ManyToOne и "
                + "@JoinColumn. Сторона User.orders помечается @OneToMany(mappedBy = \"user\") и только отражает "
                + "обратную связь. Чтобы объекты в памяти не расходились с БД, методы addOrder/removeOrder обновляют оба поля.",
            "Одностороннюю связь без mappedBy можно было бы сделать через @JoinColumn на @OneToMany, но тогда "
                + "получится отдельная таблица или лишние обновления; двусторонняя связь с mappedBy эффективнее.",
            "Пометьте User и Order как @Entity с таблицами users и orders.",
            "На User.orders поставьте @OneToMany(mappedBy = \"user\", cascade = CascadeType.ALL, orphanRemoval = true).",
            "На Order.user — @ManyToOne(fetch = FetchType.LAZY) и @JoinColumn(name = \"user_id\", nullable = false).",
            "Настройте @Enumerated(EnumType.STRING) на status и @Column(nullable = false) на total.",
            "В addOrder установите обратную ссылку и добавьте заказ в список без дубликата.",
            "В removeOrder удалите заказ из списка и обнулите order.user, если он ссылался на этого пользователя.");

        guide("spring-jpa-repository",
            "Как Spring Data понимает имя метода findByActiveTrue или findByNameContainingIgnoreCase? "
                + "Какие типы возврата поддерживает репозиторий и как передать пагинацию?",
            "derived queries · Optional/List/Page",
            "Spring Data разбирает имя метода на предикат: findBy + свойство + ключевое слово (True, Containing, "
                + "IgnoreCase). Для пагинации добавляют параметр Pageable и возвращают Page<User>. Сервис только "
                + "делегирует вызовы в репозиторий и превращает пустой Optional в доменное исключение.",
            "Те же запросы можно было бы описать через @Query, но для простых условий производные методы короче "
                + "и проверяются Spring Data автоматически. Для сложных условий по нескольким таблицам лучше @Query.",
            "Объявите в UserRepository пять методов с точными именами и типами из условия.",
            "Пометьте UserService как @Service; репозиторий уже внедрён через конструктор.",
            "В getByEmail используйте orElseThrow с IllegalArgumentException и email в сообщении.",
            "Остальные методы сервиса делегируйте соответствующему методу репозитория.",
            "Проверьте перегрузку findByActiveTrue(Pageable) и прохождение Pageable через сервис.");

        guide("spring-jpa-query",
            "Когда производного метода недостаточно и нужен явный JPQL? Как связать именованный параметр "
                + "в запросе с параметром метода и почему UPDATE требует @Modifying и транзакции?",
            "@Query · @Param · @Modifying",
            "@Query содержит JPQL, где параметры обозначаются :name и сопоставляются через @Param. Для UPDATE/DELETE "
                + "Spring Data не может вывести изменение из имени метода: нужен @Modifying, а транзакция обязательна, "
                + "иначе выполнение упадёт. Сервис преобразует int-количество обновлённых строк в boolean.",
            "Вместо UPDATE-запроса можно было бы загрузить сущность через findById, изменить поле и сохранить через "
                + "save, но массовый UPDATE одним запросом эффективнее и не поднимает сущности в память.",
            "Объявите searchActive с @Query, использующим :part и LOWER, и @Param(\"part\") на параметре.",
            "Объявите deactivate с @Modifying, @Transactional и UPDATE-запросом по :id; верните int.",
            "Объявите countByRole с COUNT-запросом по :role и @Param(\"role\").",
            "Пометьте UserService как @Service и делегируйте три метода репозиторию.",
            "В deactivate верните результат сравнения repository.deactivate(id) > 0.");

        // ======================== ТРАНЗАКЦИИ ========================

        guide("spring-tx-transfer",
            "В каком порядке нужно проверять счета и сумму, чтобы при ошибке не осталось частичных изменений? "
                + "Где должна стоять @Transactional и какие исключения вызовут откат?",
            "@Transactional · инварианты до изменения",
            "Транзакция гарантирует атомарность изменений в БД, но в памяти объекты меняются сразу. Поэтому сначала "
                + "проверяют сумму, наличие обоих счетов и достаточность средств, и только потом меняют балансы и "
                + "сохраняют счета. RuntimeException (включая доменные исключения) по умолчанию приводит к откату.",
            "Можно было бы ловить исключения внутри сервиса и возвращать статус ошибки, но тогда Spring не увидит "
                + "исключение и не откатит транзакцию. Доменные исключения лучше пробрасывать наружу.",
            "Пометьте TransferService как @Service, а transfer — @Transactional.",
            "Сначала проверьте amount > 0 и бросьте IllegalArgumentException.",
            "Загрузите оба счёта через findById с orElseThrow AccountNotFoundException.",
            "Проверьте баланс отправителя и бросьте InsufficientFundsException до изменения полей.",
            "Измените балансы и сохраните оба счёта; не перехватывайте ошибку save.");

        guide("spring-tx-readonly",
            "Чем readOnly-транзакция отличается от обычной и зачем переопределять её на методе записи? "
                + "Какое поведение ожидается от сервиса при отсутствии отчёта?",
            "@Transactional(readOnly = true) · переопределение на методе",
            "На классе @Transactional(readOnly = true) помечает все методы как читающие: Spring может подсказать "
                + "драйверу оптимизации и отключить flush. Метод записи переопределяет настройку собственной "
                + "@Transactional, потому что аннотация на методе имеет приоритет над аннотацией класса.",
            "Можно было бы ставить @Transactional только на каждый метод отдельно, но классовая readOnly сокращает "
                + "повторение для группы методов чтения; важно не забыть переопределить методы записи.",
            "Поставьте @Service и @Transactional(readOnly = true) на ReportService.",
            "В getReport и recalculate найдите отчёт через findById с orElseThrow ReportNotFoundException.",
            "В listReports верните repository.findAll().",
            "На recalculate добавьте @Transactional без readOnly и сохраните пересчитанный отчёт.",
            "Убедитесь, что при отсутствии отчёта save не вызывается.");

        guide("spring-tx-order",
            "Какие входные данные нужно провалидировать до создания заказа? Как собрать новый объект заказа, "
                + "не разделяя список товаров с запросом, и что вернуть из транзакционного метода?",
            "@Transactional · оркестрация и копирование",
            "Сервис — место для бизнес-правил: он проверяет запрос, считает сумму через PriceCalculator, собирает "
                + "новую сущность с копией списка товаров и сохраняет её. Возвращается результат repository.save, "
                + "потому что именно он содержит присвоенный id.",
            "Расчёт суммы можно было бы перенести в сущность Order, но отдельный PriceCalculator проще тестировать "
                + "и заменять. Копирование списка защищает сущность от внешних изменений после сохранения.",
            "Пометьте OrderService как @Service, а createOrder — @Transactional.",
            "Проверьте request, customerEmail и непустой список items; при ошибке бросьте IllegalArgumentException.",
            "Создайте Order, скопируйте email и new ArrayList<>(items), посчитайте total через priceCalculator.",
            "Верните repository.save(order) и не перехватывайте исключения репозитория.",
            "Проверьте, что при ошибке save не вызывается, а total для book и pen равен 70.");

        // ======================== ОШИБКИ И HTTP ========================

        guide("spring-errors-not-found",
            "Кто должен решать, что пользователь не найден: контроллер или сервис? Как превратить доменное "
                + "исключение в HTTP-статус и единое тело ответа в одном месте для всех контроллеров?",
            "доменное исключение · @RestControllerAdvice",
            "Сервис бросает UserNotFoundException, ничего не зная об HTTP. @RestControllerAdvice перехватывает "
                + "исключение через @ExceptionHandler и формирует ResponseEntity с кодом 404 и ErrorResponse. "
                + "Общий обработчик Exception нужен как страховка: он возвращает 500, но не раскрывает детали ошибки клиенту.",
            "Обработчик можно было бы поставить прямо в контроллере через локальный @ExceptionHandler, но тогда "
                + "правило не станет общим для других контроллеров. Глобальный advice удобнее.",
            "Пометьте UserService как @Service и реализуйте getUser через findById().orElseThrow(...).",
            "Пометьте UserController как @RestController с @GetMapping(\"/users/{id}\") и @PathVariable.",
            "Пометьте GlobalExceptionHandler как @RestControllerAdvice.",
            "Настройте handleNotFound на UserNotFoundException → 404 USER_NOT_FOUND.",
            "Настройте handleOther на Exception → 500 INTERNAL_ERROR с общим сообщением.");

        guide("spring-errors-validation",
            "Как Spring MVC узнаёт, что DTO в теле запроса нужно провалидировать? Какое исключение он бросает "
                + "при нарушении ограничений и откуда в обработчике взять имя поля и текст ошибки?",
            "@Valid @RequestBody · MethodArgumentNotValidException",
            "Аннотация @Valid на параметре контроллера запускает Bean Validation до входа в метод. При ошибке "
                + "Spring бросает MethodArgumentNotValidException, внутри которого BindingResult со списком FieldError. "
                + "Advice берёт первое поле и его defaultMessage, формируя понятное сообщение для клиента.",
            "Можно было бы проверять DTO вручную внутри контроллера, но тогда не будет автоматической валидации "
                + "и единого формата ошибок. Обработка MethodArgumentNotValidException в advice — стандартный подход.",
            "Пометьте UserController как @RestController с @RequestMapping(\"/users\").",
            "На create поставьте @PostMapping, @Valid и @RequestBody, верните 201 с DTO.",
            "Пометьте GlobalExceptionHandler как @RestControllerAdvice и добавьте @ExceptionHandler для MethodArgumentNotValidException.",
            "Возьмите getBindingResult().getFieldError(), соберите \"field: message\" и верните 400 VALIDATION_ERROR.",
            "Добавьте обработчик IllegalArgumentException → 400 BAD_REQUEST и запасное сообщение при отсутствии FieldError.");

        guide("spring-errors-domain",
            "Когда статус ошибки естественно выразить аннотацией на самом исключении, а когда нужен advice? "
                + "Какие проверки email должны выполняться до обращения к репозиторию?",
            "@ResponseStatus · доменные исключения · advice",
            "@ResponseStatus на RuntimeException задаёт статус по умолчанию, если исключение не перехвачено advice. "
                + "Сервис проверяет формат email и уникальность до save, бросая доменные исключения; advice превращает "
                + "конкретные исключения в единый ErrorResponse, а неожиданные — в безопасный 500 без деталей.",
            "Можно было бы не ставить @ResponseStatus, а обрабатывать оба исключения только в advice. Аннотация на "
                + "исключении полезна как документация и работает даже без соблюдения advice, а advice добавляет единое тело.",
            "Поставьте @ResponseStatus(HttpStatus.CONFLICT) на DuplicateEmailException и BAD_REQUEST на InvalidEmailException.",
            "Пометьте UserService как @Service, register — @Transactional.",
            "Проверьте email на пустоту и наличие @ до вызова existsByEmail.",
            "Если existsByEmail вернул true, бросьте DuplicateEmailException; иначе сохраните new User(null, email).",
            "В advice обработайте DuplicateEmailException → 409 EMAIL_EXISTS и Exception → 500 INTERNAL_ERROR.");

        // ======================== ПРОДВИНУТОЕ ========================

        guide("spring-advanced-async",
            "Почему аннотации @Async недостаточно без @EnableAsync? Как Spring создаёт прокси вокруг сервиса "
                + "и почему метод обязан возвращать Future/CompletableFuture, если результат нужен вызывающему?",
            "@EnableAsync · @Async · прокси",
            "@EnableAsync регистрирует инфраструктуру, которая оборачивает бины с @Async в прокси: вызов метода "
                + "перехватывается и выполняется в executor-потоке. Возвращаемый CompletableFuture позволяет вызывающему "
                + "получить результат позже, не блокируя поток на месте вызова.",
            "Вместо @Async можно было бы вручную создать ExecutorService и отдавать ему задачи, но @Async "
                + "декларативнее и учитывает конфигурацию Spring. Важно: вызов @Async-метода на самом себе внутри того же "
                + "класса прокси обходит и остаётся синхронным.",
            "Пометьте AsyncConfig как @Configuration и @EnableAsync.",
            "Пометьте NotificationService как @Service, а send — @Async.",
            "Верните из send CompletableFuture с результатом sent:<email>:<имя потока>.",
            "Поднимите контекст, вызовите send и получите значение через future.get с таймаутом.",
            "Сравните имя потока в результате с Thread.currentThread().getName() — они должны различаться.");

        guide("spring-advanced-scheduled",
            "Как включить планировщик Spring и чем fixedRate отличается от cron? Какие требования "
                + "предъявляются к сигнатуре метода с @Scheduled?",
            "@EnableScheduling · @Scheduled(fixedRate/cron)",
            "@EnableScheduling запускает TaskScheduler, который сканирует бины и регистрирует задачи по аннотациям "
                + "@Scheduled. fixedRate задаёт периодичность в миллисекундах от начала предыдущего запуска, cron — "
                + "выражение из 6 полей (секунды, минуты, часы, день, месяц, день недели). Метод должен быть без параметров и void.",
            "Вместо @Scheduled можно было бы использовать собственный ScheduledExecutorService, но тогда "
                + "придётся вручную управлять жизненным циклом и конфигурацией; @Scheduled проще и проверяем.",
            "Пометьте SchedulingConfig как @Configuration и @EnableScheduling.",
            "Пометьте ReportScheduler как @Component.",
            "На refreshCache поставьте @Scheduled(fixedRate = 60_000) и увеличивайте refreshCount.",
            "На cleanOldReports поставьте @Scheduled(cron = \"0 0 3 * * *\") и увеличивайте cleanupCount.",
            "Убедитесь, что оба метода public void без параметров и счётчики меняются при прямом вызове.");

        guide("spring-advanced-events",
            "Как сервис публикует событие, не зная о слушателях? Почему событие доставляется синхронно по умолчанию "
                + "и что должен сделать слушатель, чтобы Spring вызвал его метод?",
            "ApplicationEventPublisher · @EventListener",
            "ApplicationEventPublisher — это точка входа для событий: publishEvent создаёт событие и передаёт его "
                + "зарегистрированным слушателям через ApplicationEventMulticaster. Слушатель помечает метод @EventListener; "
                + "Spring сопоставляет тип параметра метода с типом события и вызывает метод синхронно в потоке публикатора.",
            "Вместо событий можно было бы внедрить AuditListener в UserService напрямую, но тогда сервис будет "
                + "зависеть от конкретного потребителя. События разрывают эту связь и позволяют добавить новых слушателей.",
            "Пометьте UserService как @Service и используйте publisher.publishEvent(new UserCreatedEvent(id, email)).",
            "Получайте id через ids.incrementAndGet() до публикации и возвращайте его.",
            "Пометьте AuditListener как @Component, а onUserCreated — @EventListener.",
            "В слушателе добавляйте в entries строку userId + \":\" + email.",
            "Поднимите контекст с обоими бинами и проверьте доставку двух событий подряд.");

        guide("spring-advanced-cache",
            "Где Spring хранит закэшированные значения и как выбрать ключ кэша? Почему после изменения данных "
                + "нужно удалить запись из кэша и чем @CacheEvict отличается от @CachePut?",
            "@EnableCaching · @Cacheable · @CacheEvict",
            "@EnableCaching включает прокси-инфраструктуру кэша. @Cacheable сначала ищет значение по ключу SpEL "
                + "(#id — параметр id) в кэше с именем users и вызывает метод только при промахе. @CacheEvict после "
                + "успешного вызова rename удаляет запись, чтобы следующее чтение загрузило актуальные данные.",
            "@CachePut обновлял бы кэш после изменения, но тогда пришлось бы возвращать актуальный объект. "
                + "@CacheEvict проще: удалить устаревшую запись и дать следующему getUser загрузить её заново.",
            "Пометьте CacheConfig как @Configuration и @EnableCaching; добавьте @Bean cacheManager с ConcurrentMapCacheManager(\"users\").",
            "Пометьте UserService как @Service.",
            "На getUser поставьте @Cacheable(cacheNames = \"users\", key = \"#id\") и верните repository.findById(id).",
            "На rename поставьте @CacheEvict(cacheNames = \"users\", key = \"#id\") и вызовите repository.updateName.",
            "Проверьте в контексте, что повторное чтение не увеличивает loads, а после rename увеличивает.");

        // ======================== ИТОГОВЫЕ СЦЕНАРИИ ========================

        guide("spring-final-user-api",
            "Пройдите по потоку запроса сверху вниз: где валидируется DTO, кто проверяет уникальность email, "
                + "кто отвечает за маппинг и какой слой решает, что вернуть при ошибке? Не смешивайте эти ответственности.",
            "сквозной CRUD · DTO + сервис + JPA + advice",
            "В этом сценарии каждый слой делает одну работу: DTO с @Valid отсекает некорректный вход, сервис "
                + "проверяет уникальность email и помечает пользователя active, маппер переводит Entity↔DTO, репозиторий "
                + "работает с БД, контроллер выбирает HTTP-статусы, а advice превращает исключения в единый ErrorResponse.",
            "Можно было бы обойтись без маппера и собирать DTO прямо в сервисе, но при росте числа полей это "
                + "быстро превращается в дублирование. Выделенный маппер упрощает и сервис, и тесты.",
            "Начните с DTO: добавьте ограничения на name и email, затем реализуйте toDto/toEntity в маппере.",
            "Добавьте в репозиторий findByEmail и existsByEmail.",
            "В сервисе реализуйте create с проверкой existsByEmail, active=true и save; getById/list/delete с readOnly и not found.",
            "В контроллере расставьте маппинги, @Valid @RequestBody и ResponseEntity с 201/Location и 204.",
            "В advice обработайте UserNotFoundException, DuplicateEmailException и MethodArgumentNotValidException.",
            "Прогоните проверки по одной: сначала слой за слоем, затем сквозной путь контроллера.");

        guide("spring-final-order-api",
            "Какие данные заказа нужно провалидировать на входе, а какие инварианты проверить в сервисе? "
                + "В какой момент лучше публиковать событие OrderEvent и почему важно делать это после save?",
            "валидация + расчёт + событие + Controller/Advice",
            "Bean Validation проверяет структуру запроса на границе HTTP: email, непустой список, положительное "
                + "количество. Сервис дополнительно проверяет инварианты (пустой список, некорректный товар), считает "
                + "total, сохраняет заказ и только после получения id публикует OrderEvent, чтобы в событии были реальные данные.",
            "Событие можно было бы публиковать до save, но тогда в нём не будет id, а при ошибке сохранения "
                + "подписчики получат событие о несуществующем заказе. Публикация после save безопаснее.",
            "Расставьте ограничения на OrderItemRequest и CreateOrderRequest.",
            "Реализуйте OrderService.create: проверки, подсчёт total = Σ quantity*100, копирование названий товаров, save, publishEvent.",
            "Реализуйте getById с orElseThrow OrderNotFoundException и @Transactional(readOnly = true).",
            "В контроллере добавьте маппинги /api/orders, @Valid @RequestBody и created(URI).",
            "В advice обработайте OrderNotFoundException → 404, IllegalArgumentException → 400, ошибки валидации → 400.");

        guide("spring-final-notification-pipeline",
            "Как свойства notify.* попадают в NotificationProperties и кто регистрирует этот бин? "
                + "Почему слушатель с @Async не блокирует регистрацию пользователя и как проверить, что письмо ушло?",
            "свойства + событие + @Async @EventListener",
            "AppConfig одновременно включает привязку свойств и асинхронность: @EnableConfigurationProperties создаёт "
                + "бин NotificationProperties со значениями notify.enabled и notify.from, а @EnableAsync оборачивает "
                + "слушатель в прокси. UserService публикует событие, прокси-слушатель выполняет onUserRegistered в "
                + "отдельном потоке и решает по флагу enabled, отправлять ли письмо.",
            "Уведомление можно было бы вызывать прямо в UserService, но тогда регистрация зависела бы от EmailSender "
                + "и становилась медленнее. Событие с асинхронным слушателем развязывает слои и не задерживает ответ.",
            "Поставьте @ConfigurationProperties(prefix = \"notify\") на NotificationProperties.",
            "На AppConfig добавьте @Configuration, @EnableAsync и @EnableConfigurationProperties(NotificationProperties.class).",
            "В UserService проверьте email, увеличьте id, опубликуйте UserRegisteredEvent и верните id.",
            "В NotificationListener поставьте @Component, @Async и @EventListener; проверяйте properties.isEnabled() перед send.",
            "Проверьте в контексте реальную доставку события и отправку письма, а также поведение при enabled=false.");

        guide("spring-tx-proxy-self-invocation",
            "Почему вызов метода через this внутри того же бина не проходит через Spring-прокси? "
                + "Кто на самом деле открывает транзакцию при вызове метода с @Transactional и что произойдёт с аудитом при откате заказа?",
            "REQUIRES_NEW через прокси · self-invocation",
            "Spring AOP оборачивает бин в прокси и вешает на него TransactionInterceptor. Когда checkout вызывает "
                + "this.writeAudit, вызов идёт прямо в целевой объект, минуя прокси, поэтому аннотация REQUIRES_NEW "
                + "не читается и новая транзакция не открывается. Если же вынести writeAudit в отдельный бин (или "
                + "получить собственный прокси через @Lazy self-injection), вызов пойдёт через прокси, откроется "
                + "вторая транзакция, она закоммитится, а внешняя checkout откатится.",
            "Лучше вынести аудит в отдельный сервис с @Transactional(REQUIRES_NEW): так граница транзакции видна "
                + "в структуре классов, а не держится на хрупком self-injection. Если же обе операции должны "
                + "откатываться вместе, отдельная REQUIRES_NEW не нужна — общую логику выносят в приватный метод "
                + "и оставляют одну транзакционную границу на публичном сценарии.",
            "Оставьте AuditLog как есть и найдите в OrderService вызов writeAudit через this.",
            "Создайте отдельный бин AuditService с @Service и методом writeAudit, помеченным @Transactional(REQUIRES_NEW).",
            "Внедрите AuditService в OrderService через конструктор и вызывайте auditService.writeAudit(orderId).",
            "Проверьте через тест, что менеджер транзакций видит REQUIRED, REQUIRES_NEW, commit внутренней и rollback внешней.");

        guide("spring-tx-proxy-readonly",
            "Почему запись внутри readOnly-транзакции — плохая идея и почему @Transactional(REQUIRES_NEW) "
                + "на updateLastAccess не срабатывает при вызове через this? Как вызвать метод так, чтобы прокси его увидел?",
            "readOnly + REQUIRES_NEW через отдельный бин",
            "getReport открывает readOnly-транзакцию через прокси. Внутренний вызов this.updateLastAccess прокси "
                + "обходит, поэтому запись touch выполняется в этой же readOnly-транзакции, без REQUIRES_NEW. "
                + "Вынос отметки доступа в отдельный @Component-бин с REQUIRES_NEW заставляет вызов пройти через прокси: "
                + "readOnly-транзакция чтения приостанавливается, открывается пишущая, коммитится, затем завершается чтение.",
            "Вместо отдельного бина можно инжектировать собственный прокси через @Lazy @Autowired ReportService self "
                + "или ObjectProvider<ReportService>. Но отдельный бин с единственной ответственностью проще понять "
                + "и переиспользовать.",
            "Оставьте в ReportService метод getReport с @Transactional(readOnly = true).",
            "Создайте @Service ReportAccessTracker с внедрённым ReportRepository и методом touch с @Transactional(REQUIRES_NEW).",
            "Внедрите трекер в ReportService и вызывайте его из getReport вместо this.updateLastAccess.",
            "Проверьте события менеджера транзакций: REQUIRED:readOnly и REQUIRES_NEW:write, затем два commit.");

        guide("spring-tx-proxy-atomic-operation",
            "Где должна стоять транзакционная граница, если операция состоит из нескольких шагов? "
                + "Почему два @Transactional-метода, вызванные через this из нетранзакционного placeOrder, не дают ни одной транзакции?",
            "одна граница на публичном сценарии · приватные шаги",
            "Когда placeOrder не помечен @Transactional, прокси не начинает транзакцию для самого placeOrder, "
                + "а внутренние вызовы this.reserveStock и this.chargePayment прокси тоже не проходят. В итоге "
                + "изменения выполняются вне транзакции. Правильно поставить @Transactional на публичный placeOrder, "
                + "а шаги сделать приватными методами: тогда оба шага входят в одну транзакцию, и ошибка оплаты "
                + "откатывает резервирование.",
            "Можно было бы сделать reserveStock и chargePayment публичными и вызывать их через self-injection, но "
                + "это лишняя сложность: они не являются самостоятельными сценариями. Приватные helper-методы под "
                + "одной транзакционной границей — самый простой и предсказуемый вариант.",
            "Пометьте placeOrder аннотацией @Transactional.",
            "Уберите @Transactional с reserveStock и chargePayment и сделайте их private helper-методами.",
            "Оставьте вызовы шагов внутри placeOrder в нужном порядке: сначала резервирование, затем оплата.",
            "Проверьте через тест, что успешный заказ даёт одну транзакцию с commit, а ошибка оплаты — одну с rollback.");
    }

    static void register() {
        for (SpringTasks.SpringSpec spec : SpringTasks.specs()) {
            Guide guide = GUIDES.get(spec.id());
            if (guide == null) {
                TaskGuides.addDetailed(spec.id(),
                    "Вспомните, какие классы и аннотации уже есть в стартовом коде и какого шага не хватает.",
                    spec.technique(),
                    "поведенческий сценарий",
                    SpringTasks.theoryFor(spec),
                    "Сравните своё решение с эталоном и проверьте граничные случаи.",
                    "Прочитайте условие и стартовый код.",
                    "Выполните требования по шагам.",
                    "Запустите проверку и разберите упавшие сценарии.");
                continue;
            }
            TaskGuides.addDetailed(spec.id(),
                guide.direction(),
                spec.technique(),
                guide.complexity(),
                guide.explanation(),
                guide.alternative(),
                guide.steps());
        }
    }

    private static void guide(String id, String direction, String complexity, String explanation,
                              String alternative, String... steps) {
        GUIDES.put(id, new Guide(direction, complexity, explanation, alternative, steps));
    }
}
