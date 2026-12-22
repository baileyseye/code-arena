package io.codearena.web;

/** Гайды к задачам про Jackson. */
final class UsefulObjectJacksonGuides {

    private UsefulObjectJacksonGuides() {
    }

    static void register() {
        TaskGuides.addDetailed("obj-jackson-javatime",
            "Посмотрите, как Jackson по умолчанию пишет дату: массивом чисел или строкой. Решите, какой модуль "
                + "нужно подключить и какую настройку выключить, чтобы получить ISO-строку.",
            "ObjectMapper: JavaTimeModule и настройка сериализации дат",
            "O(1) по числу полей · O(1) памяти",
            "JavaTimeModule учит ObjectMapper работать с java.time-типами. По умолчанию даты пишутся "
                + "числовым массивом, поэтому SerializationFeature.WRITE_DATES_AS_TIMESTAMPS отключают — "
                + "тогда LocalDate выводится строкой ISO. Это стандартная настройка Spring Boot-приложения.",
            "Можно аннотировать поле @JsonFormat(pattern = \"yyyy-MM-dd\") или собрать дату в Map строкой — "
                + "первый вариант привязывает формат к классу, второй теряет типизацию.",
            "Создайте Event с LocalDate и сериализуйте его с JavaTimeModule, пока без отключения "
                + "WRITE_DATES_AS_TIMESTAMPS.",
            "Отключите WRITE_DATES_AS_TIMESTAMPS и верните JSON с ISO-строкой даты.");

        TaskGuides.addDetailed("obj-jackson-ignore-rename",
            "Подумайте, как скрыть одно поле от сериализации и как поменять имя другого поля в JSON, "
                + "не переименовывая поле Java-класса.",
            "Jackson: @JsonIgnore и @JsonProperty",
            "O(1) по числу полей · O(1) памяти",
            "@JsonIgnore исключает поле из JSON, а @JsonProperty(\"user_name\") задаёт внешнее имя ключа. "
                + "Так разделяют внутреннюю модель и контракт API: пароль не утекает в ответ, а переименование "
                + "во внешнем формате не ломает Java-код.",
            "Вместо аннотаций можно собирать LinkedHashMap вручную или настроить ObjectMapper через mix-in — "
                + "первое теряет типизацию, второе сложнее для одного DTO.",
            "Создайте ObjectMapper и User с переданными login и password; пока верните \"{}\" — аннотации "
                + "уже в заголовке класса.",
            "Сериализуйте User через writeValueAsString и верните получившийся JSON.");

        TaskGuides.addDetailed("obj-jackson-include-non-null",
            "Решите, как попросить Jackson не выводить поля со значением null. Проверьте на примере, "
                + "что при null в city в JSON остаётся только name.",
            "Jackson: @JsonInclude(NON_NULL)",
            "O(1) по числу полей · O(1) памяти",
            "@JsonInclude(JsonInclude.Include.NON_NULL) на классе убирает null-поля из сериализованного JSON. "
                + "Это часто настраивают на DTO ответа, чтобы клиент не получал лишние ключи. Настройка не "
                + "меняет Java-объект — меняется только его JSON-представление.",
            "Можно настраивать ObjectMapper.setSerializationInclusion(Include.NON_NULL) глобально или "
                + "собирать Map только с непустыми значениями; глобальная настройка влияет на все DTO.",
            "Создайте ObjectMapper и User с переданными name и city; пока верните \"{}\".",
            "Сериализуйте User с @JsonInclude(NON_NULL) и верните JSON без null-полей.");

        TaskGuides.addDetailed("obj-jackson-ignore-unknown",
            "В JSON могут прийти поля, которых нет в классе User. Выясните, как настроить Jackson, чтобы "
                + "лишние поля не роняли чтение.",
            "Jackson: игнорирование неизвестных полей",
            "O(размер JSON) на разбор · O(1) дополнительной памяти",
            "По умолчанию FAIL_ON_UNKNOWN_PROPERTIES включён, и лишнее поле вызывает исключение. Аннотация "
                + "@JsonIgnoreProperties(ignoreUnknown = true) на классе или отключение фичи у ObjectMapper "
                + "делают чтение устойчивым к расширению API. В Spring Boot это часто включают для DTO "
                + "входящих запросов.",
            "Вместо аннотации можно вызвать mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, "
                + "false) — тогда правило действует на все классы, которые читает этот mapper.",
            "Создайте ObjectMapper; пока верните пустую строку — чтение добавим на следующем шаге.",
            "Прочитайте JSON в User через readValue и верните поле name.");

        TaskGuides.addDetailed("obj-jackson-creator",
            "Класс User неизменяемый: у полей нет сеттеров, а конструктор принимает оба значения. "
                + "Подумайте, как Jackson должен узнать, какие поля передавать в конструктор.",
            "Jackson: @JsonCreator и @JsonProperty в конструкторе",
            "O(размер JSON) на разбор · O(1) памяти",
            "@JsonCreator помечает конструктор, который Jackson использует при десериализации, а "
                + "@JsonProperty связывает параметры с именами полей JSON. Так читают неизменяемые DTO и "
                + "Java record без пустого конструктора и сеттеров.",
            "Можно добавить пустой конструктор и сеттеры, но тогда DTO перестанет быть неизменяемым; "
                + "для record Jackson 2.15 умеет обходиться без @JsonCreator.",
            "Создайте ObjectMapper; пока верните пустую строку — десериализация появится дальше.",
            "Прочитайте JSON в неизменяемый User через readValue и верните name:age.");

        TaskGuides.addDetailed("obj-jackson-convert-value",
            "Map уже содержит нужные ключи и значения. Подумайте, какой метод ObjectMapper превращает "
                + "её в объект User без промежуточной JSON-строки.",
            "ObjectMapper.convertValue",
            "O(число полей) · O(1) дополнительной памяти",
            "convertValue преобразует объект одного типа в другой через тот же механизм сериализации и "
                + "десериализации, но без записи в строку. Это удобно, когда данные пришли как Map из "
                + "контроллера или внешнего API и их нужно превратить в типизированный DTO.",
            "Можно сериализовать Map в строку через writeValueAsString и сразу прочитать readValue — "
                + "работает так же, но тратит время на лишнюю JSON-строку.",
            "Соберите LinkedHashMap с ключами name и age; пока верните строку name:age из аргументов.",
            "Преобразуйте Map в User через ObjectMapper.convertValue и верните name:age из объекта.");

        TaskGuides.addDetailed("obj-jackson-object-node",
            "JSON нужно собрать не из POJO, а по частям: объект с полем name и массивом scores. "
                + "Вспомните, какие узлы создаёт ObjectMapper и как добавить в них значения.",
            "ObjectNode и ArrayNode",
            "O(число элементов) · O(n) памяти на дерево",
            "createObjectNode создаёт изменяемый JSON-объект, put добавляет скалярное поле, а putArray "
                + "возвращает ArrayNode для массива. Это удобно для динамического JSON, где состав полей "
                + "заранее не описан отдельным классом; порядок добавления полей сохраняется.",
            "Можно собрать LinkedHashMap<String, Object> с вложенным List и сериализовать его — короче "
                + "для простых случаев, но без явных типов узлов и удобного изменения дерева.",
            "Создайте ObjectMapper и ObjectNode, положите name и верните JSON с одним полем.",
            "Добавьте ArrayNode scores и верните собранный JSON.");

        TaskGuides.addDetailed("obj-jackson-nested-node",
            "Поле лежит не в корне, а внутри вложенного объекта. Подумайте, как пройти по узлам без "
                + "исключения, если промежуточного объекта или самого поля нет.",
            "JsonNode.path",
            "O(глубина пути) · O(размер JSON) на разбор",
            "path возвращает MissingNode вместо null, поэтому цепочка path(first).path(second) безопасно "
                + "работает с отсутствующими полями. isMissingNode и isNull отделяют отсутствие от null, "
                + "а asText приводит число и boolean к строке. В отличие от get, path не требует проверки "
                + "каждого узла на null.",
            "Можно использовать root.at(\"/user/city\") с JSON Pointer или описать POJO с вложенными "
                + "классами и читать через readValue; для одного поля это лишние классы.",
            "Разберите JSON в JsonNode через readTree; пока верните пустую строку.",
            "Достаньте вложенное поле через path(first).path(second) и верните его строкой или пустой строкой.");

        TaskGuides.addDetailed("obj-jackson-write-only",
            "Пароль нужен при чтении входящего JSON, но не должен появляться в ответе. Подумайте, "
                + "какое значение access у @JsonProperty решает эту задачу.",
            "Jackson: @JsonProperty(access = WRITE_ONLY)",
            "O(размер JSON) · O(1) дополнительной памяти",
            "WRITE_ONLY означает «писать можно только в объект»: при десериализации поле заполняется, "
                + "а при сериализации пропускается. Это стандартный приём для паролей и других секретов "
                + "в DTO, которые одновременно используются для запроса и ответа.",
            "Можно использовать @JsonIgnore и отдельный класс для входящего запроса — надёжно, но "
                + "дублирует поля; WRITE_ONLY оставляет один DTO.",
            "Прочитайте JSON в User через readValue и верните login.",
            "Сериализуйте User обратно через writeValueAsString; пароль не должен попасть в JSON.");

        TaskGuides.addDetailed("obj-jackson-date-format",
            "Дата должна выводиться не в ISO-формате, а строкой dd.MM.yyyy HH:mm. Подумайте, где задать "
                + "шаблон и что нужно подключить для LocalDateTime.",
            "Jackson: @JsonFormat для java.time",
            "O(1) по числу полей · O(1) памяти",
            "@JsonFormat(pattern = ...) задаёт шаблон сериализации конкретного поля, а JavaTimeModule "
                + "подключает поддержку java.time. Отключение WRITE_DATES_AS_TIMESTAMPS оставляет даты "
                + "строками. Так форматируют даты в API-контрактах, не меняя тип поля в Java.",
            "Можно форматировать дату вручную в DTO-строку через DateTimeFormatter перед сериализацией — "
                + "гибче для нескольких форматов, но смешивает представление и модель.",
            "Создайте Event из LocalDateTime; пока верните \"{}\".",
            "Сериализуйте Event с JavaTimeModule и @JsonFormat, верните JSON с датой по шаблону.");

        TaskGuides.addDetailed("obj-jackson-alias",
            "Разные клиенты присылают имя под разными ключами. Подумайте, как разрешить Jackson принимать "
                + "несколько имён для одного поля.",
            "Jackson: @JsonAlias",
            "O(размер JSON) на разбор · O(1) памяти",
            "@JsonAlias перечисляет дополнительные имена, которые принимаются при чтении, но не меняют "
                + "имя при записи. Это удобно при миграции API или интеграции с чужим сервисом: класс "
                + "остаётся с одним полем name, а входные варианты username и user_name тоже работают.",
            "Можно завести несколько полей с @JsonProperty и выбирать непустое — получается больше кода "
                + "и лишние поля в модели.",
            "Создайте ObjectMapper; пока верните пустую строку.",
            "Прочитайте JSON в User с @JsonAlias и верните поле name.");

        TaskGuides.addDetailed("obj-jackson-json-mapper-builder",
            "JsonMapper — подкласс ObjectMapper с builder-ом. Подумайте, как собрать mapper с настройкой "
                + "FAIL_ON_UNKNOWN_PROPERTIES в одной цепочке.",
            "JsonMapper.builder()",
            "O(1) на создание · O(размер JSON) на чтение",
            "JsonMapper.builder() возвращает изменяемый builder: configure добавляет настройку, build "
                + "создаёт готовый mapper. Это современный способ сконфигурировать Jackson без отдельных "
                + "вызовов configure у экземпляра; в Spring Boot такие билдеры использует и сам фреймворк.",
            "Можно создать new ObjectMapper() и вызвать configure(...) на нём — результат тот же, но "
                + "builder удобнее для нескольких настроек и читается как единая конфигурация.",
            "Соберите ObjectMapper через JsonMapper.builder() с отключённым FAIL_ON_UNKNOWN_PROPERTIES; "
                + "пока верните пустую строку.",
            "Прочитайте JSON в User и верните name.");

        TaskGuides.addDetailed("obj-jackson-value-to-tree",
            "ObjectMapper умеет превращать объект в дерево JsonNode и обратно. Подумайте, какими двумя "
                + "методами это сделать и как изменить поле в ObjectNode.",
            "ObjectMapper: valueToTree и treeToValue",
            "O(число полей) · O(число полей) памяти",
            "valueToTree сериализует POJO в дерево JsonNode, а treeToValue десериализует дерево обратно "
                + "в нужный класс. Между ними узел можно менять через ObjectNode.put. Это удобно для "
                + "частичного преобразования JSON без написания отдельной JSON-строки.",
            "Можно сделать valueToTree → toString → readValue, но это лишний проход через строку; "
                + "treeToValue работает с деревом напрямую.",
            "Преобразуйте User в JsonNode через valueToTree и верните node.toString().",
            "Увеличьте age в узле на 1, верните User через treeToValue и отдайте name:age.");

        TaskGuides.addDetailed("obj-jackson-update-value",
            "Есть исходный объект User и JSON-патч, в котором пришли только изменённые поля. Подумайте, "
                + "как наложить патч на существующий объект, не создавая новый.",
            "ObjectMapper.updateValue",
            "O(размер патча) · O(1) дополнительной памяти",
            "updateValue читает JSON и обновляет переданный объект только присутствующими в JSON полями: "
                + "остальные значения сохраняются. Это похоже на PATCH-запрос. Метод возвращает тот же "
                + "объект, поэтому его можно сразу использовать дальше.",
            "Можно вручную читать JsonNode и проверять has по каждому полю — больше кода и легко забыть "
                + "новое поле; updateValue делает это автоматически.",
            "Прочитайте User из json и верните исходные поля name:age:city без применения патча.",
            "Примените патч через ObjectMapper.updateValue и верните обновлённые поля name:age:city.");

        TaskGuides.addDetailed("obj-jackson-any-setter",
            "В JSON есть известное поле name и произвольные дополнительные поля. Подумайте, как сложить "
                + "их в Map при чтении и как вывести обратно на верхнем уровне при записи.",
            "Jackson: @JsonAnySetter и @JsonAnyGetter",
            "O(число дополнительных полей log n) · O(k) памяти",
            "@JsonAnySetter принимает неизвестные свойства в Map, а @JsonAnyGetter возвращает содержимое "
                + "Map как поля верхнего уровня JSON. TreeMap заранее задаёт алфавитный порядок. Приём "
                + "нужен для расширяемых DTO, метаданных и прокси-объектов.",
            "Можно читать JSON в JsonNode и складывать поля вручную — гибче, но теряется типизированный "
                + "класс и повторяется код в каждом месте.",
            "Прочитайте JSON в User через readValue и верните поле name.",
            "Сериализуйте User обратно через writeValueAsString с @JsonAnyGetter и верните JSON.");

        TaskGuides.addDetailed("obj-jackson-optional",
            "Поле city имеет тип Optional<String>, а не String. Выясните, какой модуль Jackson умеет "
                + "сериализовать Optional как значение или null.",
            "Jackson: Jdk8Module",
            "O(1) по числу полей · O(1) памяти",
            "Jdk8Module добавляет поддержку Optional: Optional.of(\"Moscow\") пишется как строка, "
                + "а Optional.empty() — как null. Без модуля Jackson сериализует внутренние поля Optional, "
                + "и контракт JSON ломается. Модуль регистрируется через registerModule.",
            "Можно не использовать Optional в DTO, а хранить обычный String и обрабатывать null через "
                + "@JsonInclude; это проще для сериализации, но теряется Optional в API класса.",
            "Создайте User с Optional.ofNullable(city); пока верните \"{}\".",
            "Зарегистрируйте Jdk8Module и сериализуйте User в JSON.");

        TaskGuides.addDetailed("obj-jackson-json-view",
            "Нужно показать только поля представления Public, скрыв Internal. Подумайте, как пометить "
                + "поля и как сериализовать объект с выбранным представлением.",
            "Jackson: @JsonView",
            "O(1) по числу полей · O(1) памяти",
            "@JsonView помечает поля, а writerWithView(Views.Public.class) включает в JSON только поля, "
                + "видимые для этого представления. Internal расширяет Public, поэтому секрет виден "
                + "только при записи с Internal. Так один DTO отдаёт разные наборы полей для разных "
                + "эндпоинтов.",
            "Можно сделать отдельные DTO для публичного и внутреннего ответа — явнее и безопаснее, "
                + "но требует дублирования полей при росте числа представлений.",
            "Создайте ObjectMapper и User; пока верните \"{}\".",
            "Сериализуйте User через writerWithView(Views.Public.class) и верните JSON.");
    }
}
