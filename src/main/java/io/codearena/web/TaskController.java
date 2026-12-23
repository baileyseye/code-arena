package io.codearena.web;

import io.codearena.web.dto.CompileRequest;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDto;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskSolutionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskRegistry registry;
    private final TaskRunner runner;

    public TaskController(TaskRegistry registry, TaskRunner runner) {
        this.registry = registry;
        this.runner = runner;
    }

    /** Получить список всех категорий. */
    @GetMapping("/categories")
    public ResponseEntity<List<String>> categories() {
        return ResponseEntity.ok(registry.getAllCategories());
    }

    /** Получить все задачи. */
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskDto>> allTasks() {
        return ResponseEntity.ok(registry.getAllTasks().stream().map(this::toDto).toList());
    }

    /** Задачи по категории. */
    @GetMapping("/tasks/category/{category}")
    public ResponseEntity<List<TaskDto>> byCategory(@PathVariable String category) {
        return ResponseEntity.ok(registry.getTasksByCategory(category).stream().map(this::toDto).toList());
    }

    /** Случайная задача. */
    @GetMapping("/tasks/random")
    public ResponseEntity<TaskDto> random() {
        return ResponseEntity.ok(toDto(registry.getRandomTask()));
    }

    /** Задача по ID (обычная или практическая). */
    @GetMapping("/tasks/{id}")
    public ResponseEntity<TaskDto> byId(@PathVariable String id) {
        return registry.findTaskById(id).map(t -> ResponseEntity.ok(toDto(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    /** Эталон, сложность и альтернативный подход: открываются после решения или явного запроса. */
    @GetMapping("/tasks/{id}/solution")
    public ResponseEntity<TaskSolutionDto> solution(@PathVariable String id) {
        return registry.findTaskById(id)
                .filter(task -> task.getSolution() != null && !task.getSolution().isBlank())
                .map(task -> ResponseEntity.ok(TaskSolutionDto.builder()
                        .id(task.getId())
                        .code(task.getSolution())
                        .technique(task.getTechnique())
                        .complexity(task.getComplexity())
                        .explanation(task.getExplanation())
                        .alternative(task.getAlternative())
                        .build()))
                .orElse(ResponseEntity.notFound().build());
    }

    /** Запустить компиляцию и тесты. */
    @PostMapping("/tasks/{id}/run")
    public ResponseEntity<RunResultDto> run(@PathVariable String id, @RequestBody CompileRequest req) {
        TaskDef task = registry.findTaskById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
        RunResultDto result = runner.runTask(task, req.getCode());
        return ResponseEntity.ok(result);
    }

    private List<TaskDto.PracticeLink> buildPracticeLinks(TaskDef task) {
        List<String> ids = task.getPracticeIds();
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        List<TaskDto.PracticeLink> links = new ArrayList<>();
        for (int step = 0; step < ids.size(); step++) {
            String practiceId = ids.get(step);
            if (practiceId == null || practiceId.isBlank()) {
                continue;
            }
            TaskDef practice = registry.getPracticeTaskById(practiceId).orElse(null);
            links.add(TaskDto.PracticeLink.builder()
                    .step(step)
                    .taskId(practiceId)
                    .title(practice == null ? practiceId : practice.getTitle())
                    .difficulty(practice == null ? "easy" : practice.getDifficulty())
                    .build());
        }
        return links;
    }

    private int testsCount(TaskDef task) {
        if ("spring".equalsIgnoreCase(task.getLanguage())) {
            int checks = task.getSpringChecks() == null ? 0 : task.getSpringChecks().size();
            boolean hasTest = task.getSpringTest() != null && !task.getSpringTest().isBlank();
            if (hasTest) {
                return Math.max(1, checks);
            }
            return checks;
        }
        return task.getTests() != null ? task.getTests().size() : 0;
    }

    private TaskDto toDto(TaskDef task) {
        return TaskDto.builder()
                .id(task.getId())
                .title(task.getTitle())
                .category(task.getCategory())
                .block(task.getBlock())
                .difficulty(task.getDifficulty())
                .description(task.getDescription())
                .signature(task.getSignature())
                .testsCount(testsCount(task))
                .starterCode(task.getStarterCode())
                .className(task.getClassName())
                .language(task.getLanguage())
                .setupSql(task.getSetupSql())
                .theory(task.getTheory())
                .technique(task.getTechnique())
                .complexity(task.getComplexity())
                .explanation(task.getExplanation())
                .direction(task.getDirection())
                .steps(task.getSteps() == null ? List.of() : task.getSteps())
                .practices(buildPracticeLinks(task))
                .samples("sql".equalsIgnoreCase(task.getLanguage()) || task.getTests() == null
                        ? List.of()
                        : task.getTests().stream()
                            .limit(2)
                            .map(test -> TaskDto.TestSample.builder()
                                    .input(TaskBriefs.formatArgs(task, test.getArgs()))
                                    .expected(test.getExpected())
                                    .build())
                            .toList())
                .build();
    }
}