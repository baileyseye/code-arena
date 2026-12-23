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
    void springTasksAreGroupedIntoScenarioBlocks() {
        List<TaskDef> springTasks = registry.getAllTasks().stream()
            .filter(task -> "spring".equalsIgnoreCase(task.getLanguage()))
            .toList();
        assertTrue(springTasks.size() >= 25 && springTasks.size() <= 40,
            "В Spring-модуле должно остаться ~30 сценарных задач, сейчас " + springTasks.size());

        Set<String> blocks = new java.util.LinkedHashSet<>();
        List<String> problems = new ArrayList<>();
        for (TaskDef task : springTasks) {
            if (task.getBlock() == null || task.getBlock().isBlank()) {
                problems.add(task.getId() + ": не указан блок");
            } else {
                blocks.add(task.getBlock());
            }
            if (task.getSpringTest() == null || task.getSpringTest().isBlank()) {
                problems.add(task.getId() + ": нет поведенческого теста");
            }
            if (task.getSpringChecks() == null || task.getSpringChecks().size() < 4) {
                problems.add(task.getId() + ": в сценарии меньше 4 проверок");
            }
            if (task.getDescription() == null || !task.getDescription().contains("**Что дано:**")
                || !task.getDescription().contains("**Что проверит проверка:**")) {
                problems.add(task.getId() + ": описание не в формате ТЗ");
            }
        }
        assertTrue(problems.isEmpty(), () -> "Проблемы Spring-сценариев:\n" + String.join("\n", problems));
        assertEquals(8, blocks.size(), "Ожидалось 8 тематических блоков Spring");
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
