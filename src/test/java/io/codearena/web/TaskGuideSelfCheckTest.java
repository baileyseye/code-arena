package io.codearena.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import org.junit.jupiter.api.Test;

/**
 * Проверяет связку «основная задача → шаги → практические задачи»:
 * у каждого шага есть существующая практика, а сами практики компилируются
 * и проходят свои тесты.
 */
class TaskGuideSelfCheckTest {

    private final TaskRegistry registry = new TaskRegistry();

    @Test
    void everyStepHasARealPracticeTask() {
        List<String> problems = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            String id = task.getId();
            if (isBlank(task.getTechnique())) {
                problems.add(id + ": не указан подход");
            }
            if (isBlank(task.getComplexity())) {
                problems.add(id + ": не указана сложность");
            }
            if (isBlank(task.getExplanation())) {
                problems.add(id + ": нет пояснения принципа решения");
            }

            List<String> steps = task.getSteps();
            int stepCount = steps == null ? 0 : steps.size();
            if (stepCount < 1 || stepCount > 10) {
                problems.add(id + ": шагов " + stepCount + ", нужно от 1 до 10");
                continue;
            }
            if (steps.stream().anyMatch(this::isBlank)) {
                problems.add(id + ": есть пустой шаг");
            }

            if ("sql".equalsIgnoreCase(task.getLanguage())
                || "spring".equalsIgnoreCase(task.getLanguage())) {
                continue;
            }

            List<String> practiceIds = task.getPracticeIds();
            if (practiceIds == null || practiceIds.size() != stepCount) {
                problems.add(id + ": практик "
                    + (practiceIds == null ? 0 : practiceIds.size())
                    + ", а шагов " + stepCount);
                continue;
            }
            for (int step = 0; step < practiceIds.size(); step++) {
                String practiceId = practiceIds.get(step);
                if (isBlank(practiceId)) {
                    problems.add(id + ": для шага " + (step + 1) + " не выбрана практика");
                    continue;
                }
                TaskDef practice = registry.getPracticeTaskById(practiceId).orElse(null);
                if (practice == null) {
                    problems.add(id + ": практика " + practiceId + " не найдена в реестре");
                    continue;
                }
                String stepText = steps.get(step);
                if (!isBlank(stepText) && (practice.getDescription() == null
                    || !practice.getDescription().contains(stepText.strip()))) {
                    problems.add(id + ": описание практики шага " + (step + 1)
                        + " не соответствует тексту шага");
                }
            }
        }

        assertTrue(problems.isEmpty(), () -> "Неполные гайды:\n" + String.join("\n", problems));
    }

    @Test
    void practiceTasksAreRunnableAndHaveNoNestedPractice() {
        CompileService compiler = new CompileService();
        List<String> problems = new ArrayList<>();

        for (TaskDef practice : registry.getAllPracticeTasks()) {
            if (practice.getPracticeIds() != null && !practice.getPracticeIds().isEmpty()) {
                problems.add(practice.getId() + ": у практики не должно быть своих практик");
            }
            if (registry.getTaskById(practice.getId()).isPresent()) {
                problems.add(practice.getId() + ": ID практики пересекается с основной задачей");
            }

            RunResultDto result = compiler.runTask(practice, practice.getSolution());
            boolean passed = result.isCompiled()
                && result.getTotal() > 0
                && result.getPassed() == result.getTotal();
            if (!passed) {
                problems.add(practice.getId() + ": эталон не прошёл тесты ("
                    + result.getPassed() + "/" + result.getTotal() + ")");
            }
        }

        assertTrue(problems.isEmpty(), () -> "Проблемы практик:\n" + String.join("\n", problems));
    }

    @Test
    void nonSpringTasksHaveHandwrittenHints() {
        List<String> problems = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            if ("spring".equalsIgnoreCase(task.getLanguage())) {
                continue;
            }
            String id = task.getId();
            if (!TaskGuides.hasExplicitHints(id)) {
                problems.add(id + ": подсказки не проработаны вручную");
            }
            if (isBlank(task.getDirection())) {
                problems.add(id + ": нет направления первого уровня");
            }
            if (isBlank(task.getAlternative())) {
                problems.add(id + ": нет альтернативного подхода");
            }
        }

        assertTrue(problems.isEmpty(), () -> "Неполные подсказки:\n" + String.join("\n", problems));
    }

    @Test
    void springTasksHaveHandwrittenScenarioGuides() {
        List<String> problems = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            if (!"spring".equalsIgnoreCase(task.getLanguage())) {
                continue;
            }
            String id = task.getId();
            if (!TaskGuides.hasExplicitHints(id)) {
                problems.add(id + ": подсказки не проработаны вручную");
            }
            if (isBlank(task.getDirection())) {
                problems.add(id + ": нет направления первого уровня");
            }
            if (isBlank(task.getAlternative())) {
                problems.add(id + ": нет альтернативного подхода");
            }
            if (isBlank(task.getTheory())) {
                problems.add(id + ": нет теории");
            }
        }

        assertTrue(problems.isEmpty(), () -> "Неполные Spring-подсказки:\n" + String.join("\n", problems));
    }

    @Test
    void javaTasksHaveInputExampleInDescription() {
        List<String> missing = new ArrayList<>();

        for (TaskDef task : registry.getAllTasks()) {
            if ("java".equalsIgnoreCase(task.getLanguage())
                && (task.getDescription() == null || !task.getDescription().contains("Пример"))) {
                missing.add(task.getId());
            }
        }
        for (TaskDef practice : registry.getAllPracticeTasks()) {
            if (practice.getDescription() == null || !practice.getDescription().contains("Пример")) {
                missing.add(practice.getId());
            }
        }

        assertTrue(missing.isEmpty(), () -> "Нет примера в описании: " + missing);
    }

    @Test
    void guideCountMatchesTaskCount() {
        assertEquals(registry.getAllTasks().size(), TaskGuides.size(),
            "Количество гайдов должно совпадать с количеством задач");
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
