package io.codearena.web;

import java.util.List;

/** Блок «Итоговые сценарии»: несколько слоёв Spring в одном рабочем потоке. */
final class SpringFinalTasks {

    private SpringFinalTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        userApi(specs);
        orderApi(specs);
        notificationPipeline(specs);
    }

    private static void userApi(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-final-user-api", SpringTasks.BLOCK_FINAL,
            "Мини-проект: REST API пользователей", "hard",
            """
                Соберите сквозной сценарий «пользователи»: DTO с валидацией → маппер → репозиторий → транзакционный сервис → контроллер → обработчик ошибок.

                **Что дано:** `User` (сущность), `UserDto` (поля `id`, `name`, `email`), `UserMapper`, пустой `UserRepository extends JpaRepository<User, Long>`, исключения `UserNotFoundException` и `DuplicateEmailException`, `ErrorResponse`, а также заготовки `UserService`, `UserController` и `GlobalExceptionHandler`.

                **Что нужно сделать:**
                1. `UserDto`: поставьте `@NotBlank` на `name`, `@NotBlank @Email` на `email`.
                2. `UserMapper`: пометьте `@Component`, реализуйте `toDto(User)` и `toEntity(UserDto)`.
                3. `UserRepository`: объявите `Optional<User> findByEmail(String email)` и `boolean existsByEmail(String email)`.
                4. `UserService` (`@Service`):
                   - `@Transactional create(UserDto)`: при существующем email бросьте `DuplicateEmailException`, иначе смаппьте в `User`, установите `active = true`, сохраните и верните DTO;
                   - `@Transactional(readOnly = true) getById(Long)`: найдите пользователя или бросьте `UserNotFoundException`, верните DTO;
                   - `@Transactional(readOnly = true) list()`: верните DTO всех пользователей из `findAll()`;
                   - `@Transactional delete(Long)`: найдите пользователя (или `UserNotFoundException`) и удалите через `delete`.
                5. `UserController` (`@RestController`, `@RequestMapping("/api/users")`):
                   - `@PostMapping create(UserDto)` с `@Valid @RequestBody`: верните `201 Created` с `Location: /api/users/<id>` и телом;
                   - `@GetMapping("/{id}") get(Long id)` с `@PathVariable`: верните DTO;
                   - `@GetMapping list()`: верните список DTO;
                   - `@DeleteMapping("/{id}") delete(Long id)` с `@PathVariable`: верните `204 No Content`.
                6. `GlobalExceptionHandler` (`@RestControllerAdvice`):
                   - `@ExceptionHandler(UserNotFoundException.class)` → `404` с `ErrorResponse("USER_NOT_FOUND", message)`;
                   - `@ExceptionHandler(DuplicateEmailException.class)` → `409` с `ErrorResponse("EMAIL_EXISTS", message)`;
                   - `@ExceptionHandler(MethodArgumentNotValidException.class)` → `400` с `ErrorResponse("VALIDATION_ERROR", "<field>: <message>")` или `"Ошибка валидации"`, если ошибок полей нет.

                **Что проверит проверка:**
                1. Валидация `UserDto`: корректные данные проходят, пустое имя и плохой email отклоняются.
                2. `UserMapper.toDto` и `toEntity` копируют `id`, `name`, `email`.
                3. `UserService.create` сохраняет пользователя с `active = true` и возвращает DTO с id; `create` помечен `@Transactional`.
                4. `create` для существующего email бросает `DuplicateEmailException` и не вызывает `save`.
                5. `getById` возвращает DTO или бросает `UserNotFoundException`; метод `@Transactional(readOnly = true)`.
                6. `list` возвращает DTO всех пользователей из `findAll`.
                7. `delete` удаляет найденного пользователя и бросает `UserNotFoundException` для отсутствующего, не вызывая `delete`.
                8. `UserController`: маппинги, `@Valid @RequestBody`, `@PathVariable`.
                9. `create` возвращает `201`, `Location: /api/users/10` и DTO; `get`/`list`/`delete` работают через реальный сервис.
                10. `GlobalExceptionHandler` возвращает `404 USER_NOT_FOUND`, `409 EMAIL_EXISTS`, `400 VALIDATION_ERROR`.

                **Пример:** `POST /api/users` с `UserDto(null, "Анна", "anna@example.com")` → `201 Created`, `Location: /api/users/10`, тело `UserDto(10, "Анна", "anna@example.com")`.
                """,
            """
                public class Solution {
                    public static class User {
                        private Long id;
                        private String name;
                        private String email;
                        private boolean active;

                        public User() {
                        }

                        public User(Long id, String name, String email, boolean active) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                            this.active = active;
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

                        public boolean isActive() {
                            return active;
                        }

                        public void setActive(boolean active) {
                            this.active = active;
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
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                    }

                    public static class UserNotFoundException extends RuntimeException {
                        private final Long userId;

                        public UserNotFoundException(Long userId) {
                            super("Пользователь не найден: " + userId);
                            this.userId = userId;
                        }

                        public Long getUserId() {
                            return userId;
                        }
                    }

                    public static class DuplicateEmailException extends RuntimeException {
                        private final String email;

                        public DuplicateEmailException(String email) {
                            super("Email уже занят: " + email);
                            this.email = email;
                        }

                        public String getEmail() {
                            return email;
                        }
                    }

                    public static class ErrorResponse {
                        private String code;
                        private String message;

                        public ErrorResponse() {
                        }

                        public ErrorResponse(String code, String message) {
                            this.code = code;
                            this.message = message;
                        }

                        public String getCode() {
                            return code;
                        }

                        public void setCode(String code) {
                            this.code = code;
                        }

                        public String getMessage() {
                            return message;
                        }

                        public void setMessage(String message) {
                            this.message = message;
                        }
                    }

                    public static class UserService {
                        private final UserRepository repository;
                        private final UserMapper mapper;

                        public UserService(UserRepository repository, UserMapper mapper) {
                            this.repository = repository;
                            this.mapper = mapper;
                        }

                        public UserDto create(UserDto dto) {
                            return null;
                        }

                        public UserDto getById(Long id) {
                            return null;
                        }

                        public List<UserDto> list() {
                            return List.of();
                        }

                        public void delete(Long id) {
                        }
                    }

                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        public ResponseEntity<UserDto> create(UserDto dto) {
                            return null;
                        }

                        public UserDto get(Long id) {
                            return null;
                        }

                        public List<UserDto> list() {
                            return List.of();
                        }

                        public ResponseEntity<Void> delete(Long id) {
                            return null;
                        }
                    }

                    public static class GlobalExceptionHandler {
                        public ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException error) {
                            return null;
                        }

                        public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateEmailException error) {
                            return null;
                        }

                        public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException error) {
                            return null;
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
                        private boolean active;

                        public User() {
                        }

                        public User(Long id, String name, String email, boolean active) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                            this.active = active;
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

                        public boolean isActive() {
                            return active;
                        }

                        public void setActive(boolean active) {
                            this.active = active;
                        }
                    }

                    public static class UserDto {
                        private Long id;

                        @NotBlank
                        private String name;

                        @NotBlank
                        @Email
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
                            return new User(dto.getId(), dto.getName(), dto.getEmail(), false);
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        Optional<User> findByEmail(String email);

                        boolean existsByEmail(String email);
                    }

                    public static class UserNotFoundException extends RuntimeException {
                        private final Long userId;

                        public UserNotFoundException(Long userId) {
                            super("Пользователь не найден: " + userId);
                            this.userId = userId;
                        }

                        public Long getUserId() {
                            return userId;
                        }
                    }

                    public static class DuplicateEmailException extends RuntimeException {
                        private final String email;

                        public DuplicateEmailException(String email) {
                            super("Email уже занят: " + email);
                            this.email = email;
                        }

                        public String getEmail() {
                            return email;
                        }
                    }

                    public static class ErrorResponse {
                        private String code;
                        private String message;

                        public ErrorResponse() {
                        }

                        public ErrorResponse(String code, String message) {
                            this.code = code;
                            this.message = message;
                        }

                        public String getCode() {
                            return code;
                        }

                        public void setCode(String code) {
                            this.code = code;
                        }

                        public String getMessage() {
                            return message;
                        }

                        public void setMessage(String message) {
                            this.message = message;
                        }
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository repository;
                        private final UserMapper mapper;

                        public UserService(UserRepository repository, UserMapper mapper) {
                            this.repository = repository;
                            this.mapper = mapper;
                        }

                        @Transactional
                        public UserDto create(UserDto dto) {
                            if (repository.existsByEmail(dto.getEmail())) {
                                throw new DuplicateEmailException(dto.getEmail());
                            }
                            User user = mapper.toEntity(dto);
                            user.setActive(true);
                            return mapper.toDto(repository.save(user));
                        }

                        @Transactional(readOnly = true)
                        public UserDto getById(Long id) {
                            return mapper.toDto(findUser(id));
                        }

                        @Transactional(readOnly = true)
                        public List<UserDto> list() {
                            return repository.findAll().stream().map(mapper::toDto).toList();
                        }

                        @Transactional
                        public void delete(Long id) {
                            repository.delete(findUser(id));
                        }

                        private User findUser(Long id) {
                            return repository.findById(id)
                                .orElseThrow(() -> new UserNotFoundException(id));
                        }
                    }

                    @RestController
                    @RequestMapping("/api/users")
                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        @PostMapping
                        public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto dto) {
                            UserDto created = userService.create(dto);
                            return ResponseEntity.created(URI.create("/api/users/" + created.getId())).body(created);
                        }

                        @GetMapping("/{id}")
                        public UserDto get(@PathVariable Long id) {
                            return userService.getById(id);
                        }

                        @GetMapping
                        public List<UserDto> list() {
                            return userService.list();
                        }

                        @DeleteMapping("/{id}")
                        public ResponseEntity<Void> delete(@PathVariable Long id) {
                            userService.delete(id);
                            return ResponseEntity.noContent().build();
                        }
                    }

                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(UserNotFoundException.class)
                        public ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException error) {
                            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(new ErrorResponse("USER_NOT_FOUND", error.getMessage()));
                        }

                        @ExceptionHandler(DuplicateEmailException.class)
                        public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateEmailException error) {
                            return ResponseEntity.status(HttpStatus.CONFLICT)
                                .body(new ErrorResponse("EMAIL_EXISTS", error.getMessage()));
                        }

                        @ExceptionHandler(MethodArgumentNotValidException.class)
                        public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException error) {
                            FieldError fieldError = error.getBindingResult().getFieldError();
                            String message = fieldError == null
                                ? "Ошибка валидации"
                                : fieldError.getField() + ": " + fieldError.getDefaultMessage();
                            return ResponseEntity.badRequest()
                                .body(new ErrorResponse("VALIDATION_ERROR", message));
                        }
                    }
                }
                """,
            "слои Controller → Service → Repository + DTO + ошибки",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

                s.check("UserDto проверяет имя и email", () -> {
                    Object valid = construct(Solution.UserDto.class, null, "Анна", "anna@example.com");
                    ok(validator.validate(valid).isEmpty(), "корректный DTO должен проходить валидацию");
                    Object invalid = construct(Solution.UserDto.class, null, "", "not-an-email");
                    Set<String> paths = violationPaths(validator.validate(invalid));
                    ok(paths.contains("name"), "пустой name должен нарушать @NotBlank: " + paths);
                    ok(paths.contains("email"), "not-an-email должен нарушать @Email: " + paths);
                });

                s.check("UserMapper копирует id, name и email", () -> {
                    ok(Solution.UserMapper.class.isAnnotationPresent(Component.class),
                        "UserMapper должен быть @Component");
                    Object mapper = construct(Solution.UserMapper.class);
                    Object user = construct(Solution.User.class, 7L, "Анна", "anna@example.com", true);
                    Object dto = call(mapper, "toDto", user);
                    notNull(dto, "toDto вернул null");
                    eq(7L, call(dto, "getId"), "id");
                    eq("Анна", call(dto, "getName"), "name");
                    eq("anna@example.com", call(dto, "getEmail"), "email");
                    Object entity = call(mapper, "toEntity", construct(Solution.UserDto.class, null, "Иван",
                        "ivan@example.com"));
                    notNull(entity, "toEntity вернул null");
                    eq("Иван", call(entity, "getName"), "name");
                    eq("ivan@example.com", call(entity, "getEmail"), "email");
                });

                s.check("UserService.create сохраняет active=true и возвращает DTO с id", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(method(Solution.UserService.class, "create", Solution.UserDto.class)
                        .isAnnotationPresent(Transactional.class), "create должен быть @Transactional");
                    List<Object> saved = new ArrayList<>();
                    List<String> calls = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("existsByEmail")) {
                            calls.add("existsByEmail:" + args[0]);
                            return false;
                        }
                        if (called.getName().equals("save")) {
                            calls.add("save");
                            saved.add(args[0]);
                            call(args[0], "setId", 10L);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.UserService.class, repo, construct(Solution.UserMapper.class));
                    Object dto = call(service, "create",
                        construct(Solution.UserDto.class, null, "Анна", "anna@example.com"));
                    eq(1, saved.size(), "save должен быть вызван один раз");
                    eq(true, call(saved.get(0), "isActive"), "сохранённый пользователь должен быть active=true");
                    eq("anna@example.com", call(dto, "getEmail"), "email в DTO");
                    eq(10L, call(dto, "getId"), "id в DTO");
                    eq(List.of("existsByEmail:anna@example.com", "save"), calls, "вызовы репозитория");
                });

                s.check("create для существующего email бросает DuplicateEmailException без save", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("existsByEmail")) {
                            return true;
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.UserService.class, repo, construct(Solution.UserMapper.class));
                    Object dto = construct(Solution.UserDto.class, null, "Анна", "anna@example.com");
                    expectThrows(Solution.DuplicateEmailException.class,
                        () -> call(service, "create", dto), "ожидалось DuplicateEmailException");
                    ok(saved.isEmpty(), "save не должен вызываться при дубликате email");
                });

                s.check("getById возвращает DTO или бросает UserNotFoundException", () -> {
                    ok(method(Solution.UserService.class, "getById", Long.class)
                        .getAnnotation(Transactional.class) != null
                        && method(Solution.UserService.class, "getById", Long.class)
                            .getAnnotation(Transactional.class).readOnly(),
                        "getById должен быть @Transactional(readOnly = true)");
                    Object entity = construct(Solution.User.class, 7L, "Анна", "anna@example.com", true);
                    Solution.UserRepository foundRepo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        called.getName().equals("findById") ? Optional.of(entity) : null);
                    Object foundService = construct(Solution.UserService.class, foundRepo,
                        construct(Solution.UserMapper.class));
                    Object dto = call(foundService, "getById", 7L);
                    eq("Анна", call(dto, "getName"), "имя найденного пользователя");
                    Solution.UserRepository emptyRepo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        Optional.empty());
                    Object missingService = construct(Solution.UserService.class, emptyRepo,
                        construct(Solution.UserMapper.class));
                    expectThrows(Solution.UserNotFoundException.class,
                        () -> call(missingService, "getById", 99L), "ожидалось UserNotFoundException");
                });

                s.check("list возвращает DTO всех пользователей", () -> {
                    Object first = construct(Solution.User.class, 1L, "Анна", "anna@example.com", true);
                    Object second = construct(Solution.User.class, 2L, "Иван", "ivan@example.com", true);
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        called.getName().equals("findAll") ? List.of(first, second) : null);
                    Object service = construct(Solution.UserService.class, repo, construct(Solution.UserMapper.class));
                    Object result = call(service, "list");
                    ok(result instanceof List<?> list && list.size() == 2, "ожидался список из 2 DTO");
                    eq("Иван", call(((List<?>) result).get(1), "getName"), "второй DTO");
                });

                s.check("delete удаляет найденного и не вызывает delete для отсутствующего", () -> {
                    Object entity = construct(Solution.User.class, 7L, "Анна", "anna@example.com", true);
                    List<Object> deleted = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.of(entity);
                        }
                        if (called.getName().equals("delete")) {
                            deleted.add(args[0]);
                            return null;
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.UserService.class, repo, construct(Solution.UserMapper.class));
                    call(service, "delete", 7L);
                    eq(List.of(entity), deleted, "delete должен вызваться с найденной сущностью");
                    List<Object> shouldStayEmpty = new ArrayList<>();
                    Solution.UserRepository missingRepo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.empty();
                        }
                        if (called.getName().equals("delete")) {
                            shouldStayEmpty.add(args[0]);
                            return null;
                        }
                        return null;
                    });
                    Object missingService = construct(Solution.UserService.class, missingRepo,
                        construct(Solution.UserMapper.class));
                    expectThrows(Solution.UserNotFoundException.class,
                        () -> call(missingService, "delete", 99L), "ожидалось UserNotFoundException");
                    ok(shouldStayEmpty.isEmpty(), "delete не должен вызываться для отсутствующего пользователя");
                });

                s.check("UserController: маппинги, @Valid @RequestBody и @PathVariable", () -> {
                    ok(Solution.UserController.class.isAnnotationPresent(RestController.class),
                        "UserController должен быть @RestController");
                    RequestMapping root = Solution.UserController.class.getAnnotation(RequestMapping.class);
                    ok(root != null && Arrays.asList(root.value()).contains("/api/users"),
                        "нужен @RequestMapping(\\"/api/users\\")");
                    Method create = method(Solution.UserController.class, "create", Solution.UserDto.class);
                    ok(create.isAnnotationPresent(PostMapping.class), "create должен быть @PostMapping");
                    ok(create.getParameters()[0].isAnnotationPresent(Valid.class), "create: @Valid на DTO");
                    ok(create.getParameters()[0].isAnnotationPresent(RequestBody.class), "create: @RequestBody");
                    Method get = method(Solution.UserController.class, "get", Long.class);
                    GetMapping getMapping = get.getAnnotation(GetMapping.class);
                    ok(getMapping != null && Arrays.equals(getMapping.value(), new String[] {"/{id}"}),
                        "get должен быть @GetMapping(\\"/{id}\\")");
                    ok(get.getParameters()[0].isAnnotationPresent(PathVariable.class), "get: @PathVariable");
                    ok(method(Solution.UserController.class, "list").isAnnotationPresent(GetMapping.class),
                        "list должен быть @GetMapping");
                    Method delete = method(Solution.UserController.class, "delete", Long.class);
                    DeleteMapping deleteMapping = delete.getAnnotation(DeleteMapping.class);
                    ok(deleteMapping != null && Arrays.equals(deleteMapping.value(), new String[] {"/{id}"}),
                        "delete должен быть @DeleteMapping(\\"/{id}\\")");
                    ok(delete.getParameters()[0].isAnnotationPresent(PathVariable.class),
                        "delete: @PathVariable");
                });

                s.check("Контроллер проходит цепочку Controller → Service → Repository", () -> {
                    Object entity = construct(Solution.User.class, null, "Анна", "anna@example.com", false);
                    List<Object> saved = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("existsByEmail")) {
                            return false;
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            call(args[0], "setId", 10L);
                            return args[0];
                        }
                        if (called.getName().equals("findById")) {
                            return Long.valueOf(10L).equals(args[0]) ? Optional.of(entity) : Optional.empty();
                        }
                        if (called.getName().equals("findAll")) {
                            return List.of(entity);
                        }
                        if (called.getName().equals("delete")) {
                            return null;
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object mapper = construct(Solution.UserMapper.class);
                    Object service = construct(Solution.UserService.class, repo, mapper);
                    Object controller = construct(Solution.UserController.class, service);
                    Object dto = construct(Solution.UserDto.class, null, "Анна", "anna@example.com");
                    ResponseEntity<?> created = (ResponseEntity<?>) call(controller, "create", dto);
                    eq(HttpStatus.CREATED, created.getStatusCode(), "статус создания");
                    eq(URI.create("/api/users/10"), created.getHeaders().getLocation(), "Location");
                    eq(10L, call(created.getBody(), "getId"), "id в ответе");
                    eq("Анна", call(call(controller, "get", 10L), "getName"), "get(10)");
                    Object list = call(controller, "list");
                    ok(list instanceof List<?> items && items.size() == 1, "list должен вернуть 1 DTO");
                    ResponseEntity<?> deleted = (ResponseEntity<?>) call(controller, "delete", 10L);
                    eq(HttpStatus.NO_CONTENT, deleted.getStatusCode(), "статус удаления");
                });

                s.check("GlobalExceptionHandler возвращает 404, 409 и 400 с кодами", () -> {
                    ok(Solution.GlobalExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class),
                        "нужен @RestControllerAdvice");
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    ResponseEntity<?> notFound = (ResponseEntity<?>) call(handler, "handleNotFound",
                        construct(Solution.UserNotFoundException.class, 7L));
                    eq(HttpStatus.NOT_FOUND, notFound.getStatusCode(), "статус 404");
                    eq("USER_NOT_FOUND", call(notFound.getBody(), "getCode"), "код 404");
                    ok(String.valueOf(call(notFound.getBody(), "getMessage")).contains("7"),
                        "сообщение 404 должно содержать id");
                    ResponseEntity<?> duplicate = (ResponseEntity<?>) call(handler, "handleDuplicate",
                        construct(Solution.DuplicateEmailException.class, "anna@example.com"));
                    eq(HttpStatus.CONFLICT, duplicate.getStatusCode(), "статус 409");
                    eq("EMAIL_EXISTS", call(duplicate.getBody(), "getCode"), "код 409");
                    Method controllerCreate = method(Solution.UserController.class, "create", Solution.UserDto.class);
                    BeanPropertyBindingResult binding = new BeanPropertyBindingResult(
                        new Solution.UserDto(), "userDto");
                    binding.addError(new FieldError("userDto", "name", "не должно быть пустым"));
                    MethodArgumentNotValidException validationError = new MethodArgumentNotValidException(
                        new MethodParameter(controllerCreate, 0), binding);
                    ResponseEntity<?> validation = (ResponseEntity<?>) call(handler, "handleValidation",
                        validationError);
                    eq(HttpStatus.BAD_REQUEST, validation.getStatusCode(), "статус 400");
                    eq("VALIDATION_ERROR", call(validation.getBody(), "getCode"), "код 400");
                    String message = String.valueOf(call(validation.getBody(), "getMessage"));
                    ok(message.contains("name") && message.contains("не должно быть пустым"),
                        "сообщение 400 должно содержать поле и текст: " + message);
                });

                return s.result();
                """,
            "UserDto проверяет имя и email",
            "UserMapper копирует id, name и email",
            "UserService.create сохраняет active=true и возвращает DTO с id",
            "create для существующего email бросает DuplicateEmailException без save",
            "getById возвращает DTO или бросает UserNotFoundException",
            "list возвращает DTO всех пользователей",
            "delete удаляет найденного и не вызывает delete для отсутствующего",
            "UserController: маппинги, @Valid @RequestBody и @PathVariable",
            "Контроллер проходит цепочку Controller → Service → Repository",
            "GlobalExceptionHandler возвращает 404, 409 и 400 с кодами"));
    }

    private static void orderApi(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-final-order-api", SpringTasks.BLOCK_FINAL,
            "Мини-проект: оформление заказа", "hard",
            """
                Соберите сценарий оформления заказа: валидация запроса, расчёт суммы, сохранение, событие и обработка ошибок.

                **Что дано:** `OrderItemRequest` (`product`, `quantity`), `CreateOrderRequest` (`customerEmail`, `items`), `Order` (`id`, `customerEmail`, `items`, `total`), запись `OrderEvent(Long orderId, String customerEmail, long total)`, `OrderRepository`, `OrderNotFoundException`, `ErrorResponse` и заготовки `OrderService`, `OrderController`, `GlobalExceptionHandler`.

                **Что нужно сделать:**
                1. В `OrderItemRequest` поставьте `@NotBlank` на `product` и `@Positive` на `quantity`; в `CreateOrderRequest` — `@NotBlank @Email` на `customerEmail` и `@NotEmpty @Valid` на `items`.
                2. `OrderService` (`@Service`):
                   - `@Transactional create(CreateOrderRequest)`: если `request == null`, `items` пуст или `quantity <= 0` — бросьте `IllegalArgumentException` до `save`; посчитайте `total = сумма(quantity * 100L)` по товарам, соберите список названий товаров, сохраните `Order` через `save` и опубликуйте `OrderEvent(saved.id, saved.customerEmail, saved.total)` через `ApplicationEventPublisher`;
                   - `@Transactional(readOnly = true) getById(Long)`: верните заказ из `findById` или бросьте `OrderNotFoundException(id)`.
                3. `OrderController` (`@RestController`, `@RequestMapping("/api/orders")`):
                   - `@PostMapping create(CreateOrderRequest)` с `@Valid @RequestBody`: верните `201 Created`, `Location: /api/orders/<id>` и тело `Order`;
                   - `@GetMapping("/{id}") get(Long id)` с `@PathVariable`: верните `Order`.
                4. `GlobalExceptionHandler` (`@RestControllerAdvice`):
                   - `OrderNotFoundException` → `404` с `ErrorResponse("ORDER_NOT_FOUND", message)`;
                   - `IllegalArgumentException` → `400` с `ErrorResponse("BAD_REQUEST", message)`;
                   - `MethodArgumentNotValidException` → `400` с `ErrorResponse("VALIDATION_ERROR", "<field>: <message>")` или `"Ошибка валидации"`.

                **Что проверит проверка:**
                1. Валидация `CreateOrderRequest`: корректный проходит; пустые `items`, плохой email, пустой `product` и `quantity <= 0` отклоняются.
                2. `OrderService` — `@Service`, `create` — `@Transactional`, зависимости внедрены через конструктор.
                3. `create` считает `total` (book×2 + pen×3 = 500), сохраняет заказ и возвращает его.
                4. `create` публикует `OrderEvent` с id, email и total сохранённого заказа.
                5. `create` с пустым списком или `quantity <= 0` бросает `IllegalArgumentException` без `save` и события.
                6. `getById` возвращает заказ или бросает `OrderNotFoundException`; метод `@Transactional(readOnly = true)`.
                7. `OrderController`: маппинги, `@Valid @RequestBody`, `@PathVariable`; `create` возвращает `201` и `Location`, `get` возвращает заказ.
                8. `GlobalExceptionHandler` возвращает `404 ORDER_NOT_FOUND`, `400 BAD_REQUEST` и `400 VALIDATION_ERROR`.

                **Пример:** `POST /api/orders` с `customerEmail="anna@example.com"`, товарами `book×2` и `pen×3` → `201 Created`, `Location: /api/orders/5`, `total = 500`, опубликовано `OrderEvent(5, "anna@example.com", 500)`.
                """,
            """
                public class Solution {
                    public static class OrderItemRequest {
                        private String product;
                        private int quantity;

                        public OrderItemRequest() {
                        }

                        public OrderItemRequest(String product, int quantity) {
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

                    public static class CreateOrderRequest {
                        private String customerEmail;
                        private List<OrderItemRequest> items = new ArrayList<>();

                        public CreateOrderRequest() {
                        }

                        public CreateOrderRequest(String customerEmail, List<OrderItemRequest> items) {
                            this.customerEmail = customerEmail;
                            this.items = items;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<OrderItemRequest> getItems() {
                            return items;
                        }

                        public void setItems(List<OrderItemRequest> items) {
                            this.items = items;
                        }
                    }

                    public static class Order {
                        private Long id;
                        private String customerEmail;
                        private List<String> items = new ArrayList<>();
                        private long total;

                        public Order() {
                        }

                        public Order(Long id, String customerEmail, List<String> items, long total) {
                            this.id = id;
                            this.customerEmail = customerEmail;
                            this.items = items;
                            this.total = total;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<String> getItems() {
                            return items;
                        }

                        public void setItems(List<String> items) {
                            this.items = items;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }

                    public record OrderEvent(Long orderId, String customerEmail, long total) {
                    }

                    public static class OrderNotFoundException extends RuntimeException {
                        private final Long orderId;

                        public OrderNotFoundException(Long orderId) {
                            super("Заказ не найден: " + orderId);
                            this.orderId = orderId;
                        }

                        public Long getOrderId() {
                            return orderId;
                        }
                    }

                    public static class ErrorResponse {
                        private String code;
                        private String message;

                        public ErrorResponse() {
                        }

                        public ErrorResponse(String code, String message) {
                            this.code = code;
                            this.message = message;
                        }

                        public String getCode() {
                            return code;
                        }

                        public void setCode(String code) {
                            this.code = code;
                        }

                        public String getMessage() {
                            return message;
                        }

                        public void setMessage(String message) {
                            this.message = message;
                        }
                    }

                    public interface OrderRepository extends JpaRepository<Order, Long> {
                    }

                    public static class OrderService {
                        private final OrderRepository repository;
                        private final ApplicationEventPublisher publisher;

                        public OrderService(OrderRepository repository, ApplicationEventPublisher publisher) {
                            this.repository = repository;
                            this.publisher = publisher;
                        }

                        public Order create(CreateOrderRequest request) {
                            return null;
                        }

                        public Order getById(Long id) {
                            return null;
                        }
                    }

                    public static class OrderController {
                        private final OrderService orderService;

                        public OrderController(OrderService orderService) {
                            this.orderService = orderService;
                        }

                        public ResponseEntity<Order> create(CreateOrderRequest request) {
                            return null;
                        }

                        public Order get(Long id) {
                            return null;
                        }
                    }

                    public static class GlobalExceptionHandler {
                        public ResponseEntity<ErrorResponse> handleNotFound(OrderNotFoundException error) {
                            return null;
                        }

                        public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException error) {
                            return null;
                        }

                        public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException error) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class OrderItemRequest {
                        @NotBlank
                        private String product;

                        @Positive
                        private int quantity;

                        public OrderItemRequest() {
                        }

                        public OrderItemRequest(String product, int quantity) {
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

                    public static class CreateOrderRequest {
                        @NotBlank
                        @Email
                        private String customerEmail;

                        @NotEmpty
                        @Valid
                        private List<OrderItemRequest> items = new ArrayList<>();

                        public CreateOrderRequest() {
                        }

                        public CreateOrderRequest(String customerEmail, List<OrderItemRequest> items) {
                            this.customerEmail = customerEmail;
                            this.items = items;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<OrderItemRequest> getItems() {
                            return items;
                        }

                        public void setItems(List<OrderItemRequest> items) {
                            this.items = items;
                        }
                    }

                    public static class Order {
                        private Long id;
                        private String customerEmail;
                        private List<String> items = new ArrayList<>();
                        private long total;

                        public Order() {
                        }

                        public Order(Long id, String customerEmail, List<String> items, long total) {
                            this.id = id;
                            this.customerEmail = customerEmail;
                            this.items = items;
                            this.total = total;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<String> getItems() {
                            return items;
                        }

                        public void setItems(List<String> items) {
                            this.items = items;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }

                    public record OrderEvent(Long orderId, String customerEmail, long total) {
                    }

                    public static class OrderNotFoundException extends RuntimeException {
                        private final Long orderId;

                        public OrderNotFoundException(Long orderId) {
                            super("Заказ не найден: " + orderId);
                            this.orderId = orderId;
                        }

                        public Long getOrderId() {
                            return orderId;
                        }
                    }

                    public static class ErrorResponse {
                        private String code;
                        private String message;

                        public ErrorResponse() {
                        }

                        public ErrorResponse(String code, String message) {
                            this.code = code;
                            this.message = message;
                        }

                        public String getCode() {
                            return code;
                        }

                        public void setCode(String code) {
                            this.code = code;
                        }

                        public String getMessage() {
                            return message;
                        }

                        public void setMessage(String message) {
                            this.message = message;
                        }
                    }

                    public interface OrderRepository extends JpaRepository<Order, Long> {
                    }

                    @Service
                    public static class OrderService {
                        private final OrderRepository repository;
                        private final ApplicationEventPublisher publisher;

                        public OrderService(OrderRepository repository, ApplicationEventPublisher publisher) {
                            this.repository = repository;
                            this.publisher = publisher;
                        }

                        @Transactional
                        public Order create(CreateOrderRequest request) {
                            if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
                                throw new IllegalArgumentException("Заказ не содержит товаров");
                            }
                            long total = 0L;
                            List<String> items = new ArrayList<>();
                            for (OrderItemRequest item : request.getItems()) {
                                if (item == null || item.getProduct() == null || item.getProduct().isBlank()
                                    || item.getQuantity() <= 0) {
                                    throw new IllegalArgumentException("Некорректный товар в заказе");
                                }
                                total += item.getQuantity() * 100L;
                                items.add(item.getProduct());
                            }
                            Order order = new Order();
                            order.setCustomerEmail(request.getCustomerEmail());
                            order.setItems(items);
                            order.setTotal(total);
                            Order saved = repository.save(order);
                            publisher.publishEvent(new OrderEvent(saved.getId(), saved.getCustomerEmail(),
                                saved.getTotal()));
                            return saved;
                        }

                        @Transactional(readOnly = true)
                        public Order getById(Long id) {
                            return repository.findById(id)
                                .orElseThrow(() -> new OrderNotFoundException(id));
                        }
                    }

                    @RestController
                    @RequestMapping("/api/orders")
                    public static class OrderController {
                        private final OrderService orderService;

                        public OrderController(OrderService orderService) {
                            this.orderService = orderService;
                        }

                        @PostMapping
                        public ResponseEntity<Order> create(@Valid @RequestBody CreateOrderRequest request) {
                            Order order = orderService.create(request);
                            return ResponseEntity.created(URI.create("/api/orders/" + order.getId())).body(order);
                        }

                        @GetMapping("/{id}")
                        public Order get(@PathVariable Long id) {
                            return orderService.getById(id);
                        }
                    }

                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(OrderNotFoundException.class)
                        public ResponseEntity<ErrorResponse> handleNotFound(OrderNotFoundException error) {
                            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(new ErrorResponse("ORDER_NOT_FOUND", error.getMessage()));
                        }

                        @ExceptionHandler(MethodArgumentNotValidException.class)
                        public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException error) {
                            FieldError fieldError = error.getBindingResult().getFieldError();
                            String message = fieldError == null
                                ? "Ошибка валидации"
                                : fieldError.getField() + ": " + fieldError.getDefaultMessage();
                            return ResponseEntity.badRequest()
                                .body(new ErrorResponse("VALIDATION_ERROR", message));
                        }

                        @ExceptionHandler(IllegalArgumentException.class)
                        public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException error) {
                            return ResponseEntity.badRequest()
                                .body(new ErrorResponse("BAD_REQUEST", error.getMessage()));
                        }
                    }
                }
                """,
            "валидация + расчёт + событие + Controller/Advice",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
                java.util.function.Supplier<Object> validRequest = () -> {
                    Object book = construct(Solution.OrderItemRequest.class, "book", 2);
                    Object pen = construct(Solution.OrderItemRequest.class, "pen", 3);
                    List<Object> items = new ArrayList<>(List.of(book, pen));
                    return construct(Solution.CreateOrderRequest.class, "anna@example.com", items);
                };

                s.check("Валидация CreateOrderRequest и вложенных товаров", () -> {
                    ok(validator.validate(validRequest.get()).isEmpty(), "корректный запрос должен проходить валидацию");
                    Object emptyItems = construct(Solution.CreateOrderRequest.class, "bad",
                        new ArrayList<>());
                    Set<String> paths = violationPaths(validator.validate(emptyItems));
                    ok(paths.contains("customerEmail"), "плохой email должен нарушать @Email: " + paths);
                    ok(paths.contains("items"), "пустой items должен нарушать @NotEmpty: " + paths);
                    Object badItem = construct(Solution.OrderItemRequest.class, "", 0);
                    Object withBadItem = construct(Solution.CreateOrderRequest.class, "anna@example.com",
                        new ArrayList<>(List.of(badItem)));
                    Set<String> itemPaths = violationPaths(validator.validate(withBadItem));
                    ok(itemPaths.contains("items[0].product"), "product должен проверяться через @Valid: " + itemPaths);
                    ok(itemPaths.contains("items[0].quantity"), "quantity должен быть @Positive: " + itemPaths);
                });

                s.check("OrderService — @Service, create — @Transactional, зависимости через конструктор", () -> {
                    ok(Solution.OrderService.class.isAnnotationPresent(Service.class),
                        "OrderService должен быть @Service");
                    ok(method(Solution.OrderService.class, "create", Solution.CreateOrderRequest.class)
                        .isAnnotationPresent(Transactional.class), "create должен быть @Transactional");
                    ok(isFinalField(Solution.OrderService.class, Solution.OrderRepository.class),
                        "нужно final-поле OrderRepository");
                    ok(isFinalField(Solution.OrderService.class, ApplicationEventPublisher.class),
                        "нужно final-поле ApplicationEventPublisher");
                });

                s.check("create считает total, сохраняет заказ и возвращает его", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            call(args[0], "setId", 5L);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    List<Object> events = new ArrayList<>();
                    ApplicationEventPublisher publisher = events::add;
                    Object service = construct(Solution.OrderService.class, repo, publisher);
                    Object order = call(service, "create", validRequest.get());
                    eq(1, saved.size(), "save должен быть вызван один раз");
                    eq(5L, call(order, "getId"), "id заказа");
                    eq("anna@example.com", call(order, "getCustomerEmail"), "email");
                    eq(500L, call(order, "getTotal"), "total = 2*100 + 3*100");
                    eq(List.of("book", "pen"), call(order, "getItems"), "названия товаров");
                });

                s.check("create публикует OrderEvent с данными сохранённого заказа", () -> {
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        call(args[0], "setId", 5L);
                        return args[0];
                    });
                    List<Object> events = new ArrayList<>();
                    ApplicationEventPublisher publisher = events::add;
                    Object service = construct(Solution.OrderService.class, repo, publisher);
                    call(service, "create", validRequest.get());
                    eq(1, events.size(), "должно быть опубликовано одно событие");
                    Object event = events.get(0);
                    ok(event instanceof Solution.OrderEvent, "событие должно быть OrderEvent");
                    Solution.OrderEvent orderEvent = (Solution.OrderEvent) event;
                    eq(5L, orderEvent.orderId(), "orderId");
                    eq("anna@example.com", orderEvent.customerEmail(), "customerEmail");
                    eq(500L, orderEvent.total(), "total");
                });

                s.check("create отклоняет пустые товары и quantity <= 0 без save", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        saved.add(args[0]);
                        return args[0];
                    });
                    List<Object> events = new ArrayList<>();
                    Object service = construct(Solution.OrderService.class, repo,
                        (ApplicationEventPublisher) events::add);
                    Object empty = construct(Solution.CreateOrderRequest.class, "anna@example.com",
                        new ArrayList<>());
                    expectThrows(IllegalArgumentException.class,
                        () -> call(service, "create", empty), "пустой список товаров");
                    Object badItem = construct(Solution.OrderItemRequest.class, "book", 0);
                    Object withBadItem = construct(Solution.CreateOrderRequest.class, "anna@example.com",
                        new ArrayList<>(List.of(badItem)));
                    expectThrows(IllegalArgumentException.class,
                        () -> call(service, "create", withBadItem), "quantity = 0");
                    ok(saved.isEmpty(), "save не должен вызываться при ошибке");
                    ok(events.isEmpty(), "событие не должно публиковаться при ошибке");
                });

                s.check("getById возвращает заказ или бросает OrderNotFoundException", () -> {
                    ok(method(Solution.OrderService.class, "getById", Long.class)
                        .getAnnotation(Transactional.class) != null
                        && method(Solution.OrderService.class, "getById", Long.class)
                            .getAnnotation(Transactional.class).readOnly(),
                        "getById должен быть @Transactional(readOnly = true)");
                    Object order = construct(Solution.Order.class, 5L, "anna@example.com",
                        List.of("book"), 100L);
                    Solution.OrderRepository found = proxy(Solution.OrderRepository.class, (p, called, args) ->
                        called.getName().equals("findById") ? Optional.of(order) : null);
                    Object service = construct(Solution.OrderService.class, found,
                        (ApplicationEventPublisher) event -> { });
                    eq(order, call(service, "getById", 5L), "getById(5)");
                    Solution.OrderRepository missing = proxy(Solution.OrderRepository.class, (p, called, args) ->
                        Optional.empty());
                    Object missingService = construct(Solution.OrderService.class, missing,
                        (ApplicationEventPublisher) event -> { });
                    Solution.OrderNotFoundException error = expectThrows(Solution.OrderNotFoundException.class,
                        () -> call(missingService, "getById", 99L), "ожидалось OrderNotFoundException");
                    eq(99L, call(error, "getOrderId"), "orderId в исключении");
                });

                s.check("OrderController: маппинги, валидация и ответы", () -> {
                    ok(Solution.OrderController.class.isAnnotationPresent(RestController.class),
                        "OrderController должен быть @RestController");
                    RequestMapping root = Solution.OrderController.class.getAnnotation(RequestMapping.class);
                    ok(root != null && Arrays.asList(root.value()).contains("/api/orders"),
                        "нужен @RequestMapping(\\"/api/orders\\")");
                    Method create = method(Solution.OrderController.class, "create",
                        Solution.CreateOrderRequest.class);
                    ok(create.isAnnotationPresent(PostMapping.class), "create должен быть @PostMapping");
                    ok(create.getParameters()[0].isAnnotationPresent(Valid.class), "create: @Valid");
                    ok(create.getParameters()[0].isAnnotationPresent(RequestBody.class), "create: @RequestBody");
                    Method get = method(Solution.OrderController.class, "get", Long.class);
                    GetMapping getMapping = get.getAnnotation(GetMapping.class);
                    ok(getMapping != null && Arrays.equals(getMapping.value(), new String[] {"/{id}"}),
                        "get должен быть @GetMapping(\\"/{id}\\")");
                    ok(get.getParameters()[0].isAnnotationPresent(PathVariable.class), "get: @PathVariable");
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        if (called.getName().equals("save")) {
                            call(args[0], "setId", 5L);
                            return args[0];
                        }
                        if (called.getName().equals("findById")) {
                            if (Long.valueOf(5L).equals(args[0])) {
                                return Optional.of(construct(Solution.Order.class, 5L, "anna@example.com",
                                    List.of("book"), 100L));
                            }
                            return Optional.empty();
                        }
                        return null;
                    });
                    Object service = construct(Solution.OrderService.class, repo,
                        (ApplicationEventPublisher) event -> { });
                    Object controller = construct(Solution.OrderController.class, service);
                    ResponseEntity<?> created = (ResponseEntity<?>) call(controller, "create",
                        validRequest.get());
                    eq(HttpStatus.CREATED, created.getStatusCode(), "статус создания");
                    eq(URI.create("/api/orders/5"), created.getHeaders().getLocation(), "Location");
                    eq(500L, call(created.getBody(), "getTotal"), "total в теле ответа");
                    eq(100L, call(call(controller, "get", 5L), "getTotal"), "get(5)");
                });

                s.check("GlobalExceptionHandler: 404, 400 BAD_REQUEST и 400 VALIDATION_ERROR", () -> {
                    ok(Solution.GlobalExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class),
                        "нужен @RestControllerAdvice");
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    ResponseEntity<?> notFound = (ResponseEntity<?>) call(handler, "handleNotFound",
                        construct(Solution.OrderNotFoundException.class, 9L));
                    eq(HttpStatus.NOT_FOUND, notFound.getStatusCode(), "статус 404");
                    eq("ORDER_NOT_FOUND", call(notFound.getBody(), "getCode"), "код 404");
                    ok(String.valueOf(call(notFound.getBody(), "getMessage")).contains("9"),
                        "сообщение 404 должно содержать id");
                    ResponseEntity<?> badRequest = (ResponseEntity<?>) call(handler, "handleIllegalArgument",
                        new IllegalArgumentException("Заказ не содержит товаров"));
                    eq(HttpStatus.BAD_REQUEST, badRequest.getStatusCode(), "статус 400");
                    eq("BAD_REQUEST", call(badRequest.getBody(), "getCode"), "код 400");
                    Method controllerCreate = method(Solution.OrderController.class, "create",
                        Solution.CreateOrderRequest.class);
                    BeanPropertyBindingResult binding = new BeanPropertyBindingResult(
                        new Solution.CreateOrderRequest(), "request");
                    binding.addError(new FieldError("request", "customerEmail", "некорректный email"));
                    MethodArgumentNotValidException validationError = new MethodArgumentNotValidException(
                        new MethodParameter(controllerCreate, 0), binding);
                    ResponseEntity<?> validation = (ResponseEntity<?>) call(handler, "handleValidation",
                        validationError);
                    eq(HttpStatus.BAD_REQUEST, validation.getStatusCode(), "статус валидации");
                    eq("VALIDATION_ERROR", call(validation.getBody(), "getCode"), "код валидации");
                    String message = String.valueOf(call(validation.getBody(), "getMessage"));
                    ok(message.contains("customerEmail") && message.contains("некорректный email"),
                        "сообщение должно содержать поле и текст: " + message);
                });

                return s.result();
                """,
            "Валидация CreateOrderRequest и вложенных товаров",
            "OrderService — @Service, create — @Transactional, зависимости через конструктор",
            "create считает total, сохраняет заказ и возвращает его",
            "create публикует OrderEvent с данными сохранённого заказа",
            "create отклоняет пустые товары и quantity <= 0 без save",
            "getById возвращает заказ или бросает OrderNotFoundException",
            "OrderController: маппинги, валидация и ответы",
            "GlobalExceptionHandler: 404, 400 BAD_REQUEST и 400 VALIDATION_ERROR"));
    }

    private static void notificationPipeline(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-final-notification-pipeline", SpringTasks.BLOCK_FINAL,
            "Мини-проект: уведомления после регистрации", "hard",
            """
                Соберите сценарий «регистрация → событие → асинхронное уведомление» с настройками из `application.properties`.

                **Что дано:** `NotificationProperties` (`enabled`, `from`), пустой `AppConfig`, запись `UserRegisteredEvent(Long userId, String email)`, `UserService` с внедрённым `ApplicationEventPublisher`, `EmailSender` (уже реализован: складывает `"<from>-><to>@<thread>"` в `messages`) и заготовка `NotificationListener`.

                **Что нужно сделать:**
                1. Пометьте `NotificationProperties` как `@ConfigurationProperties(prefix = "notify")`.
                2. Пометьте `AppConfig` как `@Configuration`, добавьте `@EnableAsync` и `@EnableConfigurationProperties(NotificationProperties.class)`.
                3. Пометьте `UserService` как `@Service`; `register(String email)` проверяет, что email не пустой и содержит `@` (иначе `IllegalArgumentException`), получает новый id через `ids.incrementAndGet()`, публикует `UserRegisteredEvent(id, email)` и возвращает id.
                4. Пометьте `NotificationListener` как `@Component`; `onUserRegistered(UserRegisteredEvent event)` пометьте `@Async` и `@EventListener`: если `properties.isEnabled()`, вызовите `emailSender.send(properties.getFrom(), event.email())`.

                **Что проверит проверка:**
                1. `NotificationProperties` помечен `@ConfigurationProperties(prefix = "notify")`; `Binder` привязывает `notify.from` и `notify.enabled`.
                2. `AppConfig` помечен `@Configuration`, `@EnableAsync`, `@EnableConfigurationProperties(NotificationProperties.class)`.
                3. `UserService` — `@Service` с внедрённым `ApplicationEventPublisher`; `NotificationListener` — `@Component`, метод `onUserRegistered` помечен `@Async` и `@EventListener`.
                4. В Spring-контексте с `notify.from=shop@example.com`: `register("a@b.ru")` возвращает `1`, а слушатель асинхронно отправляет письмо `shop@example.com->a@b.ru@<поток>` в отдельном потоке.
                5. При `notify.enabled=false` слушатель не вызывает `EmailSender`, а при `true` вызывает.

                **Пример:** при `notify.from=shop@example.com` и `notify.enabled=true` регистрация `a@b.ru` добавляет в `EmailSender.messages()` строку вида `shop@example.com->a@b.ru@SimpleAsyncTaskExecutor-1`.
                """,
            """
                public class Solution {
                    public static class NotificationProperties {
                        private boolean enabled = true;
                        private String from = "noreply@shop.ru";

                        public boolean isEnabled() {
                            return enabled;
                        }

                        public void setEnabled(boolean enabled) {
                            this.enabled = enabled;
                        }

                        public String getFrom() {
                            return from;
                        }

                        public void setFrom(String from) {
                            this.from = from;
                        }
                    }

                    public record UserRegisteredEvent(Long userId, String email) {
                    }

                    public static class AppConfig {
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

                    public static class EmailSender {
                        private final List<String> messages = new CopyOnWriteArrayList<>();

                        public void send(String from, String to) {
                            messages.add(from + "->" + to + "@" + Thread.currentThread().getName());
                        }

                        public List<String> messages() {
                            return new ArrayList<>(messages);
                        }
                    }

                    public static class NotificationListener {
                        private final NotificationProperties properties;
                        private final EmailSender emailSender;

                        public NotificationListener(NotificationProperties properties, EmailSender emailSender) {
                            this.properties = properties;
                            this.emailSender = emailSender;
                        }

                        public void onUserRegistered(UserRegisteredEvent event) {
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @ConfigurationProperties(prefix = "notify")
                    public static class NotificationProperties {
                        private boolean enabled = true;
                        private String from = "noreply@shop.ru";

                        public boolean isEnabled() {
                            return enabled;
                        }

                        public void setEnabled(boolean enabled) {
                            this.enabled = enabled;
                        }

                        public String getFrom() {
                            return from;
                        }

                        public void setFrom(String from) {
                            this.from = from;
                        }
                    }

                    public record UserRegisteredEvent(Long userId, String email) {
                    }

                    @Configuration
                    @EnableAsync
                    @EnableConfigurationProperties(NotificationProperties.class)
                    public static class AppConfig {
                    }

                    @Service
                    public static class UserService {
                        private final ApplicationEventPublisher publisher;
                        private final AtomicLong ids = new AtomicLong();

                        public UserService(ApplicationEventPublisher publisher) {
                            this.publisher = publisher;
                        }

                        public long register(String email) {
                            if (email == null || email.isBlank() || !email.contains("@")) {
                                throw new IllegalArgumentException("Некорректный email: " + email);
                            }
                            long id = ids.incrementAndGet();
                            publisher.publishEvent(new UserRegisteredEvent(id, email));
                            return id;
                        }
                    }

                    @Component
                    public static class EmailSender {
                        private final List<String> messages = new CopyOnWriteArrayList<>();

                        public void send(String from, String to) {
                            messages.add(from + "->" + to + "@" + Thread.currentThread().getName());
                        }

                        public List<String> messages() {
                            return new ArrayList<>(messages);
                        }
                    }

                    @Component
                    public static class NotificationListener {
                        private final NotificationProperties properties;
                        private final EmailSender emailSender;

                        public NotificationListener(NotificationProperties properties, EmailSender emailSender) {
                            this.properties = properties;
                            this.emailSender = emailSender;
                        }

                        @Async
                        @EventListener
                        public void onUserRegistered(UserRegisteredEvent event) {
                            if (properties.isEnabled()) {
                                emailSender.send(properties.getFrom(), event.email());
                            }
                        }
                    }
                }
                """,
            "свойства + событие + @Async @EventListener",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("NotificationProperties помечен @ConfigurationProperties и связывается Binder", () -> {
                    ConfigurationProperties annotation =
                        Solution.NotificationProperties.class.getAnnotation(ConfigurationProperties.class);
                    ok(annotation != null && "notify".equals(annotation.prefix()),
                        "нужна @ConfigurationProperties(prefix = \\"notify\\")");
                    StandardEnvironment environment = new StandardEnvironment();
                    environment.getPropertySources().addFirst(new MapPropertySource("test", Map.of(
                        "notify.from", "shop@example.com",
                        "notify.enabled", "false")));
                    Solution.NotificationProperties properties = Binder.get(environment)
                        .bind("notify", Solution.NotificationProperties.class)
                        .orElse(null);
                    notNull(properties, "Binder не смог связать свойства notify");
                    eq("shop@example.com", properties.getFrom(), "notify.from");
                    eq(false, properties.isEnabled(), "notify.enabled");
                });

                s.check("AppConfig включает свойства и асинхронность", () -> {
                    ok(Solution.AppConfig.class.isAnnotationPresent(Configuration.class),
                        "AppConfig должен быть @Configuration");
                    ok(Solution.AppConfig.class.isAnnotationPresent(EnableAsync.class),
                        "AppConfig должен быть @EnableAsync");
                    EnableConfigurationProperties enable =
                        Solution.AppConfig.class.getAnnotation(EnableConfigurationProperties.class);
                    ok(enable != null && Arrays.asList(enable.value()).contains(Solution.NotificationProperties.class),
                        "нужна @EnableConfigurationProperties(NotificationProperties.class)");
                });

                s.check("Аннотации сервиса и асинхронного слушателя", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(isFinalField(Solution.UserService.class, ApplicationEventPublisher.class),
                        "нужно final-поле ApplicationEventPublisher");
                    ok(Solution.NotificationListener.class.isAnnotationPresent(Component.class),
                        "NotificationListener должен быть @Component");
                    Method method = method(Solution.NotificationListener.class, "onUserRegistered",
                        Solution.UserRegisteredEvent.class);
                    ok(method.isAnnotationPresent(Async.class), "onUserRegistered должен быть @Async");
                    ok(method.isAnnotationPresent(EventListener.class), "onUserRegistered должен быть @EventListener");
                });

                s.check("В контексте событие доставляется асинхронно и письмо отправляется", () -> {
                    try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
                        ctx.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", Map.of(
                            "notify.from", "shop@example.com",
                            "notify.enabled", "true")));
                        ctx.register(Solution.AppConfig.class, Solution.UserService.class,
                            Solution.EmailSender.class, Solution.NotificationListener.class);
                        ctx.refresh();
                        Object service = ctx.getBean(Solution.UserService.class);
                        Object sender = ctx.getBean(Solution.EmailSender.class);
                        long id = (Long) call(service, "register", "a@b.ru");
                        eq(1L, id, "id регистрации");
                        List<?> messages = List.of();
                        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(4);
                        while (System.nanoTime() < deadline) {
                            messages = (List<?>) call(sender, "messages");
                            if (!messages.isEmpty()) {
                                break;
                            }
                            Thread.sleep(25L);
                        }
                        eq(1, messages.size(), "должно отправиться одно письмо");
                        String message = String.valueOf(messages.get(0));
                        ok(message.startsWith("shop@example.com->a@b.ru@"),
                            "ожидался формат shop@example.com->a@b.ru@<thread>: " + message);
                        String thread = message.substring(message.lastIndexOf('@') + 1);
                        ok(!thread.equals(Thread.currentThread().getName()),
                            "слушатель должен выполняться асинхронно, а не в потоке " + thread);
                    }
                });

                s.check("Флаг notify.enabled управляет отправкой письма", () -> {
                    Solution.NotificationProperties disabled = new Solution.NotificationProperties();
                    disabled.setEnabled(false);
                    disabled.setFrom("shop@example.com");
                    Object quietSender = construct(Solution.EmailSender.class);
                    Object quietListener = construct(Solution.NotificationListener.class, disabled, quietSender);
                    call(quietListener, "onUserRegistered",
                        construct(Solution.UserRegisteredEvent.class, 1L, "a@b.ru"));
                    ok(((List<?>) call(quietSender, "messages")).isEmpty(),
                        "при enabled=false письмо не должно отправляться");
                    Solution.NotificationProperties enabled = new Solution.NotificationProperties();
                    enabled.setEnabled(true);
                    enabled.setFrom("shop@example.com");
                    Object sender = construct(Solution.EmailSender.class);
                    Object listener = construct(Solution.NotificationListener.class, enabled, sender);
                    call(listener, "onUserRegistered",
                        construct(Solution.UserRegisteredEvent.class, 1L, "a@b.ru"));
                    List<?> messages = (List<?>) call(sender, "messages");
                    eq(1, messages.size(), "при enabled=true письмо должно отправиться");
                    ok(String.valueOf(messages.get(0)).startsWith("shop@example.com->a@b.ru@"),
                        "формат письма: " + messages.get(0));
                });

                return s.result();
                """,
            "NotificationProperties помечен @ConfigurationProperties и связывается Binder",
            "AppConfig включает свойства и асинхронность",
            "Аннотации сервиса и асинхронного слушателя",
            "В контексте событие доставляется асинхронно и письмо отправляется",
            "Флаг notify.enabled управляет отправкой письма"));
    }
}
