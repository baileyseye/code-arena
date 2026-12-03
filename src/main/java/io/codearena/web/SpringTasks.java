package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import io.codearena.web.dto.TaskDef;

/**
 * 150 Spring-задач. Проверяются не запуском контекста, а компиляцией
 * и reflection-проверками аннотаций, полей, методов и конструкторов.
 */
final class SpringTasks {

    private SpringTasks() {
    }

    record SpringSpec(String id, String title, String difficulty, String description,
                      String starter, String solution, String technique, List<String> checks,
                      String test) {
    }

    private static final String IMPORTS = """
        import com.fasterxml.jackson.annotation.*;
        import jakarta.persistence.*;
        import jakarta.validation.Valid;
        import jakarta.validation.constraints.*;
        import java.io.Serializable;
        import java.util.List;
        import java.util.Optional;
        import org.springframework.beans.factory.annotation.*;
        import org.springframework.boot.autoconfigure.SpringBootApplication;
        import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
        import org.springframework.boot.context.properties.*;
        import org.springframework.context.annotation.*;
        import org.springframework.core.annotation.Order;
        import org.springframework.data.domain.*;
        import org.springframework.data.jpa.repository.JpaRepository;
        import org.springframework.data.jpa.repository.Modifying;
        import org.springframework.data.jpa.repository.Query;
        import org.springframework.data.repository.CrudRepository;
        import org.springframework.data.repository.NoRepositoryBean;
        import org.springframework.data.repository.PagingAndSortingRepository;
        import org.springframework.data.repository.query.Param;
        import org.springframework.http.*;
        import org.springframework.scheduling.annotation.*;
        import org.springframework.stereotype.*;
        import org.springframework.transaction.annotation.*;
        import org.springframework.validation.annotation.*;
        import org.springframework.web.bind.annotation.*;
        import jakarta.annotation.PostConstruct;
        import jakarta.annotation.PreDestroy;
        import lombok.AllArgsConstructor;
        import lombok.NoArgsConstructor;
        import lombok.RequiredArgsConstructor;
        """;

    private static List<SpringSpec> SPECS;

    static List<SpringSpec> specs() {
        return SPECS;
    }

    static List<TaskDef> tasks() {
        List<TaskDef> tasks = new ArrayList<>();
        for (SpringSpec spec : SPECS) {
            tasks.add(TaskDef.builder()
                .id(spec.id())
                .title(spec.title())
                .category("Spring")
                .difficulty(spec.difficulty())
                .description(spec.description())
                .signature("Spring · проверка структуры")
                .language("spring")
                .methodName("")
                .paramTypes(List.of())
                .springChecks(spec.checks())
                .springTest(spec.test())
                .theory(theoryFor(spec))
                .starterCode(spec.starter())
                .solution(spec.solution())
                .tests(List.of())
                .build());
        }
        return tasks;
    }

    private static List<SpringSpec> build() {
        List<SpringSpec> specs = new ArrayList<>();
        controllers(specs);
        services(specs);
        dtos(specs);
        entities(specs);
        repositories(specs);
        transactions(specs);
        misc(specs);
        medium(specs);
        return specs;
    }

    private static void controllers(List<SpringSpec> specs) {
        String[] mappings = {"GetMapping", "PostMapping", "PutMapping", "DeleteMapping", "PatchMapping", "RequestMapping"};
        for (String mapping : mappings) {
            specs.add(spec("spring-ctrl-" + mapping.toLowerCase(), "Контроллер: @" + mapping, "easy",
                "Создайте вложенный UserController с @RestController и метод handle с @" + mapping + ".",
                code("""
                    public class Solution {
                        @RestController
                        public static class UserController {
                            @%s
                            public String handle() {
                                return "ok";
                            }
                        }
                    }
                    """.formatted(mapping)),
                "@" + mapping,
                "class:UserController|annotation:RestController",
                "class:UserController|method:handle|annotation:" + mapping));
        }

        String[] paramAnnotations = {"PathVariable", "RequestParam", "RequestBody", "RequestHeader", "CookieValue", "MatrixVariable"};
        for (String annotation : paramAnnotations) {
            specs.add(spec("spring-ctrl-" + annotation.toLowerCase(), "Параметр: @" + annotation, "easy",
                "Создайте контроллер с методом handle, у которого параметр помечен @" + annotation + ".",
                code("""
                    public class Solution {
                        @RestController
                        public static class UserController {
                            @GetMapping("/demo")
                            public String handle(@%s String value) {
                                return value;
                            }
                        }
                    }
                    """.formatted(annotation)),
                "@" + annotation,
                "class:UserController|annotation:RestController",
                "class:UserController|method:handle|paramAnnotation:" + annotation));
        }

        specs.add(spec("spring-ctrl-class-mapping", "Контроллер: @RequestMapping на классе", "easy",
            "Создайте UserController с @RestController и @RequestMapping(\"/users\").",
            code("""
                public class Solution {
                    @RestController
                    @RequestMapping("/users")
                    public static class UserController {
                        @GetMapping
                        public String all() {
                            return "ok";
                        }
                    }
                }
                """),
            "@RequestMapping на классе",
            "class:UserController|annotation:RestController",
            "class:UserController|annotation:RequestMapping"));

        specs.add(spec("spring-ctrl-response-entity", "Контроллер: ResponseEntity", "easy",
            "Верните ResponseEntity<String> из метода контроллера.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @GetMapping("/demo")
                        public ResponseEntity<String> demo() {
                            return ResponseEntity.ok("ok");
                        }
                    }
                }
                """),
            "ResponseEntity",
            "class:UserController|method:demo|return:ResponseEntity"));

        specs.add(spec("spring-ctrl-service-field", "Контроллер: внедрение сервиса", "easy",
            "Внедрите UserService в контроллер через поле с @Autowired.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                    }

                    @RestController
                    public static class UserController {
                        @Autowired
                        private UserService userService;
                    }
                }
                """),
            "@Autowired в поле",
            "class:UserController|field:userService|type:UserService",
            "class:UserController|field:userService|annotation:Autowired"));

        specs.add(spec("spring-ctrl-constructor", "Контроллер: конструктор", "easy",
            "Внедрите UserService через конструктор контроллера.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                    }

                    @RestController
                    public static class UserController {
                        private final UserService userService;

                        public UserController(UserService userService) {
                            this.userService = userService;
                        }
                    }
                }
                """),
            "constructor injection",
            "class:UserController|field:userService|type:UserService",
            "class:UserController|constructor|paramType:UserService"));

        specs.add(spec("spring-ctrl-cross-origin", "Контроллер: @CrossOrigin", "easy",
            "Разрешите CORS на контроллере через @CrossOrigin.",
            code("""
                public class Solution {
                    @CrossOrigin
                    @RestController
                    public static class UserController {
                    }
                }
                """),
            "@CrossOrigin",
            "class:UserController|annotation:CrossOrigin"));

        specs.add(spec("spring-ctrl-advice", "Контроллер: @RestControllerAdvice", "easy",
            "Создайте глобальный обработчик ошибок с @RestControllerAdvice.",
            code("""
                public class Solution {
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                    }
                }
                """),
            "@RestControllerAdvice",
            "class:GlobalExceptionHandler|annotation:RestControllerAdvice"));

        specs.add(spec("spring-ctrl-exception-handler", "Контроллер: @ExceptionHandler", "easy",
            "Создайте метод handleException с @ExceptionHandler.",
            code("""
                public class Solution {
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(Exception.class)
                        public String handleException(Exception error) {
                            return error.getMessage();
                        }
                    }
                }
                """),
            "@ExceptionHandler",
            "class:GlobalExceptionHandler|method:handleException|annotation:ExceptionHandler"));

        specs.add(spec("spring-ctrl-response-status", "Контроллер: @ResponseStatus", "easy",
            "Пометьте метод created аннотацией @ResponseStatus.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @ResponseStatus(HttpStatus.CREATED)
                        @PostMapping("/users")
                        public String created() {
                            return "ok";
                        }
                    }
                }
                """),
            "@ResponseStatus",
            "class:UserController|method:created|annotation:ResponseStatus"));

        specs.add(spec("spring-ctrl-valid", "Контроллер: @Valid", "easy",
            "Добавьте @Valid к параметру метода create.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @PostMapping("/users")
                        public String create(@Valid String body) {
                            return body;
                        }
                    }
                }
                """),
            "@Valid",
            "class:UserController|method:create|paramAnnotation:Valid"));

        specs.add(spec("spring-ctrl-session-attributes", "Контроллер: @SessionAttributes", "easy",
            "Добавьте @SessionAttributes на контроллер.",
            code("""
                public class Solution {
                    @SessionAttributes("user")
                    @Controller
                    public static class UserController {
                    }
                }
                """),
            "@SessionAttributes",
            "class:UserController|annotation:SessionAttributes"));

        specs.add(spec("spring-ctrl-controller-advice", "Контроллер: @ControllerAdvice", "easy",
            "Создайте класс с @ControllerAdvice.",
            code("""
                public class Solution {
                    @ControllerAdvice
                    public static class Advice {
                    }
                }
                """),
            "@ControllerAdvice",
            "class:Advice|annotation:ControllerAdvice"));

        specs.add(spec("spring-ctrl-controller", "Контроллер: @Controller", "easy",
            "Создайте MVC-контроллер с @Controller.",
            code("""
                public class Solution {
                    @Controller
                    public static class PageController {
                    }
                }
                """),
            "@Controller",
            "class:PageController|annotation:Controller"));

        specs.add(spec("spring-ctrl-init-binder", "Контроллер: @InitBinder", "easy",
            "Добавьте метод initBinder с @InitBinder.",
            code("""
                public class Solution {
                    @Controller
                    public static class PageController {
                        @InitBinder
                        public void initBinder() {
                        }
                    }
                }
                """),
            "@InitBinder",
            "class:PageController|method:initBinder|annotation:InitBinder"));

        specs.add(spec("spring-ctrl-exception-response", "Контроллер: ResponseEntity в @ExceptionHandler", "easy",
            "Обработайте исключение и верните ResponseEntity.",
            code("""
                public class Solution {
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(Exception.class)
                        public ResponseEntity<String> handle(Exception error) {
                            return ResponseEntity.badRequest().body(error.getMessage());
                        }
                    }
                }
                """),
            "@ExceptionHandler + ResponseEntity",
            "class:GlobalExceptionHandler|method:handle|annotation:ExceptionHandler",
            "class:GlobalExceptionHandler|method:handle|return:ResponseEntity"));

        specs.add(spec("spring-ctrl-delete-path", "Контроллер: DELETE + @PathVariable", "easy",
            "Создайте метод delete с @DeleteMapping и @PathVariable.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @DeleteMapping("/users/{id}")
                        public void delete(@PathVariable Long id) {
                        }
                    }
                }
                """),
            "@DeleteMapping + @PathVariable",
            "class:UserController|method:delete|annotation:DeleteMapping",
            "class:UserController|method:delete|paramAnnotation:PathVariable"));

        specs.add(spec("spring-ctrl-post-body", "Контроллер: POST + @RequestBody", "easy",
            "Создайте метод create с @PostMapping и @RequestBody.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @PostMapping("/users")
                        public String create(@RequestBody String body) {
                            return body;
                        }
                    }
                }
                """),
            "@PostMapping + @RequestBody",
            "class:UserController|method:create|annotation:PostMapping",
            "class:UserController|method:create|paramAnnotation:RequestBody"));

        specs.add(spec("spring-ctrl-patch-path", "Контроллер: PATCH + @PathVariable", "easy",
            "Создайте метод update с @PatchMapping и @PathVariable.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @PatchMapping("/users/{id}")
                        public String update(@PathVariable Long id) {
                            return "ok";
                        }
                    }
                }
                """),
            "@PatchMapping + @PathVariable",
            "class:UserController|method:update|annotation:PatchMapping",
            "class:UserController|method:update|paramAnnotation:PathVariable"));

        specs.add(spec("spring-ctrl-put-body", "Контроллер: PUT + @RequestBody", "easy",
            "Создайте метод replace с @PutMapping и @RequestBody.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @PutMapping("/users/{id}")
                        public String replace(@RequestBody String body) {
                            return body;
                        }
                    }
                }
                """),
            "@PutMapping + @RequestBody",
            "class:UserController|method:replace|annotation:PutMapping",
            "class:UserController|method:replace|paramAnnotation:RequestBody"));
    }

    private static void services(List<SpringSpec> specs) {
        specs.add(spec("spring-service-basic", "Сервис: @Service", "easy",
            "Создайте UserService с @Service.",
            code(nested("UserService", "@Service", "")),
            "@Service",
            "class:UserService|annotation:Service"));
        specs.add(spec("spring-service-component", "Сервис: @Component", "easy",
            "Создайте класс MailSender с @Component.",
            code(nested("MailSender", "@Component", "")),
            "@Component",
            "class:MailSender|annotation:Component"));
        specs.add(spec("spring-service-repository", "Сервис: @Repository", "easy",
            "Создайте класс UserDao с @Repository.",
            code(nested("UserDao", "@Repository", "")),
            "@Repository",
            "class:UserDao|annotation:Repository"));
        specs.add(spec("spring-service-configuration", "Сервис: @Configuration", "easy",
            "Создайте AppConfig с @Configuration.",
            code(nested("AppConfig", "@Configuration", "")),
            "@Configuration",
            "class:AppConfig|annotation:Configuration"));

        specs.add(spec("spring-service-bean", "Сервис: @Bean", "easy",
            "Создайте @Bean-метод userService в конфигурации.",
            code("""
                public class Solution {
                    @Configuration
                    public static class AppConfig {
                        @Bean
                        public String userService() {
                            return "service";
                        }
                    }
                }
                """),
            "@Bean",
            "class:AppConfig|method:userService|annotation:Bean"));

        specs.add(spec("spring-service-autowired", "Сервис: @Autowired", "easy",
            "Внедрите зависимость через поле с @Autowired.",
            code("""
                public class Solution {
                    public static class UserRepository {
                    }

                    @Service
                    public static class UserService {
                        @Autowired
                        private UserRepository userRepository;
                    }
                }
                """),
            "@Autowired",
            "class:UserService|field:userRepository|type:UserRepository",
            "class:UserService|field:userRepository|annotation:Autowired"));

        specs.add(spec("spring-service-constructor", "Сервис: конструктор", "easy",
            "Внедрите UserRepository через конструктор.",
            code("""
                public class Solution {
                    public static class UserRepository {
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository userRepository;

                        public UserService(UserRepository userRepository) {
                            this.userRepository = userRepository;
                        }
                    }
                }
                """),
            "constructor injection",
            "class:UserService|constructor|paramType:UserRepository"));

        specs.add(spec("spring-service-setter", "Сервис: сеттер", "easy",
            "Внедрите зависимость через сеттер с @Autowired.",
            code("""
                public class Solution {
                    public static class UserRepository {
                    }

                    @Service
                    public static class UserService {
                        private UserRepository userRepository;

                        @Autowired
                        public void setUserRepository(UserRepository userRepository) {
                            this.userRepository = userRepository;
                        }
                    }
                }
                """),
            "@Autowired на сеттере",
            "class:UserService|method:setUserRepository|annotation:Autowired"));

        specs.add(spec("spring-service-qualifier", "Сервис: @Qualifier", "easy",
            "Добавьте @Qualifier к полю репозитория.",
            code("""
                public class Solution {
                    public static class UserRepository {
                    }

                    @Service
                    public static class UserService {
                        @Autowired
                        @Qualifier("primaryRepository")
                        private UserRepository userRepository;
                    }
                }
                """),
            "@Qualifier",
            "class:UserService|field:userRepository|annotation:Qualifier"));

        specs.add(spec("spring-service-primary", "Сервис: @Primary", "easy",
            "Пометьте реализацию @Primary.",
            code(nested("DefaultUserService", "@Service\n    @Primary", "")),
            "@Primary",
            "class:DefaultUserService|annotation:Primary"));

        specs.add(spec("spring-service-lazy-field", "Сервис: @Lazy на поле", "easy",
            "Отложите создание зависимости через @Lazy на поле.",
            code("""
                public class Solution {
                    @Service
                    public static class SlowService {
                    }

                    @Service
                    public static class UserService {
                        @Lazy
                        @Autowired
                        private SlowService slowService;
                    }
                }
                """),
            "@Lazy на поле",
            "class:UserService|field:slowService|annotation:Lazy"));

        specs.add(spec("spring-service-lazy-constructor", "Сервис: @Lazy в конструкторе", "easy",
            "Пометьте параметр конструктора @Lazy.",
            code("""
                public class Solution {
                    @Service
                    public static class SlowService {
                    }

                    @Service
                    public static class UserService {
                        public UserService(@Lazy SlowService slowService) {
                        }
                    }
                }
                """),
            "@Lazy на параметре конструктора",
            "class:UserService|constructor|paramAnnotation:Lazy"));

        specs.add(spec("spring-service-value", "Сервис: @Value", "easy",
            "Внедрите строковое свойство через @Value.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @Value("${app.name}")
                        private String appName;
                    }
                }
                """),
            "@Value",
            "class:UserService|field:appName|annotation:Value"));

        specs.add(spec("spring-service-scope", "Сервис: @Scope", "easy",
            "Задайте prototype-скоуп через @Scope.",
            code(nested("UserService", "@Service\n    @Scope(\"prototype\")", "")),
            "@Scope",
            "class:UserService|annotation:Scope"));

        specs.add(spec("spring-service-profile", "Сервис: @Profile", "easy",
            "Ограничьте бин профилем dev.",
            code(nested("DevService", "@Service\n    @Profile(\"dev\")", "")),
            "@Profile",
            "class:DevService|annotation:Profile"));

        specs.add(spec("spring-service-conditional", "Сервис: @ConditionalOnProperty", "easy",
            "Включите бин по свойству через @ConditionalOnProperty.",
            code(nested("FeatureService", "@Service\n    @ConditionalOnProperty(name = \"feature.enabled\")", "")),
            "@ConditionalOnProperty",
            "class:FeatureService|annotation:ConditionalOnProperty"));

        specs.add(spec("spring-service-postconstruct", "Сервис: @PostConstruct", "easy",
            "Добавьте метод init с @PostConstruct.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @PostConstruct
                        public void init() {
                        }
                    }
                }
                """),
            "@PostConstruct",
            "class:UserService|method:init|annotation:PostConstruct"));

        specs.add(spec("spring-service-predestroy", "Сервис: @PreDestroy", "easy",
            "Добавьте метод destroy с @PreDestroy.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @PreDestroy
                        public void destroy() {
                        }
                    }
                }
                """),
            "@PreDestroy",
            "class:UserService|method:destroy|annotation:PreDestroy"));

        specs.add(spec("spring-service-async", "Сервис: @Async", "easy",
            "Сделайте метод send асинхронным.",
            code("""
                public class Solution {
                    @Service
                    public static class MailService {
                        @Async
                        public void send() {
                        }
                    }
                }
                """),
            "@Async",
            "class:MailService|method:send|annotation:Async"));

        specs.add(spec("spring-service-scheduled", "Сервис: @Scheduled", "easy",
            "Запускайте метод по расписанию через @Scheduled.",
            code("""
                public class Solution {
                    @Service
                    public static class CleanupService {
                        @Scheduled(fixedRate = 1000)
                        public void cleanup() {
                        }
                    }
                }
                """),
            "@Scheduled",
            "class:CleanupService|method:cleanup|annotation:Scheduled"));

        specs.add(spec("spring-service-enable-async", "Сервис: @EnableAsync", "easy",
            "Включите асинхронность в конфигурации.",
            code(nested("AsyncConfig", "@Configuration\n    @EnableAsync", "")),
            "@EnableAsync",
            "class:AsyncConfig|annotation:EnableAsync"));

        specs.add(spec("spring-service-enable-scheduling", "Сервис: @EnableScheduling", "easy",
            "Включите планировщик в конфигурации.",
            code(nested("SchedulingConfig", "@Configuration\n    @EnableScheduling", "")),
            "@EnableScheduling",
            "class:SchedulingConfig|annotation:EnableScheduling"));

        specs.add(spec("spring-service-component-scan", "Сервис: @ComponentScan", "easy",
            "Настройте сканирование пакета через @ComponentScan.",
            code(nested("AppConfig", "@Configuration\n    @ComponentScan(\"com.example\")", "")),
            "@ComponentScan",
            "class:AppConfig|annotation:ComponentScan"));

        specs.add(spec("spring-service-boot-app", "Сервис: @SpringBootApplication", "easy",
            "Создайте точку входа с @SpringBootApplication.",
            code(nested("DemoApplication", "@SpringBootApplication", "")),
            "@SpringBootApplication",
            "class:DemoApplication|annotation:SpringBootApplication"));

        specs.add(spec("spring-service-import", "Сервис: @Import", "easy",
            "Импортируйте конфигурацию через @Import.",
            code("""
                public class Solution {
                    @Configuration
                    public static class ExtraConfig {
                    }

                    @Configuration
                    @Import(ExtraConfig.class)
                    public static class AppConfig {
                    }
                }
                """),
            "@Import",
            "class:AppConfig|annotation:Import"));

        specs.add(spec("spring-service-enable-props", "Сервис: @EnableConfigurationProperties", "easy",
            "Включите свойства через @EnableConfigurationProperties.",
            code("""
                public class Solution {
                    @ConfigurationProperties(prefix = "app")
                    public static class AppProperties {
                    }

                    @Configuration
                    @EnableConfigurationProperties(AppProperties.class)
                    public static class AppConfig {
                    }
                }
                """),
            "@EnableConfigurationProperties",
            "class:AppConfig|annotation:EnableConfigurationProperties"));

        specs.add(spec("spring-service-config-props", "Сервис: @ConfigurationProperties", "easy",
            "Создайте класс свойств с @ConfigurationProperties.",
            code(nested("AppProperties", "@ConfigurationProperties(prefix = \"app\")", "")),
            "@ConfigurationProperties",
            "class:AppProperties|annotation:ConfigurationProperties"));

        specs.add(spec("spring-service-property-source", "Сервис: @PropertySource", "easy",
            "Подключите properties-файл через @PropertySource.",
            code(nested("AppConfig", "@Configuration\n    @PropertySource(\"classpath:app.properties\")", "")),
            "@PropertySource",
            "class:AppConfig|annotation:PropertySource"));

        specs.add(spec("spring-service-depends-on", "Сервис: @DependsOn", "easy",
            "Задайте зависимость порядка через @DependsOn.",
            code(nested("UserService", "@Service\n    @DependsOn(\"cacheService\")", "")),
            "@DependsOn",
            "class:UserService|annotation:DependsOn"));

        specs.add(spec("spring-service-order", "Сервис: @Order", "easy",
            "Задайте порядок бина через @Order.",
            code(nested("UserService", "@Service\n    @Order(1)", "")),
            "@Order",
            "class:UserService|annotation:Order"));
    }

    private static void dtos(List<SpringSpec> specs) {
        String[][] validations = {
            {"NotNull", "@NotNull"},
            {"NotBlank", "@NotBlank"},
            {"NotEmpty", "@NotEmpty"},
            {"Size", "@Size(min = 1, max = 10)"},
            {"Email", "@Email"},
            {"Min", "@Min(1)"},
            {"Max", "@Max(100)"},
            {"Positive", "@Positive"},
            {"Negative", "@Negative"},
            {"Past", "@Past"},
            {"Future", "@Future"},
            {"Pattern", "@Pattern(regexp = \".*\")"},
            {"DecimalMin", "@DecimalMin(\"0\")"},
            {"DecimalMax", "@DecimalMax(\"100\")"},
            {"AssertTrue", "@AssertTrue"},
            {"AssertFalse", "@AssertFalse"}
        };
        for (String[] validation : validations) {
            String annotation = validation[0];
            specs.add(spec("spring-dto-" + annotation.toLowerCase(), "DTO: @" + annotation, "easy",
                "Создайте UserDto с полем value, помеченным @" + annotation + ".",
                code("""
                    public class Solution {
                        public static class UserDto {
                            %s
                            private String value;
                        }
                    }
                    """.formatted(validation[1])),
                "@" + annotation,
                "class:UserDto|field:value|annotation:" + annotation));
        }

        specs.add(spec("spring-dto-valid", "DTO: вложенная валидация", "easy",
            "Добавьте @Valid к вложенному полю address.",
            code("""
                public class Solution {
                    public static class Address {
                    }

                    public static class UserDto {
                        @Valid
                        private Address address;
                    }
                }
                """),
            "@Valid на поле",
            "class:UserDto|field:address|annotation:Valid"));

        specs.add(spec("spring-dto-json-ignore", "DTO: @JsonIgnore", "easy",
            "Исключите поле password из JSON через @JsonIgnore.",
            code("""
                public class Solution {
                    public static class UserDto {
                        @JsonIgnore
                        private String password;
                    }
                }
                """),
            "@JsonIgnore",
            "class:UserDto|field:password|annotation:JsonIgnore"));

        specs.add(spec("spring-dto-json-property", "DTO: @JsonProperty", "easy",
            "Задайте JSON-имя поля через @JsonProperty.",
            code("""
                public class Solution {
                    public static class UserDto {
                        @JsonProperty("user_name")
                        private String name;
                    }
                }
                """),
            "@JsonProperty",
            "class:UserDto|field:name|annotation:JsonProperty"));

        specs.add(spec("spring-dto-json-format", "DTO: @JsonFormat", "easy",
            "Задайте формат даты через @JsonFormat.",
            code("""
                public class Solution {
                    public static class UserDto {
                        @JsonFormat(pattern = "yyyy-MM-dd")
                        private String birthday;
                    }
                }
                """),
            "@JsonFormat",
            "class:UserDto|field:birthday|annotation:JsonFormat"));

        specs.add(spec("spring-dto-json-include", "DTO: @JsonInclude", "easy",
            "Не сериализуйте null-поля через @JsonInclude.",
            code(nested("UserDto", "@JsonInclude(JsonInclude.Include.NON_NULL)", "")),
            "@JsonInclude",
            "class:UserDto|annotation:JsonInclude"));

        specs.add(spec("spring-dto-field-type", "DTO: поле String", "easy",
            "Создайте UserDto с полем name типа String.",
            code("""
                public class Solution {
                    public static class UserDto {
                        private String name;
                    }
                }
                """),
            "поле DTO",
            "class:UserDto|field:name|type:String"));

        specs.add(spec("spring-dto-serializable", "DTO: Serializable", "easy",
            "Сделайте UserDto реализацией Serializable.",
            code("""
                public class Solution {
                    public static class UserDto implements Serializable {
                    }
                }
                """),
            "Serializable",
            "class:UserDto|implements:Serializable"));

        specs.add(spec("spring-dto-list-field", "DTO: список", "easy",
            "Создайте поле tags типа List.",
            code("""
                public class Solution {
                    public static class UserDto {
                        private List<String> tags;
                    }
                }
                """),
            "List в DTO",
            "class:UserDto|field:tags|type:List"));

        specs.add(spec("spring-dto-notblank-name", "DTO: имя не пустое", "easy",
            "Создайте поле name с @NotBlank.",
            code("""
                public class Solution {
                    public static class UserDto {
                        @NotBlank
                        private String name;
                    }
                }
                """),
            "@NotBlank",
            "class:UserDto|field:name|annotation:NotBlank"));
    }

    private static void entities(List<SpringSpec> specs) {
        String[][] classAnnotations = {
            {"Entity", "@Entity"},
            {"Table", "@Table(name = \"users\")"},
            {"Embeddable", "@Embeddable"},
            {"MappedSuperclass", "@MappedSuperclass"},
            {"Inheritance", "@Inheritance(strategy = InheritanceType.SINGLE_TABLE)"},
            {"SequenceGenerator", "@SequenceGenerator(name = \"user_seq\")"},
            {"TableGenerator", "@TableGenerator(name = \"user_table\")"},
            {"Access", "@Access(AccessType.FIELD)"},
            {"EntityListeners", "@EntityListeners(Object.class)"},
            {"Cacheable", "@Cacheable"},
            {"NamedQuery", "@NamedQuery(name = \"User.findAll\", query = \"select u from User u\")"}
        };
        for (String[] entry : classAnnotations) {
            String annotation = entry[0];
            specs.add(spec("spring-entity-" + annotation.toLowerCase(), "Сущность: @" + annotation, "easy",
                "Создайте класс User с @" + annotation + ".",
                code(nested("User", entry[1], "")),
                "@" + annotation,
                "class:User|annotation:" + annotation));
        }

        String[] fieldAnnotations = {"Id", "GeneratedValue", "Column", "ManyToOne", "OneToMany",
            "JoinColumn", "ManyToMany", "OneToOne", "Enumerated", "Temporal", "Transient", "Version",
            "Embedded", "Basic", "Lob", "OrderBy", "JoinTable", "MapsId", "EmbeddedId"};
        for (String annotation : fieldAnnotations) {
            String expression = annotation.equals("Temporal")
                ? "@Temporal(TemporalType.DATE)"
                : "@" + annotation;
            specs.add(spec("spring-entity-field-" + annotation.toLowerCase(), "Сущность: @" + annotation, "easy",
                "Создайте сущность User с полем value, помеченным @" + annotation + ".",
                code("""
                    public class Solution {
                        @Entity
                        public static class User {
                            %s
                            private Object value;
                        }
                    }
                    """.formatted(expression)),
                "@" + annotation,
                "class:User|field:value|annotation:" + annotation));
        }
    }

    private static void repositories(List<SpringSpec> specs) {
        specs.add(repoSpec("spring-repo-jpa", "Репозиторий: JpaRepository", "easy",
            "Создайте UserRepository, наследующий JpaRepository.",
            "public interface UserRepository extends JpaRepository<User, Long> {}",
            "class:UserRepository|interface",
            "class:UserRepository|implements:JpaRepository"));

        specs.add(repoSpec("spring-repo-crud", "Репозиторий: CrudRepository", "easy",
            "Создайте UserRepository, наследующий CrudRepository.",
            "public interface UserRepository extends CrudRepository<User, Long> {}",
            "class:UserRepository|interface",
            "class:UserRepository|implements:CrudRepository"));

        specs.add(repoSpec("spring-repo-paging", "Репозиторий: PagingAndSortingRepository", "easy",
            "Создайте репозиторий с PagingAndSortingRepository.",
            "public interface UserRepository extends PagingAndSortingRepository<User, Long> {}",
            "class:UserRepository|interface",
            "class:UserRepository|implements:PagingAndSortingRepository"));

        specs.add(repoSpec("spring-repo-annotation", "Репозиторий: @Repository", "easy",
            "Пометьте интерфейс репозитория @Repository.",
            "@Repository\npublic interface UserRepository extends JpaRepository<User, Long> {}",
            "class:UserRepository|annotation:Repository"));

        specs.add(repoSpec("spring-repo-query", "Репозиторий: @Query", "easy",
            "Добавьте метод findByEmail с @Query.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    @Query("select u from User u where u.email = ?1")
                    User findByEmail(String email);
                }
                """,
            "class:UserRepository|method:findByEmail|annotation:Query"));

        specs.add(repoSpec("spring-repo-modifying", "Репозиторий: @Modifying", "easy",
            "Добавьте метод deleteByName с @Modifying.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    @Modifying
                    @Query("delete from User u where u.name = ?1")
                    void deleteByName(String name);
                }
                """,
            "class:UserRepository|method:deleteByName|annotation:Modifying"));

        specs.add(repoSpec("spring-repo-param", "Репозиторий: @Param", "easy",
            "Добавьте @Param к параметру метода.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    @Query("select u from User u where u.name = :name")
                    User findByName(@Param("name") String name);
                }
                """,
            "class:UserRepository|method:findByName|paramAnnotation:Param"));

        specs.add(repoSpec("spring-repo-optional", "Репозиторий: Optional", "easy",
            "Верните Optional из метода findByEmail.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    Optional<User> findByEmail(String email);
                }
                """,
            "class:UserRepository|method:findByEmail|return:Optional"));

        specs.add(repoSpec("spring-repo-list", "Репозиторий: List", "easy",
            "Верните List из метода findAllByActive.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    List<User> findAllByActive(boolean active);
                }
                """,
            "class:UserRepository|method:findAllByActive|return:List"));

        specs.add(repoSpec("spring-repo-derived", "Репозиторий: производный метод", "easy",
            "Добавьте метод findByEmail.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    User findByEmail(String email);
                }
                """,
            "class:UserRepository|hasMethod:findByEmail"));

        specs.add(repoSpec("spring-repo-query-param", "Репозиторий: @Query + @Param", "easy",
            "Совместите @Query и @Param.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    @Query("select u from User u where u.name = :name")
                    User findByName(@Param("name") String name);
                }
                """,
            "class:UserRepository|method:findByName|annotation:Query",
            "class:UserRepository|method:findByName|paramAnnotation:Param"));

        specs.add(repoSpec("spring-repo-annotation-jpa", "Репозиторий: @Repository + JpaRepository", "easy",
            "Совместите @Repository и JpaRepository.",
            "@Repository\npublic interface UserRepository extends JpaRepository<User, Long> {}",
            "class:UserRepository|annotation:Repository",
            "class:UserRepository|implements:JpaRepository"));

        specs.add(repoSpec("spring-repo-delete", "Репозиторий: deleteByName", "easy",
            "Добавьте метод deleteByName.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    void deleteByName(String name);
                }
                """,
            "class:UserRepository|hasMethod:deleteByName"));

        specs.add(repoSpec("spring-repo-count", "Репозиторий: countByActive", "easy",
            "Добавьте метод countByActive.",
            """
                public interface UserRepository extends JpaRepository<User, Long> {
                    long countByActive(boolean active);
                }
                """,
            "class:UserRepository|hasMethod:countByActive"));

        specs.add(spec("spring-repo-no-bean", "Репозиторий: @NoRepositoryBean", "easy",
            "Пометьте базовый интерфейс @NoRepositoryBean.",
            code("""
                public class Solution {
                    public static class User {
                    }

                    @NoRepositoryBean
                    public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {
                    }
                }
                """),
            "@NoRepositoryBean",
            "class:BaseRepository|interface",
            "class:BaseRepository|annotation:NoRepositoryBean"));
    }

    private static void transactions(List<SpringSpec> specs) {
        specs.add(spec("spring-tx-class", "Транзакции: @Transactional на классе", "easy",
            "Пометьте сервис @Transactional.",
            code(nested("UserService", "@Service\n    @Transactional", "")),
            "@Transactional",
            "class:UserService|annotation:Transactional"));
        specs.add(spec("spring-tx-method", "Транзакции: @Transactional на методе", "easy",
            "Пометьте метод save @Transactional.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @Transactional
                        public void save() {
                        }
                    }
                }
                """),
            "@Transactional на методе",
            "class:UserService|method:save|annotation:Transactional"));
        specs.add(spec("spring-tx-service", "Транзакции: сервис", "easy",
            "Создайте транзакционный сервис.",
            code(nested("UserService", "@Service\n    @Transactional", "")),
            "@Service + @Transactional",
            "class:UserService|annotation:Service",
            "class:UserService|annotation:Transactional"));
        specs.add(spec("spring-tx-enable", "Транзакции: @EnableTransactionManagement", "easy",
            "Включите управление транзакциями в конфигурации.",
            code(nested("TxConfig", "@Configuration\n    @EnableTransactionManagement", "")),
            "@EnableTransactionManagement",
            "class:TxConfig|annotation:EnableTransactionManagement"));
        specs.add(spec("spring-tx-repo-method", "Транзакции: репозиторий", "easy",
            "Пометьте метод репозитория @Transactional.",
            code("""
                public class Solution {
                    public static class User {
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        @Transactional
                        void deleteByEmail(String email);
                    }
                }
                """),
            "@Transactional в репозитории",
            "class:UserRepository|method:deleteByEmail|annotation:Transactional"));
        specs.add(spec("spring-tx-service-method", "Транзакции: метод сервиса", "easy",
            "Создайте транзакционный метод update.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @Transactional
                        public void update() {
                        }
                    }
                }
                """),
            "@Transactional",
            "class:UserService|method:update|annotation:Transactional"));
        specs.add(spec("spring-tx-two-methods", "Транзакции: два метода", "easy",
            "Пометьте save и delete как @Transactional.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @Transactional
                        public void save() {
                        }

                        @Transactional
                        public void delete() {
                        }
                    }
                }
                """),
            "две транзакции",
            "class:UserService|method:save|annotation:Transactional",
            "class:UserService|method:delete|annotation:Transactional"));
        specs.add(spec("spring-tx-component", "Транзакции: @Component", "easy",
            "Совместите @Component и @Transactional.",
            code(nested("UserService", "@Component\n    @Transactional", "")),
            "@Component + @Transactional",
            "class:UserService|annotation:Component",
            "class:UserService|annotation:Transactional"));
        specs.add(spec("spring-tx-repository", "Транзакции: @Repository", "easy",
            "Совместите @Repository и @Transactional на классе.",
            code(nested("UserRepositoryImpl", "@Repository\n    @Transactional", "")),
            "@Repository + @Transactional",
            "class:UserRepositoryImpl|annotation:Repository",
            "class:UserRepositoryImpl|annotation:Transactional"));
        specs.add(spec("spring-tx-controller", "Транзакции: @RestController", "easy",
            "Совместите @RestController и @Transactional.",
            code(nested("UserController", "@RestController\n    @Transactional", "")),
            "@RestController + @Transactional",
            "class:UserController|annotation:RestController",
            "class:UserController|annotation:Transactional"));
    }

    private static void misc(List<SpringSpec> specs) {
        specs.add(spec("spring-misc-controller-advice", "Misc: @ControllerAdvice", "easy",
            "Создайте @ControllerAdvice.",
            code(nested("Advice", "@ControllerAdvice", "")),
            "@ControllerAdvice",
            "class:Advice|annotation:ControllerAdvice"));
        specs.add(spec("spring-misc-rest-advice", "Misc: @RestControllerAdvice", "easy",
            "Создайте @RestControllerAdvice.",
            code(nested("Advice", "@RestControllerAdvice", "")),
            "@RestControllerAdvice",
            "class:Advice|annotation:RestControllerAdvice"));
        specs.add(spec("spring-misc-exception", "Misc: @ExceptionHandler", "easy",
            "Создайте метод с @ExceptionHandler.",
            code("""
                public class Solution {
                    @RestControllerAdvice
                    public static class Advice {
                        @ExceptionHandler(Exception.class)
                        public String handle(Exception error) {
                            return error.getMessage();
                        }
                    }
                }
                """),
            "@ExceptionHandler",
            "class:Advice|method:handle|annotation:ExceptionHandler"));
        specs.add(spec("spring-misc-response-status", "Misc: @ResponseStatus", "easy",
            "Пометьте метод @ResponseStatus.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @ResponseStatus(HttpStatus.CREATED)
                        @PostMapping("/users")
                        public String create() {
                            return "ok";
                        }
                    }
                }
                """),
            "@ResponseStatus",
            "class:UserController|method:create|annotation:ResponseStatus"));
        specs.add(spec("spring-misc-init-binder", "Misc: @InitBinder", "easy",
            "Добавьте @InitBinder-метод.",
            code("""
                public class Solution {
                    @Controller
                    public static class PageController {
                        @InitBinder
                        public void initBinder() {
                        }
                    }
                }
                """),
            "@InitBinder",
            "class:PageController|method:initBinder|annotation:InitBinder"));
        specs.add(spec("spring-misc-model-attribute", "Misc: @ModelAttribute", "easy",
            "Добавьте метод с @ModelAttribute.",
            code("""
                public class Solution {
                    @Controller
                    public static class PageController {
                        @ModelAttribute
                        public String model() {
                            return "data";
                        }
                    }
                }
                """),
            "@ModelAttribute",
            "class:PageController|method:model|annotation:ModelAttribute"));
        specs.add(spec("spring-misc-session", "Misc: @SessionAttributes", "easy",
            "Пометьте контроллер @SessionAttributes.",
            code(nested("PageController", "@Controller\n    @SessionAttributes(\"user\")", "")),
            "@SessionAttributes",
            "class:PageController|annotation:SessionAttributes"));
        specs.add(spec("spring-misc-cross-origin", "Misc: @CrossOrigin", "easy",
            "Пометьте контроллер @CrossOrigin.",
            code(nested("UserController", "@RestController\n    @CrossOrigin", "")),
            "@CrossOrigin",
            "class:UserController|annotation:CrossOrigin"));
        specs.add(spec("spring-misc-validated", "Misc: @Validated", "easy",
            "Пометьте сервис @Validated.",
            code(nested("UserService", "@Service\n    @Validated", "")),
            "@Validated",
            "class:UserService|annotation:Validated"));
        specs.add(spec("spring-misc-order", "Misc: @Order", "easy",
            "Пометьте бин @Order.",
            code(nested("UserService", "@Service\n    @Order(2)", "")),
            "@Order",
            "class:UserService|annotation:Order"));
    }

    private static SpringSpec spec(String id, String title, String difficulty, String description,
                                   String solution, String technique, String... checks) {
        List<String> checkList = List.of(checks);
        String starter = STARTER_OVERRIDES.getOrDefault(id, starterFrom(solution, checkList));
        return new SpringSpec(id, title, difficulty, description,
            applyLombok(starter), applyLombok(solution), technique, checkList, null);
    }

    private static String starterFrom(String solution, List<String> checks) {
        if (checks.isEmpty()) {
            return solution;
        }
        String last = checks.get(checks.size() - 1);
        String starter = solution;
        String operation = last.substring(last.lastIndexOf('|') + 1);
        int colon = operation.indexOf(':');
        String operationName = colon >= 0 ? operation.substring(0, colon) : operation;
        String argument = colon >= 0 ? operation.substring(colon + 1) : "";

        if (operationName.equals("annotation") || operationName.equals("paramAnnotation")) {
            starter = removeAnnotation(starter, argument);
        }

        if (operationName.equals("implements")) {
            starter = starter.replaceFirst(
                "\\s+extends\\s+" + Pattern.quote(argument) + "\\s*<[^>]*>", "");
            starter = starter.replaceFirst(
                "\\s+implements\\s+" + Pattern.quote(argument) + "\\b[^\\{]*", "");
        }

        return starter;
    }

    private static String removeAnnotation(String source, String annotation) {
        String quoted = Pattern.quote(annotation);
        String line = "(?m)^\\s*@" + quoted + "(?:\\([^)\\n]*\\))?\\s*\\n";
        String inline = "@" + quoted + "(?:\\([^)\\n]*\\))?\\s*";
        return source.replaceFirst(line, "").replaceFirst(inline, "");
    }

    private static final Map<String, String> STARTER_OVERRIDES = Map.ofEntries(
        Map.entry("spring-ctrl-response-entity", code("""
            public class Solution {
                @RestController
                public static class UserController {
                    @GetMapping("/demo")
                    public String demo() {
                        return "ok";
                    }
                }
            }
            """)),
        Map.entry("spring-ctrl-constructor", code("""
            public class Solution {
                @Service
                public static class UserService {
                }

                @RestController
                public static class UserController {
                    private UserService userService;
                }
            }
            """)),
        Map.entry("spring-service-constructor", code("""
            public class Solution {
                public static class UserRepository {
                }

                @Service
                public static class UserService {
                    private UserRepository userRepository;
                }
            }
            """)),
        Map.entry("spring-ctrl-exception-response", code("""
            public class Solution {
                @RestControllerAdvice
                public static class GlobalExceptionHandler {
                    @ExceptionHandler(Exception.class)
                    public String handle(Exception error) {
                        return error.getMessage();
                    }
                }
            }
            """)),
        Map.entry("spring-repo-optional", code("""
            public class Solution {
                public static class User {
                }

                public interface UserRepository extends JpaRepository<User, Long> {
                    User findByEmail(String email);
                }
            }
            """)),
        Map.entry("spring-repo-list", code("""
            public class Solution {
                public static class User {
                }

                public interface UserRepository extends JpaRepository<User, Long> {
                    User findAllByActive(boolean active);
                }
            }
            """)),
        Map.entry("spring-repo-derived", code("""
            public class Solution {
                public static class User {
                }

                public interface UserRepository extends JpaRepository<User, Long> {
                }
            }
            """)),
        Map.entry("spring-repo-delete", code("""
            public class Solution {
                public static class User {
                }

                public interface UserRepository extends JpaRepository<User, Long> {
                }
            }
            """)),
        Map.entry("spring-repo-count", code("""
            public class Solution {
                public static class User {
                }

                public interface UserRepository extends JpaRepository<User, Long> {
                }
            }
            """)),
        Map.entry("spring-dto-field-type", code("""
            public class Solution {
                public static class UserDto {
                }
            }
            """)),
        Map.entry("spring-dto-list-field", code("""
            public class Solution {
                public static class UserDto {
                }
            }
            """))
    );

    private static final Map<String, String> VALIDATION_THEORY = Map.ofEntries(
        Map.entry("@NotNull", "запрещает null для обязательного поля"),
        Map.entry("@NotBlank", "требует непустую строку без одних пробелов"),
        Map.entry("@NotEmpty", "требует непустую коллекцию, строку или массив"),
        Map.entry("@Size", "ограничивает длину строки или размер коллекции"),
        Map.entry("@Email", "проверяет формат email"),
        Map.entry("@Min", "задаёт минимальное числовое значение"),
        Map.entry("@Max", "задаёт максимальное числовое значение"),
        Map.entry("@Positive", "требует положительное число"),
        Map.entry("@Negative", "требует отрицательное число"),
        Map.entry("@Past", "дата должна быть в прошлом"),
        Map.entry("@Future", "дата должна быть в будущем"),
        Map.entry("@Pattern", "проверяет строку по регулярному выражению"),
        Map.entry("@DecimalMin", "задаёт нижнюю границу для BigDecimal"),
        Map.entry("@DecimalMax", "задаёт верхнюю границу для BigDecimal"),
        Map.entry("@AssertTrue", "требует истинное булево условие"),
        Map.entry("@AssertFalse", "требует ложное булево условие")
    );

    private static final Map<String, String> JPA_CLASS_THEORY = Map.ofEntries(
        Map.entry("@Entity", "делает класс сущностью, которой управляет JPA"),
        Map.entry("@Table", "задаёт имя таблицы и ограничения схемы"),
        Map.entry("@Embeddable", "позволяет встроить класс в другую сущность"),
        Map.entry("@MappedSuperclass", "выносит общие поля в базовый класс"),
        Map.entry("@Inheritance", "выбирает стратегию наследования сущностей"),
        Map.entry("@SequenceGenerator", "описывает sequence для генерации id"),
        Map.entry("@TableGenerator", "описывает таблицу для генерации id"),
        Map.entry("@Access", "выбирает доступ через поля или getter/setter"),
        Map.entry("@EntityListeners", "подключает lifecycle-listener-ы"),
        Map.entry("@Cacheable", "включает кеш второго уровня"),
        Map.entry("@NamedQuery", "объявляет именованный JPQL-запрос")
    );

    private static final Map<String, String> JPA_FIELD_THEORY = Map.ofEntries(
        Map.entry("@Id", "помечает первичный ключ"),
        Map.entry("@GeneratedValue", "включает генерацию значения id"),
        Map.entry("@Column", "настраивает колонку и её ограничения"),
        Map.entry("@ManyToOne", "описывает связь многие-к-одному"),
        Map.entry("@OneToMany", "описывает связь один-ко-многим"),
        Map.entry("@JoinColumn", "задаёт внешний ключ для связи"),
        Map.entry("@ManyToMany", "описывает связь многие-ко-многим"),
        Map.entry("@OneToOne", "описывает связь один-к-одному"),
        Map.entry("@Enumerated", "определяет, как хранить enum"),
        Map.entry("@Temporal", "задаёт тип хранения даты и времени"),
        Map.entry("@Transient", "исключает поле из хранения в БД"),
        Map.entry("@Version", "включает оптимистичную блокировку"),
        Map.entry("@Embedded", "встраивает объект в текущую таблицу"),
        Map.entry("@Basic", "настраивает базовый маппинг поля"),
        Map.entry("@Lob", "хранит большой объект: текст или бинарные данные"),
        Map.entry("@OrderBy", "задаёт порядок элементов коллекции"),
        Map.entry("@JoinTable", "настраивает промежуточную таблицу связи"),
        Map.entry("@MapsId", "берёт id из связанной сущности"),
        Map.entry("@EmbeddedId", "использует встроенный объект как составной ключ")
    );

    static {
        SPECS = build();
    }

    private static String theoryFor(SpringSpec spec) {
        String technique = spec.technique();

        if (technique.contains("@GetMapping")) {
            return "GET-запрос читает данные и не должен менять состояние. В REST его используют для "
                + "получения ресурса или списка ресурсов, поэтому он безопасный и идемпотентный.";
        }
        if (technique.contains("@PostMapping")) {
            return "POST создаёт новый ресурс. В отличие от GET и PUT, повторный POST обычно создаёт "
                + "ещё одну запись, поэтому его не называют идемпотентным.";
        }
        if (technique.contains("@PutMapping")) {
            return "PUT полностью заменяет ресурс по его id. Его удобно делать идемпотентным: повторный "
                + "запрос с тем же телом приводит к тому же состоянию.";
        }
        if (technique.contains("@DeleteMapping")) {
            return "DELETE удаляет ресурс по id. В REST это идемпотентная операция: повторное удаление "
                + "не должно создавать новый ресурс.";
        }
        if (technique.contains("@PatchMapping")) {
            return "PATCH меняет только часть ресурса. Его используют, когда не нужно передавать все поля "
                + "целиком, как в PUT.";
        }
        if (technique.contains("@RequestMapping")) {
            return "@RequestMapping задаёт общий URL или HTTP-метод. На классе он задаёт базовый путь, "
                + "чтобы не повторять /users в каждом методе.";
        }
        if (technique.contains("@PathVariable")) {
            return "@PathVariable достаёт часть URL, обычно id ресурса: /users/{id}. Так контроллер "
                + "понимает, какой именно объект запрашивают.";
        }
        if (technique.contains("@RequestParam")) {
            return "@RequestParam читает query-параметры: ?page=1&size=20. Через него удобно передавать "
                + "фильтры, пагинацию и необязательные параметры.";
        }
        if (technique.contains("@RequestBody")) {
            return "@RequestBody превращает JSON из тела запроса в Java-объект через Jackson. "
                + "Так контроллер принимает сложные DTO, а не отдельные строки.";
        }
        if (technique.contains("@RequestHeader")) {
            return "@RequestHeader читает HTTP-заголовок: Authorization, Accept-Language, X-Request-Id. "
                + "Это метаданные запроса, а не часть бизнес-данных.";
        }
        if (technique.contains("@CookieValue")) {
            return "@CookieValue достаёт значение cookie. Так можно читать токен сессии, язык или "
                + "пользовательские настройки, сохранённые на клиенте.";
        }
        if (technique.contains("@MatrixVariable")) {
            return "@MatrixVariable читает параметры внутри сегмента URL: /users;role=admin. "
                + "Это реже используемая, но полезная альтернатива query-параметрам.";
        }
        if (technique.contains("@RestControllerAdvice")) {
            return "@RestControllerAdvice собирает обработку ошибок и общие ответы для всех "
                + "REST-контроллеров в одном месте.";
        }
        if (technique.contains("@ControllerAdvice")) {
            return "@ControllerAdvice задаёт глобальные правила для контроллеров: обработку исключений, "
                + "модель или биндинг.";
        }
        if (technique.contains("@ExceptionHandler")) {
            return "@ExceptionHandler превращает исключение в понятный HTTP-ответ. Так клиент получает "
                + "статус и сообщение, а не stack trace.";
        }
        if (technique.contains("@ResponseStatus")) {
            return "@ResponseStatus задаёт HTTP-статус метода, например 201 Created. Это делает контракт "
                + "API явным без ручного ResponseEntity.";
        }
        if (technique.contains("@InitBinder")) {
            return "@InitBinder настраивает привязку входных параметров: форматы дат, редакторы, "
                + "разрешённые поля. Это защищает контроллер от неожиданного формата.";
        }
        if (technique.contains("@ModelAttribute")) {
            return "@ModelAttribute связывает данные формы или запроса с объектом модели. Классический "
                + "пример — MVC-страницы с формой.";
        }
        if (technique.contains("@SessionAttributes")) {
            return "@SessionAttributes хранит часть модели между запросами пользователя. Полезно для "
                + "многошаговых форм и корзины.";
        }
        if (technique.contains("@CrossOrigin")) {
            return "@CrossOrigin разрешает браузеру обращаться к API с другого origin. Без этого "
                + "сработает CORS-политика и фронтенд получит ошибку.";
        }
        if (technique.contains("ResponseEntity")) {
            return "ResponseEntity позволяет явно вернуть тело, HTTP-статус и заголовки. Это нужно, "
                + "когда простого return-значения недостаточно.";
        }
        if (technique.contains("@Valid")) {
            return "@Valid запускает Bean Validation на входном объекте. Ошибки формата и обязательных "
                + "полей отлавливаются до бизнес-логики.";
        }
        if (technique.contains("@Service")) {
            return "@Service помечает слой бизнес-логики. Spring создаёт бин и позволяет внедрять его "
                + "в контроллеры и другие сервисы.";
        }
        if (technique.contains("@Component")) {
            return "@Component — общий стереотип бина. Его используют для инфраструктурных классов, "
                + "которые не являются сервисом или репозиторием.";
        }
        if (technique.contains("@Configuration")) {
            return "@Configuration говорит Spring, что класс содержит описание бинов. Его методы "
                + "с @Bean участвуют в создании контекста.";
        }
        if (technique.contains("@Bean")) {
            return "@Bean создаёт объект вручную внутри конфигурации. Это нужно для сторонних классов, "
                + "которые нельзя пометить @Component.";
        }
        if (technique.contains("@Autowired")) {
            return "@Autowired просит Spring внедрить подходящий бин. Это основа DI: класс не создаёт "
                + "зависимость сам, а получает её из контейнера.";
        }
        if (technique.contains("constructor injection")) {
            return "Внедрение через конструктор делает зависимости обязательными и final. Такой класс "
                + "проще тестировать и нельзя случайно оставить зависимость null.";
        }
        if (technique.contains("@Qualifier")) {
            return "@Qualifier выбирает конкретный бин, если подходящих несколько. Например, два "
                + "репозитория или две реализации одного интерфейса.";
        }
        if (technique.contains("@Primary")) {
            return "@Primary назначает бин по умолчанию, когда есть несколько кандидатов. Остальные "
                + "можно выбирать через @Qualifier.";
        }
        if (technique.contains("@Lazy")) {
            return "@Lazy откладывает создание зависимости до первого использования. Это помогает "
                + "разорвать циклическую зависимость и ускорить старт.";
        }
        if (technique.contains("@Value")) {
            return "@Value читает значение из properties или environment. Так конфигурация попадает "
                + "в код без жёсткого хардкода.";
        }
        if (technique.contains("@Scope")) {
            return "@Scope задаёт жизненный цикл бина. Singleton — один на контекст, prototype — новый "
                + "экземпляр при каждом запросе.";
        }
        if (technique.contains("@Profile")) {
            return "@Profile включает бин только в выбранном окружении: dev, test или prod. Это удобно "
                + "для разных реализаций и заглушек.";
        }
        if (technique.contains("@ConditionalOnProperty")) {
            return "@ConditionalOnProperty включает бин по значению настройки. Так делают feature flags "
                + "и необязательные интеграции.";
        }
        if (technique.contains("@PostConstruct")) {
            return "@PostConstruct вызывается после внедрения зависимостей. В нём можно выполнить "
                + "валидацию или подготовку ресурсов.";
        }
        if (technique.contains("@PreDestroy")) {
            return "@PreDestroy вызывается перед уничтожением бина. Это место для закрытия ресурсов, "
                + "остановки потоков и очистки.";
        }
        if (technique.contains("@Async")) {
            return "@Async выносит выполнение метода в отдельный поток. Это нужно для долгих операций, "
                + "которые не должны блокировать ответ пользователю.";
        }
        if (technique.contains("@Scheduled")) {
            return "@Scheduled запускает метод по расписанию. Так делают периодическую очистку, "
                + "синхронизацию и фоновые отчёты.";
        }
        if (technique.contains("@EnableAsync")) {
            return "@EnableAsync включает инфраструктуру асинхронных вызовов. Без неё @Async не заработает.";
        }
        if (technique.contains("@EnableScheduling")) {
            return "@EnableScheduling включает планировщик. Без неё @Scheduled-методы не запускаются.";
        }
        if (technique.contains("@ComponentScan")) {
            return "@ComponentScan указывает, какие пакеты сканировать на бины. Это важно, если "
                + "приложение не покрывает нужный пакет автоматически.";
        }
        if (technique.contains("@SpringBootApplication")) {
            return "@SpringBootApplication объединяет автоконфигурацию, сканирование компонентов и "
                + "конфигурацию. Это точка входа Spring Boot.";
        }
        if (technique.contains("@Import")) {
            return "@Import подключает дополнительную конфигурацию или классы. Так модули приложения "
                + "собираются без дублирования.";
        }
        if (technique.contains("@EnableConfigurationProperties")) {
            return "@EnableConfigurationProperties регистрирует типизированные классы свойств, чтобы "
                + "их можно было внедрять как обычные бины.";
        }
        if (technique.contains("@ConfigurationProperties")) {
            return "@ConfigurationProperties привязывает группу properties к Java-полям. Это безопаснее "
                + "и удобнее, чем много отдельных @Value.";
        }
        if (technique.contains("@PropertySource")) {
            return "@PropertySource подключает дополнительный properties-файл. Так настройки можно "
                + "разделять по модулям.";
        }
        if (technique.contains("@DependsOn")) {
            return "@DependsOn задаёт порядок инициализации бинов. Нужен, когда один бин должен "
                + "появиться раньше другого.";
        }
        if (technique.contains("@Order")) {
            return "@Order управляет порядком бинов в коллекциях и цепочках. Это полезно для фильтров, "
                + "валидаторов и обработчиков.";
        }

        for (Map.Entry<String, String> entry : VALIDATION_THEORY.entrySet()) {
            if (technique.contains(entry.getKey())) {
                return "Bean Validation проверяет входные данные до бизнес-логики. "
                    + entry.getKey() + " " + entry.getValue() + ". Это даёт понятную ошибку 400 вместо "
                    + "падения внутри сервиса.";
            }
        }
        for (Map.Entry<String, String> entry : JPA_CLASS_THEORY.entrySet()) {
            if (technique.contains(entry.getKey())) {
                return entry.getKey() + " " + entry.getValue() + ". Так JPA понимает, как связать "
                    + "Java-класс с таблицами и как строить SQL.";
            }
        }
        for (Map.Entry<String, String> entry : JPA_FIELD_THEORY.entrySet()) {
            if (technique.contains(entry.getKey())) {
                return entry.getKey() + " " + entry.getValue() + ". Это часть ORM-маппинга: поле "
                    + "становится колонкой, связью или вычисляемым значением.";
            }
        }

        if (technique.contains("@JsonIgnore")) {
            return "@JsonIgnore исключает поле из JSON. Так не отдают наружу пароли и служебные данные.";
        }
        if (technique.contains("@JsonProperty")) {
            return "@JsonProperty задаёт имя поля в JSON. Это нужно, если внешний контракт отличается "
                + "от имени Java-поля.";
        }
        if (technique.contains("@JsonFormat")) {
            return "@JsonFormat задаёт формат даты или числа в JSON. Так клиент получает данные "
                + "в ожидаемом виде.";
        }
        if (technique.contains("@JsonInclude")) {
            return "@JsonInclude управляет сериализацией null-полей. Это уменьшает размер ответа и "
                + "делает контракт аккуратнее.";
        }
        if (technique.contains("JpaRepository")) {
            return "JpaRepository даёт CRUD, пагинацию и JPA-специфичные операции. Spring Data "
                + "генерирует реализацию по интерфейсу.";
        }
        if (technique.contains("CrudRepository")) {
            return "CrudRepository — базовый интерфейс с save, findById, findAll, delete. Его берут, "
                + "когда JPA-специфичные методы не нужны.";
        }
        if (technique.contains("PagingAndSortingRepository")) {
            return "PagingAndSortingRepository добавляет пагинацию и сортировку. Это нужно для больших "
                + "списков, которые нельзя отдавать целиком.";
        }
        if (technique.contains("@Query")) {
            return "@Query задаёт свой JPQL или SQL. Его используют, когда derived-метода недостаточно "
                + "или нужен сложный join.";
        }
        if (technique.contains("@Modifying")) {
            return "@Modifying помечает запрос, который меняет данные. Его применяют вместе с @Query "
                + "для update/delete.";
        }
        if (technique.contains("@Param")) {
            return "@Param связывает параметр метода с именем в JPQL-запросе. Без него Spring не знает, "
                + "что подставить в :name.";
        }
        if (technique.contains("Optional")) {
            return "Optional в репозитории явно показывает, что запись может не найтись. Это лучше "
                + "null и заставляет обработать отсутствие данных.";
        }
        if (technique.contains("List")) {
            return "Возврат List означает, что подходящих записей может быть несколько. Клиент получает "
                + "все строки, а не первую случайную.";
        }
        if (technique.contains("NoRepositoryBean")) {
            return "@NoRepositoryBean запрещает создавать бин для базового интерфейса. Он нужен для "
                + "общих методов репозиториев.";
        }
        if (technique.contains("Spring Data")) {
            return "Spring Data генерирует реализацию репозитория по имени метода. Это убирает "
                + "ручной boilerplate для типовых запросов.";
        }
        if (technique.contains("@Transactional")) {
            return "@Transactional объединяет операции в одну транзакцию. При ошибке изменения "
                + "откатываются, и данные не остаются в полусостоянии.";
        }
        if (technique.contains("@EnableTransactionManagement")) {
            return "@EnableTransactionManagement включает обработку @Transactional. Обычно Spring Boot "
                + "делает это сам, но в ручной конфигурации нужно явно.";
        }
        if (technique.contains("@RestController")) {
            return "@RestController = @Controller + @ResponseBody. Он возвращает данные в JSON, а не "
                + "имя HTML-шаблона.";
        }
        if (technique.contains("@Controller")) {
            return "@Controller создаёт MVC-контроллер для страниц и форм. Его методы обычно возвращают "
                + "имя представления.";
        }
        if (technique.contains("@Repository")) {
            return "@Repository помечает DAO-бин и переводит ошибки доступа к данным в DataAccessException. "
                + "Это делает слой хранения предсказуемым.";
        }
        if (technique.contains("Serializable")) {
            return "Serializable позволяет передавать DTO между слоями и кешировать его. Для JPA-сущностей "
                + "это не обязательно, но для DTO часто полезно.";
        }
        if (technique.contains("List")) {
            return "List используется, когда значений может быть несколько: теги, роли, позиции заказа. "
                + "Это отражает кардинальность данных.";
        }
        if (technique.contains("DTO")) {
            return "DTO отделяет внешний контракт API от внутренней модели. Так можно менять базу и "
                + "сущности, не ломая JSON для клиента.";
        }
        if (technique.contains("Service → Repository")) {
            return "Сервис описывает бизнес-сценарий, а репозиторий отвечает только за доступ к данным. "
                + "Такое разделение упрощает тесты и не размазывает SQL по всему приложению.";
        }
        if (technique.contains("Bean Validation")) {
            return "Bean Validation проверяет входные данные на границе приложения. Ошибки формата "
                + "превращаются в понятный 400, не доходя до бизнес-логики.";
        }
        if (technique.contains("Обработка ошибок")) {
            return "Централизованная обработка ошибок делает API предсказуемым: клиент получает "
                + "одинаковый формат ошибки и правильный HTTP-статус.";
        }
        if (technique.contains("Java config")) {
            return "Java-конфигурация полезна для сторонних классов, которые нельзя пометить "
                + "@Component. @Bean явно описывает, как создать объект.";
        }
        if (technique.contains("ConfigurationProperties")) {
            return "ConfigurationProperties собирает группу настроек в один типизированный класс. "
                + "Так конфигурация проверяется компилятором и не размазывается по @Value.";
        }

        return "Эта задача тренирует " + technique + ". В реальном Spring-проекте такие элементы "
            + "связывают контроллеры, сервисы и данные в единую управляемую структуру.";
    }



    private static SpringSpec repoSpec(String id, String title, String difficulty, String description,
                                       String repositoryBody, String... checks) {
        String body = repositoryBody.stripIndent().stripTrailing().indent(4).stripTrailing();
        String solution = code("public class Solution {\n"
            + "    public static class User {\n"
            + "    }\n\n"
            + body + "\n"
            + "}\n");
        return spec(id, title, difficulty, description, solution,
            description.contains("@") ? description.substring(description.indexOf('@')) : "Spring Data",
            checks);
    }

    private static String nested(String className, String annotations, String body) {
        String annotationBlock = annotations.stripIndent().stripTrailing().indent(4).stripTrailing();
        String bodyBlock = body == null || body.isBlank()
            ? ""
            : body.stripIndent().stripTrailing().indent(8).stripTrailing();
        return code("public class Solution {\n"
            + (annotationBlock.isBlank() ? "" : annotationBlock + "\n")
            + "    public static class " + className + " {\n"
            + (bodyBlock.isBlank() ? "" : bodyBlock + "\n")
            + "    }\n"
            + "}\n");
    }

    private static SpringSpec specWithStarter(String id, String title, String difficulty, String description,
                                              String starter, String solution, String technique, String... checks) {
        return new SpringSpec(id, title, difficulty, description,
            applyLombok(starter), applyLombok(solution), technique, List.of(checks), null);
    }

    private static SpringSpec specWithTest(String id, String title, String difficulty, String description,
                                           String starter, String solution, String technique,
                                           String test, String... checks) {
        return new SpringSpec(id, title, difficulty, description,
            applyLombok(starter), applyLombok(solution), technique, List.of(checks), test);
    }

    private static String applyLombok(String source) {
        Pattern pattern = Pattern.compile("(?m)^([ \\t]*)public static class ([A-Za-z0-9_]+) \\{");
        var matcher = pattern.matcher(source);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            String indent = matcher.group(1);
            String name = matcher.group(2);
            StringBuilder extra = new StringBuilder();

            int bodyEnd = source.indexOf('}', matcher.end());
            String classBody = bodyEnd > matcher.end() ? source.substring(matcher.end(), bodyEnd) : "";
            boolean hasFields = Pattern.compile("(?m)^\\s*(public|private|protected)\\s+[^\\n(]+;")
                .matcher(classBody)
                .find();
            if (name.endsWith("Dto") || name.equals("User") || name.equals("Order")
                || name.equals("Product") || name.equals("Student") || name.equals("Address")) {
                extra.append(indent).append("@NoArgsConstructor\n");
                if (hasFields) {
                    extra.append(indent).append("@AllArgsConstructor\n");
                }
            }
            boolean serviceLike = name.endsWith("Service") || name.endsWith("Controller")
                || name.endsWith("RepositoryImpl") || name.endsWith("Advice");
            if (serviceLike && !source.contains("public " + name + "(")) {
                extra.append(indent).append("@RequiredArgsConstructor\n");
            }

            matcher.appendReplacement(result, Matcher.quoteReplacement(
                extra + indent + "public static class " + name + " {"));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    private static void medium(List<SpringSpec> specs) {
        String[][] flows = {
            {"Get", "getUser", "UserService", "UserDto", "findById", "UserDto", "/users/{id}"},
            {"Post", "createUser", "UserService", "UserDto", "create", "UserDto", "/users"},
            {"Put", "updateUser", "UserService", "UserDto", "update", "UserDto", "/users/{id}"},
            {"Delete", "deleteUser", "UserService", "UserDto", "delete", "void", "/users/{id}"},
            {"Patch", "patchUser", "UserService", "UserDto", "patch", "UserDto", "/users/{id}"},
            {"Get", "listUsers", "UserService", "UserDto", "findAll", "List<UserDto>", "/users"},
            {"Get", "searchUsers", "UserService", "UserDto", "search", "List<UserDto>", "/users/search"},
            {"Post", "activateUser", "UserService", "UserDto", "activate", "void", "/users/{id}/activate"},
            {"Post", "deactivateUser", "UserService", "UserDto", "deactivate", "void", "/users/{id}/deactivate"},
            {"Get", "countUsers", "UserService", "UserDto", "count", "long", "/users/count"},
            {"Post", "createOrder", "OrderService", "OrderDto", "create", "OrderDto", "/orders"},
            {"Get", "getOrder", "OrderService", "OrderDto", "findById", "OrderDto", "/orders/{id}"},
            {"Put", "updateOrder", "OrderService", "OrderDto", "update", "OrderDto", "/orders/{id}"},
            {"Delete", "deleteOrder", "OrderService", "OrderDto", "delete", "void", "/orders/{id}"},
            {"Get", "listOrders", "OrderService", "OrderDto", "findAll", "List<OrderDto>", "/orders"}
        };

        for (String[] flow : flows) {
            String http = flow[0];
            String method = flow[1];
            String service = flow[2];
            String dto = flow[3];
            String serviceMethod = method;
            String returnType = flow[5];
            String path = flow[6];
            boolean hasId = path.contains("{id}");
            String controllerParams = hasId ? "@PathVariable Long id" : "";
            String serviceParams = hasId ? "Long id" : "";
            String args = hasId ? "id" : "";
            String id = "spring-med-" + method.toLowerCase();
            String serviceField = Character.toLowerCase(service.charAt(0)) + service.substring(1);
            String entity = service.replace("Service", "");
            String repository = entity + "Repository";
            String repoField = entity.toLowerCase() + "Repository";

            String serviceBody = switch (method) {
                case "getUser" -> "return " + repoField + ".findById(id)\n"
                    + "            .map(UserDto::new)\n"
                    + "            .orElseThrow(() -> new RuntimeException(\"User not found\"));";
                case "createUser", "updateUser", "patchUser" -> "User saved = " + repoField + ".save(new User());\n"
                    + "        return new UserDto(saved);";
                case "deleteUser" -> repoField + ".deleteById(id);";
                case "listUsers", "searchUsers" -> "return " + repoField + ".findAll().stream()\n"
                    + "            .map(UserDto::new)\n"
                    + "            .toList();";
                case "activateUser", "deactivateUser" -> repoField + ".findById(id);";
                case "countUsers" -> "return " + repoField + ".count();";
                case "createOrder", "updateOrder" -> "Order saved = " + repoField + ".save(new Order());\n"
                    + "        return new OrderDto(saved);";
                case "getOrder" -> "return " + repoField + ".findById(id)\n"
                    + "            .map(OrderDto::new)\n"
                    + "            .orElseThrow(() -> new RuntimeException(\"Order not found\"));";
                case "deleteOrder" -> repoField + ".deleteById(id);";
                case "listOrders" -> "return " + repoField + ".findAll().stream()\n"
                    + "            .map(OrderDto::new)\n"
                    + "            .toList();";
                default -> "return null;";
            };
            String entityVar = entity.toLowerCase();

            String controllerBody = returnType.equals("void")
                ? (hasId ? "{" + serviceField + "." + serviceMethod + "(id); }" : "{" + serviceField + "." + serviceMethod + "(); }")
                : (hasId ? "{ return " + serviceField + "." + serviceMethod + "(id); }" : "{ return " + serviceField + "." + serviceMethod + "(); }");

            String solution = code("""
                public class Solution {
                    public static class %s {
                        public Long id;
                    }

                    public static class %s {
                        public Long id;

                        public %s(%s %s) {
                            this.id = %s.id;
                        }
                    }

                    public interface %s extends JpaRepository<%s, Long> {
                    }

                    @Service
                    public static class %s {
                        private final %s %s;

                        public %s %s(%s) {
                            %s
                        }
                    }

                    @RestController
                    public static class %sController {
                        private final %s %s;

                        @%sMapping("%s")
                        public %s %s(%s) %s
                    }
                }
                """.formatted(entity, dto, dto, entity, entityVar, entityVar,
                repository, entity,
                service, repository, repoField,
                returnType, serviceMethod, serviceParams, serviceBody,
                removeServiceSuffix(service), service, serviceField,
                http, path, returnType, method, controllerParams, controllerBody));

            String starter = code("""
                public class Solution {
                    public static class %s {
                        public Long id;
                    }

                    public static class %s {
                        public Long id;

                        public %s(%s %s) {
                            this.id = %s.id;
                        }
                    }

                    public interface %s extends JpaRepository<%s, Long> {
                    }

                    @Service
                    public static class %s {
                        private final %s %s;

                        // TODO: реализуйте метод %s через репозиторий
                    }

                    @RestController
                    public static class %sController {
                        private final %s %s;

                        // TODO: реализуйте метод %s
                    }
                }
                """.formatted(entity, dto, dto, entity, entityVar, entityVar,
                repository, entity,
                service, repository, repoField, serviceMethod,
                removeServiceSuffix(service), service, serviceField, method));

            specs.add(specWithTest(id, "Medium: " + method, "middle",
                "Свяжите Controller → Service → Repository: реализуйте " + method
                    + " так, чтобы запрос реально доходил до репозитория.",
                starter, solution, "@" + http + "Mapping + Service",
                flowTestSource(entity, dto, repository, service, removeServiceSuffix(service) + "Controller",
                    method, returnType)));
        }

        String[][] repositoryMethods = {
            {"findById", "findUserById", "User", "Long", "id"},
            {"save", "saveUser", "User", "User", "user"},
            {"delete", "deleteUserById", "void", "Long", "id"},
            {"findAll", "findAllUsers", "List<User>", "Long", "id"},
            {"count", "countUsers", "long", "Long", "id"},
            {"exists", "existsUser", "boolean", "Long", "id"},
            {"findByEmail", "findUserByEmail", "User", "String", "email"},
            {"deleteByEmail", "deleteUserByEmail", "void", "String", "email"},
            {"findActive", "findActiveUsers", "List<User>", "boolean", "active"},
            {"findByName", "findUsersByName", "List<User>", "String", "name"}
        };

        for (String[] entry : repositoryMethods) {
            String serviceMethod = entry[0];
            String repoMethod = entry[1];
            String returnType = entry[2];
            String paramType = entry[3];
            String paramName = entry[4];
            String id = "spring-med-svc-" + serviceMethod.toLowerCase();
            String serviceBody = returnType.equals("void")
                ? "userRepository." + repoMethod + "(" + paramName + ");"
                : "return userRepository." + repoMethod + "(" + paramName + ");";
            String returnCheck = returnType.startsWith("List") ? "List" : returnType;

            String solution = code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        %s %s(%s %s);
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository userRepository;

                        public %s %s(%s %s) {
                            %s
                        }
                    }
                }
                """.formatted(returnType, repoMethod, paramType, paramName,
                returnType, serviceMethod, paramType, paramName, serviceBody));

            String starter = code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository userRepository;

                        // TODO: реализуйте метод %s
                    }
                }
                """.formatted(serviceMethod));

            specs.add(specWithTest(id, "Medium: сервис → репозиторий " + serviceMethod, "middle",
                "Реализуйте " + serviceMethod + " так, чтобы сервис реально вызывал "
                    + repoMethod + " у репозитория.",
                starter, solution, "Service → Repository",
                serviceRepoTestSource(serviceMethod, paramType, returnType)));
        }

        mediumDtos(specs);
        mediumTransactions(specs);
        mediumExceptions(specs);
        mediumDi(specs);
    }

    private static String removeServiceSuffix(String service) {
        return service.replace("Service", "");
    }

    private static String flowTestSource(String entity, String dto, String repository,
                                         String service, String controller, String method, String returnType) {
        String behavior;
        String detail;
        if (returnType.equals("void")) {
            behavior = "called[0]";
            detail = "called[0] ? \"репозиторий вызван\" : \"репозиторий не вызван\"";
        } else if (returnType.startsWith("List")) {
            behavior = "called[0] && value instanceof java.util.Collection<?> collection && !collection.isEmpty()";
            detail = "describe(result)";
        } else if (returnType.equals("long")) {
            behavior = "called[0] && value instanceof Number number && number.longValue() > 0";
            detail = "describe(result)";
        } else {
            behavior = "called[0] && value != null";
            detail = "describe(result)";
        }
        return """
            import java.lang.reflect.*;
            import java.util.*;
            import org.springframework.http.ResponseEntity;

            public class SpringTaskTest {
                public static String run() throws Exception {
                    Object entity = construct(Solution.%s.class);
                    final boolean[] called = {false};
                    Object repository = Proxy.newProxyInstance(
                        Solution.%s.class.getClassLoader(),
                        new Class[]{Solution.%s.class},
                        (proxy, repoMethod, args) -> {
                            called[0] = true;
                            if (repoMethod.getReturnType().equals(Optional.class)) return Optional.of(entity);
                            if (List.class.isAssignableFrom(repoMethod.getReturnType())) return List.of(entity);
                            if (repoMethod.getReturnType().equals(boolean.class)) return true;
                            if (repoMethod.getReturnType().equals(long.class)) return 1L;
                            if (repoMethod.getReturnType().equals(int.class)) return 1;
                            if (repoMethod.getReturnType().equals(void.class)) return null;
                            return entity;
                        });
                    Object service = construct(Solution.%s.class, repository);
                    Object controller = construct(Solution.%s.class, service);
                    Method method = find(controller.getClass(), "%s");
                    Object result = method.getParameterCount() == 0
                        ? method.invoke(controller)
                        : method.invoke(controller, 1L);
                    Object value = unwrap(result);
                    if (value instanceof Optional<?> optional) value = optional.orElse(null);
                    if (!(%s)) return "FAIL: " + (%s);
                    return %s;
                }

                private static String describe(Object value) {
                    if (value == null) return "null";
                    if (value instanceof Number || value instanceof Boolean
                        || value instanceof String || value instanceof Character) {
                        return String.valueOf(value);
                    }
                    if (value instanceof ResponseEntity<?> response) {
                        return response.getStatusCode().value() + " " + describe(response.getBody());
                    }
                    if (value instanceof Optional<?> optional) {
                        return optional.map(SpringTaskTest::describe).orElse("empty");
                    }
                    if (value instanceof Collection<?> collection) {
                        return collection.stream().map(SpringTaskTest::describe).toList().toString();
                    }
                    StringBuilder text = new StringBuilder(value.getClass().getSimpleName().replace("$", "."));
                    text.append("{");
                    boolean first = true;
                    for (Field field : value.getClass().getDeclaredFields()) {
                        if (java.lang.reflect.Modifier.isStatic(field.getModifiers())) continue;
                        field.setAccessible(true);
                        if (!first) text.append(", ");
                        text.append(field.getName()).append("=");
                        try {
                            text.append(field.get(value));
                        } catch (IllegalAccessException e) {
                            text.append("?");
                        }
                        first = false;
                    }
                    return text.append("}").toString();
                }

                private static Object construct(Class<?> type) throws Exception {
                    for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                        if (constructor.getParameterCount() == 1
                            && (constructor.getParameterTypes()[0] == Long.class
                                || constructor.getParameterTypes()[0] == long.class)) {
                            constructor.setAccessible(true);
                            return constructor.newInstance(1L);
                        }
                    }
                    Constructor<?> constructor = type.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    return constructor.newInstance();
                }

                private static Object construct(Class<?> type, Object dependency) throws Exception {
                    for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                        if (constructor.getParameterCount() == 1
                            && constructor.getParameterTypes()[0].isInstance(dependency)) {
                            constructor.setAccessible(true);
                            return constructor.newInstance(dependency);
                        }
                    }
                    Constructor<?> constructor = type.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    Object value = constructor.newInstance();
                    for (Field field : type.getDeclaredFields()) {
                        if (field.getType().isInstance(dependency)) {
                            field.setAccessible(true);
                            field.set(value, dependency);
                            break;
                        }
                    }
                    return value;
                }

                private static Method find(Class<?> type, String name) {
                    return Arrays.stream(type.getMethods())
                        .filter(method -> method.getName().equals(name))
                        .findFirst()
                        .orElseThrow();
                }

                private static Object unwrap(Object result) {
                    if (result instanceof ResponseEntity<?> response) {
                        if (response.getStatusCode().value() >= 400) return null;
                        return response.getBody();
                    }
                    return result;
                }
            }
            """.formatted(entity, repository, repository, service, controller, method, behavior, detail, detail);
    }

    private static String serviceRepoTestSource(String serviceMethod, String paramType, String returnType) {
        String behavior;
        String detail;
        if (returnType.equals("void")) {
            behavior = "called[0]";
            detail = "called[0] ? \"репозиторий вызван\" : \"репозиторий не вызван\"";
        } else if (returnType.equals("boolean")) {
            behavior = "called[0] && Boolean.TRUE.equals(value)";
            detail = "describe(result)";
        } else if (returnType.equals("long")) {
            behavior = "called[0] && value instanceof Number number && number.longValue() > 0";
            detail = "describe(result)";
        } else if (returnType.startsWith("List")) {
            behavior = "called[0] && value instanceof java.util.Collection<?> collection && !collection.isEmpty()";
            detail = "describe(result)";
        } else {
            behavior = "called[0] && value != null";
            detail = "describe(result)";
        }
        String argument = switch (paramType) {
            case "String" -> "\"x\"";
            case "Long" -> "1L";
            case "boolean" -> "true";
            default -> "entity";
        };
        return """
            import java.lang.reflect.*;
            import java.util.*;

            public class SpringTaskTest {
                public static String run() throws Exception {
                    Object entity = construct(Solution.User.class);
                    final boolean[] called = {false};
                    Object repository = Proxy.newProxyInstance(
                        Solution.UserRepository.class.getClassLoader(),
                        new Class[]{Solution.UserRepository.class},
                        (proxy, repoMethod, args) -> {
                            called[0] = true;
                            if (repoMethod.getReturnType().equals(Optional.class)) return Optional.of(entity);
                            if (List.class.isAssignableFrom(repoMethod.getReturnType())) return List.of(entity);
                            if (repoMethod.getReturnType().equals(boolean.class)) return true;
                            if (repoMethod.getReturnType().equals(long.class)) return 1L;
                            if (repoMethod.getReturnType().equals(int.class)) return 1;
                            if (repoMethod.getReturnType().equals(void.class)) return null;
                            return entity;
                        });
                    Object service = construct(Solution.UserService.class, repository);
                    Method method = find(service.getClass(), "%s");
                    Object[] args = method.getParameterCount() == 0
                        ? new Object[0]
                        : new Object[]{%s};
                    Object result = method.invoke(service, args);
                    Object value = unwrap(result);
                    if (!(%s)) return "FAIL: " + (%s);
                    return %s;
                }

                private static String describe(Object value) {
                    if (value == null) return "null";
                    if (value instanceof Number || value instanceof Boolean
                        || value instanceof String || value instanceof Character) {
                        return String.valueOf(value);
                    }
                    if (value instanceof java.util.Optional<?> optional) {
                        return optional.map(SpringTaskTest::describe).orElse("empty");
                    }
                    if (value instanceof java.util.Collection<?> collection) {
                        return collection.stream().map(SpringTaskTest::describe).toList().toString();
                    }
                    StringBuilder text = new StringBuilder(value.getClass().getSimpleName().replace("$", "."));
                    text.append("{");
                    boolean first = true;
                    for (Field field : value.getClass().getDeclaredFields()) {
                        if (java.lang.reflect.Modifier.isStatic(field.getModifiers())) continue;
                        field.setAccessible(true);
                        if (!first) text.append(", ");
                        text.append(field.getName()).append("=");
                        try {
                            text.append(field.get(value));
                        } catch (IllegalAccessException e) {
                            text.append("?");
                        }
                        first = false;
                    }
                    return text.append("}").toString();
                }

                private static Object construct(Class<?> type) throws Exception {
                    for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                        if (constructor.getParameterCount() == 1
                            && (constructor.getParameterTypes()[0] == Long.class
                                || constructor.getParameterTypes()[0] == long.class)) {
                            constructor.setAccessible(true);
                            return constructor.newInstance(1L);
                        }
                    }
                    Constructor<?> constructor = type.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    return constructor.newInstance();
                }

                private static Object construct(Class<?> type, Object dependency) throws Exception {
                    for (Constructor<?> constructor : type.getDeclaredConstructors()) {
                        if (constructor.getParameterCount() == 1
                            && constructor.getParameterTypes()[0].isInstance(dependency)) {
                            constructor.setAccessible(true);
                            return constructor.newInstance(dependency);
                        }
                    }
                    Constructor<?> constructor = type.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    Object value = constructor.newInstance();
                    for (Field field : type.getDeclaredFields()) {
                        if (field.getType().isInstance(dependency)) {
                            field.setAccessible(true);
                            field.set(value, dependency);
                            break;
                        }
                    }
                    return value;
                }

                private static Method find(Class<?> type, String name) {
                    return Arrays.stream(type.getMethods())
                        .filter(method -> method.getName().equals(name))
                        .findFirst()
                        .orElseThrow();
                }

                private static Object unwrap(Object result) {
                    if (result instanceof java.util.Optional<?> optional) {
                        return optional.orElse(null);
                    }
                    return result;
                }
            }
            """.formatted(serviceMethod, argument, behavior, detail, detail);
    }

    private static void mediumDtos(List<SpringSpec> specs) {
        specs.add(specWithStarter("spring-med-dto-user-fields", "Medium: DTO пользователя", "middle",
            "Соберите UserDto с полями id, name, email.",
            code("""
                public class Solution {
                    public static class UserDto {
                        // TODO: добавьте поля id, name, email
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class UserDto {
                        private Long id;
                        private String name;
                        private String email;
                    }
                }
                """),
            "DTO: поля",
            "class:UserDto|field:id|type:Long",
            "class:UserDto|field:name|type:String",
            "class:UserDto|field:email|type:String"));

        specs.add(specWithStarter("spring-med-dto-validation", "Medium: валидация DTO", "middle",
            "Добавьте @NotBlank к name и @Email к email.",
            code("""
                public class Solution {
                    public static class UserDto {
                        private String name;
                        private String email;
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class UserDto {
                        @NotBlank
                        private String name;
                        @Email
                        private String email;
                    }
                }
                """),
            "Bean Validation",
            "class:UserDto|field:name|annotation:NotBlank",
            "class:UserDto|field:email|annotation:Email"));

        specs.add(specWithStarter("spring-med-dto-mapper", "Medium: mapper toDto", "middle",
            "Создайте UserMapper с методом toDto(User): UserDto.",
            code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }
                    public static class UserDto {
                        public Long id;
                    }
                    public static class UserMapper {
                        // TODO: toDto
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }
                    public static class UserDto {
                        public Long id;
                    }
                    public static class UserMapper {
                        public UserDto toDto(User user) {
                            UserDto dto = new UserDto();
                            dto.id = user.id;
                            return dto;
                        }
                    }
                }
                """),
            "DTO mapping",
            "class:UserMapper|method:toDto|return:UserDto",
            "class:UserMapper|method:toDto|paramType:User"));

        specs.add(specWithStarter("spring-med-dto-toentity", "Medium: mapper toEntity", "middle",
            "Создайте UserMapper с методом toEntity(UserDto): User.",
            code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }
                    public static class UserDto {
                        public Long id;
                    }
                    public static class UserMapper {
                        // TODO: toEntity
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }
                    public static class UserDto {
                        public Long id;
                    }
                    public static class UserMapper {
                        public User toEntity(UserDto dto) {
                            User user = new User();
                            user.id = dto.id;
                            return user;
                        }
                    }
                }
                """),
            "DTO mapping",
            "class:UserMapper|method:toEntity|return:User",
            "class:UserMapper|method:toEntity|paramType:UserDto"));

        specs.add(specWithStarter("spring-med-dto-update", "Medium: обновление из DTO", "middle",
            "Создайте метод update(User, UserDto) без возвращаемого значения.",
            code("""
                public class Solution {
                    public static class User {
                        public String name;
                    }
                    public static class UserDto {
                        public String name;
                    }
                    public static class UserMapper {
                        // TODO: update
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class User {
                        public String name;
                    }
                    public static class UserDto {
                        public String name;
                    }
                    public static class UserMapper {
                        public void update(User user, UserDto dto) {
                            user.name = dto.name;
                        }
                    }
                }
                """),
            "DTO mapping",
            "class:UserMapper|method:update|return:void",
            "class:UserMapper|method:update|paramCount:2"));

        specs.add(specWithStarter("spring-med-dto-order", "Medium: валидация OrderDto", "middle",
            "Добавьте @Positive к amount и @NotBlank к customer.",
            code("""
                public class Solution {
                    public static class OrderDto {
                        private String customer;
                        private int amount;
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class OrderDto {
                        @NotBlank
                        private String customer;
                        @Positive
                        private int amount;
                    }
                }
                """),
            "Bean Validation",
            "class:OrderDto|field:customer|annotation:NotBlank",
            "class:OrderDto|field:amount|annotation:Positive"));

        specs.add(specWithStarter("spring-med-dto-product", "Medium: валидация ProductDto", "middle",
            "Добавьте @Min(0) к stock и @Positive к price.",
            code("""
                public class Solution {
                    public static class ProductDto {
                        private int stock;
                        private double price;
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class ProductDto {
                        @Min(0)
                        private int stock;
                        @Positive
                        private double price;
                    }
                }
                """),
            "Bean Validation",
            "class:ProductDto|field:stock|annotation:Min",
            "class:ProductDto|field:price|annotation:Positive"));

        specs.add(specWithStarter("spring-med-dto-list", "Medium: mapping списка", "middle",
            "Создайте метод toDtoList(List<User>): List<UserDto>.",
            code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }
                    public static class UserDto {
                        public Long id;
                    }
                    public static class UserMapper {
                        // TODO: toDtoList
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class User {
                        public Long id;
                    }
                    public static class UserDto {
                        public Long id;
                    }
                    public static class UserMapper {
                        public List<UserDto> toDtoList(List<User> users) {
                            return users.stream().map(user -> {
                                UserDto dto = new UserDto();
                                dto.id = user.id;
                                return dto;
                            }).toList();
                        }
                    }
                }
                """),
            "DTO mapping",
            "class:UserMapper|method:toDtoList|return:List",
            "class:UserMapper|method:toDtoList|paramType:List"));

        specs.add(specWithStarter("spring-med-dto-nested", "Medium: вложенная валидация", "middle",
            "Добавьте @Valid к address и @NotBlank к city.",
            code("""
                public class Solution {
                    public static class Address {
                        private String city;
                    }
                    public static class UserDto {
                        private Address address;
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class Address {
                        @NotBlank
                        private String city;
                    }
                    public static class UserDto {
                        @Valid
                        private Address address;
                    }
                }
                """),
            "Bean Validation",
            "class:UserDto|field:address|annotation:Valid",
            "class:Address|field:city|annotation:NotBlank"));

        specs.add(specWithStarter("spring-med-dto-json", "Medium: JSON-контракт DTO", "middle",
            "Скройте password через @JsonIgnore и назовите name как user_name через @JsonProperty.",
            code("""
                public class Solution {
                    public static class UserDto {
                        private String name;
                        private String password;
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class UserDto {
                        @JsonProperty("user_name")
                        private String name;
                        @JsonIgnore
                        private String password;
                    }
                }
                """),
            "DTO JSON",
            "class:UserDto|field:name|annotation:JsonProperty",
            "class:UserDto|field:password|annotation:JsonIgnore"));
    }

    private static void mediumTransactions(List<SpringSpec> specs) {
        specs.add(specWithStarter("spring-med-tx-save", "Medium: транзакционное сохранение", "middle",
            "Создайте UserService с UserRepository и @Transactional-методом save.",
            code("""
                public class Solution {
                    public static class User {
                    }
                    public interface UserRepository extends JpaRepository<User, Long> {
                    }
                    @Service
                    public static class UserService {
                        // TODO: внедрите репозиторий и добавьте транзакционный save
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class User {
                    }
                    public interface UserRepository extends JpaRepository<User, Long> {
                    }
                    @Service
                    public static class UserService {
                        private final UserRepository userRepository;

                        public UserService(UserRepository userRepository) {
                            this.userRepository = userRepository;
                        }

                        @Transactional
                        public User save(User user) {
                            return userRepository.save(user);
                        }
                    }
                }
                """),
            "@Transactional",
            "class:UserService|annotation:Service",
            "class:UserService|field:userRepository|type:UserRepository",
            "class:UserService|method:save|annotation:Transactional"));

        specs.add(specWithStarter("spring-med-tx-delete", "Medium: транзакционное удаление", "middle",
            "Добавьте @Transactional к deleteByEmail в репозитории.",
            code("""
                public class Solution {
                    public static class User {
                    }
                    public interface UserRepository extends JpaRepository<User, Long> {
                        // TODO: deleteByEmail
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class User {
                    }
                    public interface UserRepository extends JpaRepository<User, Long> {
                        @Transactional
                        void deleteByEmail(String email);
                    }
                }
                """),
            "@Transactional",
            "class:UserRepository|method:deleteByEmail|annotation:Transactional"));

        specs.add(specWithStarter("spring-med-tx-service", "Medium: сервис с двумя транзакциями", "middle",
            "Реализуйте save и delete как @Transactional-методы.",
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        // TODO: save и delete
                    }
                }
                """),
            code("""
                public class Solution {
                    @Service
                    public static class UserService {
                        @Transactional
                        public void save() {
                        }

                        @Transactional
                        public void delete() {
                        }
                    }
                }
                """),
            "@Transactional",
            "class:UserService|method:save|annotation:Transactional",
            "class:UserService|method:delete|annotation:Transactional"));

        specs.add(specWithStarter("spring-med-tx-config", "Medium: включение транзакций", "middle",
            "Создайте AppConfig с @EnableTransactionManagement и @Bean userService.",
            code("""
                public class Solution {
                    @Configuration
                    public static class AppConfig {
                        // TODO: включите транзакции и создайте Bean
                    }
                }
                """),
            code("""
                public class Solution {
                    @Configuration
                    @EnableTransactionManagement
                    public static class AppConfig {
                        @Bean
                        public String userService() {
                            return "service";
                        }
                    }
                }
                """),
            "@EnableTransactionManagement",
            "class:AppConfig|annotation:EnableTransactionManagement",
            "class:AppConfig|method:userService|annotation:Bean"));

        specs.add(specWithStarter("spring-med-tx-repository", "Medium: транзакционный репозиторий", "middle",
            "Совместите @Repository и @Transactional на UserRepositoryImpl.",
            code("""
                public class Solution {
                    public static class UserRepositoryImpl {
                        // TODO: @Repository и @Transactional
                    }
                }
                """),
            code("""
                public class Solution {
                    @Repository
                    @Transactional
                    public static class UserRepositoryImpl {
                    }
                }
                """),
            "@Repository + @Transactional",
            "class:UserRepositoryImpl|annotation:Repository",
            "class:UserRepositoryImpl|annotation:Transactional"));
    }

    private static void mediumExceptions(List<SpringSpec> specs) {
        specs.add(specWithStarter("spring-med-ex-notfound", "Medium: обработка NotFound", "middle",
            "Создайте NotFoundException и обработчик handleNotFound в @RestControllerAdvice.",
            code("""
                public class Solution {
                    public static class NotFoundException extends RuntimeException {
                    }
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        // TODO: handleNotFound
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class NotFoundException extends RuntimeException {
                    }
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(NotFoundException.class)
                        public ResponseEntity<String> handleNotFound(NotFoundException error) {
                            return ResponseEntity.status(404).body(error.getMessage());
                        }
                    }
                }
                """),
            "Обработка ошибок",
            "class:NotFoundException|extends:RuntimeException",
            "class:GlobalExceptionHandler|method:handleNotFound|annotation:ExceptionHandler",
            "class:GlobalExceptionHandler|method:handleNotFound|return:ResponseEntity"));

        specs.add(specWithStarter("spring-med-ex-dto", "Medium: ErrorDto в обработчике", "middle",
            "Создайте ErrorDto с message и обработчик, возвращающий ErrorDto.",
            code("""
                public class Solution {
                    public static class ErrorDto {
                        // TODO: message
                    }
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        // TODO: handle
                    }
                }
                """),
            code("""
                public class Solution {
                    public static class ErrorDto {
                        public String message;
                    }
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(Exception.class)
                        public ErrorDto handle(Exception error) {
                            ErrorDto dto = new ErrorDto();
                            dto.message = error.getMessage();
                            return dto;
                        }
                    }
                }
                """),
            "Обработка ошибок",
            "class:ErrorDto|field:message|type:String",
            "class:GlobalExceptionHandler|method:handle|return:ErrorDto",
            "class:GlobalExceptionHandler|method:handle|annotation:ExceptionHandler"));

        specs.add(specWithStarter("spring-med-ex-status", "Medium: статус на исключении", "middle",
            "Создайте BadRequestException с @ResponseStatus(BAD_REQUEST).",
            code("""
                public class Solution {
                    public static class BadRequestException extends RuntimeException {
                        // TODO: @ResponseStatus
                    }
                }
                """),
            code("""
                public class Solution {
                    @ResponseStatus(HttpStatus.BAD_REQUEST)
                    public static class BadRequestException extends RuntimeException {
                    }
                }
                """),
            "Обработка ошибок",
            "class:BadRequestException|annotation:ResponseStatus",
            "class:BadRequestException|extends:RuntimeException"));

        specs.add(specWithStarter("spring-med-ex-valid", "Medium: ошибка валидации", "middle",
            "Создайте обработчик MethodArgumentNotValidException в @RestControllerAdvice.",
            code("""
                public class Solution {
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        // TODO: handleValidation
                    }
                }
                """),
            code("""
                public class Solution {
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(Exception.class)
                        public ResponseEntity<String> handleValidation(Exception error) {
                            return ResponseEntity.badRequest().body(error.getMessage());
                        }
                    }
                }
                """),
            "Обработка ошибок",
            "class:GlobalExceptionHandler|method:handleValidation|annotation:ExceptionHandler",
            "class:GlobalExceptionHandler|method:handleValidation|return:ResponseEntity"));

        specs.add(specWithStarter("spring-med-ex-controller", "Medium: контроллер + advice", "middle",
            "Создайте UserController и GlobalExceptionHandler с @ExceptionHandler.",
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        // TODO: метод getUser
                    }
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        // TODO: handle
                    }
                }
                """),
            code("""
                public class Solution {
                    @RestController
                    public static class UserController {
                        @GetMapping("/users/{id}")
                        public String getUser(@PathVariable Long id) {
                            return "user";
                        }
                    }
                    @RestControllerAdvice
                    public static class GlobalExceptionHandler {
                        @ExceptionHandler(Exception.class)
                        public String handle(Exception error) {
                            return error.getMessage();
                        }
                    }
                }
                """),
            "Обработка ошибок",
            "class:UserController|method:getUser|annotation:GetMapping",
            "class:GlobalExceptionHandler|annotation:RestControllerAdvice",
            "class:GlobalExceptionHandler|method:handle|annotation:ExceptionHandler"));
    }

    private static void mediumDi(List<SpringSpec> specs) {
        specs.add(specWithStarter("spring-med-di-qualifier", "Medium: выбор реализации", "middle",
            "Создайте интерфейс UserService, две @Service-реализации и внедрите нужную через @Qualifier.",
            code("""
                public class Solution {
                    public interface UserService {
                    }
                    public static class UserServiceImpl implements UserService {
                    }
                    public static class AdminUserService implements UserService {
                    }
                    @RestController
                    public static class UserController {
                        // TODO: внедрите UserService через @Qualifier
                    }
                }
                """),
            code("""
                public class Solution {
                    public interface UserService {
                    }
                    @Service("userService")
                    public static class UserServiceImpl implements UserService {
                    }
                    @Service("adminUserService")
                    public static class AdminUserService implements UserService {
                    }
                    @RestController
                    public static class UserController {
                        @Autowired
                        @Qualifier("userService")
                        private UserService userService;
                    }
                }
                """),
            "DI + @Qualifier",
            "class:UserServiceImpl|annotation:Service",
            "class:AdminUserService|annotation:Service",
            "class:UserController|field:userService|type:UserService",
            "class:UserController|field:userService|annotation:Qualifier"));

        specs.add(specWithStarter("spring-med-di-primary", "Medium: @Primary реализация", "middle",
            "Сделайте DefaultUserService @Primary и внедрите его в контроллер.",
            code("""
                public class Solution {
                    public interface UserService {
                    }
                    public static class DefaultUserService implements UserService {
                    }
                    @RestController
                    public static class UserController {
                        private UserService userService;
                    }
                }
                """),
            code("""
                public class Solution {
                    public interface UserService {
                    }
                    @Service
                    @Primary
                    public static class DefaultUserService implements UserService {
                    }
                    @RestController
                    public static class UserController {
                        @Autowired
                        private UserService userService;
                    }
                }
                """),
            "DI + @Primary",
            "class:DefaultUserService|annotation:Primary",
            "class:DefaultUserService|implements:UserService",
            "class:UserController|field:userService|annotation:Autowired"));

        specs.add(specWithStarter("spring-med-di-bean", "Medium: @Bean для интерфейса", "middle",
            "Создайте @Bean-метод userService, возвращающий UserService.",
            code("""
                public class Solution {
                    public interface UserService {
                    }
                    public static class UserServiceImpl implements UserService {
                    }
                    @Configuration
                    public static class AppConfig {
                        // TODO: @Bean userService
                    }
                }
                """),
            code("""
                public class Solution {
                    public interface UserService {
                    }
                    public static class UserServiceImpl implements UserService {
                    }
                    @Configuration
                    public static class AppConfig {
                        @Bean
                        public UserService userService() {
                            return new UserServiceImpl();
                        }
                    }
                }
                """),
            "Java config",
            "class:AppConfig|method:userService|annotation:Bean",
            "class:AppConfig|method:userService|return:UserService"));

        specs.add(specWithStarter("spring-med-di-lazy", "Medium: разрыв цикла @Lazy", "middle",
            "Создайте ServiceA и ServiceB с циклической зависимостью, разорвите её @Lazy.",
            code("""
                public class Solution {
                    @Service
                    public static class ServiceA {
                        private ServiceB serviceB;
                    }
                    @Service
                    public static class ServiceB {
                        private ServiceA serviceA;
                    }
                }
                """),
            code("""
                public class Solution {
                    @Service
                    public static class ServiceA {
                        @Lazy
                        @Autowired
                        private ServiceB serviceB;
                    }
                    @Service
                    public static class ServiceB {
                        @Autowired
                        private ServiceA serviceA;
                    }
                }
                """),
            "@Lazy",
            "class:ServiceA|field:serviceB|annotation:Lazy",
            "class:ServiceA|field:serviceB|type:ServiceB",
            "class:ServiceB|field:serviceA|type:ServiceA"));

        specs.add(specWithStarter("spring-med-di-config-props", "Medium: конфигурация свойств", "middle",
            "Создайте AppProperties с @ConfigurationProperties и внедрите его в сервис.",
            code("""
                public class Solution {
                    public static class AppProperties {
                        // TODO: name
                    }
                    @Service
                    public static class UserService {
                        // TODO: внедрить AppProperties
                    }
                }
                """),
            code("""
                public class Solution {
                    @ConfigurationProperties(prefix = "app")
                    public static class AppProperties {
                        public String name;
                    }
                    @Service
                    public static class UserService {
                        private final AppProperties appProperties;

                        public UserService(AppProperties appProperties) {
                            this.appProperties = appProperties;
                        }
                    }
                }
                """),
            "ConfigurationProperties",
            "class:AppProperties|annotation:ConfigurationProperties",
            "class:AppProperties|field:name|type:String",
            "class:UserService|constructor|paramType:AppProperties"));
    }

    private static String code(String body) {
        return IMPORTS + "\n" + body.stripIndent().strip();
    }
}
