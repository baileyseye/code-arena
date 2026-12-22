package io.codearena.web;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;
import org.springframework.stereotype.Component;

/**
 * Реестр всех задач веб-песочницы. Задачи сгруппированы по смысловым категориям
 * (алгоритмы, стримы, деревья, leetcode) и включают эталонное решение, стартовый код
 * и набор тест-кейсов, по которым проверяется пользовательский код.
 */
@Component
public class TaskRegistry {

    private final Map<String, List<TaskDef>> byCategory = new LinkedHashMap<>();
    private final Map<String, TaskDef> byId = new LinkedHashMap<>();
    private final Map<String, TaskDef> practiceById = new LinkedHashMap<>();

    public TaskRegistry() {
        for (TaskDef task : buildTasks()) {
            TaskBriefs.enrich(task);
            TaskGuides.Guide guide = TaskGuides.get(task.getId());
            if (guide != null) {
                task.setTechnique(guide.technique());
                task.setComplexity(guide.complexity());
                task.setExplanation(guide.explanation());
                task.setAlternative(guide.alternative());
                task.setSteps(guide.steps());
                task.setDirection("spring".equalsIgnoreCase(task.getLanguage())
                    ? guide.direction()
                    : DirectionHints.forTask(task));
                if (StepPracticeTasks.supports(task)) {
                    task.setPracticeIds(StepPracticeTasks.practiceIdsFor(task));
                } else {
                    task.setPracticeIds(TaskGuides.practiceIdsFor(task.getId()));
                }
            }
            if (task.getDirection() == null || task.getDirection().isBlank()) {
                task.setDirection(DirectionHints.forTask(task));
            }
            byCategory.computeIfAbsent(task.getCategory(), k -> new ArrayList<>()).add(task);
            byId.put(task.getId(), task);
        }
        for (TaskDef practice : StepPracticeTasks.build(byId)) {
            addExampleToDescription(practice);
            practiceById.put(practice.getId(), practice);
        }
        for (TaskDef practice : PracticeTasks.build()) {
            addExampleToDescription(practice);
            practiceById.put(practice.getId(), practice);
        }
    }

    public List<String> getAllCategories() {
        return List.copyOf(byCategory.keySet());
    }

    public List<TaskDef> getAllTasks() {
        return List.copyOf(byId.values());
    }

    public List<TaskDef> getTasksByCategory(String category) {
        return byCategory.getOrDefault(category, List.of());
    }

    public Optional<TaskDef> getTaskById(String id) {
        return Optional.ofNullable(byId.get(id));
    }

    /** Ищет и обычную, и практическую задачу по ID. */
    public Optional<TaskDef> findTaskById(String id) {
        TaskDef task = byId.get(id);
        return Optional.ofNullable(task != null ? task : practiceById.get(id));
    }

    public Optional<TaskDef> getPracticeTaskById(String id) {
        return Optional.ofNullable(practiceById.get(id));
    }

    public List<TaskDef> getAllPracticeTasks() {
        return List.copyOf(practiceById.values());
    }

    public TaskDef getRandomTask() {
        List<TaskDef> all = getAllTasks();
        return all.get(ThreadLocalRandom.current().nextInt(all.size()));
    }

    private static List<TaskDef> buildTasks() {
        List<TaskDef> tasks = new ArrayList<>();
        tasks.addAll(algorithms());
        tasks.addAll(streams());
        tasks.addAll(trees());
        tasks.addAll(leetcode());
        tasks.addAll(TaskExpansion.tasks());
        tasks.addAll(StackQueueTasks.tasks());
        tasks.addAll(ObjectStreamTasks.tasks());
        tasks.addAll(UsefulObjectTasks.tasks());
        tasks.addAll(SqlTasks.tasks());
        tasks.addAll(SpringTasks.tasks());
        return tasks;
    }

    private static TestCase test(String name, String expected, String... args) {
        return TestCase.builder()
            .name(name)
            .args(List.of(args))
            .expected(expected)
            .build();
    }

    private static void addExampleToDescription(TaskDef task) {
        String description = task.getDescription();
        if (description == null || description.contains("Пример")) {
            return;
        }
        List<TestCase> tests = task.getTests();
        if (tests == null || tests.isEmpty()) {
            return;
        }
        TestCase sample = tests.get(0);
        if (sample.getArgs() == null || sample.getArgs().isEmpty() || sample.getExpected() == null) {
            return;
        }
        String expected = sample.getExpected().isEmpty() ? "\"\"" : sample.getExpected();
        String args = TaskBriefs.formatArgs(task, sample.getArgs());
        if (args.isBlank()) {
            args = formatExampleArgs(sample.getArgs());
        }
        task.setDescription(description.stripTrailing() + "\n\nПример: "
            + args + " → " + expected + ".");
    }

    private static String formatExampleArgs(List<String> args) {
        if (args.size() == 1) {
            return args.get(0);
        }
        if (args.size() == 2) {
            return args.get(0) + " и " + args.get(1);
        }
        return String.join(", ", args.subList(0, args.size() - 1)) + " и " + args.get(args.size() - 1);
    }

    // ============================ АЛГОРИТМЫ ============================

    private static List<TaskDef> algorithms() {
        return List.of(
            TaskDef.builder()
                .id("algo-closest")
                .title("Ближайшее к цели число")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int closestToTarget(int[] nums, int target)")
                .methodName("closestToTarget")
                .paramTypes(List.of("int[]", "int"))
                .description("Верните элемент массива, ближайший по модулю разницы к target. "
                    + "Если ближайших несколько — верните первый. Если массив пуст — верните 0.")
                .starterCode("""
                    public class Solution {
                        public static int closestToTarget(int[] nums, int target) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int closestToTarget(int[] nums, int target) {
                            if (nums == null || nums.length == 0) {
                                return 0;
                            }
                            int best = nums[0];
                            long bestDist = Math.abs((long) best - target);
                            for (int i = 1; i < nums.length; i++) {
                                long dist = Math.abs((long) nums[i] - target);
                                if (dist < bestDist) {
                                    bestDist = dist;
                                    best = nums[i];
                                }
                            }
                            return best;
                        }
                    }
                    """)
                .tests(List.of(
                    test("обычный массив", "78", "[-150, 1000, -100, 200, 78]", "-1"),
                    test("точное совпадение", "2", "[1, 2, 3]", "2"),
                    test("пустой массив", "0", "[]", "5"),
                    test("один элемент", "42", "[42]", "0")))
                .build(),

            TaskDef.builder()
                .id("algo-reverse")
                .title("Переворот числа")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int reverse(int x)")
                .methodName("reverse")
                .paramTypes(List.of("int"))
                .description("Переверните десятичную запись целого числа. Знак сохраняется, "
                    + "ведущие нули отбрасываются. Перевёрнутая запись гарантированно помещается "
                    + "в int, поэтому переполнение обрабатывать не нужно.")
                .starterCode("""
                    public class Solution {
                        public static int reverse(int x) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int reverse(int x) {
                            int reversed = 0;
                            while (x != 0) {
                                reversed = reversed * 10 + x % 10;
                                x = x / 10;
                            }
                            return reversed;
                        }
                    }
                    """)
                .tests(List.of(
                    test("положительное", "321", "123"),
                    test("отрицательное", "-931", "-1390000"),
                    test("оканчивается на ноль", "21", "1200"),
                    test("ноль", "0", "0")))
                .build(),

            TaskDef.builder()
                .id("algo-prefix")
                .title("Самый длинный общий префикс")
                .category("Строки")
                .difficulty("easy")
                .signature("String longestCommonPrefix(String[] strs)")
                .methodName("longestCommonPrefix")
                .paramTypes(List.of("String[]"))
                .description("Найдите наибольший общий префикс строк массива. Если общего префикса нет — "
                    + "верните пустую строку. Пустой массив даёт \"\", массив из одной строки — саму строку.")
                .starterCode("""
                    public class Solution {
                        public static String longestCommonPrefix(String[] strs) {
                            // ваш код
                            return "";
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static String longestCommonPrefix(String[] strs) {
                            if (strs == null || strs.length == 0) {
                                return "";
                            }
                            for (int i = 0; i < strs[0].length(); i++) {
                                char c = strs[0].charAt(i);
                                for (int j = 1; j < strs.length; j++) {
                                    if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                                        return strs[0].substring(0, i);
                                    }
                                }
                            }
                            return strs[0];
                        }
                    }
                    """)
                .tests(List.of(
                    test("flower/flow/flight", "fl", "[\"flower\", \"flow\", \"flight\"]"),
                    test("нет префикса", "", "[\"dog\", \"racecar\", \"car\"]"),
                    test("interview/internet", "inter", "[\"interview\", \"internet\", \"internal\"]"),
                    test("пустой массив", "", "[]")))
                .build(),

            TaskDef.builder()
                .id("algo-brackets")
                .title("Валидные скобки")
                .category("Стек и очередь")
                .difficulty("easy")
                .signature("boolean isValid(String s)")
                .methodName("isValid")
                .paramTypes(List.of("String"))
                .description("Проверьте, корректно ли раскрыты скобки в строке: '()', '[]', '{}'. "
                    + "Порядок и вложенность должны соблюдаться; строка состоит только из символов скобок, "
                    + "пустая строка считается корректной.")
                .starterCode("""
                    import java.util.Deque;
                    import java.util.ArrayDeque;

                    public class Solution {
                        public static boolean isValid(String s) {
                            // ваш код
                            return false;
                        }
                    }
                    """)
                .solution("""
                    import java.util.Deque;
                    import java.util.ArrayDeque;

                    public class Solution {
                        public static boolean isValid(String s) {
                            Deque<Character> stack = new ArrayDeque<>();
                            for (char c : s.toCharArray()) {
                                if (c == '(' || c == '[' || c == '{') {
                                    stack.push(c);
                                } else if (stack.isEmpty()) {
                                    return false;
                                } else {
                                    char open = stack.pop();
                                    if (c == ')' && open != '(') {
                                        return false;
                                    }
                                    if (c == ']' && open != '[') {
                                        return false;
                                    }
                                    if (c == '}' && open != '{') {
                                        return false;
                                    }
                                }
                            }
                            return stack.isEmpty();
                        }
                    }
                    """)
                .tests(List.of(
                    test("простые", "true", "\"()[]{}\""),
                    test("вложенные", "true", "\"{[]}\""),
                    test("пересечённые", "false", "\"([)]\""),
                    test("незакрытая", "false", "\"(\""),
                    test("пустая", "true", "\"\"")))
                .build(),

            TaskDef.builder()
                .id("algo-evenodd")
                .title("Сначала нечётные, потом чётные")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int[] reorderEvenOdd(int[] array)")
                .methodName("reorderEvenOdd")
                .paramTypes(List.of("int[]"))
                .description("Перестройте массив так, чтобы сначала шли все нечётные числа, "
                    + "а затем все чётные, сохраняя относительный порядок внутри групп. Отрицательные "
                    + "числа допустимы; пустой массив даёт пустой результат.")
                .starterCode("""
                    public class Solution {
                        public static int[] reorderEvenOdd(int[] array) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] reorderEvenOdd(int[] array) {
                            if (array == null || array.length == 0) {
                                return new int[0];
                            }
                            int[] result = new int[array.length];
                            int pos = 0;
                            for (int value : array) {
                                if (value % 2 != 0) {
                                    result[pos++] = value;
                                }
                            }
                            for (int value : array) {
                                if (value % 2 == 0) {
                                    result[pos++] = value;
                                }
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("1..10", "[1, 3, 5, 7, 9, 2, 4, 6, 8, 10]", "[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]"),
                    test("все нечётные", "[1, 3, 5]", "[1, 3, 5]"),
                    test("все чётные", "[2, 4]", "[2, 4]"),
                    test("пустой", "[]", "[]")))
                .build(),

            TaskDef.builder()
                .id("algo-second")
                .title("Второе по величине")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int secondLargest(int[] nums)")
                .methodName("secondLargest")
                .paramTypes(List.of("int[]"))
                .description("Верните второе по величине различное значение в массиве. Если его нет "
                    + "(длина < 2 или все значения равны) — верните -1.")
                .starterCode("""
                    public class Solution {
                        public static int secondLargest(int[] nums) {
                            // ваш код
                            return -1;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int secondLargest(int[] nums) {
                            if (nums == null || nums.length < 2) {
                                return -1;
                            }
                            long big = Long.MIN_VALUE;
                            long second = Long.MIN_VALUE;
                            for (int num : nums) {
                                if (num > big) {
                                    second = big;
                                    big = num;
                                } else if (num > second && num != big) {
                                    second = num;
                                }
                            }
                            return second == Long.MIN_VALUE ? -1 : (int) second;
                        }
                    }
                    """)
                .tests(List.of(
                    test("разные", "44", "[10, 15, 23, 11, 44, 13, 66, 1, 6, 17]"),
                    test("дубли максимума", "3", "[5, 5, 3]"),
                    test("все равны", "-1", "[7, 7, 7]"),
                    test("короткий", "-1", "[1]"),
                    test("MIN_VALUE", "-2147483648", "[0, -2147483648]")))
                .build(),

            TaskDef.builder()
                .id("algo-duplicate")
                .title("Есть ли дубликат")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("boolean containsDuplicate(int[] nums)")
                .methodName("containsDuplicate")
                .paramTypes(List.of("int[]"))
                .description("Верните true, если хотя бы одно значение встречается в массиве дважды, "
                    + "иначе false. Пустой массив и массив из одного элемента дают false. "
                    + "Решение должно работать за O(n).")
                .starterCode("""
                    import java.util.HashSet;
                    import java.util.Set;

                    public class Solution {
                        public static boolean containsDuplicate(int[] nums) {
                            // ваш код
                            return false;
                        }
                    }
                    """)
                .solution("""
                    import java.util.HashSet;
                    import java.util.Set;

                    public class Solution {
                        public static boolean containsDuplicate(int[] nums) {
                            Set<Integer> seen = new HashSet<>();
                            for (int num : nums) {
                                if (!seen.add(num)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    }
                    """)
                .tests(List.of(
                    test("дубликат в конце", "true", "[1, 2, 3, 1]"),
                    test("все уникальны", "false", "[1, 2, 3, 4]"),
                    test("пустой", "false", "[]"),
                    test("тройной повтор", "true", "[1, 1, 1]"),
                    test("дубликат в середине", "true", "[1, 2, 3, 2, 4]")))
                .build(),

            TaskDef.builder()
                .id("algo-kadane")
                .title("Максимальная сумма подмассива")
                .category("Алгоритмы")
                .difficulty("middle")
                .signature("int maxSubarraySum(int[] nums)")
                .methodName("maxSubarraySum")
                .paramTypes(List.of("int[]"))
                .description("Найдите максимальную сумму непрерывного подмассива. "
                    + "Массив не пустой и может содержать отрицательные числа.")
                .starterCode("""
                    public class Solution {
                        public static int maxSubarraySum(int[] nums) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int maxSubarraySum(int[] nums) {
                            int best = nums[0];
                            int current = nums[0];
                            for (int i = 1; i < nums.length; i++) {
                                current = Math.max(nums[i], current + nums[i]);
                                best = Math.max(best, current);
                            }
                            return best;
                        }
                    }
                    """)
                .tests(List.of(
                    test("классика", "6", "[-2, 1, -3, 4, -1, 2, 1, -5, 4]"),
                    test("один элемент", "1", "[1]"),
                    test("все отрицательные", "-1", "[-3, -1, -2]"),
                    test("с подъёмом", "6", "[5, -2, 3]")))
                .build(),

            TaskDef.builder()
                .id("algo-move-zeroes")
                .title("Нули в конец")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int[] moveZeroes(int[] nums)")
                .methodName("moveZeroes")
                .paramTypes(List.of("int[]"))
                .description("Переместите все нули в конец массива, сохранив порядок ненулевых элементов. "
                    + "Верните новый массив.")
                .starterCode("""
                    public class Solution {
                        public static int[] moveZeroes(int[] nums) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] moveZeroes(int[] nums) {
                            int[] result = new int[nums.length];
                            int pos = 0;
                            for (int num : nums) {
                                if (num != 0) {
                                    result[pos++] = num;
                                }
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("микс", "[1, 3, 12, 0, 0]", "[0, 1, 0, 3, 12]"),
                    test("один ноль", "[0]", "[0]"),
                    test("без нулей", "[1, 2]", "[1, 2]"),
                    test("только нули", "[0, 0, 0]", "[0, 0, 0]")))
                .build(),

            TaskDef.builder()
                .id("algo-binary-search")
                .title("Бинарный поиск")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int binarySearch(int[] nums, int target)")
                .methodName("binarySearch")
                .paramTypes(List.of("int[]", "int"))
                .description("Найдите индекс target в отсортированном по возрастанию массиве за O(log n). "
                    + "Если элемента нет или массив пуст — верните -1. Если target встречается несколько "
                    + "раз, верните любой из подходящих индексов.")
                .starterCode("""
                    public class Solution {
                        public static int binarySearch(int[] nums, int target) {
                            // ваш код
                            return -1;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int binarySearch(int[] nums, int target) {
                            int left = 0;
                            int right = nums.length - 1;
                            while (left <= right) {
                                int mid = left + (right - left) / 2;
                                if (nums[mid] == target) {
                                    return mid;
                                }
                                if (nums[mid] < target) {
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                            return -1;
                        }
                    }
                    """)
                .tests(List.of(
                    test("элемент есть", "4", "[-1, 0, 3, 5, 9, 12]", "9"),
                    test("элемента нет", "-1", "[-1, 0, 3, 5, 9, 12]", "2"),
                    test("пустой массив", "-1", "[]", "1"),
                    test("первый элемент", "0", "[1, 3, 5]", "1")))
                .build(),

            TaskDef.builder()
                .id("algo-first-common")
                .title("Первый общий элемент")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int firstCommon(int[] first, int[] second)")
                .methodName("firstCommon")
                .paramTypes(List.of("int[]", "int[]"))
                .description("Даны два массива, каждый отсортирован по возрастанию. Верните наименьшее "
                    + "значение, которое встречается в обоих массивах, или -1, если общих элементов нет. "
                    + "Любой массив может быть пустым.\n\nПримеры:\n"
                    + "- [1, 3, 5] и [2, 3, 4] → 3\n"
                    + "- [1, 2, 3] и [4, 5] → -1\n"
                    + "- [] и [1, 2] → -1")
                .starterCode("""
                    public class Solution {
                        public static int firstCommon(int[] first, int[] second) {
                            // ваш код
                            return -1;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int firstCommon(int[] first, int[] second) {
                            int i = 0;
                            int j = 0;
                            while (i < first.length && j < second.length) {
                                if (first[i] == second[j]) {
                                    return first[i];
                                }
                                if (first[i] < second[j]) {
                                    i++;
                                } else {
                                    j++;
                                }
                            }
                            return -1;
                        }
                    }
                    """)
                .tests(List.of(
                    test("есть общий", "3", "[1, 3, 5]", "[2, 3, 4]"),
                    test("нет общего", "-1", "[1, 2, 3]", "[4, 5]"),
                    test("первый пуст", "-1", "[]", "[1, 2]"),
                    test("второй короче", "2", "[2, 4, 6]", "[1, 2, 3]")))
                .build(),

            TaskDef.builder()
                .id("algo-merge-first-k")
                .title("Первые k элементов слияния")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int[] firstK(int[] first, int[] second, int k)")
                .methodName("firstK")
                .paramTypes(List.of("int[]", "int[]", "int"))
                .description("Даны два массива, каждый отсортирован по возрастанию, и целое k. Верните "
                    + "первые k элементов их объединения в порядке возрастания, сохраняя дубликаты. "
                    + "Если общая длина массивов меньше k, верните все элементы. Если k <= 0 — пустой "
                    + "массив. Массивы могут быть пустыми.\n\nПримеры:\n"
                    + "- [1, 3, 5] и [2, 4, 6], k = 4 → [1, 2, 3, 4]\n"
                    + "- [1, 2] и [3, 4], k = 10 → [1, 2, 3, 4]\n"
                    + "- [] и [2, 4, 6], k = 2 → [2, 4]\n"
                    + "- [1, 2] и [3], k = 0 → []")
                .starterCode("""
                    public class Solution {
                        public static int[] firstK(int[] first, int[] second, int k) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] firstK(int[] first, int[] second, int k) {
                            int limit = Math.min(k, first.length + second.length);
                            if (limit <= 0) {
                                return new int[0];
                            }
                            int[] result = new int[limit];
                            int i = 0;
                            int j = 0;
                            int pos = 0;
                            while (pos < limit) {
                                if (i >= first.length) {
                                    result[pos++] = second[j++];
                                } else if (j >= second.length) {
                                    result[pos++] = first[i++];
                                } else if (first[i] <= second[j]) {
                                    result[pos++] = first[i++];
                                } else {
                                    result[pos++] = second[j++];
                                }
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("первые четыре", "[1, 2, 3, 4]", "[1, 3, 5]", "[2, 4, 6]", "4"),
                    test("k больше длины", "[1, 2, 3, 4]", "[1, 2]", "[3, 4]", "10"),
                    test("первый пуст", "[2, 4]", "[]", "[2, 4, 6]", "2"),
                    test("k ноль", "[]", "[1, 2]", "[3]", "0"),
                    test("дубликаты сохраняются", "[1, 1, 1]", "[1, 1, 2]", "[1, 3]", "3")))
                .build(),

            TaskDef.builder()
                .id("algo-merge")
                .title("Слияние сортированных массивов")
                .category("Алгоритмы")
                .difficulty("easy")
                .signature("int[] mergeSorted(int[] first, int[] second)")
                .methodName("mergeSorted")
                .paramTypes(List.of("int[]", "int[]"))
                .description("Даны два массива, каждый из которых уже отсортирован по возрастанию. Слейте их в "
                    + "один отсортированный по возрастанию массив без использования готовой сортировки. Любой из "
                    + "массивов может быть пустым, одинаковые элементы сохраняются. Пример: [1, 3, 5] и "
                    + "[2, 4, 6] → [1, 2, 3, 4, 5, 6].")
                .starterCode("""
                    public class Solution {
                        public static int[] mergeSorted(int[] first, int[] second) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] mergeSorted(int[] first, int[] second) {
                            int[] result = new int[first.length + second.length];
                            int i = 0;
                            int j = 0;
                            int k = 0;
                            while (i < first.length && j < second.length) {
                                if (first[i] <= second[j]) {
                                    result[k++] = first[i++];
                                } else {
                                    result[k++] = second[j++];
                                }
                            }
                            while (i < first.length) {
                                result[k++] = first[i++];
                            }
                            while (j < second.length) {
                                result[k++] = second[j++];
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("равные длины", "[1, 2, 3, 4, 5, 6]", "[1, 3, 5]", "[2, 4, 6]"),
                    test("первый пуст", "[1, 2]", "[]", "[1, 2]"),
                    test("оба пусты", "[]", "[]", "[]"),
                    test("хвост второго", "[1, 2, 3, 10]", "[1, 3, 10]", "[2]")))
                .build(),

            TaskDef.builder()
                .id("algo-rotate")
                .title("Поворот массива")
                .category("Алгоритмы")
                .difficulty("middle")
                .signature("int[] rotateArray(int[] nums, int k)")
                .methodName("rotateArray")
                .paramTypes(List.of("int[]", "int"))
                .description("Сдвиньте массив вправо на k позиций и верните результат. k может быть "
                    + "больше длины массива или отрицательным (отрицательный сдвиг идёт влево). "
                    + "Пустой массив остаётся пустым.")
                .starterCode("""
                    public class Solution {
                        public static int[] rotateArray(int[] nums, int k) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] rotateArray(int[] nums, int k) {
                            int n = nums.length;
                            if (n == 0) {
                                return nums;
                            }
                            k = ((k % n) + n) % n;
                            int[] result = new int[n];
                            for (int i = 0; i < n; i++) {
                                result[(i + k) % n] = nums[i];
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("сдвиг на 3", "[5, 6, 7, 1, 2, 3, 4]", "[1, 2, 3, 4, 5, 6, 7]", "3"),
                    test("отрицательные", "[3, 99, -1, -100]", "[-1, -100, 3, 99]", "2"),
                    test("k больше длины", "[1]", "[1]", "5"),
                    test("отрицательный k", "[2, 3, 4, 1]", "[1, 2, 3, 4]", "-1"),
                    test("пустой", "[]", "[]", "2")))
                .build(),

            TaskDef.builder()
                .id("algo-majority")
                .title("Элемент большинства")
                .category("Алгоритмы")
                .difficulty("middle")
                .signature("int majorityElement(int[] nums)")
                .methodName("majorityElement")
                .paramTypes(List.of("int[]"))
                .description("Найдите элемент, который встречается строго больше n/2 раз. Такой элемент "
                    + "гарантированно есть. Решение должно работать за O(n).")
                .starterCode("""
                    public class Solution {
                        public static int majorityElement(int[] nums) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int majorityElement(int[] nums) {
                            int candidate = nums[0];
                            int count = 0;
                            for (int num : nums) {
                                if (count == 0) {
                                    candidate = num;
                                }
                                count += num == candidate ? 1 : -1;
                            }
                            return candidate;
                        }
                    }
                    """)
                .tests(List.of(
                    test("короткий", "3", "[3, 2, 3]"),
                    test("длинный", "2", "[2, 2, 1, 1, 1, 2, 2]"),
                    test("один элемент", "1", "[1]"),
                    test("все одинаковые", "7", "[7, 7, 7, 7]")))
                .build(),

            TaskDef.builder()
                .id("algo-anagram")
                .title("Анаграммы")
                .category("Строки")
                .difficulty("easy")
                .signature("boolean isAnagram(String first, String second)")
                .methodName("isAnagram")
                .paramTypes(List.of("String", "String"))
                .description("Верните true, если одна строка является анаграммой другой: те же буквы "
                    + "в том же количестве. Регистр важен, строки состоят из строчных латинских букв.")
                .starterCode("""
                    public class Solution {
                        public static boolean isAnagram(String first, String second) {
                            // ваш код
                            return false;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static boolean isAnagram(String first, String second) {
                            if (first.length() != second.length()) {
                                return false;
                            }
                            int[] counts = new int[26];
                            for (int i = 0; i < first.length(); i++) {
                                counts[first.charAt(i) - 'a']++;
                                counts[second.charAt(i) - 'a']--;
                            }
                            for (int count : counts) {
                                if (count != 0) {
                                    return false;
                                }
                            }
                            return true;
                        }
                    }
                    """)
                .tests(List.of(
                    test("anagram/nagaram", "true", "\"anagram\"", "\"nagaram\""),
                    test("rat/car", "false", "\"rat\"", "\"car\""),
                    test("одна буква", "true", "\"a\"", "\"a\""),
                    test("разная длина", "false", "\"ab\"", "\"a\"")))
                .build(),

            TaskDef.builder()
                .id("algo-product-except-self")
                .title("Произведение всех, кроме себя")
                .category("Алгоритмы")
                .difficulty("middle")
                .signature("int[] productExceptSelf(int[] nums)")
                .methodName("productExceptSelf")
                .paramTypes(List.of("int[]"))
                .description("Верните массив, где result[i] — произведение всех элементов nums, кроме "
                    + "nums[i]. Решите без деления и за O(n). Массив непустой, элементы могут быть "
                    + "отрицательными и нулями; для одного элемента ответ [1]. Например, [1, 2, 3, 4] → "
                    + "[24, 12, 8, 6], [-1, 1, 0, -3, 3] → [0, 0, 9, 0, 0].")
                .starterCode("""
                    public class Solution {
                        public static int[] productExceptSelf(int[] nums) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] productExceptSelf(int[] nums) {
                            int[] result = new int[nums.length];
                            int prefix = 1;
                            for (int i = 0; i < nums.length; i++) {
                                result[i] = prefix;
                                prefix *= nums[i];
                            }
                            int suffix = 1;
                            for (int i = nums.length - 1; i >= 0; i--) {
                                result[i] *= suffix;
                                suffix *= nums[i];
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("1 2 3 4", "[24, 12, 8, 6]", "[1, 2, 3, 4]"),
                    test("с нулём", "[0, 0, 9, 0, 0]", "[-1, 1, 0, -3, 3]"),
                    test("два элемента", "[3, 2]", "[2, 3]"),
                    test("один элемент", "[1]", "[5]")))
                .build());
    }

    // ============================ СТРИМЫ ============================

    private static List<TaskDef> streams() {
        return List.of(
            TaskDef.builder()
                .id("stream-page")
                .title("Постраничный вывод")
                .category("Стримы")
                .difficulty("middle")
                .signature("List<Integer> getPage(List<Integer> numbers, int page, int pageSize)")
                .methodName("getPage")
                .paramTypes(List.of("List<Integer>", "int", "int"))
                .description("Оставьте только положительные числа, уберите повторы, отсортируйте по убыванию "
                    + "и верните страницу с номером page (с 0) размером pageSize.")
                .starterCode("""
                    import java.util.Comparator;
                    import java.util.List;

                    public class Solution {
                        public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.Comparator;
                    import java.util.List;

                    public class Solution {
                        public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                            return numbers.stream()
                                .filter(n -> n > 0)
                                .distinct()
                                .sorted(Comparator.reverseOrder())
                                .skip((long) page * pageSize)
                                .limit(pageSize)
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("страница 0", "[12, 8, 7, 5]",
                        "[5, -3, 8, 5, 0, 12, 8, 7, 1, -10, 12, 3]", "0", "4"),
                    test("страница 1", "[3, 1]",
                        "[5, -3, 8, 5, 0, 12, 8, 7, 1, -10, 12, 3]", "1", "4"),
                    test("за границей", "[]", "[5, -3, 8]", "2", "4")))
                .build(),

            TaskDef.builder()
                .id("stream-corporate")
                .title("Корпоративные получатели")
                .category("Стримы")
                .difficulty("middle")
                .signature("List<String> corporateRecipients(List<List<String>> mailingLists)")
                .methodName("corporateRecipients")
                .paramTypes(List.of("List<List<String>>"))
                .description("Из нескольких списков рассылки верните уникальные адреса домена @company.com "
                    + "в нижнем регистре, по алфавиту. Пробелы по краям адресов обрежьте; "
                    + "mycompany.com не считается.")
                .starterCode("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                            return mailingLists.stream()
                                .flatMap(List::stream)
                                .map(String::trim)
                                .map(String::toLowerCase)
                                .filter(mail -> mail.endsWith("@company.com"))
                                .distinct()
                                .sorted()
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("микс доменов", "[anna@company.com, ivan@company.com]",
                        "[[\"Ivan@company.com\", \" anna@COMPANY.com \", \"spam@gmail.com\"], "
                            + "[\"hacker@mycompany.com\", \"anna@company.com\"]]"),
                    test("пусто", "[]", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-second-salary")
                .title("Вторая зарплата")
                .category("Стримы")
                .difficulty("middle")
                .signature("Optional<Integer> secondHighestSalary(List<Integer> salaries)")
                .methodName("secondHighestSalary")
                .paramTypes(List.of("List<Integer>"))
                .description("Найдите вторую по величине различную зарплату. Если различных значений меньше "
                    + "двух — верните Optional.empty().")
                .starterCode("""
                    import java.util.List;
                    import java.util.Optional;

                    public class Solution {
                        public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                            // ваш код (только stream)
                            return Optional.empty();
                        }
                    }
                    """)
                .solution("""
                    import java.util.Comparator;
                    import java.util.List;
                    import java.util.Optional;

                    public class Solution {
                        public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                            return salaries.stream()
                                .distinct()
                                .sorted(Comparator.reverseOrder())
                                .skip(1)
                                .findFirst();
                        }
                    }
                    """)
                .tests(List.of(
                    test("повторы максимума", "4000", "[3000, 5000, 5000, 4000, 2500]"),
                    test("все равны", "null", "[3000, 3000]"),
                    test("один", "null", "[7000]")))
                .build(),

            TaskDef.builder()
                .id("stream-frequent")
                .title("Частые логины")
                .category("Стримы")
                .difficulty("middle")
                .signature("List<String> frequentUsers(List<String> loginEvents, int minCount)")
                .methodName("frequentUsers")
                .paramTypes(List.of("List<String>", "int"))
                .description("Верните логины (lowercase, trimmed), встречающиеся не реже minCount раз, "
                    + "уникальные и по алфавиту. Пустые строки игнорируются.")
                .starterCode("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                            return loginEvents.stream()
                                .map(String::trim)
                                .map(String::toLowerCase)
                                .filter(s -> !s.isEmpty())
                                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                                .entrySet().stream()
                                .filter(e -> e.getValue() >= minCount)
                                .map(Map.Entry::getKey)
                                .sorted()
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("minCount=2", "[anna, ivan]",
                        "[\"Ivan\", \"anna\", \"IVAN \", \"boris\", \"Anna\", \"ivan\", \" \", \"\", \"anna\"]", "2"),
                    test("minCount=4", "[]", "[\"Ivan\", \"anna\", \"IVAN \"]", "4")))
                .build(),

            TaskDef.builder()
                .id("stream-flatten")
                .title("Выравнивание списков")
                .category("Стримы")
                .difficulty("easy")
                .signature("List<String> flatten(List<List<String>> listOfLists)")
                .methodName("flatten")
                .paramTypes(List.of("List<List<String>>"))
                .description("Слейте список списков строк в один плоский список, сохранив порядок элементов.")
                .starterCode("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> flatten(List<List<String>> listOfLists) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> flatten(List<List<String>> listOfLists) {
                            return listOfLists.stream()
                                .flatMap(List::stream)
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("три группы", "[a, b, c, d, e, f]", "[[\"a\", \"b\", \"c\"], [\"d\", \"e\"], [\"f\"]]"),
                    test("пусто", "[]", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-group-letter")
                .title("Группировка по первой букве")
                .category("Стримы")
                .difficulty("middle")
                .signature("Map<String, List<String>> groupByFirstLetter(List<String> words)")
                .methodName("groupByFirstLetter")
                .paramTypes(List.of("List<String>"))
                .description("Сгруппируйте слова по первой букве. Слова приведите к нижнему регистру, "
                    + "обрежьте пробелы, уберите пустые и повторы. Ключи и слова внутри групп должны "
                    + "идти по алфавиту.")
                .starterCode("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.TreeMap;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                            // ваш код (только stream)
                            return Map.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.TreeMap;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                            return words.stream()
                                .map(String::trim)
                                .map(String::toLowerCase)
                                .filter(w -> !w.isEmpty())
                                .distinct()
                                .sorted()
                                .collect(Collectors.groupingBy(
                                    w -> w.substring(0, 1),
                                    TreeMap::new,
                                    Collectors.toList()));
                        }
                    }
                    """)
                .tests(List.of(
                    test("три буквы", "{a=[apple, avocado], b=[banana, blueberry], c=[cherry]}",
                        "[\"Apple\", \"avocado\", \"Banana\", \"blueberry\", \"Cherry\"]"),
                    test("дубли и пробелы", "{a=[ant], b=[bear]}", "[\"Ant\", \" ant \", \" Bear \"]"),
                    test("пусто", "{}", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-even-squares")
                .title("Сумма квадратов чётных")
                .category("Стримы")
                .difficulty("easy")
                .signature("int sumEvenSquares(List<Integer> numbers)")
                .methodName("sumEvenSquares")
                .paramTypes(List.of("List<Integer>"))
                .description("Просуммируйте квадраты чётных чисел. Отрицательные чётные "
                    + "тоже участвуют. Пустой список даёт 0.")
                .starterCode("""
                    import java.util.List;

                    public class Solution {
                        public static int sumEvenSquares(List<Integer> numbers) {
                            // ваш код (только stream)
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;

                    public class Solution {
                        public static int sumEvenSquares(List<Integer> numbers) {
                            if (numbers == null) {
                                return 0;
                            }
                            return numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .mapToInt(n -> n * n)
                                .sum();
                        }
                    }
                    """)
                .tests(List.of(
                    test("1 2 3 4", "20", "[1, 2, 3, 4]"),
                    test("отрицательное чётное", "4", "[-2, 0, 5]"),
                    test("нет чётных", "0", "[-3, 7]"),
                    test("пусто", "0", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-top-earners")
                .title("Топ зарплат")
                .category("Стримы")
                .difficulty("middle")
                .signature("List<String> topEarners(List<String> employees, int n)")
                .methodName("topEarners")
                .paramTypes(List.of("List<String>", "int"))
                .description("Строки вида \"имя:зарплата\". Верните имена n самых высокооплачиваемых "
                    + "сотрудников в нижнем регистре. Пробелы вокруг имени и зарплаты обрежьте, "
                    + "строки без \":\" пропустите. При равной зарплате — по алфавиту. n может быть 0.")
                .starterCode("""
                    import java.util.List;
                    import java.util.Map;

                    public class Solution {
                        public static List<String> topEarners(List<String> employees, int n) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.Map;

                    public class Solution {
                        public static List<String> topEarners(List<String> employees, int n) {
                            return employees.stream()
                                .filter(s -> s.contains(":"))
                                .map(s -> Map.entry(
                                    s.substring(0, s.indexOf(':')).trim().toLowerCase(),
                                    Integer.parseInt(s.substring(s.indexOf(':') + 1).trim())))
                                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                    .thenComparing(Map.Entry.comparingByKey()))
                                .limit(n)
                                .map(Map.Entry::getKey)
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("топ-2", "[olga, anna]",
                        "[\"ivan:5000\", \"anna:7000\", \"boris:5000\", \"olga:9000\"]", "2"),
                    test("равные зарплаты", "[alice, bob]",
                        "[\"bob:100\", \"alice:100\", \"carol:50\"]", "2"),
                    test("n = 0", "[]", "[\"ivan:5000\"]", "0")))
                .build(),

            TaskDef.builder()
                .id("stream-parity")
                .title("Чётные и нечётные")
                .category("Стримы")
                .difficulty("easy")
                .signature("Map<String, List<Integer>> partitionByParity(List<Integer> numbers)")
                .methodName("partitionByParity")
                .paramTypes(List.of("List<Integer>"))
                .description("Разложите числа на две группы: \"even\" и \"odd\", сохранив порядок. "
                    + "Ключи должны идти по алфавиту (even, затем odd). Пустая группа остаётся в ответе "
                    + "со списком [].")
                .starterCode("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.TreeMap;

                    public class Solution {
                        public static Map<String, List<Integer>> partitionByParity(List<Integer> numbers) {
                            // ваш код (только stream)
                            return Map.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.TreeMap;

                    public class Solution {
                        public static Map<String, List<Integer>> partitionByParity(List<Integer> numbers) {
                            Map<String, List<Integer>> result = new TreeMap<>();
                            result.put("even", numbers.stream().filter(n -> n % 2 == 0).toList());
                            result.put("odd", numbers.stream().filter(n -> n % 2 != 0).toList());
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("1..6", "{even=[2, 4, 6], odd=[1, 3, 5]}", "[1, 2, 3, 4, 5, 6]"),
                    test("пусто", "{even=[], odd=[]}", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-top-words")
                .title("Самые частые слова")
                .category("Стримы")
                .difficulty("middle")
                .signature("List<String> topWords(List<String> words, int n)")
                .methodName("topWords")
                .paramTypes(List.of("List<String>", "int"))
                .description("Верните n самых частых слов: lowercase, пробелы по краям обрежьте, "
                    + "пустые после обрезки строки пропустите. При равной частоте — по алфавиту.")
                .starterCode("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static List<String> topWords(List<String> words, int n) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static List<String> topWords(List<String> words, int n) {
                            return words.stream()
                                .map(String::trim)
                                .map(String::toLowerCase)
                                .filter(w -> !w.isEmpty())
                                .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                                .entrySet().stream()
                                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                    .thenComparing(Map.Entry.comparingByKey()))
                                .limit(n)
                                .map(Map.Entry::getKey)
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("топ-2", "[sql, java]", "[\"Java\", \"java\", \"SQL\", \"sql\", \"sql\", \"Kotlin\"]", "2"),
                    test("равные частоты", "[a, b]", "[\"b\", \"a\"]", "2"),
                    test("n = 0", "[]", "[\"a\"]", "0")))
                .build(),

            TaskDef.builder()
                .id("stream-pairs")
                .title("Все пары имён")
                .category("Стримы")
                .difficulty("middle")
                .signature("List<String> pairNames(List<String> firstNames, List<String> lastNames)")
                .methodName("pairNames")
                .paramTypes(List.of("List<String>", "List<String>"))
                .description("Составьте все возможные пары \"Имя Фамилия\": пробелы по краям обрежьте, "
                    + "строки, пустые после обрезки, пропустите; повторы не удаляйте. "
                    + "Отсортируйте результат по алфавиту.")
                .starterCode("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                            if (firstNames == null || lastNames == null) {
                                return List.of();
                            }
                            return firstNames.stream()
                                .map(String::trim)
                                .filter(s -> !s.isEmpty())
                                .flatMap(first -> lastNames.stream()
                                    .map(String::trim)
                                    .filter(s -> !s.isEmpty())
                                    .map(last -> first + " " + last))
                                .sorted()
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("2 x 2", "[Anna Ivanova, Anna Petrov, Ivan Ivanova, Ivan Petrov]",
                        "[\"Ivan\", \"Anna\"]", "[\"Petrov\", \"Ivanova\"]"),
                    test("пустая фамилия", "[]", "[\"Ivan\"]", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-salary-dept")
                .title("Фонд оплаты по отделам")
                .category("Стримы")
                .difficulty("middle")
                .signature("Map<String, Integer> totalSalaryByDepartment(List<String> records)")
                .methodName("totalSalaryByDepartment")
                .paramTypes(List.of("List<String>"))
                .description("Строки вида \"отдел;имя;зарплата\". Посчитайте суммарный фонд оплаты каждого "
                    + "отдела. Пробелы вокруг полей обрежьте, пустые строки и строки без трёх полей "
                    + "пропустите. Отделы в нижнем регистре; ключи (отделы) должны идти по алфавиту.")
                .starterCode("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.TreeMap;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                            // ваш код (только stream)
                            return Map.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.Map;
                    import java.util.TreeMap;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                            return records.stream()
                                .map(String::trim)
                                .filter(s -> !s.isEmpty())
                                .map(s -> s.split(";"))
                                .filter(parts -> parts.length >= 3)
                                .collect(Collectors.groupingBy(
                                    parts -> parts[0].trim().toLowerCase(),
                                    TreeMap::new,
                                    Collectors.summingInt(parts -> Integer.parseInt(parts[2].trim()))));
                        }
                    }
                    """)
                .tests(List.of(
                    test("два отдела", "{hr=80, it=220}",
                        "[\"it;ivan;100\", \"hr;olga;80\", \"it;anna;120\"]"),
                    test("один отдел", "{sales=120}", "[\"sales;anna;50\", \"sales;olga;70\"]"),
                    test("пусто", "{}", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-longest-words")
                .title("Самые длинные слова")
                .category("Стримы")
                .difficulty("easy")
                .signature("List<String> longestWords(List<String> words)")
                .methodName("longestWords")
                .paramTypes(List.of("List<String>"))
                .description("Верните все слова максимальной длины: без повторов, по алфавиту. "
                    + "Пустой список даёт пустой результат.")
                .starterCode("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> longestWords(List<String> words) {
                            // ваш код (только stream)
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;

                    public class Solution {
                        public static List<String> longestWords(List<String> words) {
                            int max = words.stream().mapToInt(String::length).max().orElse(0);
                            return words.stream()
                                .filter(w -> w.length() == max)
                                .distinct()
                                .sorted()
                                .toList();
                        }
                    }
                    """)
                .tests(List.of(
                    test("два лидера", "[kotlin, spring]",
                        "[\"java\", \"kotlin\", \"spring\", \"scala\", \"react\"]"),
                    test("повторы", "[ccc]", "[\"a\", \"bb\", \"bb\", \"ccc\"]"),
                    test("равная длина", "[ab, cd]", "[\"ab\", \"cd\"]"),
                    test("пусто", "[]", "[]")))
                .build(),

            TaskDef.builder()
                .id("stream-concat")
                .title("Склейка имён")
                .category("Стримы")
                .difficulty("easy")
                .signature("String concatNames(List<String> names)")
                .methodName("concatNames")
                .paramTypes(List.of("List<String>"))
                .description("Обрежьте пробелы, приведите имена к нижнему регистру, уберите пустые, "
                    + "отсортируйте и склейте через запятую с пробелом.")
                .starterCode("""
                    import java.util.List;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static String concatNames(List<String> names) {
                            // ваш код (только stream)
                            return "";
                        }
                    }
                    """)
                .solution("""
                    import java.util.List;
                    import java.util.stream.Collectors;

                    public class Solution {
                        public static String concatNames(List<String> names) {
                            return names.stream()
                                .map(String::trim)
                                .map(String::toLowerCase)
                                .filter(s -> !s.isEmpty())
                                .sorted()
                                .collect(Collectors.joining(", "));
                        }
                    }
                    """)
                .tests(List.of(
                    test("три имени", "anna, boris, ivan", "[\"Ivan\", \" Anna \", \"\", \"boris\"]"),
                    test("пусто", "", "[]")))
                .build());
    }

    // ============================ ДЕРЕВЬЯ ============================

    private static final String TREE_HEADER = """
        public class Solution {

            public static class TreeNode {
                public int val;
                public TreeNode left;
                public TreeNode right;

                public TreeNode(int val) {
                    this.val = val;
                }
            }
        """.stripIndent();

    private static String treeStarter(String signature) {
        return treeStarter("", signature);
    }

    private static String treeStarter(String imports, String signature) {
        String head = imports == null || imports.isBlank()
            ? ""
            : imports.stripIndent().stripTrailing() + "\n\n";
        return head + TREE_HEADER + "\n    public static " + signature + " {\n"
            + "        // ваш код\n    }\n}\n";
    }

    private static String treeStarterWithField(String field, String signature, String returnValue) {
        return TREE_HEADER + "\n    " + field + "\n\n    public static " + signature + " {\n"
            + "        // ваш код\n"
            + "        return " + returnValue + ";\n"
            + "    }\n}\n";
    }

    private static String treeSolution(String body) {
        return treeSolution("", body);
    }

    private static String treeSolution(String imports, String body) {
        String head = imports == null || imports.isBlank()
            ? ""
            : imports.stripIndent().stripTrailing() + "\n\n";
        return head + TREE_HEADER + "\n" + body.stripIndent().stripTrailing().indent(4) + "}\n";
    }

    private static List<TaskDef> trees() {
        return List.of(
            TaskDef.builder()
                .id("tree-max-depth")
                .title("Глубина дерева")
                .category("Деревья")
                .difficulty("easy")
                .signature("int maxDepth(TreeNode root)")
                .methodName("maxDepth")
                .paramTypes(List.of("TreeNode"))
                .description("Верните максимальную глубину дерева — количество узлов на самом длинном пути "
                    + "от корня до листа. Пустое дерево имеет глубину 0.")
                .starterCode(treeStarter("int maxDepth(TreeNode root)"))
                .solution(treeSolution("""
                    public static int maxDepth(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
                    }
                    """))
                .tests(List.of(
                    test("полное дерево", "3", "[3, 9, 20, null, null, 15, 7]"),
                    test("одна ветка", "2", "[1, null, 2]"),
                    test("пусто", "0", "null"),
                    test("неполное", "3", "[1, 2, 3, 4, null, null, 5]")))
                .build(),

            TaskDef.builder()
                .id("tree-min-depth")
                .title("Минимальная глубина")
                .category("Деревья")
                .difficulty("middle")
                .signature("int minDepth(TreeNode root)")
                .methodName("minDepth")
                .paramTypes(List.of("TreeNode"))
                .description("Верните минимальную глубину — количество узлов на кратчайшем пути от корня "
                    + "до листа. Не путайте с высотой поддерева: путь обязан заканчиваться листом, поэтому "
                    + "у узла с одним ребёнком нельзя считать пустого второго ребёнка листом. "
                    + "Для пустого дерева верните 0.")
                .starterCode(treeStarter("int minDepth(TreeNode root)"))
                .solution(treeSolution("""
                    public static int minDepth(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        if (root.left == null) {
                            return 1 + minDepth(root.right);
                        }
                        if (root.right == null) {
                            return 1 + minDepth(root.left);
                        }
                        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
                    }
                    """))
                .tests(List.of(
                    test("полное дерево", "2", "[3, 9, 20, null, null, 15, 7]"),
                    test("длинная ветка", "5", "[2, null, 3, null, 4, null, 5, null, 6]"),
                    test("один узел", "1", "[1]"),
                    test("пусто", "0", "null")))
                .build(),

            TaskDef.builder()
                .id("tree-count-nodes")
                .title("Количество узлов")
                .category("Деревья")
                .difficulty("easy")
                .signature("int countNodes(TreeNode root)")
                .methodName("countNodes")
                .paramTypes(List.of("TreeNode"))
                .description("Посчитайте количество узлов в бинарном дереве. Пустое дерево содержит 0 узлов.")
                .starterCode(treeStarter("int countNodes(TreeNode root)"))
                .solution(treeSolution("""
                    public static int countNodes(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 1 + countNodes(root.left) + countNodes(root.right);
                    }
                    """))
                .tests(List.of(
                    test("шесть узлов", "6", "[1, 2, 3, 4, 5, 6]"),
                    test("один узел", "1", "[1]"),
                    test("пусто", "0", "null"),
                    test("неполное", "3", "[1, 2, null, 3]")))
                .build(),

            TaskDef.builder()
                .id("tree-count-even")
                .title("Чётные узлы")
                .category("Деревья")
                .difficulty("easy")
                .signature("int countEven(TreeNode node)")
                .methodName("countEven")
                .paramTypes(List.of("TreeNode"))
                .description("Посчитайте количество узлов дерева с чётным значением. Дерево задаётся "
                    + "level-order списком, где null означает отсутствие потомка.")
                .starterCode(treeStarter("int countEven(TreeNode node)"))
                .solution(treeSolution("""
                    public static int countEven(TreeNode node) {
                        if (node == null) {
                            return 0;
                        }
                        int count = node.val % 2 == 0 ? 1 : 0;
                        return count + countEven(node.left) + countEven(node.right);
                    }
                    """))
                .tests(List.of(
                    test("все чётные", "4", "[10, 8, 4, null, 6]"),
                    test("микс", "2", "[1, 2, 3, 4, 5]"),
                    test("пусто", "0", "null")))
                .build(),

            TaskDef.builder()
                .id("tree-count-leaves")
                .title("Листья")
                .category("Деревья")
                .difficulty("easy")
                .signature("int countLeaves(TreeNode node)")
                .methodName("countLeaves")
                .paramTypes(List.of("TreeNode"))
                .description("Посчитайте количество листьев — узлов, у которых оба потомка null.")
                .starterCode(treeStarter("int countLeaves(TreeNode node)"))
                .solution(treeSolution("""
                    public static int countLeaves(TreeNode node) {
                        if (node == null) {
                            return 0;
                        }
                        if (node.left == null && node.right == null) {
                            return 1;
                        }
                        return countLeaves(node.left) + countLeaves(node.right);
                    }
                    """))
                .tests(List.of(
                    test("полное", "3", "[1, 2, 3, 4, 5]"),
                    test("один корень", "1", "[1]"),
                    test("пусто", "0", "null")))
                .build(),

            TaskDef.builder()
                .id("tree-sum-depth")
                .title("Сумма на глубине")
                .category("Деревья")
                .difficulty("middle")
                .signature("int sumAtDepth(TreeNode node, int depth)")
                .methodName("sumAtDepth")
                .paramTypes(List.of("TreeNode", "int"))
                .description("Просуммируйте значения узлов на заданной глубине (корень — глубина 0). "
                    + "Если такой глубины нет — верните 0.")
                .starterCode(treeStarter("int sumAtDepth(TreeNode node, int depth)"))
                .solution(treeSolution("""
                    public static int sumAtDepth(TreeNode node, int depth) {
                        return helper(node, depth, 0);
                    }

                    private static int helper(TreeNode node, int target, int current) {
                        if (node == null) {
                            return 0;
                        }
                        if (target == current) {
                            return node.val;
                        }
                        return helper(node.left, target, current + 1)
                            + helper(node.right, target, current + 1);
                    }
                    """))
                .tests(List.of(
                    test("глубина 2", "21", "[5, 3, 8, 1, 4, 7, 9]", "2"),
                    test("корень", "5", "[5, 3, 8]", "0"),
                    test("нет узлов", "0", "[5, 3, 8]", "5")))
                .build(),

            TaskDef.builder()
                .id("tree-diameter")
                .title("Диаметр дерева")
                .category("Деревья")
                .difficulty("middle")
                .signature("int diameterOfBinaryTree(TreeNode root)")
                .methodName("diameterOfBinaryTree")
                .paramTypes(List.of("TreeNode"))
                .description("Верните диаметр дерева — число рёбер на самом длинном пути между любыми двумя "
                    + "узлами. Путь не обязан проходить через корень. Решение должно быть за O(n).")
                .starterCode(treeStarterWithField("private static int best = 0;",
                    "int diameterOfBinaryTree(TreeNode root)", "0"))
                .solution(treeSolution("""
                    private static int best;

                    public static int diameterOfBinaryTree(TreeNode root) {
                        best = 0;
                        height(root);
                        return best;
                    }

                    private static int height(TreeNode node) {
                        if (node == null) {
                            return 0;
                        }
                        int left = height(node.left);
                        int right = height(node.right);
                        best = Math.max(best, left + right);
                        return 1 + Math.max(left, right);
                    }
                    """))
                .tests(List.of(
                    test("классика", "3", "[1, 2, 3, 4, 5]"),
                    test("два узла", "1", "[1, 2]"),
                    test("один узел", "0", "[1]"),
                    test("через корень", "4", "[1, 2, 3, 4, null, null, 5]")))
                .build(),

            TaskDef.builder()
                .id("tree-all-positive")
                .title("Все положительные")
                .category("Деревья")
                .difficulty("easy")
                .signature("boolean allPositive(TreeNode node)")
                .methodName("allPositive")
                .paramTypes(List.of("TreeNode"))
                .description("Верните true, если все значения узлов строго больше нуля. "
                    + "Пустое дерево считается подходящим.")
                .starterCode(treeStarter("boolean allPositive(TreeNode node)"))
                .solution(treeSolution("""
                    public static boolean allPositive(TreeNode node) {
                        if (node == null) {
                            return true;
                        }
                        return node.val > 0 && allPositive(node.left) && allPositive(node.right);
                    }
                    """))
                .tests(List.of(
                    test("все положительные", "true", "[5, 3, 8, 1, 4, 7, 9]"),
                    test("есть отрицательный", "false", "[5, -3, 8]"),
                    test("пусто", "true", "null"),
                    test("есть ноль", "false", "[1, 0, 2]")))
                .build(),

            TaskDef.builder()
                .id("tree-contains")
                .title("Поиск значения")
                .category("Деревья")
                .difficulty("easy")
                .signature("boolean contains(TreeNode node, int target)")
                .methodName("contains")
                .paramTypes(List.of("TreeNode", "int"))
                .description("Верните true, если в дереве есть узел со значением target.")
                .starterCode(treeStarter("boolean contains(TreeNode node, int target)"))
                .solution(treeSolution("""
                    public static boolean contains(TreeNode node, int target) {
                        if (node == null) {
                            return false;
                        }
                        return node.val == target
                            || contains(node.left, target)
                            || contains(node.right, target);
                    }
                    """))
                .tests(List.of(
                    test("есть", "true", "[5, 3, 8]", "8"),
                    test("нет", "false", "[5, 3, 8]", "9"),
                    test("пусто", "false", "null", "1")))
                .build(),

            TaskDef.builder()
                .id("tree-balanced")
                .title("Сбалансированное дерево")
                .category("Деревья")
                .difficulty("easy")
                .signature("boolean isBalanced(TreeNode root)")
                .methodName("isBalanced")
                .paramTypes(List.of("TreeNode"))
                .description("Дерево сбалансировано, если для каждого узла высоты его левого и правого "
                    + "поддеревьев отличаются не больше чем на 1.")
                .starterCode(treeStarter("boolean isBalanced(TreeNode root)"))
                .solution(treeSolution("""
                    public static boolean isBalanced(TreeNode root) {
                        return checkHeight(root) != -1;
                    }

                    private static int checkHeight(TreeNode node) {
                        if (node == null) {
                            return 0;
                        }
                        int left = checkHeight(node.left);
                        if (left == -1) {
                            return -1;
                        }
                        int right = checkHeight(node.right);
                        if (right == -1) {
                            return -1;
                        }
                        if (Math.abs(left - right) > 1) {
                            return -1;
                        }
                        return 1 + Math.max(left, right);
                    }
                    """))
                .tests(List.of(
                    test("сбалансировано", "true", "[3, 9, 20, null, null, 15, 7]"),
                    test("перекос", "false", "[1, 2, 2, 3, 3, null, null, 4, 4]"),
                    test("пусто", "true", "null"),
                    test("маленькое", "true", "[1, 2, 3]")))
                .build(),

            TaskDef.builder()
                .id("tree-symmetric")
                .title("Симметричное дерево")
                .category("Деревья")
                .difficulty("easy")
                .signature("boolean isSymmetric(TreeNode root)")
                .methodName("isSymmetric")
                .paramTypes(List.of("TreeNode"))
                .description("Проверьте, является ли дерево зеркально симметричным относительно корня.")
                .starterCode(treeStarter("boolean isSymmetric(TreeNode root)"))
                .solution(treeSolution("""
                    public static boolean isSymmetric(TreeNode root) {
                        return root == null || mirror(root.left, root.right);
                    }

                    private static boolean mirror(TreeNode left, TreeNode right) {
                        if (left == null && right == null) {
                            return true;
                        }
                        if (left == null || right == null) {
                            return false;
                        }
                        return left.val == right.val
                            && mirror(left.left, right.right)
                            && mirror(left.right, right.left);
                    }
                    """))
                .tests(List.of(
                    test("симметричное", "true", "[1, 2, 2, 3, 4, 4, 3]"),
                    test("не симметричное", "false", "[1, 2, 2, null, 3, null, 3]"),
                    test("один узел", "true", "[1]"),
                    test("пусто", "true", "null")))
                .build(),

            TaskDef.builder()
                .id("tree-same")
                .title("Одинаковые деревья")
                .category("Деревья")
                .difficulty("easy")
                .signature("boolean isSameTree(TreeNode first, TreeNode second)")
                .methodName("isSameTree")
                .paramTypes(List.of("TreeNode", "TreeNode"))
                .description("Верните true, если два дерева структурно одинаковы и значения всех "
                    + "соответствующих узлов совпадают.")
                .starterCode(treeStarter("boolean isSameTree(TreeNode first, TreeNode second)"))
                .solution(treeSolution("""
                    public static boolean isSameTree(TreeNode first, TreeNode second) {
                        if (first == null && second == null) {
                            return true;
                        }
                        if (first == null || second == null) {
                            return false;
                        }
                        return first.val == second.val
                            && isSameTree(first.left, second.left)
                            && isSameTree(first.right, second.right);
                    }
                    """))
                .tests(List.of(
                    test("одинаковые", "true", "[1, 2, 3]", "[1, 2, 3]"),
                    test("разная структура", "false", "[1, 2]", "[1, null, 2]"),
                    test("оба пустые", "true", "null", "null"),
                    test("разные значения", "false", "[1, 2, 1]", "[1, 1, 2]")))
                .build(),

            TaskDef.builder()
                .id("tree-inorder")
                .title("Симметричный обход")
                .category("Деревья")
                .difficulty("easy")
                .signature("List<Integer> inorderTraversal(TreeNode root)")
                .methodName("inorderTraversal")
                .paramTypes(List.of("TreeNode"))
                .description("Верните значения узлов в порядке in-order: левое поддерево, корень, "
                    + "правое поддерево.")
                .starterCode(treeStarter("""
                    import java.util.ArrayList;
                    import java.util.List;
                    """, "List<Integer> inorderTraversal(TreeNode root)"))
                .solution(treeSolution("""
                    import java.util.ArrayList;
                    import java.util.List;
                    """, """
                    public static List<Integer> inorderTraversal(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        inorder(root, result);
                        return result;
                    }

                    private static void inorder(TreeNode node, List<Integer> result) {
                        if (node == null) {
                            return;
                        }
                        inorder(node.left, result);
                        result.add(node.val);
                        inorder(node.right, result);
                    }
                    """))
                .tests(List.of(
                    test("неполное", "[1, 3, 2]", "[1, null, 2, 3]"),
                    test("пусто", "[]", "null"),
                    test("BST", "[1, 3, 4, 5, 7, 8, 9]", "[5, 3, 8, 1, 4, 7, 9]")))
                .build(),

            TaskDef.builder()
                .id("tree-level-order")
                .title("Обход по уровням")
                .category("Деревья")
                .difficulty("middle")
                .signature("List<List<Integer>> levelOrder(TreeNode root)")
                .methodName("levelOrder")
                .paramTypes(List.of("TreeNode"))
                .description("Верните значения узлов по уровням сверху вниз, каждый уровень — отдельный "
                    + "список слева направо.")
                .starterCode(treeStarter("""
                    import java.util.ArrayList;
                    import java.util.LinkedList;
                    import java.util.List;
                    import java.util.Queue;
                    """, "List<List<Integer>> levelOrder(TreeNode root)"))
                .solution(treeSolution("""
                    import java.util.ArrayList;
                    import java.util.LinkedList;
                    import java.util.List;
                    import java.util.Queue;
                    """, """
                    public static List<List<Integer>> levelOrder(TreeNode root) {
                        List<List<Integer>> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            List<Integer> level = new ArrayList<>();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                level.add(node.val);
                                if (node.left != null) {
                                    queue.add(node.left);
                                }
                                if (node.right != null) {
                                    queue.add(node.right);
                                }
                            }
                            result.add(level);
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("три уровня", "[[3], [9, 20], [15, 7]]", "[3, 9, 20, null, null, 15, 7]"),
                    test("один узел", "[[1]]", "[1]"),
                    test("пусто", "[]", "null"),
                    test("неполное", "[[1], [2, 3], [4, 5]]", "[1, 2, 3, 4, null, null, 5]")))
                .build(),

            TaskDef.builder()
                .id("tree-zigzag")
                .title("Зигзаг по уровням")
                .category("Деревья")
                .difficulty("middle")
                .signature("List<List<Integer>> zigzagLevelOrder(TreeNode root)")
                .methodName("zigzagLevelOrder")
                .paramTypes(List.of("TreeNode"))
                .description("Обойдите дерево по уровням, чередуя направление: первый уровень слева направо, "
                    + "второй справа налево, третий снова слева направо и так далее.")
                .starterCode(treeStarter("""
                    import java.util.ArrayList;
                    import java.util.LinkedList;
                    import java.util.List;
                    import java.util.Queue;
                    """, "List<List<Integer>> zigzagLevelOrder(TreeNode root)"))
                .solution(treeSolution("""
                    import java.util.ArrayList;
                    import java.util.LinkedList;
                    import java.util.List;
                    import java.util.Queue;
                    """, """
                    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
                        List<List<Integer>> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        boolean reversed = false;
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            LinkedList<Integer> level = new LinkedList<>();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                if (reversed) {
                                    level.addFirst(node.val);
                                } else {
                                    level.addLast(node.val);
                                }
                                if (node.left != null) {
                                    queue.add(node.left);
                                }
                                if (node.right != null) {
                                    queue.add(node.right);
                                }
                            }
                            result.add(level);
                            reversed = !reversed;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("три уровня", "[[3], [20, 9], [15, 7]]", "[3, 9, 20, null, null, 15, 7]"),
                    test("один узел", "[[1]]", "[1]"),
                    test("пусто", "[]", "null"),
                    test("полное", "[[1], [3, 2], [4, 5, 6, 7]]", "[1, 2, 3, 4, 5, 6, 7]")))
                .build(),

            TaskDef.builder()
                .id("tree-right-side")
                .title("Вид справа")
                .category("Деревья")
                .difficulty("middle")
                .signature("List<Integer> rightSideView(TreeNode root)")
                .methodName("rightSideView")
                .paramTypes(List.of("TreeNode"))
                .description("Представьте, что смотрите на дерево с правой стороны. Верните значения "
                    + "самых правых узлов каждого уровня.")
                .starterCode(treeStarter("""
                    import java.util.ArrayList;
                    import java.util.LinkedList;
                    import java.util.List;
                    import java.util.Queue;
                    """, "List<Integer> rightSideView(TreeNode root)"))
                .solution(treeSolution("""
                    import java.util.ArrayList;
                    import java.util.LinkedList;
                    import java.util.List;
                    import java.util.Queue;
                    """, """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                if (i == size - 1) {
                                    result.add(node.val);
                                }
                                if (node.left != null) {
                                    queue.add(node.left);
                                }
                                if (node.right != null) {
                                    queue.add(node.right);
                                }
                            }
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("классика", "[1, 3, 4]", "[1, 2, 3, null, 5, null, 4]"),
                    test("правая ветка", "[1, 3]", "[1, null, 3]"),
                    test("пусто", "[]", "null")))
                .build(),

            TaskDef.builder()
                .id("tree-left-leaves")
                .title("Сумма левых листьев")
                .category("Деревья")
                .difficulty("easy")
                .signature("int sumOfLeftLeaves(TreeNode root)")
                .methodName("sumOfLeftLeaves")
                .paramTypes(List.of("TreeNode"))
                .description("Просуммируйте значения всех левых листьев. Лист — узел без потомков, "
                    + "а левый — тот, что является левым ребёнком своего родителя.")
                .starterCode(treeStarter("int sumOfLeftLeaves(TreeNode root)"))
                .solution(treeSolution("""
                    public static int sumOfLeftLeaves(TreeNode root) {
                        return collect(root, false);
                    }

                    private static int collect(TreeNode node, boolean left) {
                        if (node == null) {
                            return 0;
                        }
                        if (node.left == null && node.right == null) {
                            return left ? node.val : 0;
                        }
                        return collect(node.left, true) + collect(node.right, false);
                    }
                    """))
                .tests(List.of(
                    test("два левых листа", "24", "[3, 9, 20, null, null, 15, 7]"),
                    test("один узел", "0", "[1]"),
                    test("только левый лист", "4", "[1, 2, 3, 4, 5]"),
                    test("глубокий левый", "3", "[1, 2, null, 3]")))
                .build(),

            TaskDef.builder()
                .id("tree-path-sum")
                .title("Путь к сумме")
                .category("Деревья")
                .difficulty("easy")
                .signature("boolean hasPathSum(TreeNode root, int targetSum)")
                .methodName("hasPathSum")
                .paramTypes(List.of("TreeNode", "int"))
                .description("Верните true, если существует путь от корня до листа, сумма значений "
                    + "на котором равна targetSum.")
                .starterCode(treeStarter("boolean hasPathSum(TreeNode root, int targetSum)"))
                .solution(treeSolution("""
                    public static boolean hasPathSum(TreeNode root, int targetSum) {
                        if (root == null) {
                            return false;
                        }
                        if (root.left == null && root.right == null) {
                            return root.val == targetSum;
                        }
                        return hasPathSum(root.left, targetSum - root.val)
                            || hasPathSum(root.right, targetSum - root.val);
                    }
                    """))
                .tests(List.of(
                    test("путь есть", "true", "[5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1]", "22"),
                    test("суммы нет", "false", "[1, 2, 3]", "5"),
                    test("пусто", "false", "null", "0"),
                    test("не лист", "false", "[1, 2]", "1"),
                    test("отрицательный", "true", "[-2, null, -3]", "-5")))
                .build(),

            TaskDef.builder()
                .id("tree-max-path-sum")
                .title("Максимальный путь")
                .category("Деревья")
                .difficulty("hard")
                .signature("int maxPathSum(TreeNode root)")
                .methodName("maxPathSum")
                .paramTypes(List.of("TreeNode"))
                .description("Найдите максимальную сумму значений вдоль любого пути. Путь может начинаться "
                    + "и заканчиваться в любых узлах, но не может разветвляться. Дерево не пустое.")
                .starterCode(treeStarterWithField("private static int best;",
                    "int maxPathSum(TreeNode root)", "0"))
                .solution(treeSolution("""
                    private static int best;

                    public static int maxPathSum(TreeNode root) {
                        best = Integer.MIN_VALUE;
                        gain(root);
                        return best;
                    }

                    private static int gain(TreeNode node) {
                        if (node == null) {
                            return 0;
                        }
                        int left = Math.max(gain(node.left), 0);
                        int right = Math.max(gain(node.right), 0);
                        best = Math.max(best, node.val + left + right);
                        return node.val + Math.max(left, right);
                    }
                    """))
                .tests(List.of(
                    test("небольшое", "6", "[1, 2, 3]"),
                    test("классика", "42", "[-10, 9, 20, null, null, 15, 7]"),
                    test("отрицательный корень", "-3", "[-3]"),
                    test("с отрицательным ребёнком", "2", "[2, -1]"),
                    test("через корень", "13", "[2, -1, 5, 4, null, null, 3]")))
                .build(),

            TaskDef.builder()
                .id("tree-valid-bst")
                .title("Проверка BST")
                .category("Деревья")
                .difficulty("middle")
                .signature("boolean isValidBst(TreeNode root)")
                .methodName("isValidBst")
                .paramTypes(List.of("TreeNode"))
                .description("Проверьте, является ли дерево корректным бинарным деревом поиска: для каждого "
                    + "узла все значения в левом поддереве строго меньше него, а в правом — строго больше; "
                    + "дубликаты запрещены. Пустое дерево считается корректным.")
                .starterCode(treeStarter("boolean isValidBst(TreeNode root)"))
                .solution(treeSolution("""
                    public static boolean isValidBst(TreeNode root) {
                        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
                    }

                    private static boolean isValid(TreeNode node, long min, long max) {
                        if (node == null) {
                            return true;
                        }
                        if (node.val <= min || node.val >= max) {
                            return false;
                        }
                        return isValid(node.left, min, node.val)
                            && isValid(node.right, node.val, max);
                    }
                    """))
                .tests(List.of(
                    test("корректное", "true", "[2, 1, 3]"),
                    test("глубокая ошибка", "false", "[5, 1, 4, null, null, 3, 6]"),
                    test("граница int", "true", "[2147483647]"),
                    test("пусто", "true", "null"),
                    test("дубликат", "false", "[1, 1]")))
                .build(),

            TaskDef.builder()
                .id("tree-lca")
                .title("Наименьший общий предок")
                .category("Деревья")
                .difficulty("middle")
                .signature("int lowestCommonAncestor(TreeNode root, int p, int q)")
                .methodName("lowestCommonAncestor")
                .paramTypes(List.of("TreeNode", "int", "int"))
                .description("Верните значение наименьшего общего предка двух узлов p и q. Оба узла "
                    + "гарантированно присутствуют в дереве, значения уникальны.")
                .starterCode(treeStarter("int lowestCommonAncestor(TreeNode root, int p, int q)"))
                .solution(treeSolution("""
                    public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                        return find(root, p, q).val;
                    }

                    private static TreeNode find(TreeNode node, int p, int q) {
                        if (node == null || node.val == p || node.val == q) {
                            return node;
                        }
                        TreeNode left = find(node.left, p, q);
                        TreeNode right = find(node.right, p, q);
                        if (left != null && right != null) {
                            return node;
                        }
                        return left != null ? left : right;
                    }
                    """))
                .tests(List.of(
                    test("разные ветки", "3", "[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]", "5", "1"),
                    test("предок сверху", "5", "[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]", "5", "4"),
                    test("корень и ребёнок", "1", "[1, 2]", "1", "2"),
                    test("дети корня", "1", "[1, 2, 3]", "2", "3")))
                .build(),

            TaskDef.builder()
                .id("tree-kth-smallest")
                .title("K-й по величине в BST")
                .category("Деревья")
                .difficulty("middle")
                .signature("int kthSmallest(TreeNode root, int k)")
                .methodName("kthSmallest")
                .paramTypes(List.of("TreeNode", "int"))
                .description("Верните k-е по возрастанию значение в бинарном дереве поиска (k начинается "
                    + "с 1).")
                .starterCode(treeStarter("""
                    import java.util.ArrayList;
                    import java.util.List;
                    """, "int kthSmallest(TreeNode root, int k)"))
                .solution(treeSolution("""
                    import java.util.ArrayList;
                    import java.util.List;
                    """, """
                    public static int kthSmallest(TreeNode root, int k) {
                        List<Integer> values = new ArrayList<>();
                        inorder(root, values);
                        if (k < 1 || k > values.size()) {
                            return -1;
                        }
                        return values.get(k - 1);
                    }

                    private static void inorder(TreeNode node, List<Integer> values) {
                        if (node == null) {
                            return;
                        }
                        inorder(node.left, values);
                        values.add(node.val);
                        inorder(node.right, values);
                    }
                    """))
                .tests(List.of(
                    test("первый", "1", "[3, 1, 4, null, 2]", "1"),
                    test("третий", "3", "[3, 1, 4, null, 2]", "3"),
                    test("большое дерево", "3", "[5, 3, 6, 2, 4, null, null, 1]", "3")))
                .build(),

            TaskDef.builder()
                .id("tree-range-sum")
                .title("Сумма в диапазоне BST")
                .category("Деревья")
                .difficulty("easy")
                .signature("int rangeSumBst(TreeNode root, int low, int high)")
                .methodName("rangeSumBst")
                .paramTypes(List.of("TreeNode", "int", "int"))
                .description("Просуммируйте значения всех узлов BST, попадающие в диапазон [low, high] "
                    + "включительно.")
                .starterCode(treeStarter("int rangeSumBst(TreeNode root, int low, int high)"))
                .solution(treeSolution("""
                    public static int rangeSumBst(TreeNode root, int low, int high) {
                        if (root == null) {
                            return 0;
                        }
                        if (root.val < low) {
                            return rangeSumBst(root.right, low, high);
                        }
                        if (root.val > high) {
                            return rangeSumBst(root.left, low, high);
                        }
                        return root.val
                            + rangeSumBst(root.left, low, high)
                            + rangeSumBst(root.right, low, high);
                    }
                    """))
                .tests(List.of(
                    test("7..15", "32", "[10, 5, 15, 3, 7, null, 18]", "7", "15"),
                    test("6..10", "23", "[10, 5, 15, 3, 7, 13, 18, 1, null, 6]", "6", "10"),
                    test("один узел", "1", "[1]", "1", "1")))
                .build(),

            TaskDef.builder()
                .id("tree-good-nodes")
                .title("Хорошие узлы")
                .category("Деревья")
                .difficulty("middle")
                .signature("int goodNodes(TreeNode root)")
                .methodName("goodNodes")
                .paramTypes(List.of("TreeNode"))
                .description("Узел считается хорошим, если на пути от корня до него нет узла со значением "
                    + "больше. Корень всегда хороший. Посчитайте количество хороших узлов.")
                .starterCode(treeStarter("int goodNodes(TreeNode root)"))
                .solution(treeSolution("""
                    public static int goodNodes(TreeNode root) {
                        return count(root, Integer.MIN_VALUE);
                    }

                    private static int count(TreeNode node, int maxSoFar) {
                        if (node == null) {
                            return 0;
                        }
                        int good = node.val >= maxSoFar ? 1 : 0;
                        int nextMax = Math.max(maxSoFar, node.val);
                        return good + count(node.left, nextMax) + count(node.right, nextMax);
                    }
                    """))
                .tests(List.of(
                    test("классика", "4", "[3, 1, 4, 3, null, 1, 5]"),
                    test("повтор максимума", "3", "[3, 3, null, 4, 2]"),
                    test("один узел", "1", "[1]"),
                    test("убывание", "1", "[5, 4, 3, 2]")))
                .build(),

            TaskDef.builder()
                .id("tree-binary-paths")
                .title("Все пути корень-лист")
                .category("Деревья")
                .difficulty("easy")
                .signature("List<String> binaryTreePaths(TreeNode root)")
                .methodName("binaryTreePaths")
                .paramTypes(List.of("TreeNode"))
                .description("Верните все пути от корня до листьев в виде строк \"1->2->5\". "
                    + "Порядок путей — слева направо.")
                .starterCode(treeStarter("""
                    import java.util.ArrayList;
                    import java.util.List;
                    """, "List<String> binaryTreePaths(TreeNode root)"))
                .solution(treeSolution("""
                    import java.util.ArrayList;
                    import java.util.List;
                    """, """
                    public static List<String> binaryTreePaths(TreeNode root) {
                        List<String> result = new ArrayList<>();
                        if (root != null) {
                            collect(root, "", result);
                        }
                        return result;
                    }

                    private static void collect(TreeNode node, String path, List<String> result) {
                        String current = path.isEmpty()
                            ? String.valueOf(node.val)
                            : path + "->" + node.val;
                        if (node.left == null && node.right == null) {
                            result.add(current);
                            return;
                        }
                        if (node.left != null) {
                            collect(node.left, current, result);
                        }
                        if (node.right != null) {
                            collect(node.right, current, result);
                        }
                    }
                    """))
                .tests(List.of(
                    test("два пути", "[1->2->5, 1->3]", "[1, 2, 3, null, 5]"),
                    test("один узел", "[1]", "[1]"),
                    test("пусто", "[]", "null"),
                    test("левая ветка", "[1->2->3]", "[1, 2, null, 3]")))
                .build());
    }

    // ============================ LEETCODE ============================

    private static List<TaskDef> leetcode() {
        return List.of(
            TaskDef.builder()
                .id("lc-twosum")
                .title("Two Sum")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int[] twoSum(int[] nums, int target)")
                .methodName("twoSum")
                .paramTypes(List.of("int[]", "int"))
                .description("Верните индексы двух элементов, дающих в сумме target, в возрастающем "
                    + "порядке. Решение единственно, один элемент нельзя использовать дважды. "
                    + "Если пары нет — верните пустой массив.")
                .starterCode("""
                    import java.util.HashMap;
                    import java.util.Map;

                    public class Solution {
                        public static int[] twoSum(int[] nums, int target) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    import java.util.HashMap;
                    import java.util.Map;

                    public class Solution {
                        public static int[] twoSum(int[] nums, int target) {
                            Map<Integer, Integer> seen = new HashMap<>();
                            for (int i = 0; i < nums.length; i++) {
                                Integer other = seen.get(target - nums[i]);
                                if (other != null) {
                                    return new int[]{other, i};
                                }
                                seen.put(nums[i], i);
                            }
                            return new int[0];
                        }
                    }
                    """)
                .tests(List.of(
                    test("2,7,11,15 target 9", "[0, 1]", "[2, 7, 11, 15]", "9"),
                    test("3,2,4 target 6", "[1, 2]", "[3, 2, 4]", "6"),
                    test("3,3 target 6", "[0, 1]", "[3, 3]", "6")))
                .build(),

            TaskDef.builder()
                .id("lc-roman")
                .title("Римские числа")
                .category("Строки")
                .difficulty("easy")
                .signature("int romanToInt(String s)")
                .methodName("romanToInt")
                .paramTypes(List.of("String"))
                .description("Конвертируйте римскую запись в целое число с учётом вычитающей нотации "
                    + "(напр. IV = 4). s — корректная запись числа от 1 до 3999 заглавными латинскими "
                    + "буквами I, V, X, L, C, D, M.")
                .starterCode("""
                    import java.util.HashMap;
                    import java.util.Map;

                    public class Solution {
                        public static int romanToInt(String s) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    import java.util.HashMap;
                    import java.util.Map;

                    public class Solution {
                        public static int romanToInt(String s) {
                            Map<Character, Integer> values = new HashMap<>();
                            values.put('I', 1);
                            values.put('V', 5);
                            values.put('X', 10);
                            values.put('L', 50);
                            values.put('C', 100);
                            values.put('D', 500);
                            values.put('M', 1000);

                            int total = 0;
                            for (int i = 0; i < s.length(); i++) {
                                int value = values.get(s.charAt(i));
                                if (i + 1 < s.length() && value < values.get(s.charAt(i + 1))) {
                                    total -= value;
                                } else {
                                    total += value;
                                }
                            }
                            return total;
                        }
                    }
                    """)
                .tests(List.of(
                    test("III", "3", "\"III\""),
                    test("LVIII", "58", "\"LVIII\""),
                    test("MCMXCIV", "1994", "\"MCMXCIV\"")))
                .build(),

            TaskDef.builder()
                .id("lc-palindrome")
                .title("Палиндром числа")
                .category("LeetCode")
                .difficulty("easy")
                .signature("boolean isPalindrome(int x)")
                .methodName("isPalindrome")
                .paramTypes(List.of("int"))
                .description("Верните true, если целое читается одинаково слева направо и справа налево. "
                    + "Отрицательные числа не палиндромы.")
                .starterCode("""
                    public class Solution {
                        public static boolean isPalindrome(int x) {
                            // ваш код
                            return false;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static boolean isPalindrome(int x) {
                            if (x < 0) {
                                return false;
                            }
                            int original = x;
                            int reversed = 0;
                            while (x != 0) {
                                reversed = reversed * 10 + x % 10;
                                x = x / 10;
                            }
                            return original == reversed;
                        }
                    }
                    """)
                .tests(List.of(
                    test("121", "true", "121"),
                    test("-121", "false", "-121"),
                    test("10", "false", "10"),
                    test("0", "true", "0")))
                .build(),

            TaskDef.builder()
                .id("lc-threesum")
                .title("Three Sum")
                .category("LeetCode")
                .difficulty("hard")
                .signature("List<List<Integer>> threeSum(int[] nums)")
                .methodName("threeSum")
                .paramTypes(List.of("int[]"))
                .description("Найдите все уникальные тройки элементов с разными индексами, дающие в сумме 0. "
                    + "Значения в тройке могут повторяться, если есть разные индексы с такими числами; "
                    + "одинаковые тройки не дублируются. В каждой тройке значения идут по возрастанию, "
                    + "а список троек отсортирован лексикографически. Для массива длиной меньше 3 верните "
                    + "пустой список.")
                .starterCode("""
                    import java.util.ArrayList;
                    import java.util.Arrays;
                    import java.util.List;

                    public class Solution {
                        public static List<List<Integer>> threeSum(int[] nums) {
                            // ваш код
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.ArrayList;
                    import java.util.Arrays;
                    import java.util.List;

                    public class Solution {
                        public static List<List<Integer>> threeSum(int[] nums) {
                            List<List<Integer>> result = new ArrayList<>();
                            Arrays.sort(nums);
                            for (int i = 0; i < nums.length - 2; i++) {
                                if (i > 0 && nums[i] == nums[i - 1]) {
                                    continue;
                                }
                                int left = i + 1;
                                int right = nums.length - 1;
                                while (left < right) {
                                    int sum = nums[i] + nums[left] + nums[right];
                                    if (sum == 0) {
                                        result.add(List.of(nums[i], nums[left], nums[right]));
                                        while (left < right && nums[left] == nums[left + 1]) {
                                            left++;
                                        }
                                        while (left < right && nums[right] == nums[right - 1]) {
                                            right--;
                                        }
                                        left++;
                                        right--;
                                    } else if (sum < 0) {
                                        left++;
                                    } else {
                                        right--;
                                    }
                                }
                            }
                            result.sort((a, b) -> {
                                for (int i = 0; i < 3; i++) {
                                    int cmp = Integer.compare(a.get(i), b.get(i));
                                    if (cmp != 0) {
                                        return cmp;
                                    }
                                }
                                return 0;
                            });
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("классика", "[[-1, -1, 2], [-1, 0, 1]]", "[-1, 0, 1, 2, -1, -4]"),
                    test("нет троек", "[]", "[0, 1, 1]"),
                    test("нули", "[[0, 0, 0]]", "[0, 0, 0, 0]")))
                .build(),

            TaskDef.builder()
                .id("lc-median")
                .title("Медиана двух массивов")
                .category("LeetCode")
                .difficulty("hard")
                .signature("double findMedianSortedArrays(int[] nums1, int[] nums2)")
                .methodName("findMedianSortedArrays")
                .paramTypes(List.of("int[]", "int[]"))
                .description("Найдите медиану объединения двух отсортированных массивов за O(log(m+n)). "
                    + "Для чётного числа элементов это среднее двух центральных значений. "
                    + "Один из массивов может быть пустым, но объединение не пусто.")
                .starterCode("""
                    public class Solution {
                        public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                            // ваш код
                            return 0.0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                            if (nums1.length > nums2.length) {
                                return findMedianSortedArrays(nums2, nums1);
                            }
                            int x = nums1.length;
                            int y = nums2.length;
                            int low = 0;
                            int high = x;
                            while (low <= high) {
                                int partX = (low + high) / 2;
                                int partY = (x + y + 1) / 2 - partX;

                                int maxLeftX = (partX == 0) ? Integer.MIN_VALUE : nums1[partX - 1];
                                int minRightX = (partX == x) ? Integer.MAX_VALUE : nums1[partX];
                                int maxLeftY = (partY == 0) ? Integer.MIN_VALUE : nums2[partY - 1];
                                int minRightY = (partY == y) ? Integer.MAX_VALUE : nums2[partY];

                                if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                                    if ((x + y) % 2 == 0) {
                                        return ((double) Math.max(maxLeftX, maxLeftY)
                                            + Math.min(minRightX, minRightY)) / 2.0;
                                    }
                                    return Math.max(maxLeftX, maxLeftY);
                                } else if (maxLeftX > minRightY) {
                                    high = partX - 1;
                                } else {
                                    low = partX + 1;
                                }
                            }
                            throw new IllegalArgumentException();
                        }
                    }
                    """)
                .tests(List.of(
                    test("[1,3] + [2]", "2.0", "[1, 3]", "[2]"),
                    test("[1,2] + [3,4]", "2.5", "[1, 2]", "[3, 4]"),
                    test("пустой + [1]", "1.0", "[]", "[1]")))
                .build(),

            TaskDef.builder()
                .id("lc-climb-stairs")
                .title("Лестница")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int climbStairs(int n)")
                .methodName("climbStairs")
                .paramTypes(List.of("int"))
                .description("Вы поднимаетесь по лестнице из n ступеней (1 <= n <= 45). За шаг можно "
                    + "подняться на 1 или 2 ступени. Сколько различных способов добраться до вершины? "
                    + "Порядок шагов важен: 1+2 и 2+1 — разные способы.")
                .starterCode("""
                    public class Solution {
                        public static int climbStairs(int n) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int climbStairs(int n) {
                            if (n <= 2) {
                                return n;
                            }
                            int previous = 1;
                            int current = 2;
                            for (int i = 3; i <= n; i++) {
                                int next = previous + current;
                                previous = current;
                                current = next;
                            }
                            return current;
                        }
                    }
                    """)
                .tests(List.of(
                    test("n = 1", "1", "1"),
                    test("n = 2", "2", "2"),
                    test("n = 3", "3", "3"),
                    test("n = 10", "89", "10")))
                .build(),

            TaskDef.builder()
                .id("lc-single-number")
                .title("Одинокое число")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int singleNumber(int[] nums)")
                .methodName("singleNumber")
                .paramTypes(List.of("int[]"))
                .description("Все числа встречаются дважды, кроме одного. Найдите его за O(n) и O(1) "
                    + "дополнительной памяти.")
                .starterCode("""
                    public class Solution {
                        public static int singleNumber(int[] nums) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int singleNumber(int[] nums) {
                            int result = 0;
                            for (int num : nums) {
                                result ^= num;
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("2 2 1", "1", "[2, 2, 1]"),
                    test("4 1 2 1 2", "4", "[4, 1, 2, 1, 2]"),
                    test("один элемент", "1", "[1]")))
                .build(),

            TaskDef.builder()
                .id("lc-missing-number")
                .title("Пропущенное число")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int missingNumber(int[] nums)")
                .methodName("missingNumber")
                .paramTypes(List.of("int[]"))
                .description("Массив содержит n различных чисел из диапазона [0, n]. Найдите пропущенное "
                    + "число. Решение должно работать за O(n).")
                .starterCode("""
                    public class Solution {
                        public static int missingNumber(int[] nums) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int missingNumber(int[] nums) {
                            int n = nums.length;
                            long expected = (long) n * (n + 1) / 2;
                            long actual = 0;
                            for (int num : nums) {
                                actual += num;
                            }
                            long missing = expected - actual;
                            return (int) missing;
                        }
                    }
                    """)
                .tests(List.of(
                    test("3 0 1", "2", "[3, 0, 1]"),
                    test("0 1", "2", "[0, 1]"),
                    test("9 чисел", "8", "[9, 6, 4, 2, 3, 5, 7, 0, 1]"),
                    test("только 0", "1", "[0]")))
                .build(),

            TaskDef.builder()
                .id("lc-longest-substring")
                .title("Без повторяющихся символов")
                .category("Строки")
                .difficulty("middle")
                .signature("int lengthOfLongestSubstring(String s)")
                .methodName("lengthOfLongestSubstring")
                .paramTypes(List.of("String"))
                .description("Найдите длину самой длинной подстроки без повторяющихся символов. "
                    + "Строка может быть пустой (ответ 0) и состоит из ASCII-символов (коды меньше 128). "
                    + "Решение должно работать за O(n).")
                .starterCode("""
                    import java.util.Arrays;

                    public class Solution {
                        public static int lengthOfLongestSubstring(String s) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    import java.util.Arrays;

                    public class Solution {
                        public static int lengthOfLongestSubstring(String s) {
                            int[] last = new int[128];
                            Arrays.fill(last, -1);
                            int best = 0;
                            int left = 0;
                            for (int right = 0; right < s.length(); right++) {
                                char c = s.charAt(right);
                                if (last[c] >= left) {
                                    left = last[c] + 1;
                                }
                                last[c] = right;
                                best = Math.max(best, right - left + 1);
                            }
                            return best;
                        }
                    }
                    """)
                .tests(List.of(
                    test("abcabcbb", "3", "\"abcabcbb\""),
                    test("bbbbb", "1", "\"bbbbb\""),
                    test("pwwkew", "3", "\"pwwkew\""),
                    test("пустая", "0", "\"\""),
                    test("dvdf", "3", "\"dvdf\"")))
                .build(),

            TaskDef.builder()
                .id("lc-parentheses-generate")
                .title("Генерация скобок")
                .category("Стек и очередь")
                .difficulty("middle")
                .signature("List<String> generateParenthesis(int n)")
                .methodName("generateParenthesis")
                .paramTypes(List.of("int"))
                .description("Сгенерируйте все корректные комбинации из n пар круглых скобок (1 <= n <= 8) "
                    + "в лексикографическом порядке (открывающая скобка '(' меньше закрывающей ')'). "
                    + "Например, для n = 2: [\"(())\", \"()()\"].")
                .starterCode("""
                    import java.util.ArrayList;
                    import java.util.List;

                    public class Solution {
                        public static List<String> generateParenthesis(int n) {
                            // ваш код
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.ArrayList;
                    import java.util.List;

                    public class Solution {
                        public static List<String> generateParenthesis(int n) {
                            List<String> result = new ArrayList<>();
                            backtrack(result, "", 0, 0, n);
                            return result;
                        }

                        private static void backtrack(List<String> result, String current,
                                                      int open, int close, int max) {
                            if (current.length() == max * 2) {
                                result.add(current);
                                return;
                            }
                            if (open < max) {
                                backtrack(result, current + "(", open + 1, close, max);
                            }
                            if (close < open) {
                                backtrack(result, current + ")", open, close + 1, max);
                            }
                        }
                    }
                    """)
                .tests(List.of(
                    test("n = 1", "[()]", "1"),
                    test("n = 2", "[(()), ()()]", "2"),
                    test("n = 3", "[((())), (()()), (())(), ()(()), ()()()]", "3")))
                .build(),

            TaskDef.builder()
                .id("lc-pascal")
                .title("Треугольник Паскаля")
                .category("LeetCode")
                .difficulty("easy")
                .signature("List<List<Integer>> generate(int numRows)")
                .methodName("generate")
                .paramTypes(List.of("int"))
                .description("Постройте первые numRows строк треугольника Паскаля. Каждое число — сумма "
                    + "двух чисел над ним, края равны 1. Для numRows = 0 верните пустой список.")
                .starterCode("""
                    import java.util.ArrayList;
                    import java.util.List;

                    public class Solution {
                        public static List<List<Integer>> generate(int numRows) {
                            // ваш код
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.ArrayList;
                    import java.util.List;

                    public class Solution {
                        public static List<List<Integer>> generate(int numRows) {
                            List<List<Integer>> result = new ArrayList<>();
                            for (int row = 0; row < numRows; row++) {
                                List<Integer> current = new ArrayList<>();
                                for (int col = 0; col <= row; col++) {
                                    if (col == 0 || col == row) {
                                        current.add(1);
                                    } else {
                                        List<Integer> previous = result.get(row - 1);
                                        current.add(previous.get(col - 1) + previous.get(col));
                                    }
                                }
                                result.add(current);
                            }
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("1 строка", "[[1]]", "1"),
                    test("5 строк", "[[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]", "5"),
                    test("0 строк", "[]", "0")))
                .build(),

            TaskDef.builder()
                .id("lc-container-water")
                .title("Контейнер с водой")
                .category("LeetCode")
                .difficulty("middle")
                .signature("int maxArea(int[] height)")
                .methodName("maxArea")
                .paramTypes(List.of("int[]"))
                .description("Столбцы заданы высотами массива height. Объём между столбцами i и j равен "
                    + "min(height[i], height[j]) * (j - i). Найдите максимальный объём. "
                    + "Решение должно работать за O(n).")
                .starterCode("""
                    public class Solution {
                        public static int maxArea(int[] height) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int maxArea(int[] height) {
                            if (height == null || height.length < 2) {
                                return 0;
                            }
                            int left = 0;
                            int right = height.length - 1;
                            int best = 0;
                            while (left < right) {
                                int area = Math.min(height[left], height[right]) * (right - left);
                                best = Math.max(best, area);
                                if (height[left] < height[right]) {
                                    left++;
                                } else {
                                    right--;
                                }
                            }
                            return best;
                        }
                    }
                    """)
                .tests(List.of(
                    test("классика", "49", "[1, 8, 6, 2, 5, 4, 8, 3, 7]"),
                    test("два столбца", "1", "[1, 1]"),
                    test("края", "16", "[4, 3, 2, 1, 4]")))
                .build(),

            TaskDef.builder()
                .id("lc-group-anagrams")
                .title("Группировка анаграмм")
                .category("Строки")
                .difficulty("middle")
                .signature("List<List<String>> groupAnagrams(String[] strs)")
                .methodName("groupAnagrams")
                .paramTypes(List.of("String[]"))
                .description("Сгруппируйте анаграммы. Строки состоят из строчных латинских букв; "
                    + "повторяющиеся слова остаются в группе, пустой массив даёт пустой список. Внутри "
                    + "группы слова отсортируйте по алфавиту, а сами группы — по первому слову.")
                .starterCode("""
                    import java.util.ArrayList;
                    import java.util.Arrays;
                    import java.util.Collections;
                    import java.util.Comparator;
                    import java.util.HashMap;
                    import java.util.List;
                    import java.util.Map;

                    public class Solution {
                        public static List<List<String>> groupAnagrams(String[] strs) {
                            // ваш код
                            return List.of();
                        }
                    }
                    """)
                .solution("""
                    import java.util.ArrayList;
                    import java.util.Arrays;
                    import java.util.Collections;
                    import java.util.Comparator;
                    import java.util.HashMap;
                    import java.util.List;
                    import java.util.Map;

                    public class Solution {
                        public static List<List<String>> groupAnagrams(String[] strs) {
                            Map<String, List<String>> groups = new HashMap<>();
                            for (String s : strs) {
                                char[] chars = s.toCharArray();
                                Arrays.sort(chars);
                                groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(s);
                            }
                            List<List<String>> result = new ArrayList<>();
                            for (List<String> group : groups.values()) {
                                Collections.sort(group);
                                result.add(group);
                            }
                            result.sort(Comparator.comparing(group -> group.get(0)));
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("классика", "[[ate, eat, tea], [bat], [nat, tan]]",
                        "[\"eat\", \"tea\", \"tan\", \"ate\", \"nat\", \"bat\"]"),
                    test("одно слово", "[[a]]", "[\"a\"]"),
                    test("пусто", "[]", "[]")))
                .build(),

            TaskDef.builder()
                .id("lc-happy")
                .title("Счастливое число")
                .category("LeetCode")
                .difficulty("easy")
                .signature("boolean isHappy(int n)")
                .methodName("isHappy")
                .paramTypes(List.of("int"))
                .description("Число счастливое, если повторная замена числом суммы квадратов его цифр "
                    + "приводит к 1. Если возникает цикл — число несчастливое.")
                .starterCode("""
                    import java.util.HashSet;
                    import java.util.Set;

                    public class Solution {
                        public static boolean isHappy(int n) {
                            // ваш код
                            return false;
                        }
                    }
                    """)
                .solution("""
                    import java.util.HashSet;
                    import java.util.Set;

                    public class Solution {
                        public static boolean isHappy(int n) {
                            Set<Integer> seen = new HashSet<>();
                            while (n != 1 && seen.add(n)) {
                                n = sumOfSquares(n);
                            }
                            return n == 1;
                        }

                        private static int sumOfSquares(int n) {
                            int sum = 0;
                            while (n > 0) {
                                int digit = n % 10;
                                sum += digit * digit;
                                n /= 10;
                            }
                            return sum;
                        }
                    }
                    """)
                .tests(List.of(
                    test("19", "true", "19"),
                    test("2", "false", "2"),
                    test("1", "true", "1"),
                    test("7", "true", "7")))
                .build(),

            TaskDef.builder()
                .id("lc-plus-one")
                .title("Плюс один")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int[] plusOne(int[] digits)")
                .methodName("plusOne")
                .paramTypes(List.of("int[]"))
                .description("Цифры неотрицательного числа хранятся в непустом массиве от старшей к младшей "
                    + "(каждая от 0 до 9, ведущего нуля нет). Прибавьте к числу единицу и верните массив "
                    + "цифр; при переносе через все девятки длина растёт: [9, 9] → [1, 0, 0]. Входной "
                    + "массив можно изменять и вернуть его же.")
                .starterCode("""
                    public class Solution {
                        public static int[] plusOne(int[] digits) {
                            // ваш код
                            return new int[0];
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int[] plusOne(int[] digits) {
                            if (digits == null || digits.length == 0) {
                                return new int[]{1};
                            }
                            for (int i = digits.length - 1; i >= 0; i--) {
                                if (digits[i] < 9) {
                                    digits[i]++;
                                    return digits;
                                }
                                digits[i] = 0;
                            }
                            int[] result = new int[digits.length + 1];
                            result[0] = 1;
                            return result;
                        }
                    }
                    """)
                .tests(List.of(
                    test("123", "[1, 2, 4]", "[1, 2, 3]"),
                    test("4321", "[4, 3, 2, 2]", "[4, 3, 2, 1]"),
                    test("99", "[1, 0, 0]", "[9, 9]"),
                    test("0", "[1]", "[0]")))
                .build(),

            TaskDef.builder()
                .id("lc-sqrt")
                .title("Квадратный корень")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int mySqrt(int x)")
                .methodName("mySqrt")
                .paramTypes(List.of("int"))
                .description("Верните целую часть квадратного корня из x (0 <= x <= Integer.MAX_VALUE) "
                    + "без использования Math.sqrt.")
                .starterCode("""
                    public class Solution {
                        public static int mySqrt(int x) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int mySqrt(int x) {
                            if (x < 2) {
                                return x;
                            }
                            long left = 1;
                            long right = x / 2;
                            long answer = 0;
                            while (left <= right) {
                                long mid = left + (right - left) / 2;
                                if (mid * mid <= x) {
                                    answer = mid;
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                            return (int) answer;
                        }
                    }
                    """)
                .tests(List.of(
                    test("4", "2", "4"),
                    test("8", "2", "8"),
                    test("0", "0", "0"),
                    test("1", "1", "1"),
                    test("большое", "46339", "2147395599")))
                .build(),

            TaskDef.builder()
                .id("lc-remove-duplicates")
                .title("Удаление дубликатов")
                .category("LeetCode")
                .difficulty("easy")
                .signature("int removeDuplicates(int[] nums)")
                .methodName("removeDuplicates")
                .paramTypes(List.of("int[]"))
                .description("Отсортированный по неубыванию массив может содержать повторы. Верните "
                    + "количество уникальных элементов k, сдвинув их в начало массива в исходном порядке "
                    + "(in-place, O(1) памяти); для пустого массива верните 0.")
                .starterCode("""
                    public class Solution {
                        public static int removeDuplicates(int[] nums) {
                            // ваш код
                            return 0;
                        }
                    }
                    """)
                .solution("""
                    public class Solution {
                        public static int removeDuplicates(int[] nums) {
                            if (nums.length == 0) {
                                return 0;
                            }
                            int unique = 1;
                            for (int i = 1; i < nums.length; i++) {
                                if (nums[i] != nums[i - 1]) {
                                    nums[unique++] = nums[i];
                                }
                            }
                            return unique;
                        }
                    }
                    """)
                .tests(List.of(
                    test("1 1 2", "2", "[1, 1, 2]"),
                    test("длинный", "5", "[0, 0, 1, 1, 1, 2, 2, 3, 3, 4]"),
                    test("один элемент", "1", "[1]"),
                    test("пусто", "0", "[]")))
                .build());
    }
}
