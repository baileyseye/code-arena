package io.codearena.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import org.junit.jupiter.api.Test;

/**
 * Проверяет целостность реестра: уникальные ID и компилируемые эталонные решения,
 * которые проходят все собственные тест-кейсы.
 */
class TaskRegistrySelfCheckTest {

    private final TaskRegistry registry = new TaskRegistry();

    @Test
    void taskIdsAreUnique() {
        Set<String> ids = new HashSet<>();
        List<String> duplicates = registry.getAllTasks().stream()
            .map(TaskDef::getId)
            .filter(id -> !ids.add(id))
            .toList();
        assertTrue(duplicates.isEmpty(), () -> "Дублирующиеся ID задач: " + duplicates);
        assertEquals(ids.size(), registry.getAllTasks().size());
    }

    @Test
    void allSpringStartersCompileAndAreNotSolved() {
        TaskRunner runner = new TaskRunner(new CompileService(), new SqlExecutor(), new SpringValidator());
        List<String> problems = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            if (!"spring".equalsIgnoreCase(task.getLanguage())) {
                continue;
            }
            RunResultDto result = runner.runTask(task, task.getStarterCode());
            if (!result.isCompiled()) {
                problems.add(task.getId() + ": стартовый код не компилируется " + result.getCompileErrors());
            } else if (result.getPassed() == result.getTotal()) {
                problems.add(task.getId() + ": стартовый код уже решает задачу");
            }
        }

        assertTrue(problems.isEmpty(), () -> "Проблемы стартового кода Spring:\n" + String.join("\n", problems));
    }

    @Test
    void springMediumAcceptsOptionalServiceReturn() {
        TaskDef task = registry.getTaskById("spring-med-getuser").orElseThrow();
        String code = """
            import org.springframework.data.jpa.repository.JpaRepository;
            import org.springframework.http.ResponseEntity;
            import org.springframework.stereotype.Service;
            import org.springframework.web.bind.annotation.GetMapping;
            import org.springframework.web.bind.annotation.RestController;
            import org.springframework.beans.factory.annotation.Autowired;
            import java.util.Optional;
            import java.util.List;
            import java.util.Optional;
            import lombok.RequiredArgsConstructor;

            public class Solution {
                public static class User {
                    public Long id;
                }

                public static class UserDto {
                    public Long id;
                }

                public interface UserRepository extends JpaRepository<User, Long> {
                }

                @Service
                @RequiredArgsConstructor
                public static class UserService {
                    private final UserRepository userRepository;

                    public Optional<UserDto> getUser(Long id) {
                        return userRepository.findById(id).map(user -> new UserDto());
                    }
                }

                @RestController
                @RequiredArgsConstructor
                public static class UserController {
                    private final UserService userService;

                    @GetMapping
                    public ResponseEntity<UserDto> getUser(Long id) {
                        return userService.getUser(id)
                            .map(ResponseEntity::ok)
                            .orElseGet(() -> ResponseEntity.notFound().build());
                    }
                }
            }
            """;
        TaskRunner runner = new TaskRunner(new CompileService(), new SqlExecutor(), new SpringValidator());
        RunResultDto result = runner.runTask(task, code);
        assertTrue(result.isCompiled(), () -> String.join("\n", result.getCompileErrors()));
        assertTrue(result.getPassed() == result.getTotal(),
            () -> result.getResults().stream()
                .filter(test -> !test.isPassed())
                .map(test -> test.getName() + ": " + test.getError())
                .toList()
                .toString());
    }

    @Test
    void sqlTasksUseMultipleDistinctDatasets() {
        List<String> problems = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            if (!"sql".equalsIgnoreCase(task.getLanguage())) {
                continue;
            }
            List<TaskDef.TestCase> tests = task.getTests();
            if (tests == null || tests.size() < 3 || tests.size() > 5) {
                problems.add(task.getId() + ": тестов " + (tests == null ? 0 : tests.size())
                    + ", нужно от 3 до 5 наборов данных");
                continue;
            }
            if (tests.stream().anyMatch(test -> test.getSetupSql() == null || test.getSetupSql().isBlank())) {
                problems.add(task.getId() + ": у теста нет собственного setupSql");
            }
            long distinctDatasets = tests.stream()
                .map(TaskDef.TestCase::getSetupSql)
                .distinct()
                .count();
            if (distinctDatasets != tests.size()) {
                problems.add(task.getId() + ": наборы данных повторяются");
            }
        }

        assertTrue(problems.isEmpty(), () -> "Проблемы SQL-наборов данных:\n" + String.join("\n", problems));
    }

    @Test
    void allReferenceSolutionsPassTheirTests() {
        TaskRunner runner = new TaskRunner(new CompileService(), new SqlExecutor(), new SpringValidator());
        List<String> failures = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            RunResultDto result = runner.runTask(task, task.getSolution());
            boolean passed = result.isCompiled()
                && result.getTotal() > 0
                && result.getPassed() == result.getTotal();

            if (!passed) {
                String failedTests = result.getResults().stream()
                    .filter(test -> !test.isPassed())
                    .map(test -> test.getName() + " -> " + test.getError())
                    .toList()
                    .toString();
                failures.add(task.getId()
                    + " [compiled=" + result.isCompiled()
                    + ", passed=" + result.getPassed() + "/" + result.getTotal()
                    + ", compileErrors=" + result.getCompileErrors()
                    + ", failed=" + failedTests + "]");
            }
        }

        assertTrue(failures.isEmpty(), () -> "Эталонные решения не проходят тесты:\n"
            + String.join("\n", failures));
    }
}
