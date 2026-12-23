package io.codearena.web;

import java.util.List;

/** Блок «Валидация и DTO»: Bean Validation, JSON-контракт, маппинг Entity ↔ DTO. */
final class SpringDtoTasks {

    private SpringDtoTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        userDto(specs);
        mapper(specs);
        nestedValidation(specs);
    }

    private static void userDto(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-valid-user-dto", SpringTasks.BLOCK_DTO,
            "DTO с Bean Validation и JSON-контрактом", "easy",
            """
                Приведите DTO пользователя в порядок: проверьте входные данные и скройте пароль из JSON-ответа.

                **Что дано:** класс `UserDto` с полями `id`, `name`, `email`, `password` и готовыми геттерами/сеттерами.

                **Что нужно сделать:**
                1. На `name` поставьте `@NotBlank`, `@Size(min = 2, max = 50)` и `@JsonProperty("user_name")`.
                2. На `email` поставьте `@NotBlank` и `@Email`.
                3. На `password` поставьте `@NotBlank`, `@Size(min = 8)` и `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)`.
                4. Убедитесь, что валидатор принимает корректный DTO и отклоняет пустые/некорректные значения, а Jackson читает `user_name` и не сериализует пароль.

                **Что проверит проверка:**
                1. Пустой DTO нарушает ограничения `name`, `email` и `password`.
                2. Слишком короткое имя и некорректный email отклоняются.
                3. Корректные `name="Анна"`, `email="anna@example.com"`, `password="secret12"` проходят валидацию.
                4. В JSON-сериализации есть `"user_name":"Анна"` и нет поля `password`.
                5. JSON с `user_name` и `password` корректно читается в DTO.

                **Пример:** сериализация DTO `{name: "Анна", email: "anna@example.com", password: "secret12"}` содержит `"user_name":"Анна"` и не содержит `password`.
                """,
            """
                public class Solution {
                    public static class UserDto {
                        private Long id;
                        private String name;
                        private String email;
                        private String password;

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public String getPassword() {
                            return password;
                        }

                        public void setPassword(String password) {
                            this.password = password;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class UserDto {
                        private Long id;

                        @NotBlank
                        @Size(min = 2, max = 50)
                        @JsonProperty("user_name")
                        private String name;

                        @NotBlank
                        @Email
                        private String email;

                        @NotBlank
                        @Size(min = 8)
                        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
                        private String password;

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public String getPassword() {
                            return password;
                        }

                        public void setPassword(String password) {
                            this.password = password;
                        }
                    }
                }
                """,
            "Bean Validation + @JsonProperty",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
                ObjectMapper mapper = new ObjectMapper();

                s.check("Пустой DTO нарушает name, email и password", () -> {
                    Set<String> paths = new HashSet<>();
                    for (ConstraintViolation<Solution.UserDto> violation
                        : validator.validate(new Solution.UserDto())) {
                        paths.add(violation.getPropertyPath().toString());
                    }
                    ok(paths.contains("name"), "пустой name должен нарушать ограничения");
                    ok(paths.contains("email"), "пустой email должен нарушать ограничения");
                    ok(paths.contains("password"), "пустой password должен нарушать ограничения");
                });

                s.check("Короткое имя и некорректный email отклоняются", () -> {
                    Solution.UserDto dto = new Solution.UserDto();
                    dto.setName("А");
                    dto.setEmail("not-an-email");
                    dto.setPassword("secret12");
                    Set<String> paths = new HashSet<>();
                    for (ConstraintViolation<Solution.UserDto> violation : validator.validate(dto)) {
                        paths.add(violation.getPropertyPath().toString());
                    }
                    ok(paths.contains("name"), "имя из 1 символа должно нарушать @Size(min = 2)");
                    ok(paths.contains("email"), "not-an-email должно нарушать @Email");
                });

                s.check("Валидные данные проходят валидацию", () -> {
                    Solution.UserDto dto = new Solution.UserDto();
                    dto.setName("Анна");
                    dto.setEmail("anna@example.com");
                    dto.setPassword("secret12");
                    Set<ConstraintViolation<Solution.UserDto>> violations = validator.validate(dto);
                    ok(violations.isEmpty(), "ожидалось 0 нарушений, получено: " + violations);
                });

                s.check("JSON содержит user_name и не содержит password", () -> {
                    Solution.UserDto dto = new Solution.UserDto();
                    dto.setId(1L);
                    dto.setName("Анна");
                    dto.setEmail("anna@example.com");
                    dto.setPassword("secret12");
                    String json = mapper.writeValueAsString(dto);
                    ok(json.contains("\\"user_name\\":\\"Анна\\""), "в JSON должно быть поле user_name: " + json);
                    ok(!json.contains("password") && !json.contains("secret12"),
                        "пароль не должен попадать в JSON: " + json);
                });

                s.check("Jackson читает user_name и password из входного JSON", () -> {
                    String json = "{\\"user_name\\":\\"Анна\\",\\"email\\":\\"anna@example.com\\","
                        + "\\"password\\":\\"secret12\\"}";
                    Solution.UserDto dto = mapper.readValue(json, Solution.UserDto.class);
                    eq("Анна", dto.getName(), "name из user_name");
                    eq("anna@example.com", dto.getEmail(), "email");
                    eq("secret12", dto.getPassword(), "password");
                });

                return s.result();
                """,
            "Пустой DTO нарушает name, email и password",
            "Короткое имя и некорректный email отклоняются",
            "Валидные данные проходят валидацию",
            "JSON содержит user_name и не содержит password",
            "Jackson читает user_name и password из входного JSON"));
    }

    private static void mapper(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-valid-mapper", SpringTasks.BLOCK_DTO,
            "Маппинг Entity ↔ DTO", "easy",
            """
                Реализуйте маппер между сущностью пользователя и DTO без лишних копирований в контроллере и сервисе.

                **Что дано:** классы `User` и `UserDto` с полями `id`, `name`, `email` и конструкторами, а также заготовка `UserMapper` с четырьмя методами.

                **Что нужно сделать:**
                1. Пометьте `UserMapper` как `@Component`.
                2. `toDto(User user)` — скопируйте `id`, `name`, `email` в новый `UserDto`.
                3. `toEntity(UserDto dto)` — скопируйте поля в новый `User`.
                4. `update(User target, UserDto dto)` — обновляйте только непустые `name`/`email`, не меняя `id` и не затирая существующие значения `null`-полями DTO.
                5. `toDtoList(List<User> users)` — верните список DTO в исходном порядке; для пустого списка верните пустой список.

                **Что проверит проверка:**
                1. `toDto` копирует `id`, `name`, `email`.
                2. `toEntity` копирует `id`, `name`, `email`.
                3. `update` меняет непустые поля и сохраняет `id` и старые значения при `null` в DTO.
                4. `toDtoList` сохраняет порядок и корректно обрабатывает пустой список.
                5. `UserMapper` помечен `@Component` и создаётся без зависимостей.

                **Пример:** `toDto(new User(1, "Анна", "anna@example.com"))` → `UserDto{id=1, name="Анна", email="anna@example.com"}`.
                """,
            """
                public class Solution {
                    public static class User {
                        private Long id;
                        private String name;
                        private String email;

                        public User() {
                        }

                        public User(Long id, String name, String email) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }
                    }

                    public static class UserDto {
                        private Long id;
                        private String name;
                        private String email;

                        public UserDto() {
                        }

                        public UserDto(Long id, String name, String email) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }
                    }

                    public static class UserMapper {
                        public UserDto toDto(User user) {
                            return null;
                        }

                        public User toEntity(UserDto dto) {
                            return null;
                        }

                        public void update(User target, UserDto dto) {
                        }

                        public List<UserDto> toDtoList(List<User> users) {
                            return List.of();
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class User {
                        private Long id;
                        private String name;
                        private String email;

                        public User() {
                        }

                        public User(Long id, String name, String email) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }
                    }

                    public static class UserDto {
                        private Long id;
                        private String name;
                        private String email;

                        public UserDto() {
                        }

                        public UserDto(Long id, String name, String email) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }
                    }

                    @Component
                    public static class UserMapper {
                        public UserDto toDto(User user) {
                            return new UserDto(user.getId(), user.getName(), user.getEmail());
                        }

                        public User toEntity(UserDto dto) {
                            return new User(dto.getId(), dto.getName(), dto.getEmail());
                        }

                        public void update(User target, UserDto dto) {
                            if (dto.getName() != null) {
                                target.setName(dto.getName());
                            }
                            if (dto.getEmail() != null) {
                                target.setEmail(dto.getEmail());
                            }
                        }

                        public List<UserDto> toDtoList(List<User> users) {
                            return users.stream().map(this::toDto).toList();
                        }
                    }
                }
                """,
            "Ручной маппер Entity ↔ DTO",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("toDto копирует id, name и email", () -> {
                    Object mapper = construct(Solution.UserMapper.class);
                    Object user = construct(Solution.User.class, 1L, "Анна", "anna@example.com");
                    Object dto = call(mapper, "toDto", user);
                    notNull(dto, "toDto вернул null");
                    eq(1L, call(dto, "getId"), "id");
                    eq("Анна", call(dto, "getName"), "name");
                    eq("anna@example.com", call(dto, "getEmail"), "email");
                });

                s.check("toEntity копирует id, name и email", () -> {
                    Object mapper = construct(Solution.UserMapper.class);
                    Object dto = construct(Solution.UserDto.class, 2L, "Иван", "ivan@example.com");
                    Object entity = call(mapper, "toEntity", dto);
                    notNull(entity, "toEntity вернул null");
                    eq(2L, call(entity, "getId"), "id");
                    eq("Иван", call(entity, "getName"), "name");
                    eq("ivan@example.com", call(entity, "getEmail"), "email");
                });

                s.check("update меняет непустые поля и не затирает null-ами", () -> {
                    Object mapper = construct(Solution.UserMapper.class);
                    Object user = construct(Solution.User.class, 5L, "Старое имя", "old@example.com");
                    Object dto = construct(Solution.UserDto.class, null, "Новое имя", null);
                    call(mapper, "update", user, dto);
                    eq(5L, call(user, "getId"), "id не должен меняться");
                    eq("Новое имя", call(user, "getName"), "name обновлён");
                    eq("old@example.com", call(user, "getEmail"), "email сохранён при null в DTO");
                });

                s.check("toDtoList сохраняет порядок и обрабатывает пустой список", () -> {
                    Object mapper = construct(Solution.UserMapper.class);
                    Object first = construct(Solution.User.class, 1L, "Анна", "a@example.com");
                    Object second = construct(Solution.User.class, 2L, "Иван", "i@example.com");
                    Object list = call(mapper, "toDtoList", List.of(first, second));
                    ok(list instanceof List<?> items && items.size() == 2, "ожидался список из 2 DTO");
                    eq(1L, call(((List<?>) list).get(0), "getId"), "первый элемент");
                    eq(2L, call(((List<?>) list).get(1), "getId"), "второй элемент");
                    Object empty = call(mapper, "toDtoList", List.of());
                    ok(empty instanceof List<?> emptyList && emptyList.isEmpty(), "пустой список должен давать пустой результат");
                });

                s.check("UserMapper помечен @Component и создаётся без зависимостей", () -> {
                    ok(Solution.UserMapper.class.isAnnotationPresent(Component.class),
                        "UserMapper должен быть @Component");
                    notNull(construct(Solution.UserMapper.class), "UserMapper должен иметь конструктор без параметров");
                });

                return s.result();
                """,
            "toDto копирует id, name и email",
            "toEntity копирует id, name и email",
            "update меняет непустые поля и не затирает null-ами",
            "toDtoList сохраняет порядок и обрабатывает пустой список",
            "UserMapper помечен @Component и создаётся без зависимостей"));
    }

    private static void nestedValidation(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-valid-nested", SpringTasks.BLOCK_DTO,
            "Вложенная валидация заказа", "middle",
            """
                Настройте валидацию заказа с вложенным адресом и списком товаров.

                **Что дано:** `AddressDto` (`city`, `street`), `ItemDto` (`title`, `price`) и `OrderDto` (`customer`, `address`, `items = new ArrayList<>()`) с готовыми геттерами/сеттерами.

                **Что нужно сделать:**
                1. В `AddressDto` поставьте `@NotBlank` на `city` и `street`.
                2. В `ItemDto` поставьте `@NotBlank` на `title` и `@Positive` на `price`.
                3. В `OrderDto` поставьте `@NotBlank` на `customer`, `@NotNull @Valid` на `address`, `@NotEmpty @Size(max = 5) @Valid` на `items`.

                **Что проверит проверка:**
                1. Полностью корректный заказ проходит валидацию без нарушений.
                2. Пустые `customer`, `address.city`, `address.street` дают нарушения с вложенными путями.
                3. `address == null` нарушает ограничение `@NotNull`.
                4. Пустой список `items` нарушает `@NotEmpty`.
                5. Товар с пустым `title` и `price <= 0` даёт нарушения `items[0].title` и `items[0].price`.
                6. Список из 6 товаров нарушает `@Size(max = 5)`.

                **Пример:** заказ с адресом `city="Москва"`, `street="Тверская"` и товаром `title="Книга"`, `price=500` валиден; без `city` валидатор сообщает о поле `address.city`.
                """,
            """
                public class Solution {
                    public static class AddressDto {
                        private String city;
                        private String street;

                        public String getCity() {
                            return city;
                        }

                        public void setCity(String city) {
                            this.city = city;
                        }

                        public String getStreet() {
                            return street;
                        }

                        public void setStreet(String street) {
                            this.street = street;
                        }
                    }

                    public static class ItemDto {
                        private String title;
                        private int price;

                        public String getTitle() {
                            return title;
                        }

                        public void setTitle(String title) {
                            this.title = title;
                        }

                        public int getPrice() {
                            return price;
                        }

                        public void setPrice(int price) {
                            this.price = price;
                        }
                    }

                    public static class OrderDto {
                        private String customer;
                        private AddressDto address;
                        private List<ItemDto> items = new ArrayList<>();

                        public String getCustomer() {
                            return customer;
                        }

                        public void setCustomer(String customer) {
                            this.customer = customer;
                        }

                        public AddressDto getAddress() {
                            return address;
                        }

                        public void setAddress(AddressDto address) {
                            this.address = address;
                        }

                        public List<ItemDto> getItems() {
                            return items;
                        }

                        public void setItems(List<ItemDto> items) {
                            this.items = items;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class AddressDto {
                        @NotBlank
                        private String city;

                        @NotBlank
                        private String street;

                        public String getCity() {
                            return city;
                        }

                        public void setCity(String city) {
                            this.city = city;
                        }

                        public String getStreet() {
                            return street;
                        }

                        public void setStreet(String street) {
                            this.street = street;
                        }
                    }

                    public static class ItemDto {
                        @NotBlank
                        private String title;

                        @Positive
                        private int price;

                        public String getTitle() {
                            return title;
                        }

                        public void setTitle(String title) {
                            this.title = title;
                        }

                        public int getPrice() {
                            return price;
                        }

                        public void setPrice(int price) {
                            this.price = price;
                        }
                    }

                    public static class OrderDto {
                        @NotBlank
                        private String customer;

                        @NotNull
                        @Valid
                        private AddressDto address;

                        @NotEmpty
                        @Size(max = 5)
                        @Valid
                        private List<ItemDto> items = new ArrayList<>();

                        public String getCustomer() {
                            return customer;
                        }

                        public void setCustomer(String customer) {
                            this.customer = customer;
                        }

                        public AddressDto getAddress() {
                            return address;
                        }

                        public void setAddress(AddressDto address) {
                            this.address = address;
                        }

                        public List<ItemDto> getItems() {
                            return items;
                        }

                        public void setItems(List<ItemDto> items) {
                            this.items = items;
                        }
                    }
                }
                """,
            "Каскадная валидация @Valid",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
                java.util.function.Supplier<Solution.OrderDto> validOrder = () -> {
                    Solution.OrderDto order = new Solution.OrderDto();
                    order.setCustomer("Иван");
                    Solution.AddressDto address = new Solution.AddressDto();
                    address.setCity("Москва");
                    address.setStreet("Тверская");
                    order.setAddress(address);
                    Solution.ItemDto item = new Solution.ItemDto();
                    item.setTitle("Книга");
                    item.setPrice(500);
                    order.setItems(new ArrayList<>(List.of(item)));
                    return order;
                };

                s.check("Корректный заказ не имеет нарушений", () -> {
                    Solution.OrderDto order = validOrder.get();
                    Set<ConstraintViolation<Solution.OrderDto>> violations = validator.validate(order);
                    ok(violations.isEmpty(), "ожидалось 0 нарушений, получено: " + violations);
                });

                s.check("Пустые customer и поля адреса дают вложенные нарушения", () -> {
                    Solution.OrderDto order = validOrder.get();
                    order.setCustomer("");
                    order.getAddress().setCity("");
                    order.getAddress().setStreet("");
                    Set<String> paths = violationPaths(validator.validate(order));
                    ok(paths.contains("customer"), "customer должен нарушать @NotBlank: " + paths);
                    ok(paths.contains("address.city"), "address.city должен проверяться через @Valid: " + paths);
                    ok(paths.contains("address.street"), "address.street должен проверяться через @Valid: " + paths);
                });

                s.check("address = null нарушает @NotNull", () -> {
                    Solution.OrderDto order = validOrder.get();
                    order.setAddress(null);
                    Set<String> paths = violationPaths(validator.validate(order));
                    ok(paths.contains("address"), "address должен быть @NotNull: " + paths);
                });

                s.check("Пустой список items нарушает @NotEmpty", () -> {
                    Solution.OrderDto order = validOrder.get();
                    order.setItems(new ArrayList<>());
                    Set<String> paths = violationPaths(validator.validate(order));
                    ok(paths.contains("items"), "items должен быть @NotEmpty: " + paths);
                });

                s.check("Некорректный товар проверяется внутри списка", () -> {
                    Solution.OrderDto order = validOrder.get();
                    Solution.ItemDto item = new Solution.ItemDto();
                    item.setTitle("");
                    item.setPrice(0);
                    order.setItems(new ArrayList<>(List.of(item)));
                    Set<String> paths = violationPaths(validator.validate(order));
                    ok(paths.contains("items[0].title"), "ожидалось нарушение items[0].title: " + paths);
                    ok(paths.contains("items[0].price"), "ожидалось нарушение items[0].price: " + paths);
                });

                s.check("Список из 6 товаров нарушает @Size(max = 5)", () -> {
                    Solution.OrderDto order = validOrder.get();
                    List<Solution.ItemDto> items = new ArrayList<>();
                    for (int i = 0; i < 6; i++) {
                        Solution.ItemDto item = new Solution.ItemDto();
                        item.setTitle("Товар " + i);
                        item.setPrice(100);
                        items.add(item);
                    }
                    order.setItems(items);
                    Set<String> paths = violationPaths(validator.validate(order));
                    ok(paths.contains("items"), "6 товаров должны нарушать @Size(max = 5): " + paths);
                });

                return s.result();
                """,
            "Корректный заказ не имеет нарушений",
            "Пустые customer и поля адреса дают вложенные нарушения",
            "address = null нарушает @NotNull",
            "Пустой список items нарушает @NotEmpty",
            "Некорректный товар проверяется внутри списка",
            "Список из 6 товаров нарушает @Size(max = 5)"));
    }
}
