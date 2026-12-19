package io.codearena.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import org.junit.jupiter.api.Test;

class CompileServiceIsolationTest {

    private final CompileService compileService = new CompileService();

    @Test
    void normalSolutionRunsInIsolatedProcess() {
        RunResultDto result = compileService.runTask(task(), """
            public class Solution {
                public static int solve(int[] nums) {
                    int sum = 0;
                    for (int num : nums) {
                        sum += num;
                    }
                    return sum;
                }
            }
            """);

        assertTrue(result.isCompiled());
        assertEquals(1, result.getPassed());
    }

    @Test
    void infiniteLoopIsRejectedBeforeRun() {
        RunResultDto result = compileService.runTask(task(), """
            public class Solution {
                public static int solve(int[] nums) {
                    while (true) {
                    }
                }
            }
            """);

        assertFalse(result.isCompiled());
        assertTrue(result.getCompileErrors().stream().anyMatch(error -> error.contains("Бесконечный цикл")));
    }

    @Test
    void infiniteRecursionIsRejectedBeforeRun() {
        RunResultDto result = compileService.runTask(task(), """
            public class Solution {
                public static int solve(int[] nums) {
                    return solve(nums);
                }
            }
            """);

        assertFalse(result.isCompiled());
        assertTrue(result.getCompileErrors().stream()
            .anyMatch(error -> error.contains("Рекурсия без точки выхода")));
    }

    @Test
    void loopWithBreakIsAllowed() {
        RunResultDto result = compileService.runTask(task(), """
            public class Solution {
                public static int solve(int[] nums) {
                    while (true) {
                        if (nums.length > 0) {
                            break;
                        }
                    }
                    return 6;
                }
            }
            """);

        assertTrue(result.isCompiled());
        assertEquals(1, result.getPassed());
    }

    @Test
    void recursionWithBaseCaseIsAllowed() {
        RunResultDto result = compileService.runTask(task(), """
            public class Solution {
                public static int solve(int[] nums) {
                    return sum(nums, 0);
                }

                private static int sum(int[] nums, int index) {
                    if (index == nums.length) {
                        return 0;
                    }
                    return nums[index] + sum(nums, index + 1);
                }
            }
            """);

        assertTrue(result.isCompiled());
        assertEquals(1, result.getPassed());
    }

    @Test
    void springBehaviorTestRunsInIsolatedProcess() {
        TaskDef task = TaskDef.builder()
            .id("isolation-spring-test")
            .title("Проверка Spring-сценария")
            .category("Тест")
            .difficulty("easy")
            .description("Тест")
            .signature("Spring · проверка структуры")
            .methodName("")
            .paramTypes(List.of())
            .className("Solution")
            .language("spring")
            .springTest("""
                public class SpringTaskTest {
                    public static String run() {
                        return Solution.hello();
                    }
                }
                """)
            .build();
        RunResultDto result = new SpringValidator().runTask(task, """
            public class Solution {
                public static String hello() {
                    return "ok";
                }
            }
            """);

        assertTrue(result.isCompiled());
        assertEquals(1, result.getPassed());
    }

    @Test
    void allReferenceSolutionsPassSafetyCheck() {
        TaskRegistry registry = new TaskRegistry();
        List<String> problems = new java.util.ArrayList<>();
        for (TaskDef task : registry.getAllTasks()) {
            if (!"java".equalsIgnoreCase(task.getLanguage()) || task.getSolution() == null) {
                continue;
            }
            List<String> errors = InfiniteCodeDetector.check(task.getClassName(), task.getSolution());
            if (!errors.isEmpty()) {
                problems.add(task.getId() + ": " + errors);
            }
        }

        assertTrue(problems.isEmpty(), () -> "Эталонные решения отклонены проверкой:\n"
            + String.join("\n", problems));
    }

    private TaskDef task() {
        return TaskDef.builder()
            .id("isolation-test")
            .title("Проверка изоляции")
            .category("Тест")
            .difficulty("easy")
            .description("Тест")
            .signature("int solve(int[] nums)")
            .methodName("solve")
            .paramTypes(List.of("int[]"))
            .className("Solution")
            .language("java")
            .tests(List.of(TaskDef.TestCase.builder()
                .name("сумма")
                .args(List.of("[1, 2, 3]"))
                .expected("6")
                .build()))
            .build();
    }
}
