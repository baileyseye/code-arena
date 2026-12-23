package io.codearena.web;

import java.util.List;

/** Блок «Ошибки и HTTP»: доменные исключения, @RestControllerAdvice и единый ErrorResponse. */
final class SpringErrorTasks {

    private SpringErrorTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        notFound(specs);
        validation(specs);
        domainExceptions(specs);
    }

    private static void notFound(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-errors-not-found", SpringTasks.BLOCK_ERRORS,
            "Обработка 404 и единый ErrorResponse", "middle",
            """
                Реализуйте сценарий «пользователь не найден»: сервис бросает доменное исключение, а глобальный обработчик превращает его в 404 с телом `ErrorResponse`.

                **Что дано:** классы `ErrorResponse` (`code`, `message`), `User`, исключение `UserNotFoundException` с полем `userId`, `UserRepository`, заготовки `UserService`, `UserController` и `GlobalExceptionHandler`.

                **Что нужно сделать:**
                1. Пометьте `UserService` как `@Service`; `getUser(Long id)` возвращает пользователя из `findById` или бросает `new UserNotFoundException(id)`.
                2. Пометьте `UserController` как `@RestController`; `getUser(Long id)` — `@GetMapping("/users/{id}")` и `@PathVariable`, возвращает `userService.getUser(id)`.
                3. Пометьте `GlobalExceptionHandler` как `@RestControllerAdvice`.
                4. `handleNotFound`: `@ExceptionHandler(UserNotFoundException.class)`, ответ `404` с `new ErrorResponse("USER_NOT_FOUND", error.getMessage())`.
                5. `handleOther`: `@ExceptionHandler(Exception.class)`, ответ `500` с `new ErrorResponse("INTERNAL_ERROR", "Внутренняя ошибка сервера")` — без утечки деталей исключения.

                **Что проверит проверка:**
                1. `UserService` и `UserController` помечены нужными аннотациями и делегируют вызов.
                2. `getUser` для отсутствующего id бросает `UserNotFoundException` с `userId=7` и сообщением с id.
                3. `UserController.getUser` возвращает пользователя из сервиса, маппинг и `@PathVariable` на месте.
                4. `GlobalExceptionHandler` — `@RestControllerAdvice`, `handleNotFound` — `@ExceptionHandler(UserNotFoundException.class)`.
                5. `handleNotFound` возвращает `404` и тело `ErrorResponse` с кодом `USER_NOT_FOUND` и id в сообщении.
                6. `handleOther` возвращает `500`, код `INTERNAL_ERROR` и не раскрывает текст исходного исключения.

                **Пример:** запрос пользователя `7`, которого нет в репозитории → `404` и тело `{"code":"USER_NOT_FOUND","message":"Пользователь не найден: 7"}`.
                """,
            """
                public class Solution {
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

                    public interface UserRepository extends JpaRepository<User, Long> {
                    }

                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public User getUser(Long id) {
                            return null;
                        }
                    }

                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        public User getUser(Long id) {
                            return null;
                        }
                    }

                    public static class GlobalExceptionHandler {
                        public ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException error) {
                            return null;
                        }

                        public ResponseEntity<ErrorResponse> handleOther(Exception error) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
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

                    public interface UserRepository extends JpaRepository<User, Long> {
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public User getUser(Long id) {
                            return repository.findById(id)
                                .orElseThrow(() -> new UserNotFoundException(id));
                        }
                    }

                    @RestController
                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }

                        @GetMapping("/users/{id}")
                        public User getUser(@PathVariable Long id) {
                            return userService.getUser(id);
                        }
                    }

                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(UserNotFoundException.class)
                        public ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException error) {
                            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(new ErrorResponse("USER_NOT_FOUND", error.getMessage()));
                        }

                        @ExceptionHandler(Exception.class)
                        public ResponseEntity<ErrorResponse> handleOther(Exception error) {
                            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(new ErrorResponse("INTERNAL_ERROR", "Внутренняя ошибка сервера"));
                        }
                    }
                }
                """,
            "доменное исключение → @RestControllerAdvice → ErrorResponse",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("UserService возвращает пользователя из репозитория", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(isFinalField(Solution.UserService.class, Solution.UserRepository.class),
                        "нужно final-поле UserRepository");
                    Object anna = construct(Solution.User.class, 7L, "Анна", "anna@example.com");
                    List<String> calls = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        calls.add(called.getName() + ":" + args[0]);
                        return Optional.of(anna);
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    Object result = call(service, "getUser", 7L);
                    eq(anna, result, "getUser(7)");
                    eq(List.of("findById:7"), calls, "вызов репозитория");
                });

                s.check("getUser для отсутствующего id бросает UserNotFoundException", () -> {
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        Optional.empty());
                    Object service = construct(Solution.UserService.class, repo);
                    Solution.UserNotFoundException error = expectThrows(Solution.UserNotFoundException.class,
                        () -> call(service, "getUser", 7L),
                        "ожидалось UserNotFoundException");
                    eq(7L, call(error, "getUserId"), "userId");
                    ok(error.getMessage() != null && error.getMessage().contains("7"),
                        "сообщение должно содержать id: " + error.getMessage());
                });

                s.check("UserController делегирует вызов сервису", () -> {
                    ok(Solution.UserController.class.isAnnotationPresent(RestController.class),
                        "UserController должен быть @RestController");
                    Method method = method(Solution.UserController.class, "getUser", Long.class);
                    GetMapping mapping = method.getAnnotation(GetMapping.class);
                    ok(mapping != null && Arrays.equals(mapping.value(), new String[] {"/users/{id}"}),
                        "нужен @GetMapping(\\"/users/{id}\\")");
                    ok(method.getParameters()[0].isAnnotationPresent(PathVariable.class),
                        "id должен быть @PathVariable");
                    Object anna = construct(Solution.User.class, 7L, "Анна", "anna@example.com");
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        Long.valueOf(7L).equals(args[0]) ? Optional.of(anna) : Optional.empty());
                    Object service = construct(Solution.UserService.class, repo);
                    Object controller = construct(Solution.UserController.class, service);
                    eq(anna, call(controller, "getUser", 7L), "getUser(7)");
                    expectThrows(Solution.UserNotFoundException.class,
                        () -> call(controller, "getUser", 99L), "getUser(99) должен пробросить исключение");
                });

                s.check("GlobalExceptionHandler — @RestControllerAdvice с @ExceptionHandler", () -> {
                    ok(Solution.GlobalExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class),
                        "нужен @RestControllerAdvice");
                    Method method = method(Solution.GlobalExceptionHandler.class, "handleNotFound",
                        Solution.UserNotFoundException.class);
                    ExceptionHandler handler = method.getAnnotation(ExceptionHandler.class);
                    ok(handler != null && Arrays.asList(handler.value()).contains(Solution.UserNotFoundException.class),
                        "handleNotFound должен быть @ExceptionHandler(UserNotFoundException.class)");
                    eq(ResponseEntity.class, method.getReturnType(), "возвращаемый тип");
                    Method other = method(Solution.GlobalExceptionHandler.class, "handleOther", Exception.class);
                    ExceptionHandler otherHandler = other.getAnnotation(ExceptionHandler.class);
                    ok(otherHandler != null && Arrays.asList(otherHandler.value()).contains(Exception.class),
                        "handleOther должен быть @ExceptionHandler(Exception.class)");
                });

                s.check("handleNotFound возвращает 404 и ErrorResponse с USER_NOT_FOUND", () -> {
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    Object exception = construct(Solution.UserNotFoundException.class, 7L);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(handler, "handleNotFound", exception);
                    eq(HttpStatus.NOT_FOUND, response.getStatusCode(), "статус ответа");
                    notNull(response.getBody(), "тело ответа");
                    eq("USER_NOT_FOUND", call(response.getBody(), "getCode"), "код ошибки");
                    String message = String.valueOf(call(response.getBody(), "getMessage"));
                    ok(message.contains("7"), "сообщение должно содержать id: " + message);
                });

                s.check("handleOther возвращает 500 и не раскрывает детали исключения", () -> {
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(handler, "handleOther",
                        new IllegalStateException("secret: db password"));
                    eq(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode(), "статус ответа");
                    notNull(response.getBody(), "тело ответа");
                    eq("INTERNAL_ERROR", call(response.getBody(), "getCode"), "код ошибки");
                    String message = String.valueOf(call(response.getBody(), "getMessage"));
                    ok(!message.contains("secret") && !message.contains("password"),
                        "сообщение не должно раскрывать детали исключения: " + message);
                });

                return s.result();
                """,
            "UserService возвращает пользователя из репозитория",
            "getUser для отсутствующего id бросает UserNotFoundException",
            "UserController делегирует вызов сервису",
            "GlobalExceptionHandler — @RestControllerAdvice с @ExceptionHandler",
            "handleNotFound возвращает 404 и ErrorResponse с USER_NOT_FOUND",
            "handleOther возвращает 500 и не раскрывает детали исключения"));
    }

    private static void validation(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-errors-validation", SpringTasks.BLOCK_ERRORS,
            "Обработка ошибок валидации", "middle",
            """
                Настройте приём `@Valid`-DTO в контроллере и обработку ошибок валидации в глобальном advice.

                **Что дано:** DTO пользователя с `@NotBlank name` и `@Email @NotBlank email`, `ErrorResponse` (`code`, `message`), заготовки `UserController` и `GlobalExceptionHandler`.

                **Что нужно сделать:**
                1. Пометьте `UserController` как `@RestController` и `@RequestMapping("/users")`.
                2. `create(UserDto dto)` — `@PostMapping`, параметр с `@Valid` и `@RequestBody`; верните `201 Created` с переданным DTO.
                3. Пометьте `GlobalExceptionHandler` как `@RestControllerAdvice`.
                4. `handleValidation(MethodArgumentNotValidException error)` — `@ExceptionHandler(MethodArgumentNotValidException.class)`; возьмите первую ошибку поля и верните `400 Bad Request` с `ErrorResponse("VALIDATION_ERROR", "<field>: <message>")`; если ошибок полей нет — сообщение `"Ошибка валидации"`.
                5. `handleIllegalArgument(IllegalArgumentException error)` — `@ExceptionHandler(IllegalArgumentException.class)`; верните `400` с `ErrorResponse("BAD_REQUEST", error.getMessage())`.

                **Что проверит проверка:**
                1. `UserController`: `@RestController`, `@RequestMapping("/users")`, `create` с `@PostMapping`, `@Valid` и `@RequestBody`; вызов с валидным DTO возвращает `201` и DTO.
                2. `GlobalExceptionHandler` помечен `@RestControllerAdvice`, `handleValidation` — `@ExceptionHandler(MethodArgumentNotValidException.class)`.
                3. `handleValidation` с ошибкой поля `name` возвращает `400`, код `VALIDATION_ERROR`, сообщение содержит `name` и текст ошибки.
                4. `handleValidation` без ошибок полей возвращает `400` и непустое сообщение `"Ошибка валидации"`.
                5. `handleIllegalArgument` помечен `@ExceptionHandler(IllegalArgumentException.class)` и возвращает `400`, код `BAD_REQUEST`, сообщение исключения.

                **Пример:** ошибка `FieldError("userDto", "name", "не должно быть пустым")` → `400`, тело `{"code":"VALIDATION_ERROR","message":"name: не должно быть пустым"}`.
                """,
            """
                public class Solution {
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

                    public static class UserDto {
                        @NotBlank
                        private String name;

                        @NotBlank
                        @Email
                        private String email;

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

                    public static class UserController {
                        public ResponseEntity<UserDto> create(UserDto dto) {
                            return null;
                        }
                    }

                    public static class GlobalExceptionHandler {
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

                    public static class UserDto {
                        @NotBlank
                        private String name;

                        @NotBlank
                        @Email
                        private String email;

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

                    @RestController
                    @RequestMapping("/users")
                    public static class UserController {
                        @PostMapping
                        public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto dto) {
                            return ResponseEntity.status(HttpStatus.CREATED).body(dto);
                        }
                    }

                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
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
            "@Valid + MethodArgumentNotValidException → 400",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("UserController принимает @Valid @RequestBody и возвращает 201", () -> {
                    ok(Solution.UserController.class.isAnnotationPresent(RestController.class),
                        "UserController должен быть @RestController");
                    RequestMapping root = Solution.UserController.class.getAnnotation(RequestMapping.class);
                    ok(root != null && Arrays.asList(root.value()).contains("/users"),
                        "нужен @RequestMapping(\\"/users\\")");
                    Method method = method(Solution.UserController.class, "create", Solution.UserDto.class);
                    ok(method.isAnnotationPresent(PostMapping.class), "create должен быть @PostMapping");
                    ok(method.getParameters()[0].isAnnotationPresent(Valid.class),
                        "параметр DTO должен быть помечен @Valid");
                    ok(method.getParameters()[0].isAnnotationPresent(RequestBody.class),
                        "параметр DTO должен быть помечен @RequestBody");
                    Object controller = construct(Solution.UserController.class);
                    Object dto = construct(Solution.UserDto.class);
                    call(dto, "setName", "Анна");
                    call(dto, "setEmail", "anna@example.com");
                    ResponseEntity<?> response = (ResponseEntity<?>) call(controller, "create", dto);
                    eq(HttpStatus.CREATED, response.getStatusCode(), "статус ответа");
                    eq(dto, response.getBody(), "тело ответа");
                });

                s.check("GlobalExceptionHandler обрабатывает MethodArgumentNotValidException", () -> {
                    ok(Solution.GlobalExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class),
                        "нужен @RestControllerAdvice");
                    Method method = method(Solution.GlobalExceptionHandler.class, "handleValidation",
                        MethodArgumentNotValidException.class);
                    ExceptionHandler handler = method.getAnnotation(ExceptionHandler.class);
                    ok(handler != null
                            && Arrays.asList(handler.value()).contains(MethodArgumentNotValidException.class),
                        "handleValidation должен быть @ExceptionHandler(MethodArgumentNotValidException.class)");
                    eq(ResponseEntity.class, method.getReturnType(), "возвращаемый тип");
                });

                s.check("Ошибка поля name даёт 400, VALIDATION_ERROR и имя поля", () -> {
                    Method controllerMethod = method(Solution.UserController.class, "create",
                        Solution.UserDto.class);
                    BeanPropertyBindingResult binding = new BeanPropertyBindingResult(
                        new Solution.UserDto(), "userDto");
                    binding.addError(new FieldError("userDto", "name", "не должно быть пустым"));
                    MethodArgumentNotValidException exception = new MethodArgumentNotValidException(
                        new MethodParameter(controllerMethod, 0), binding);
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(handler, "handleValidation", exception);
                    eq(HttpStatus.BAD_REQUEST, response.getStatusCode(), "статус ответа");
                    notNull(response.getBody(), "тело ответа");
                    eq("VALIDATION_ERROR", call(response.getBody(), "getCode"), "код ошибки");
                    String message = String.valueOf(call(response.getBody(), "getMessage"));
                    ok(message.contains("name") && message.contains("не должно быть пустым"),
                        "сообщение должно содержать поле и текст ошибки: " + message);
                });

                s.check("Валидационная ошибка без FieldError возвращает запасное сообщение", () -> {
                    Method controllerMethod = method(Solution.UserController.class, "create",
                        Solution.UserDto.class);
                    BeanPropertyBindingResult binding = new BeanPropertyBindingResult(
                        new Solution.UserDto(), "userDto");
                    MethodArgumentNotValidException exception = new MethodArgumentNotValidException(
                        new MethodParameter(controllerMethod, 0), binding);
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(handler, "handleValidation", exception);
                    eq(HttpStatus.BAD_REQUEST, response.getStatusCode(), "статус ответа");
                    notNull(response.getBody(), "тело ответа");
                    eq("VALIDATION_ERROR", call(response.getBody(), "getCode"), "код ошибки");
                    ok(String.valueOf(call(response.getBody(), "getMessage")).contains("Ошибка валидации"),
                        "ожидалось запасное сообщение «Ошибка валидации»");
                });

                s.check("IllegalArgumentException превращается в 400 BAD_REQUEST", () -> {
                    Method method = method(Solution.GlobalExceptionHandler.class, "handleIllegalArgument",
                        IllegalArgumentException.class);
                    ExceptionHandler handler = method.getAnnotation(ExceptionHandler.class);
                    ok(handler != null
                            && Arrays.asList(handler.value()).contains(IllegalArgumentException.class),
                        "handleIllegalArgument должен быть @ExceptionHandler(IllegalArgumentException.class)");
                    Object advice = construct(Solution.GlobalExceptionHandler.class);
                    ResponseEntity<?> response = (ResponseEntity<?>) call(advice, "handleIllegalArgument",
                        new IllegalArgumentException("Некорректный запрос"));
                    eq(HttpStatus.BAD_REQUEST, response.getStatusCode(), "статус ответа");
                    eq("BAD_REQUEST", call(response.getBody(), "getCode"), "код ошибки");
                    eq("Некорректный запрос", call(response.getBody(), "getMessage"), "сообщение");
                });

                return s.result();
                """,
            "UserController принимает @Valid @RequestBody и возвращает 201",
            "GlobalExceptionHandler обрабатывает MethodArgumentNotValidException",
            "Ошибка поля name даёт 400, VALIDATION_ERROR и имя поля",
            "Валидационная ошибка без FieldError возвращает запасное сообщение",
            "IllegalArgumentException превращается в 400 BAD_REQUEST"));
    }

    private static void domainExceptions(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-errors-domain", SpringTasks.BLOCK_ERRORS,
            "Доменные исключения и @ResponseStatus", "middle",
            """
                Свяжите регистрацию пользователя с доменными исключениями и глобальным обработчиком ошибок.

                **Что дано:** `ErrorResponse`, `User`, `UserRepository` с методом `existsByEmail`, исключения `DuplicateEmailException` и `InvalidEmailException` (классы и сообщения уже есть), заготовки `UserService` и `GlobalExceptionHandler`.

                **Что нужно сделать:**
                1. Пометьте `DuplicateEmailException` аннотацией `@ResponseStatus(HttpStatus.CONFLICT)`, а `InvalidEmailException` — `@ResponseStatus(HttpStatus.BAD_REQUEST)`.
                2. Пометьте `UserService` как `@Service`; `register(String email)` с `@Transactional`:
                   - если `email` пустой или не содержит `@`, бросьте `InvalidEmailException`;
                   - если `repository.existsByEmail(email)` вернул `true`, бросьте `DuplicateEmailException`;
                   - иначе создайте `new User(null, email)` и верните `repository.save(user)`.
                3. Пометьте `GlobalExceptionHandler` как `@RestControllerAdvice`.
                4. `handleDuplicate`: `@ExceptionHandler(DuplicateEmailException.class)`, ответ `409 Conflict` с `ErrorResponse("EMAIL_EXISTS", error.getMessage())`.
                5. `handleUnexpected`: `@ExceptionHandler(Exception.class)`, ответ `500` с `ErrorResponse("INTERNAL_ERROR", "Внутренняя ошибка сервера")`.

                **Что проверит проверка:**
                1. Оба исключения наследуют `RuntimeException` и помечены нужными `@ResponseStatus`.
                2. `UserService` — `@Service`, `register` — `@Transactional`; валидный email сохраняется и возвращается.
                3. Существующий email даёт `DuplicateEmailException` без вызова `save`.
                4. Некорректный email (`bad-email`, пустая строка) даёт `InvalidEmailException` без вызова `save`.
                5. `GlobalExceptionHandler` возвращает `409 EMAIL_EXISTS` для дубликата и `500 INTERNAL_ERROR` без деталей исключения.

                **Пример:** `register("anna@example.com")` при `existsByEmail=false` сохраняет пользователя; повторный вызов при `existsByEmail=true` бросает `DuplicateEmailException`.
                """,
            """
                public class Solution {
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

                    public static class User {
                        private Long id;
                        private String email;

                        public User() {
                        }

                        public User(Long id, String email) {
                            this.id = id;
                            this.email = email;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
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

                    public static class InvalidEmailException extends RuntimeException {
                        private final String email;

                        public InvalidEmailException(String email) {
                            super("Некорректный email: " + email);
                            this.email = email;
                        }

                        public String getEmail() {
                            return email;
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        boolean existsByEmail(String email);
                    }

                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public User register(String email) {
                            return null;
                        }
                    }

                    public static class GlobalExceptionHandler {
                        public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateEmailException error) {
                            return null;
                        }

                        public ResponseEntity<ErrorResponse> handleUnexpected(Exception error) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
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

                    public static class User {
                        private Long id;
                        private String email;

                        public User() {
                        }

                        public User(Long id, String email) {
                            this.id = id;
                            this.email = email;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }
                    }

                    @ResponseStatus(HttpStatus.CONFLICT)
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

                    @ResponseStatus(HttpStatus.BAD_REQUEST)
                    public static class InvalidEmailException extends RuntimeException {
                        private final String email;

                        public InvalidEmailException(String email) {
                            super("Некорректный email: " + email);
                            this.email = email;
                        }

                        public String getEmail() {
                            return email;
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        boolean existsByEmail(String email);
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        @Transactional
                        public User register(String email) {
                            if (email == null || email.isBlank() || !email.contains("@")) {
                                throw new InvalidEmailException(String.valueOf(email));
                            }
                            if (repository.existsByEmail(email)) {
                                throw new DuplicateEmailException(email);
                            }
                            return repository.save(new User(null, email));
                        }
                    }

                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(DuplicateEmailException.class)
                        public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateEmailException error) {
                            return ResponseEntity.status(HttpStatus.CONFLICT)
                                .body(new ErrorResponse("EMAIL_EXISTS", error.getMessage()));
                        }

                        @ExceptionHandler(Exception.class)
                        public ResponseEntity<ErrorResponse> handleUnexpected(Exception error) {
                            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(new ErrorResponse("INTERNAL_ERROR", "Внутренняя ошибка сервера"));
                        }
                    }
                }
                """,
            "@ResponseStatus + доменные исключения",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("Исключения наследуют RuntimeException и помечены @ResponseStatus", () -> {
                    ok(RuntimeException.class.isAssignableFrom(Solution.DuplicateEmailException.class),
                        "DuplicateEmailException должен наследовать RuntimeException");
                    ResponseStatus duplicateStatus =
                        Solution.DuplicateEmailException.class.getAnnotation(ResponseStatus.class);
                    ok(duplicateStatus != null && duplicateStatus.value() == HttpStatus.CONFLICT,
                        "DuplicateEmailException должен быть @ResponseStatus(HttpStatus.CONFLICT)");
                    ok(RuntimeException.class.isAssignableFrom(Solution.InvalidEmailException.class),
                        "InvalidEmailException должен наследовать RuntimeException");
                    ResponseStatus invalidStatus =
                        Solution.InvalidEmailException.class.getAnnotation(ResponseStatus.class);
                    ok(invalidStatus != null && invalidStatus.value() == HttpStatus.BAD_REQUEST,
                        "InvalidEmailException должен быть @ResponseStatus(HttpStatus.BAD_REQUEST)");
                });

                s.check("UserService — @Service, register — @Transactional", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(method(Solution.UserService.class, "register", String.class)
                        .isAnnotationPresent(Transactional.class), "register должен быть @Transactional");
                    ok(isFinalField(Solution.UserService.class, Solution.UserRepository.class),
                        "нужно final-поле UserRepository");
                });

                s.check("Валидный email сохраняется", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("existsByEmail")) {
                            return false;
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            call(args[0], "setId", 1L);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    Object user = call(service, "register", "anna@example.com");
                    eq(1, saved.size(), "save должен быть вызван один раз");
                    eq("anna@example.com", call(user, "getEmail"), "email сохранённого пользователя");
                    eq(1L, call(user, "getId"), "id сохранённого пользователя");
                });

                s.check("Существующий email даёт DuplicateEmailException без save", () -> {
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
                    Object service = construct(Solution.UserService.class, repo);
                    Solution.DuplicateEmailException error = expectThrows(Solution.DuplicateEmailException.class,
                        () -> call(service, "register", "taken@example.com"),
                        "ожидалось DuplicateEmailException");
                    ok(error.getMessage() != null && error.getMessage().contains("taken@example.com"),
                        "сообщение должно содержать email: " + error.getMessage());
                    ok(saved.isEmpty(), "save не должен вызываться при дубликате");
                });

                s.check("Некорректный email даёт InvalidEmailException без save", () -> {
                    List<String> calls = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        calls.add(called.getName());
                        return false;
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    expectThrows(Solution.InvalidEmailException.class,
                        () -> call(service, "register", "bad-email"),
                        "bad-email должен отклоняться");
                    expectThrows(Solution.InvalidEmailException.class,
                        () -> call(service, "register", "  "),
                        "пустой email должен отклоняться");
                    ok(calls.isEmpty(), "репозиторий не должен вызываться для некорректного email");
                });

                s.check("GlobalExceptionHandler возвращает 409 EMAIL_EXISTS и 500 INTERNAL_ERROR", () -> {
                    ok(Solution.GlobalExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class),
                        "нужен @RestControllerAdvice");
                    Method duplicateMethod = method(Solution.GlobalExceptionHandler.class, "handleDuplicate",
                        Solution.DuplicateEmailException.class);
                    ExceptionHandler duplicateHandler = duplicateMethod.getAnnotation(ExceptionHandler.class);
                    ok(duplicateHandler != null
                            && Arrays.asList(duplicateHandler.value()).contains(Solution.DuplicateEmailException.class),
                        "handleDuplicate должен быть @ExceptionHandler(DuplicateEmailException.class)");
                    Method unexpectedMethod = method(Solution.GlobalExceptionHandler.class, "handleUnexpected",
                        Exception.class);
                    ExceptionHandler unexpectedHandler = unexpectedMethod.getAnnotation(ExceptionHandler.class);
                    ok(unexpectedHandler != null && Arrays.asList(unexpectedHandler.value()).contains(Exception.class),
                        "handleUnexpected должен быть @ExceptionHandler(Exception.class)");
                    Object handler = construct(Solution.GlobalExceptionHandler.class);
                    Object duplicate = construct(Solution.DuplicateEmailException.class, "taken@example.com");
                    ResponseEntity<?> duplicateResponse = (ResponseEntity<?>) call(handler, "handleDuplicate",
                        duplicate);
                    eq(HttpStatus.CONFLICT, duplicateResponse.getStatusCode(), "статус 409");
                    eq("EMAIL_EXISTS", call(duplicateResponse.getBody(), "getCode"), "код EMAIL_EXISTS");
                    ok(String.valueOf(call(duplicateResponse.getBody(), "getMessage")).contains("taken@example.com"),
                        "сообщение должно содержать email");
                    ResponseEntity<?> unexpectedResponse = (ResponseEntity<?>) call(handler, "handleUnexpected",
                        new IllegalStateException("secret: db password"));
                    eq(HttpStatus.INTERNAL_SERVER_ERROR, unexpectedResponse.getStatusCode(), "статус 500");
                    eq("INTERNAL_ERROR", call(unexpectedResponse.getBody(), "getCode"), "код INTERNAL_ERROR");
                    String message = String.valueOf(call(unexpectedResponse.getBody(), "getMessage"));
                    ok(!message.contains("secret") && !message.contains("password"),
                        "сообщение не должно раскрывать детали исключения: " + message);
                });

                return s.result();
                """,
            "Исключения наследуют RuntimeException и помечены @ResponseStatus",
            "UserService — @Service, register — @Transactional",
            "Валидный email сохраняется",
            "Существующий email даёт DuplicateEmailException без save",
            "Некорректный email даёт InvalidEmailException без save",
            "GlobalExceptionHandler возвращает 409 EMAIL_EXISTS и 500 INTERNAL_ERROR"));
    }
}
