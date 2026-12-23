package io.codearena.web;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import org.junit.jupiter.api.Test;

/**
 * Быстрая проверка только Spring-сценариев: эталоны проходят все проверки,
 * а стартовый код компилируется и не решает задачу.
 */
class SpringScenarioSelfCheckTest {

    private final TaskRegistry registry = new TaskRegistry();

    @Test
    void springSolutionsPassAllScenarioChecks() {
        TaskRunner runner = new TaskRunner(new CompileService(), new SqlExecutor(), new SpringValidator());
        List<String> failures = new ArrayList<>();

        for (TaskDef task : springTasks()) {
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

        assertTrue(failures.isEmpty(), () -> "Эталоны Spring-сценариев не прошли проверки:\n"
            + String.join("\n", failures));
    }

    @Test
    void springStartersCompileAndFailAtLeastOneCheck() {
        TaskRunner runner = new TaskRunner(new CompileService(), new SqlExecutor(), new SpringValidator());
        List<String> problems = new ArrayList<>();

        for (TaskDef task : springTasks()) {
            RunResultDto result = runner.runTask(task, task.getStarterCode());
            if (!result.isCompiled()) {
                problems.add(task.getId() + ": стартовый код не компилируется " + result.getCompileErrors());
                continue;
            }
            if (result.getTotal() <= 0) {
                problems.add(task.getId() + ": стартовый код вернул 0 проверок");
            } else if (result.getPassed() == result.getTotal()) {
                problems.add(task.getId() + ": стартовый код уже решает задачу");
            }
        }

        assertTrue(problems.isEmpty(), () -> "Проблемы стартового кода Spring:\n" + String.join("\n", problems));
    }

    private List<TaskDef> springTasks() {
        return registry.getAllTasks().stream()
            .filter(task -> "spring".equalsIgnoreCase(task.getLanguage()))
            .toList();
    }
}
