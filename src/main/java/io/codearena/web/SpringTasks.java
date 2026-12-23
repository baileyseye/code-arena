package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.TaskDef;

/**
 * Сценарные Spring-задачи: одна задача — один небольшой рабочий сценарий
 * из 4–8 поведенческих проверок. Задачи разбиты на тематические блоки
 * и проверяются запуском кода вместе с тестом, а не только reflection.
 */
final class SpringTasks {

    static final String BLOCK_CORE = "Spring Core";
    static final String BLOCK_WEB = "Spring Web";
    static final String BLOCK_DTO = "Валидация и DTO";
    static final String BLOCK_JPA = "Spring Data JPA";
    static final String BLOCK_TX = "Транзакции";
    static final String BLOCK_ERRORS = "Ошибки и HTTP";
    static final String BLOCK_ADVANCED = "Продвинутое";
    static final String BLOCK_FINAL = "Итоговые сценарии";

    private SpringTasks() {
    }

    record SpringSpec(String id, String block, String title, String difficulty, String description,
                      String starter, String solution, String technique, List<String> checks,
                      String test) {
    }

    private static final String IMPORTS = """
        import com.fasterxml.jackson.annotation.JsonIgnore;
        import com.fasterxml.jackson.annotation.JsonProperty;
        import jakarta.persistence.CascadeType;
        import jakarta.persistence.Column;
        import jakarta.persistence.Entity;
        import jakarta.persistence.EnumType;
        import jakarta.persistence.Enumerated;
        import jakarta.persistence.FetchType;
        import jakarta.persistence.GeneratedValue;
        import jakarta.persistence.GenerationType;
        import jakarta.persistence.Id;
        import jakarta.persistence.JoinColumn;
        import jakarta.persistence.ManyToOne;
        import jakarta.persistence.OneToMany;
        import jakarta.persistence.Table;
        import jakarta.persistence.Version;
        import jakarta.validation.Valid;
        import jakarta.validation.constraints.Email;
        import jakarta.validation.constraints.Min;
        import jakarta.validation.constraints.NotBlank;
        import jakarta.validation.constraints.NotEmpty;
        import jakarta.validation.constraints.NotNull;
        import jakarta.validation.constraints.Positive;
        import jakarta.validation.constraints.Size;
        import java.net.URI;
        import java.time.Clock;
        import java.time.Instant;
        import java.time.ZoneOffset;
        import java.util.ArrayList;
        import java.util.HashMap;
        import java.util.List;
        import java.util.Map;
        import java.util.Objects;
        import java.util.Optional;
        import java.util.Set;
        import java.util.concurrent.CompletableFuture;
        import java.util.concurrent.CopyOnWriteArrayList;
        import java.util.concurrent.atomic.AtomicInteger;
        import java.util.concurrent.atomic.AtomicLong;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.beans.factory.annotation.Qualifier;
        import org.springframework.beans.factory.annotation.Value;
        import org.springframework.boot.context.properties.ConfigurationProperties;
        import org.springframework.boot.context.properties.EnableConfigurationProperties;
        import org.springframework.cache.CacheManager;
        import org.springframework.cache.annotation.CacheEvict;
        import org.springframework.cache.annotation.Cacheable;
        import org.springframework.cache.annotation.EnableCaching;
        import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
        import org.springframework.context.ApplicationEventPublisher;
        import org.springframework.context.annotation.Bean;
        import org.springframework.context.annotation.Configuration;
        import org.springframework.context.annotation.Lazy;
        import org.springframework.context.annotation.Primary;
        import org.springframework.context.event.EventListener;
        import org.springframework.data.domain.Page;
        import org.springframework.data.domain.Pageable;
        import org.springframework.data.jpa.repository.JpaRepository;
        import org.springframework.data.jpa.repository.Modifying;
        import org.springframework.data.jpa.repository.Query;
        import org.springframework.data.repository.query.Param;
        import org.springframework.http.HttpStatus;
        import org.springframework.http.ResponseEntity;
        import org.springframework.scheduling.annotation.Async;
        import org.springframework.scheduling.annotation.EnableAsync;
        import org.springframework.scheduling.annotation.EnableScheduling;
        import org.springframework.scheduling.annotation.Scheduled;
        import org.springframework.stereotype.Component;
        import org.springframework.stereotype.Repository;
        import org.springframework.stereotype.Service;
        import org.springframework.transaction.annotation.EnableTransactionManagement;
        import org.springframework.transaction.annotation.Propagation;
        import org.springframework.transaction.annotation.Transactional;
        import org.springframework.validation.FieldError;
        import org.springframework.web.bind.MethodArgumentNotValidException;
        import org.springframework.web.bind.annotation.DeleteMapping;
        import org.springframework.web.bind.annotation.ExceptionHandler;
        import org.springframework.web.bind.annotation.GetMapping;
        import org.springframework.web.bind.annotation.PathVariable;
        import org.springframework.web.bind.annotation.PostMapping;
        import org.springframework.web.bind.annotation.PutMapping;
        import org.springframework.web.bind.annotation.RequestBody;
        import org.springframework.web.bind.annotation.RequestHeader;
        import org.springframework.web.bind.annotation.RequestMapping;
        import org.springframework.web.bind.annotation.RequestParam;
        import org.springframework.web.bind.annotation.ResponseStatus;
        import org.springframework.web.bind.annotation.RestController;
        import org.springframework.web.bind.annotation.RestControllerAdvice;
        """;

    private static final String TEST_IMPORTS = """
        import static io.codearena.web.SpringTaskSupport.*;
        import io.codearena.web.SpringTaskSupport;
        import com.fasterxml.jackson.annotation.*;
        import com.fasterxml.jackson.databind.*;
        import jakarta.persistence.CascadeType;
        import jakarta.persistence.Column;
        import jakarta.persistence.Entity;
        import jakarta.persistence.EnumType;
        import jakarta.persistence.Enumerated;
        import jakarta.persistence.FetchType;
        import jakarta.persistence.GeneratedValue;
        import jakarta.persistence.GenerationType;
        import jakarta.persistence.Id;
        import jakarta.persistence.JoinColumn;
        import jakarta.persistence.ManyToOne;
        import jakarta.persistence.OneToMany;
        import jakarta.persistence.Table;
        import jakarta.persistence.Version;
        import jakarta.validation.ConstraintViolation;
        import jakarta.validation.Valid;
        import jakarta.validation.Validation;
        import jakarta.validation.Validator;
        import jakarta.validation.constraints.*;
        import java.lang.reflect.*;
        import java.net.URI;
        import java.time.*;
        import java.util.ArrayList;
        import java.util.Arrays;
        import java.util.HashMap;
        import java.util.HashSet;
        import java.util.List;
        import java.util.Locale;
        import java.util.Map;
        import java.util.Optional;
        import java.util.Set;
        import java.util.concurrent.*;
        import java.util.concurrent.atomic.*;
        import java.util.function.Supplier;
        import org.springframework.beans.factory.annotation.*;
        import org.springframework.boot.context.properties.*;
        import org.springframework.boot.context.properties.bind.*;
        import org.springframework.cache.*;
        import org.springframework.cache.annotation.*;
        import org.springframework.cache.concurrent.*;
        import org.springframework.context.*;
        import org.springframework.context.annotation.AnnotationConfigApplicationContext;
        import org.springframework.context.annotation.Bean;
        import org.springframework.context.annotation.Configuration;
        import org.springframework.context.annotation.Lazy;
        import org.springframework.context.event.*;
        import org.springframework.core.*;
        import org.springframework.core.env.*;
        import org.springframework.data.domain.*;
        import org.springframework.data.jpa.repository.*;
        import org.springframework.data.repository.query.Param;
        import org.springframework.http.*;
        import org.springframework.scheduling.annotation.*;
        import org.springframework.stereotype.*;
        import org.springframework.transaction.annotation.*;
        import org.springframework.validation.BeanPropertyBindingResult;
        import org.springframework.validation.FieldError;
        import org.springframework.web.bind.*;
        import org.springframework.web.bind.annotation.*;
        """;

    private static final List<SpringSpec> SPECS = build();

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
                .block(spec.block())
                .difficulty(spec.difficulty())
                .description(spec.description())
                .signature("Spring · поведенческий сценарий")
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
        SpringCoreTasks.add(specs);
        SpringWebTasks.add(specs);
        SpringDtoTasks.add(specs);
        SpringJpaTasks.add(specs);
        SpringTxTasks.add(specs);
        SpringErrorTasks.add(specs);
        SpringAdvancedTasks.add(specs);
        SpringFinalTasks.add(specs);
        return List.copyOf(specs);
    }

    static SpringSpec spec(String id, String block, String title, String difficulty, String description,
                           String starter, String solution, String technique, String test, String... checks) {
        return new SpringSpec(id, block, title, difficulty, description.stripIndent().strip(),
            code(starter), code(solution), technique, List.of(checks), test(test));
    }

    static String code(String body) {
        return IMPORTS + "\n" + body.stripIndent().strip() + "\n";
    }

    static String test(String body) {
        String indented = body.stripIndent().stripTrailing().indent(8).stripTrailing();
        return TEST_IMPORTS + "\n"
            + "public class SpringTaskTest {\n"
            + "    public static String run() throws Exception {\n"
            + indented + "\n"
            + "    }\n"
            + "}\n";
    }

    static String theoryFor(SpringSpec spec) {
        String intro = switch (spec.block()) {
            case BLOCK_CORE -> "Spring Core отвечает за то, как объекты создаются и связываются в контейнере: "
                + "бины, внедрение зависимостей, Java Config, свойства и жизненный цикл контекста.";
            case BLOCK_WEB -> "Spring Web превращает HTTP-запрос в вызов метода контроллера и обратно: "
                + "маппинги, параметры запроса, тело JSON, заголовки и HTTP-статусы.";
            case BLOCK_DTO -> "DTO отделяет HTTP-контракт от доменной модели: Bean Validation проверяет вход, "
                + "Jackson управляет именами и видимостью полей, маппер переводит Entity ↔ DTO.";
            case BLOCK_JPA -> "Spring Data JPA связывает Java-классы с таблицами: аннотации маппинга, связи "
                + "сущностей, репозитории по имени метода и JPQL-запросы.";
            case BLOCK_TX -> "Сервисный слой задаёт границы транзакций: несколько изменений в базе должны "
                + "выполниться целиком или откатиться вместе, а чтение может идти в read-only транзакции.";
            case BLOCK_ERRORS -> "Единая обработка ошибок превращает доменные исключения и ошибки валидации "
                + "в предсказуемые HTTP-статусы и общий формат тела ответа.";
            case BLOCK_ADVANCED -> "Продвинутые механизмы Spring — асинхронность, планировщик, события и кэш — "
                + "работают через прокси и требуют включения инфраструктуры аннотацией, например @EnableAsync.";
            default -> "Итоговый сценарий собирает контроллер, сервис, репозиторий, DTO, валидацию, "
                + "транзакции и обработку ошибок в один рабочий поток запроса.";
        };
        return intro + " В этой задаче проверяется приём «" + spec.technique() + "»: сначала прочитайте условие "
            + "и стартовый код, затем добейтесь, чтобы все проверки сценария прошли.";
    }
}
