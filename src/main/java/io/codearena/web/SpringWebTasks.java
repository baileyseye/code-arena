package io.codearena.web;

import java.util.List;

/** Блок Spring Web: контроллеры, маппинги, параметры запроса и ResponseEntity. */
final class SpringWebTasks {

    private SpringWebTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        crudController(specs);
        requestParams(specs);
        responseEntity(specs);
    }

    private static void crudController(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-web-crud-controller", SpringTasks.BLOCK_WEB,
            "CRUD-контроллер пользователей", "easy",
            """
                Соберите REST-контроллер для управления пользователями с пятью HTTP-методами.

                **Что дано:** DTO пользователя, интерфейс `UserService` с методами `getUser`, `listUsers`, `createUser`, `updateUser`, `deleteUser` и заготовка `UserController` с внедрённым через конструктор сервисом.

                **Что нужно сделать:**
                1. Пометьте `UserController` как `@RestController` и `@RequestMapping("/users")`.
                2. `getUser(Long id)` — `@GetMapping("/{id}")`, параметр `id` с `@PathVariable`, возвращает `userService.getUser(id)`.
                3. `listUsers()` — `@GetMapping`, возвращает `userService.listUsers()`.
                4. `createUser(UserDto dto)` — `@PostMapping`, параметр с `@RequestBody`, возвращает `userService.createUser(dto)`.
                5. `updateUser(Long id, UserDto dto)` — `@PutMapping("/{id}")`, `@PathVariable` и `@RequestBody`, возвращает `userService.updateUser(id, dto)`.
                6. `deleteUser(Long id)` — `@DeleteMapping("/{id}")`, `@PathVariable`, вызывает `userService.deleteUser(id)`.

                **Что проверит проверка:**
                1. На классе `@RestController` и `@RequestMapping("/users")`.
                2. `GET /users/{id}`: маппинг, `@PathVariable` и реальный вызов сервиса с возвратом DTO.
                3. `GET /users`: маппинг и возврат списка из сервиса.
                4. `POST /users`: `@PostMapping`, `@RequestBody`, возврат созданного DTO.
                5. `PUT /users/{id}`: `@PutMapping`, `@PathVariable`, `@RequestBody`, передача id и DTO в сервис.
                6. `DELETE /users/{id}`: `@DeleteMapping`, `@PathVariable`, вызов сервиса с нужным id.

                **Пример:** при `userService.getUser(7)` → `UserDto{id=7, name="Анна"}` контроллер возвращает этот же DTO.
                """,
            """
                public class Solution {
                    public static class UserDto {
                        private Long id;
                        private String name;

                        public UserDto() {
                        }

                        public UserDto(Long id, String name) {
                            this.id = id;
                            this.name = name;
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
                    }

                    public interface UserService {
                        UserDto getUser(Long id);
                        List<UserDto> listUsers();
                        UserDto createUser(UserDto dto);
                        UserDto updateUser(Long id, UserDto dto);
                        void deleteUser(Long id);
                    }

                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        public UserDto getUser(Long id) {
                            return null;
                        }

                        public List<UserDto> listUsers() {
                            return List.of();
                        }

                        public UserDto createUser(UserDto dto) {
                            return null;
                        }

                        public UserDto updateUser(Long id, UserDto dto) {
                            return null;
                        }

                        public void deleteUser(Long id) {
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class UserDto {
                        private Long id;
                        private String name;

                        public UserDto() {
                        }

                        public UserDto(Long id, String name) {
                            this.id = id;
                            this.name = name;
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
                    }

                    public interface UserService {
                        UserDto getUser(Long id);
                        List<UserDto> listUsers();
                        UserDto createUser(UserDto dto);
                        UserDto updateUser(Long id, UserDto dto);
                        void deleteUser(Long id);
                    }

                    @RestController
                    @RequestMapping("/users")
                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        @GetMapping("/{id}")
                        public UserDto getUser(@PathVariable Long id) {
                            return userService.getUser(id);
                        }

                        @GetMapping
                        public List<UserDto> listUsers() {
                            return userService.listUsers();
                        }

                        @PostMapping
                        public UserDto createUser(@RequestBody UserDto dto) {
                            return userService.createUser(dto);
                        }

                        @PutMapping("/{id}")
                        public UserDto updateUser(@PathVariable Long id, @RequestBody UserDto dto) {
                            return userService.updateUser(id, dto);
                        }

                        @DeleteMapping("/{id}")
                        public void deleteUser(@PathVariable Long id) {
                            userService.deleteUser(id);
                        }
                    }
                }
                """,
            "@RestController + CRUD-маппинги",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("@RestController и @RequestMapping(\\"/users\\") на классе", () -> {
                    ok(Solution.UserController.class.isAnnotationPresent(RestController.class),
                        "UserController должен быть @RestController");
                    RequestMapping mapping = Solution.UserController.class.getAnnotation(RequestMapping.class);
                    ok(mapping != null && Arrays.asList(mapping.value()).contains("/users"),
                        "нужна аннотация @RequestMapping(\\"/users\\")");
                });

                s.check("GET /users/{id}: маппинг, @PathVariable и вызов сервиса", () -> {
                    Method method = method(Solution.UserController.class, "getUser", Long.class);
                    GetMapping mapping = method.getAnnotation(GetMapping.class);
                    ok(mapping != null && Arrays.equals(mapping.value(), new String[] {"/{id}"}),
                        "нужен @GetMapping(\\"/{id}\\")");
                    ok(method.getParameters()[0].isAnnotationPresent(PathVariable.class),
                        "параметр id должен быть помечен @PathVariable");
                    List<String> calls = new ArrayList<>();
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> {
                        calls.add(called.getName() + ":" + args[0]);
                        if (called.getName().equals("getUser")) {
                            return new Solution.UserDto((Long) args[0], "Анна");
                        }
                        return null;
                    });
                    Object controller = construct(Solution.UserController.class, service);
                    Object result = call(controller, "getUser", 7L);
                    eq(List.of("getUser:7"), calls, "вызов сервиса");
                    eq(7L, fieldValue(result, "id"), "id в ответе");
                    eq("Анна", fieldValue(result, "name"), "name в ответе");
                });

                s.check("GET /users: @GetMapping и список из сервиса", () -> {
                    Method method = method(Solution.UserController.class, "listUsers");
                    ok(method.isAnnotationPresent(GetMapping.class), "нужен @GetMapping на listUsers");
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) ->
                        called.getName().equals("listUsers")
                            ? List.of(new Solution.UserDto(1L, "Анна"), new Solution.UserDto(2L, "Иван"))
                            : null);
                    Object controller = construct(Solution.UserController.class, service);
                    Object result = call(controller, "listUsers");
                    ok(result instanceof List<?> list && list.size() == 2, "ожидался список из 2 пользователей");
                });

                s.check("POST /users: @PostMapping, @RequestBody и создание DTO", () -> {
                    Method method = method(Solution.UserController.class, "createUser", Solution.UserDto.class);
                    ok(method.isAnnotationPresent(PostMapping.class), "нужен @PostMapping на createUser");
                    ok(method.getParameters()[0].isAnnotationPresent(RequestBody.class),
                        "параметр dto должен быть помечен @RequestBody");
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> {
                        if (!called.getName().equals("createUser")) {
                            return null;
                        }
                        Solution.UserDto dto = (Solution.UserDto) args[0];
                        return new Solution.UserDto(10L, dto.getName());
                    });
                    Object controller = construct(Solution.UserController.class, service);
                    Solution.UserDto dto = new Solution.UserDto(null, "Мария");
                    Object result = call(controller, "createUser", dto);
                    eq(10L, fieldValue(result, "id"), "id созданного пользователя");
                    eq("Мария", fieldValue(result, "name"), "name созданного пользователя");
                });

                s.check("PUT /users/{id}: @PutMapping, @PathVariable, @RequestBody", () -> {
                    Method method = method(Solution.UserController.class, "updateUser",
                        Long.class, Solution.UserDto.class);
                    PutMapping mapping = method.getAnnotation(PutMapping.class);
                    ok(mapping != null && Arrays.equals(mapping.value(), new String[] {"/{id}"}),
                        "нужен @PutMapping(\\"/{id}\\")");
                    ok(method.getParameters()[0].isAnnotationPresent(PathVariable.class),
                        "id должен быть @PathVariable");
                    ok(method.getParameters()[1].isAnnotationPresent(RequestBody.class),
                        "dto должен быть @RequestBody");
                    List<Object> captured = new ArrayList<>();
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> {
                        if (called.getName().equals("updateUser")) {
                            captured.add(args[0]);
                            captured.add(args[1]);
                            Solution.UserDto dto = (Solution.UserDto) args[1];
                            return new Solution.UserDto((Long) args[0], dto.getName());
                        }
                        return null;
                    });
                    Object controller = construct(Solution.UserController.class, service);
                    Object result = call(controller, "updateUser", 7L, new Solution.UserDto(null, "Новое имя"));
                    eq(7L, captured.get(0), "id передан в сервис");
                    eq("Новое имя", fieldValue(captured.get(1), "name"), "dto передан в сервис");
                    eq(7L, fieldValue(result, "id"), "id в ответе");
                });

                s.check("DELETE /users/{id}: @DeleteMapping, @PathVariable и вызов сервиса", () -> {
                    Method method = method(Solution.UserController.class, "deleteUser", Long.class);
                    DeleteMapping mapping = method.getAnnotation(DeleteMapping.class);
                    ok(mapping != null && Arrays.equals(mapping.value(), new String[] {"/{id}"}),
                        "нужен @DeleteMapping(\\"/{id}\\")");
                    ok(method.getParameters()[0].isAnnotationPresent(PathVariable.class),
                        "id должен быть @PathVariable");
                    List<String> calls = new ArrayList<>();
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> {
                        if (called.getName().equals("deleteUser")) {
                            calls.add("deleteUser:" + args[0]);
                        }
                        return null;
                    });
                    Object controller = construct(Solution.UserController.class, service);
                    call(controller, "deleteUser", 7L);
                    eq(List.of("deleteUser:7"), calls, "вызов deleteUser в сервисе");
                });

                return s.result();
                """,
            "@RestController и @RequestMapping(\"/users\") на классе",
            "GET /users/{id}: маппинг, @PathVariable и вызов сервиса",
            "GET /users: @GetMapping и список из сервиса",
            "POST /users: @PostMapping, @RequestBody и создание DTO",
            "PUT /users/{id}: @PutMapping, @PathVariable, @RequestBody",
            "DELETE /users/{id}: @DeleteMapping, @PathVariable и вызов сервиса"));
    }

    private static void requestParams(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-web-request-params", SpringTasks.BLOCK_WEB,
            "Приём параметров запроса", "easy",
            """
                Научите контроллер заказов принимать данные из пути, query-параметра, заголовка и тела JSON.

                **Что дано:** DTO заказа `OrderDto` с полями `product` и `quantity` и заготовка `OrderController` с методами `getOrder` и `createOrder`.

                **Что нужно сделать:**
                1. Пометьте `OrderController` как `@RestController` и `@RequestMapping("/orders")`.
                2. Для `getOrder(Long id, boolean details, String tenant)` добавьте `@GetMapping("/{id}")` и аннотации параметров: `id` — `@PathVariable`, `details` — `@RequestParam(defaultValue = "false")`, `tenant` — `@RequestHeader("X-Tenant")`.
                3. Верните из `getOrder` строку `<tenant>:<id>:full`, если `details == true`, иначе `<tenant>:<id>:short`.
                4. Для `createOrder(OrderDto dto, String tenant)` добавьте `@PostMapping`, `dto` — `@RequestBody`, `tenant` — `@RequestHeader(value = "X-Tenant", defaultValue = "public")`.
                5. Верните из `createOrder` строку `<tenant>:<product>:<quantity>`.

                **Что проверит проверка:**
                1. На классе `@RestController` и `@RequestMapping("/orders")`.
                2. `getOrder`: `@GetMapping("/{id}")`, `@PathVariable`, `@RequestParam(defaultValue = "false")`, `@RequestHeader("X-Tenant")`.
                3. `getOrder(42, true, "acme")` → `"acme:42:full"`, а с `false` → `"acme:42:short"`.
                4. `createOrder`: `@PostMapping`, `@RequestBody`, `@RequestHeader(value = "X-Tenant", defaultValue = "public")`.
                5. `createOrder(OrderDto("book", 2), "acme")` → `"acme:book:2"`, а с `"public"` → `"public:book:2"`.

                **Пример:** `getOrder(42, true, "acme")` → `"acme:42:full"`; `createOrder(OrderDto("book", 2), "public")` → `"public:book:2"`.
                """,
            """
                public class Solution {
                    public static class OrderDto {
                        private String product;
                        private int quantity;

                        public OrderDto() {
                        }

                        public OrderDto(String product, int quantity) {
                            this.product = product;
                            this.quantity = quantity;
                        }

                        public String getProduct() {
                            return product;
                        }

                        public void setProduct(String product) {
                            this.product = product;
                        }

                        public int getQuantity() {
                            return quantity;
                        }

                        public void setQuantity(int quantity) {
                            this.quantity = quantity;
                        }
                    }

                    public static class OrderController {
                        public String getOrder(Long id, boolean details, String tenant) {
                            return "TODO";
                        }

                        public String createOrder(OrderDto dto, String tenant) {
                            return "TODO";
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class OrderDto {
                        private String product;
                        private int quantity;

                        public OrderDto() {
                        }

                        public OrderDto(String product, int quantity) {
                            this.product = product;
                            this.quantity = quantity;
                        }

                        public String getProduct() {
                            return product;
                        }

                        public void setProduct(String product) {
                            this.product = product;
                        }

                        public int getQuantity() {
                            return quantity;
                        }

                        public void setQuantity(int quantity) {
                            this.quantity = quantity;
                        }
                    }

                    @RestController
                    @RequestMapping("/orders")
                    public static class OrderController {
                        @GetMapping("/{id}")
                        public String getOrder(@PathVariable Long id,
                                               @RequestParam(defaultValue = "false") boolean details,
                                               @RequestHeader("X-Tenant") String tenant) {
                            return tenant + ":" + id + (details ? ":full" : ":short");
                        }

                        @PostMapping
                        public String createOrder(@RequestBody OrderDto dto,
                                                  @RequestHeader(value = "X-Tenant", defaultValue = "public")
                                                  String tenant) {
                            return tenant + ":" + dto.getProduct() + ":" + dto.getQuantity();
                        }
                    }
                }
                """,
            "@PathVariable + @RequestParam + @RequestBody + @RequestHeader",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("@RestController и @RequestMapping(\\"/orders\\")", () -> {
                    ok(Solution.OrderController.class.isAnnotationPresent(RestController.class),
                        "OrderController должен быть @RestController");
                    RequestMapping mapping = Solution.OrderController.class.getAnnotation(RequestMapping.class);
                    ok(mapping != null && Arrays.asList(mapping.value()).contains("/orders"),
                        "нужна аннотация @RequestMapping(\\"/orders\\")");
                });

                s.check("getOrder: @GetMapping, @PathVariable, @RequestParam, @RequestHeader", () -> {
                    Method method = method(Solution.OrderController.class, "getOrder",
                        Long.class, boolean.class, String.class);
                    GetMapping mapping = method.getAnnotation(GetMapping.class);
                    ok(mapping != null && Arrays.equals(mapping.value(), new String[] {"/{id}"}),
                        "нужен @GetMapping(\\"/{id}\\")");
                    Parameter[] parameters = method.getParameters();
                    ok(parameters[0].isAnnotationPresent(PathVariable.class), "id должен быть @PathVariable");
                    RequestParam requestParam = parameters[1].getAnnotation(RequestParam.class);
                    ok(requestParam != null && "false".equals(requestParam.defaultValue()),
                        "details должен быть @RequestParam(defaultValue = \\"false\\")");
                    RequestHeader header = parameters[2].getAnnotation(RequestHeader.class);
                    ok(header != null && Arrays.asList(header.value()).contains("X-Tenant"),
                        "tenant должен быть @RequestHeader(\\"X-Tenant\\")");
                });

                s.check("getOrder возвращает tenant, id и режим details", () -> {
                    Object controller = construct(Solution.OrderController.class);
                    eq("acme:42:full", call(controller, "getOrder", 42L, true, "acme"), "details=true");
                    eq("acme:42:short", call(controller, "getOrder", 42L, false, "acme"), "details=false");
                });

                s.check("createOrder: @PostMapping, @RequestBody, @RequestHeader с defaultValue", () -> {
                    Method method = method(Solution.OrderController.class, "createOrder",
                        Solution.OrderDto.class, String.class);
                    ok(method.isAnnotationPresent(PostMapping.class), "нужен @PostMapping на createOrder");
                    Parameter[] parameters = method.getParameters();
                    ok(parameters[0].isAnnotationPresent(RequestBody.class), "dto должен быть @RequestBody");
                    RequestHeader header = parameters[1].getAnnotation(RequestHeader.class);
                    ok(header != null && Arrays.asList(header.value()).contains("X-Tenant")
                            && "public".equals(header.defaultValue()),
                        "tenant должен быть @RequestHeader(value = \\"X-Tenant\\", defaultValue = \\"public\\")");
                });

                s.check("createOrder возвращает tenant, товар и количество", () -> {
                    Object controller = construct(Solution.OrderController.class);
                    Object dto = construct(Solution.OrderDto.class, "book", 2);
                    eq("acme:book:2", call(controller, "createOrder", dto, "acme"), "tenant=acme");
                    eq("public:book:2", call(controller, "createOrder", dto, "public"), "tenant=public");
                });

                return s.result();
                """,
            "@RestController и @RequestMapping(\"/orders\")",
            "getOrder: @GetMapping, @PathVariable, @RequestParam, @RequestHeader",
            "getOrder возвращает tenant, id и режим details",
            "createOrder: @PostMapping, @RequestBody, @RequestHeader с defaultValue",
            "createOrder возвращает tenant, товар и количество"));
    }

    private static void responseEntity(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-web-response-entity", SpringTasks.BLOCK_WEB,
            "ResponseEntity и HTTP-статусы", "middle",
            """
                Реализуйте контроллер пользователей, который возвращает разные HTTP-статусы и заголовок `Location`.

                **Что дано:** DTO пользователя, интерфейс `UserService` (`findById` возвращает `Optional<UserDto>`, `create` создаёт пользователя, `delete` сообщает, был ли пользователь) и заготовка `UserController`.

                **Что нужно сделать:**
                1. Пометьте `UserController` как `@RestController` и `@RequestMapping("/users")`.
                2. `getUser(Long id)`: `@GetMapping("/{id}")` и `@PathVariable`; если сервис нашёл пользователя — `200 OK` с телом, если нет — `404 Not Found`.
                3. `createUser(UserDto dto)`: `@PostMapping` и `@RequestBody`; создайте пользователя через сервис и верните `201 Created` с заголовком `Location: /users/<id>` и телом созданного DTO.
                4. `deleteUser(Long id)`: `@DeleteMapping("/{id}")` и `@PathVariable`; если сервис вернул `true` — `204 No Content`, иначе `404 Not Found`.

                **Что проверит проверка:**
                1. Маппинги и аннотации параметров у всех трёх методов.
                2. `GET /users/7` для существующего пользователя → `200` и DTO в теле.
                3. `GET /users/99` для отсутствующего → `404` и пустое тело.
                4. `POST /users` → `201`, заголовок `Location: /users/10` и созданный DTO.
                5. `DELETE /users/7` → `204` без тела.
                6. `DELETE /users/99` → `404`.

                **Пример:** `createUser(UserDto(null, "Мария"))` → `201 Created`, `Location: /users/10`, тело `UserDto{id=10, name="Мария"}`.
                """,
            """
                public class Solution {
                    public static class UserDto {
                        private Long id;
                        private String name;

                        public UserDto() {
                        }

                        public UserDto(Long id, String name) {
                            this.id = id;
                            this.name = name;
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
                    }

                    public interface UserService {
                        Optional<UserDto> findById(Long id);
                        UserDto create(UserDto dto);
                        boolean delete(Long id);
                    }

                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        public ResponseEntity<UserDto> getUser(Long id) {
                            return null;
                        }

                        public ResponseEntity<UserDto> createUser(UserDto dto) {
                            return null;
                        }

                        public ResponseEntity<Void> deleteUser(Long id) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class UserDto {
                        private Long id;
                        private String name;

                        public UserDto() {
                        }

                        public UserDto(Long id, String name) {
                            this.id = id;
                            this.name = name;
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
                    }

                    public interface UserService {
                        Optional<UserDto> findById(Long id);
                        UserDto create(UserDto dto);
                        boolean delete(Long id);
                    }

                    @RestController
                    @RequestMapping("/users")
                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        @GetMapping("/{id}")
                        public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
                            return userService.findById(id)
                                .map(ResponseEntity::ok)
                                .orElseGet(() -> ResponseEntity.notFound().build());
                        }

                        @PostMapping
                        public ResponseEntity<UserDto> createUser(@RequestBody UserDto dto) {
                            UserDto created = userService.create(dto);
                            return ResponseEntity.created(URI.create("/users/" + created.getId())).body(created);
                        }

                        @DeleteMapping("/{id}")
                        public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
                            if (!userService.delete(id)) {
                                return ResponseEntity.notFound().build();
                            }
                            return ResponseEntity.noContent().build();
                        }
                    }
                }
                """,
            "ResponseEntity: статусы и Location",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("Маппинги и аннотации параметров контроллера", () -> {
                    ok(Solution.UserController.class.isAnnotationPresent(RestController.class),
                        "UserController должен быть @RestController");
                    RequestMapping root = Solution.UserController.class.getAnnotation(RequestMapping.class);
                    ok(root != null && Arrays.asList(root.value()).contains("/users"),
                        "нужен @RequestMapping(\\"/users\\")");
                    Method get = method(Solution.UserController.class, "getUser", Long.class);
                    GetMapping getMapping = get.getAnnotation(GetMapping.class);
                    ok(getMapping != null && Arrays.equals(getMapping.value(), new String[] {"/{id}"}),
                        "getUser должен быть @GetMapping(\\"/{id}\\")");
                    ok(get.getParameters()[0].isAnnotationPresent(PathVariable.class), "getUser: id — @PathVariable");
                    Method post = method(Solution.UserController.class, "createUser", Solution.UserDto.class);
                    ok(post.isAnnotationPresent(PostMapping.class), "createUser должен быть @PostMapping");
                    ok(post.getParameters()[0].isAnnotationPresent(RequestBody.class),
                        "createUser: dto — @RequestBody");
                    Method delete = method(Solution.UserController.class, "deleteUser", Long.class);
                    DeleteMapping deleteMapping = delete.getAnnotation(DeleteMapping.class);
                    ok(deleteMapping != null && Arrays.equals(deleteMapping.value(), new String[] {"/{id}"}),
                        "deleteUser должен быть @DeleteMapping(\\"/{id}\\")");
                    ok(delete.getParameters()[0].isAnnotationPresent(PathVariable.class),
                        "deleteUser: id — @PathVariable");
                });

                s.check("GET существующего пользователя возвращает 200 и DTO", () -> {
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) ->
                        Optional.of(new Solution.UserDto(7L, "Анна")));
                    Object controller = construct(Solution.UserController.class, service);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(controller, "getUser", 7L);
                    eq(HttpStatus.OK, response.getStatusCode(), "статус ответа");
                    notNull(response.getBody(), "тело ответа не должно быть пустым");
                    eq("Анна", fieldValue(response.getBody(), "name"), "имя в теле ответа");
                });

                s.check("GET отсутствующего пользователя возвращает 404", () -> {
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) ->
                        Optional.empty());
                    Object controller = construct(Solution.UserController.class, service);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(controller, "getUser", 99L);
                    eq(HttpStatus.NOT_FOUND, response.getStatusCode(), "статус ответа");
                    eq(null, response.getBody(), "тело ответа 404");
                });

                s.check("POST возвращает 201, Location и созданный DTO", () -> {
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> {
                        Solution.UserDto dto = (Solution.UserDto) args[0];
                        return new Solution.UserDto(10L, dto.getName());
                    });
                    Object controller = construct(Solution.UserController.class, service);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(controller, "createUser",
                        new Solution.UserDto(null, "Мария"));
                    eq(HttpStatus.CREATED, response.getStatusCode(), "статус ответа");
                    eq(URI.create("/users/10"), response.getHeaders().getLocation(), "заголовок Location");
                    notNull(response.getBody(), "тело ответа не должно быть пустым");
                    eq(10L, fieldValue(response.getBody(), "id"), "id в теле ответа");
                    eq("Мария", fieldValue(response.getBody(), "name"), "name в теле ответа");
                });

                s.check("DELETE существующего пользователя возвращает 204", () -> {
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> true);
                    Object controller = construct(Solution.UserController.class, service);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(controller, "deleteUser", 7L);
                    eq(HttpStatus.NO_CONTENT, response.getStatusCode(), "статус ответа");
                    eq(null, response.getBody(), "тело ответа 204");
                });

                s.check("DELETE отсутствующего пользователя возвращает 404", () -> {
                    Solution.UserService service = proxy(Solution.UserService.class, (proxy, called, args) -> false);
                    Object controller = construct(Solution.UserController.class, service);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(controller, "deleteUser", 99L);
                    eq(HttpStatus.NOT_FOUND, response.getStatusCode(), "статус ответа");
                });

                return s.result();
                """,
            "Маппинги и аннотации параметров контроллера",
            "GET существующего пользователя возвращает 200 и DTO",
            "GET отсутствующего пользователя возвращает 404",
            "POST возвращает 201, Location и созданный DTO",
            "DELETE существующего пользователя возвращает 204",
            "DELETE отсутствующего пользователя возвращает 404"));
    }
}
