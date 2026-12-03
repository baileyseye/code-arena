package io.codearena.web;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * Реестр практических задач-атомов. Каждая задача тренирует один шаг решения
 * и переиспользуется разными основными задачами. Эти задачи не показываются
 * в каталоге и сами не имеют практик — рекурсии нет.
 */
final class PracticeTasks {

    private PracticeTasks() {
    }

    static List<TaskDef> build() {
        List<TaskDef> tasks = new ArrayList<>();
        tasks.addAll(edgeAndScan());
        tasks.addAll(pointersAndHash());
        tasks.addAll(stringsAndSearch());
        tasks.addAll(streams());
        tasks.addAll(mathAndDp());
        tasks.addAll(trees());
        tasks.addAll(extras());
        return tasks;
    }

    private static TestCase test(String name, String expected, String... args) {
        return TestCase.builder()
            .name(name)
            .args(List.of(args))
            .expected(expected)
            .build();
    }

    private static TaskDef.TaskDefBuilder task(String id, String title, String description,
                                               String signature, String methodName,
                                               List<String> paramTypes) {
        return TaskDef.builder()
            .id(id)
            .title(title)
            .category("Практика")
            .difficulty("easy")
            .description(description)
            .signature(signature)
            .methodName(methodName)
            .paramTypes(paramTypes);
    }

    private static String starter(String imports, String signature, String returnValue) {
        String head = imports == null || imports.isBlank() ? "" : imports.stripIndent().stripTrailing() + "\n\n";
        return head + "public class Solution {\n"
            + "    public static " + signature + " {\n"
            + "        // ваш код\n"
            + "        return " + returnValue + ";\n"
            + "    }\n"
            + "}\n";
    }

    private static String solution(String imports, String body) {
        String head = imports == null || imports.isBlank() ? "" : imports.stripIndent().stripTrailing() + "\n\n";
        return head + "public class Solution {\n" + body.stripIndent().stripTrailing().indent(4) + "}\n";
    }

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

    private static String treeStarter(String imports, String signature, String returnValue) {
        String head = imports == null || imports.isBlank() ? "" : imports.stripIndent().stripTrailing() + "\n\n";
        return head + TREE_HEADER + "\n    public static " + signature + " {\n"
            + "        // ваш код\n"
            + "        return " + returnValue + ";\n"
            + "    }\n}\n";
    }

    private static String treeSolution(String imports, String body) {
        String head = imports == null || imports.isBlank() ? "" : imports.stripIndent().stripTrailing() + "\n\n";
        return head + TREE_HEADER + "\n" + body.stripIndent().stripTrailing().indent(4) + "}\n";
    }

    private static List<TaskDef> edgeAndScan() {
        return List.of(
            task("p-guard-int-array", "Защита от null и пустого массива",
                "Первый шаг почти любой задачи с массивом: проверить null и длину 0. "
                    + "Верните первый элемент, а для null или пустого массива — 0.",
                "int firstOrZero(int[] nums)", "firstOrZero", List.of("int[]"))
                .starterCode(starter("", "int firstOrZero(int[] nums)", "0"))
                .solution(solution("", """
                    public static int firstOrZero(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        return nums[0];
                    }
                    """))
                .tests(List.of(
                    test("null", "0", "null"),
                    test("пустой", "0", "[]"),
                    test("обычный", "5", "[5, 7]")))
                .build(),

            task("p-guard-string", "Защита от null и пустой строки",
                "Проверка строки на null и пустоту — базовый защитный шаг. "
                    + "Верните длину строки или 0, если строка null.",
                "int lengthOrZero(String s)", "lengthOrZero", List.of("String"))
                .starterCode(starter("", "int lengthOrZero(String s)", "0"))
                .solution(solution("", """
                    public static int lengthOrZero(String s) {
                        return s == null ? 0 : s.length();
                    }
                    """))
                .tests(List.of(
                    test("null", "0", "null"),
                    test("пустая", "0", "\"\""),
                    test("слово", "3", "\"abc\"")))
                .build(),

            task("p-guard-list", "Защита от null и пустого списка",
                "Для List проверка на null делается до вызова size(). "
                    + "Верните размер списка или 0 для null.",
                "int sizeOrZero(List<Integer> nums)", "sizeOrZero", List.of("List<Integer>"))
                .starterCode(starter("import java.util.List;", "int sizeOrZero(List<Integer> nums)", "0"))
                .solution(solution("import java.util.List;", """
                    public static int sizeOrZero(List<Integer> nums) {
                        return nums == null ? 0 : nums.size();
                    }
                    """))
                .tests(List.of(
                    test("null", "0", "null"),
                    test("пустой", "0", "[]"),
                    test("два элемента", "2", "[1, 2]")))
                .build(),

            task("p-guard-tree", "Защита от пустого дерева",
                "Рекурсия по дереву начинается с проверки root == null. "
                    + "Верните значение корня или 0, если дерево пустое.",
                "int valueOrZero(TreeNode root)", "valueOrZero", List.of("TreeNode"))
                .starterCode(treeStarter("", "int valueOrZero(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int valueOrZero(TreeNode root) {
                        return root == null ? 0 : root.val;
                    }
                    """))
                .tests(List.of(
                    test("null", "0", "null"),
                    test("один узел", "7", "[7]"),
                    test("дерево", "5", "[5, 2, 3]")))
                .build(),

            task("p-distance", "Модуль разницы",
                "Расстояние между числами — это Math.abs(a - b). "
                    + "Верните расстояние между value и target.",
                "int distance(int value, int target)", "distance", List.of("int", "int"))
                .starterCode(starter("", "int distance(int value, int target)", "0"))
                .solution(solution("", """
                    public static int distance(int value, int target) {
                        return Math.abs(value - target);
                    }
                    """))
                .tests(List.of(
                    test("положительное", "8", "5", "-3"),
                    test("оба отрицательные", "5", "-2", "-7"),
                    test("ноль", "3", "3", "0")))
                .build(),

            task("p-first-distance", "Расстояние первого кандидата",
                "Возьмите первый элемент как кандидата и посчитайте его расстояние до target. "
                    + "Для null или пустого массива верните 0.",
                "int firstDistance(int[] nums, int target)", "firstDistance", List.of("int[]", "int"))
                .starterCode(starter("", "int firstDistance(int[] nums, int target)", "0"))
                .solution(solution("", """
                    public static int firstDistance(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        return Math.abs(nums[0] - target);
                    }
                    """))
                .tests(List.of(
                    test("обычный", "149", "[-150, 1000, 78]", "-1"),
                    test("точное совпадение", "0", "[5, 1]", "5"),
                    test("пустой", "0", "[]", "7")))
                .build(),

            task("p-one-pass-closest", "Один проход: ближайшее значение",
                "Шаблон одного прохода: запомните лучший элемент и его расстояние, "
                    + "затем на каждом шаге сравнивайте нового кандидата с лучшим.",
                "int closest(int[] nums, int target)", "closest", List.of("int[]", "int"))
                .starterCode(starter("", "int closest(int[] nums, int target)", "0"))
                .solution(solution("", """
                    public static int closest(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int best = nums[0];
                        int bestDistance = Math.abs(best - target);
                        for (int i = 1; i < nums.length; i++) {
                            int distance = Math.abs(nums[i] - target);
                            if (distance < bestDistance) {
                                bestDistance = distance;
                                best = nums[i];
                            }
                        }
                        return best;
                    }
                    """))
                .tests(List.of(
                    test("классика", "78", "[-150, 1000, 100, 200, 78]", "-1"),
                    test("точное", "2", "[1, 2, 3]", "2"),
                    test("пустой", "0", "[]", "5")))
                .build(),

            task("p-sum", "Накопление суммы в цикле",
                "Аккумулятор — переменная, которая обновляется на каждом шаге. "
                    + "Просуммируйте все элементы массива.",
                "int sum(int[] nums)", "sum", List.of("int[]"))
                .starterCode(starter("", "int sum(int[] nums)", "0"))
                .solution(solution("", """
                    public static int sum(int[] nums) {
                        int total = 0;
                        for (int num : nums) {
                            total += num;
                        }
                        return total;
                    }
                    """))
                .tests(List.of(
                    test("обычный", "6", "[1, 2, 3]"),
                    test("отрицательные", "0", "[-1, 1]"),
                    test("пустой", "0", "[]")))
                .build(),

            task("p-max", "Поиск максимума одним проходом",
                "Максимум ищется за один проход: текущий элемент сравнивается с лучшим. "
                    + "Верните максимальное значение массива.",
                "int max(int[] nums)", "max", List.of("int[]"))
                .starterCode(starter("", "int max(int[] nums)", "0"))
                .solution(solution("", """
                    public static int max(int[] nums) {
                        int best = nums[0];
                        for (int num : nums) {
                            if (num > best) {
                                best = num;
                            }
                        }
                        return best;
                    }
                    """))
                .tests(List.of(
                    test("обычный", "9", "[3, 9, 2]"),
                    test("отрицательные", "-1", "[-5, -1, -3]"),
                    test("один", "4", "[4]")))
                .build(),

            task("p-count-even", "Счётчик по условию",
                "Счётчик увеличивается только тогда, когда элемент удовлетворяет условию. "
                    + "Посчитайте чётные числа.",
                "int countEven(int[] nums)", "countEven", List.of("int[]"))
                .starterCode(starter("", "int countEven(int[] nums)", "0"))
                .solution(solution("", """
                    public static int countEven(int[] nums) {
                        int count = 0;
                        for (int num : nums) {
                            if (num % 2 == 0) {
                                count++;
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("микс", "2", "[1, 2, 4, 3]"),
                    test("все чётные", "3", "[2, 4, 6]"),
                    test("пустой", "0", "[]")))
                .build());
    }

    private static List<TaskDef> pointersAndHash() {
        return List.of(
            task("p-two-sum-sorted", "Два указателя на отсортированном массиве",
                "Держите left и right на краях. Если сумма мала — двигайте left, "
                    + "если велика — right. Верните индексы пары.",
                "int[] twoSumSorted(int[] nums, int target)", "twoSumSorted", List.of("int[]", "int"))
                .starterCode(starter("", "int[] twoSumSorted(int[] nums, int target)", "new int[0]"))
                .solution(solution("", """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        int left = 0;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[left] + nums[right];
                            if (sum == target) {
                                return new int[]{left, right};
                            }
                            if (sum < target) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                        return new int[0];
                    }
                    """))
                .tests(List.of(
                    test("пара", "[3, 4]", "[1, 2, 3, 4, 6]", "10"),
                    test("края", "[0, 2]", "[1, 3, 5]", "6"),
                    test("нет пары", "[]", "[1, 2, 3]", "100")))
                .build(),

            task("p-reverse", "Разворот массива двумя указателями",
                "Меняйте местами элементы с краёв и двигайте указатели внутрь. "
                    + "Верните развёрнутый массив.",
                "int[] reverse(int[] nums)", "reverse", List.of("int[]"))
                .starterCode(starter("", "int[] reverse(int[] nums)", "new int[0]"))
                .solution(solution("", """
                    public static int[] reverse(int[] nums) {
                        int[] result = nums.clone();
                        int left = 0;
                        int right = result.length - 1;
                        while (left < right) {
                            int tmp = result[left];
                            result[left] = result[right];
                            result[right] = tmp;
                            left++;
                            right--;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("три", "[3, 2, 1]", "[1, 2, 3]"),
                    test("чётная длина", "[4, 3, 2, 1]", "[1, 2, 3, 4]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("p-remove-duplicates", "Сжатие дубликатов in-place",
                "В отсортированном массиве дубликаты идут подряд. "
                    + "Указатель unique пишет только новые значения и возвращает длину уникальной части.",
                "int removeDuplicates(int[] nums)", "removeDuplicates", List.of("int[]"))
                .starterCode(starter("", "int removeDuplicates(int[] nums)", "0"))
                .solution(solution("", """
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
                    """))
                .tests(List.of(
                    test("повторы", "2", "[1, 1, 2]"),
                    test("длинный", "5", "[0, 0, 1, 1, 2, 3, 3, 4]"),
                    test("пустой", "0", "[]")))
                .build(),

            task("p-container-water", "Жадные два указателя",
                "Площадь ограничена меньшей высотой. Двигайте внутрь тот указатель, "
                    + "который ниже: только он мешает увеличить площадь.",
                "int maxArea(int[] height)", "maxArea", List.of("int[]"))
                .starterCode(starter("", "int maxArea(int[] height)", "0"))
                .solution(solution("", """
                    public static int maxArea(int[] height) {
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
                    """))
                .tests(List.of(
                    test("классика", "49", "[1, 8, 6, 2, 5, 4, 8, 3, 7]"),
                    test("два столбца", "1", "[1, 1]"),
                    test("края", "16", "[4, 3, 2, 1, 4]")))
                .build(),

            task("p-has-duplicate", "HashSet: есть ли повтор",
                "Set хранит уже встреченные значения. Если add вернул false — значение повторяется. "
                    + "Решите за один проход.",
                "boolean hasDuplicate(int[] nums)", "hasDuplicate", List.of("int[]"))
                .starterCode(starter("import java.util.HashSet;\nimport java.util.Set;",
                    "boolean hasDuplicate(int[] nums)", "false"))
                .solution(solution("import java.util.HashSet;\nimport java.util.Set;", """
                    public static boolean hasDuplicate(int[] nums) {
                        Set<Integer> seen = new HashSet<>();
                        for (int num : nums) {
                            if (!seen.add(num)) {
                                return true;
                            }
                        }
                        return false;
                    }
                    """))
                .tests(List.of(
                    test("повтор", "true", "[1, 2, 3, 1]"),
                    test("уникальные", "false", "[1, 2, 3]"),
                    test("пустой", "false", "[]")))
                .build(),

            task("p-two-sum-hash", "HashMap: значение → индекс",
                "Для текущего числа ищите complement = target - nums[i] в Map. "
                    + "Если он есть — пара найдена; иначе сохраните текущее значение.",
                "int[] twoSum(int[] nums, int target)", "twoSum", List.of("int[]", "int"))
                .starterCode(starter("import java.util.HashMap;\nimport java.util.Map;",
                    "int[] twoSum(int[] nums, int target)", "new int[0]"))
                .solution(solution("import java.util.HashMap;\nimport java.util.Map;", """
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
                    """))
                .tests(List.of(
                    test("классика", "[0, 1]", "[2, 7, 11, 15]", "9"),
                    test("середина", "[1, 2]", "[3, 2, 4]", "6"),
                    test("дубли", "[0, 1]", "[3, 3]", "6")))
                .build(),

            task("p-frequency", "Подсчёт частот в Map",
                "Map&lt;ключ, количество&gt; — основа группировок. "
                    + "Для каждого слова увеличивайте счётчик; TreeMap даёт стабильный порядок ключей.",
                "Map<String, Integer> frequency(List<String> words)", "frequency", List.of("List<String>"))
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;",
                    "Map<String, Integer> frequency(List<String> words)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;", """
                    public static Map<String, Integer> frequency(List<String> words) {
                        Map<String, Integer> counts = new TreeMap<>();
                        for (String word : words) {
                            counts.merge(word, 1, Integer::sum);
                        }
                        return counts;
                    }
                    """))
                .tests(List.of(
                    test("микс", "{a=2, b=1}", "[\"a\", \"b\", \"a\"]"),
                    test("пусто", "{}", "[]"),
                    test("одно", "{java=1}", "[\"java\"]")))
                .build());
    }

    private static List<TaskDef> stringsAndSearch() {
        return List.of(
            task("p-anagram", "Частотный массив для анаграмм",
                "Посчитайте частоты букв: плюс из первой строки, минус из второй. "
                    + "Если все счётчики нулевые — строки анаграммы.",
                "boolean isAnagram(String a, String b)", "isAnagram", List.of("String", "String"))
                .starterCode(starter("", "boolean isAnagram(String a, String b)", "false"))
                .solution(solution("", """
                    public static boolean isAnagram(String a, String b) {
                        if (a.length() != b.length()) {
                            return false;
                        }
                        int[] counts = new int[26];
                        for (int i = 0; i < a.length(); i++) {
                            counts[a.charAt(i) - 'a']++;
                            counts[b.charAt(i) - 'a']--;
                        }
                        for (int count : counts) {
                            if (count != 0) {
                                return false;
                            }
                        }
                        return true;
                    }
                    """))
                .tests(List.of(
                    test("анаграмма", "true", "\"anagram\"", "\"nagaram\""),
                    test("не анаграмма", "false", "\"rat\"", "\"car\""),
                    test("разная длина", "false", "\"ab\"", "\"a\"")))
                .build(),

            task("p-prefix", "Общий префикс по колонкам",
                "Фиксируйте индекс символа и проверяйте его во всех строках. "
                    + "Первое расхождение задаёт длину общего префикса.",
                "String longestCommonPrefix(String[] words)", "longestCommonPrefix", List.of("String[]"))
                .starterCode(starter("", "String longestCommonPrefix(String[] words)", "\"\""))
                .solution(solution("", """
                    public static String longestCommonPrefix(String[] words) {
                        if (words == null || words.length == 0) {
                            return "";
                        }
                        for (int i = 0; i < words[0].length(); i++) {
                            char c = words[0].charAt(i);
                            for (int j = 1; j < words.length; j++) {
                                if (i >= words[j].length() || words[j].charAt(i) != c) {
                                    return words[0].substring(0, i);
                                }
                            }
                        }
                        return words[0];
                    }
                    """))
                .tests(List.of(
                    test("fl", "fl", "[\"flower\", \"flow\", \"flight\"]"),
                    test("нет префикса", "", "[\"dog\", \"car\"]"),
                    test("пустой", "", "[]")))
                .build(),

            task("p-stack-brackets", "Стек для вложенных структур",
                "Открывающие скобки кладём в стек, на закрывающую сверяем вершину. "
                    + "В конце стек должен быть пустым.",
                "boolean validBrackets(String s)", "validBrackets", List.of("String"))
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "boolean validBrackets(String s)", "false"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static boolean validBrackets(String s) {
                        Deque<Character> stack = new ArrayDeque<>();
                        for (char c : s.toCharArray()) {
                            if (c == '(' || c == '[' || c == '{') {
                                stack.push(c);
                            } else {
                                if (stack.isEmpty()) {
                                    return false;
                                }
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
                    """))
                .tests(List.of(
                    test("валидные", "true", "\"()[]{}\""),
                    test("вложенные", "true", "\"{[]}\""),
                    test("пересечение", "false", "\"([)]\""),
                    test("незакрытая", "false", "\"(\"")))
                .build(),

            task("p-normalize-words", "Нормализация строк",
                "Перед сравнением приведите строки к одному виду: trim, lowercase, "
                    + "уберите пустые, повторы и отсортируйте.",
                "List<String> normalize(List<String> words)", "normalize", List.of("List<String>"))
                .starterCode(starter("import java.util.List;", "List<String> normalize(List<String> words)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> normalize(List<String> words) {
                        return words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(word -> !word.isEmpty())
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("микс", "[anna, ivan]", "[\"Ivan\", \" anna \", \"\", \"ANNA\"]"),
                    test("пусто", "[]", "[]"),
                    test("одно", "[java]", "[\" Java \"]")))
                .build(),

            task("p-sort", "Сортировка массива",
                "Сортировка — первый шаг во многих алгоритмах с двумя указателями. "
                    + "Верните отсортированную копию, не меняя исходный массив.",
                "int[] sortArray(int[] nums)", "sortArray", List.of("int[]"))
                .starterCode(starter("import java.util.Arrays;", "int[] sortArray(int[] nums)", "new int[0]"))
                .solution(solution("import java.util.Arrays;", """
                    public static int[] sortArray(int[] nums) {
                        int[] copy = nums.clone();
                        Arrays.sort(copy);
                        return copy;
                    }
                    """))
                .tests(List.of(
                    test("обычный", "[1, 2, 3, 5]", "[5, 1, 3, 2]"),
                    test("отрицательные", "[-5, -2, 1]", "[1, -5, -2]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("p-binary-search", "Бинарный поиск",
                "Делите отсортированный массив пополам и отбрасывайте половину. "
                    + "Верните индекс target или -1.",
                "int indexOf(int[] nums, int target)", "indexOf", List.of("int[]", "int"))
                .starterCode(starter("", "int indexOf(int[] nums, int target)", "-1"))
                .solution(solution("", """
                    public static int indexOf(int[] nums, int target) {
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
                    """))
                .tests(List.of(
                    test("есть", "4", "[-1, 0, 3, 5, 9, 12]", "9"),
                    test("нет", "-1", "[-1, 0, 3, 5, 9, 12]", "2"),
                    test("первый", "0", "[1, 3, 5]", "1")))
                .build());
    }

    private static List<TaskDef> streams() {
        return List.of(
            task("p-stream-filter", "Stream: фильтрация",
                "filter оставляет только элементы, прошедшие предикат. "
                    + "Верните только положительные числа, сохраняя порядок.",
                "List<Integer> positives(List<Integer> nums)", "positives", List.of("List<Integer>"))
                .starterCode(starter("import java.util.List;", "List<Integer> positives(List<Integer> nums)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> positives(List<Integer> nums) {
                        return nums.stream()
                            .filter(num -> num > 0)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("микс", "[5, 8, 12]", "[5, -3, 8, 0, 12]"),
                    test("все отрицательные", "[]", "[-1, -2]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("p-stream-distinct-sort", "Stream: distinct и sorted",
                "distinct убирает повторы, sorted упорядочивает. "
                    + "Верните уникальные числа по убыванию.",
                "List<Integer> uniqueSortedDesc(List<Integer> nums)", "uniqueSortedDesc", List.of("List<Integer>"))
                .starterCode(starter("import java.util.Comparator;\nimport java.util.List;",
                    "List<Integer> uniqueSortedDesc(List<Integer> nums)", "List.of()"))
                .solution(solution("import java.util.Comparator;\nimport java.util.List;", """
                    public static List<Integer> uniqueSortedDesc(List<Integer> nums) {
                        return nums.stream()
                            .distinct()
                            .sorted(Comparator.reverseOrder())
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("повторы", "[5, 3, 1]", "[5, 3, 5, 1]"),
                    test("пусто", "[]", "[]"),
                    test("один", "[7]", "[7]")))
                .build(),

            task("p-stream-page", "Stream: постраничный вывод",
                "Пагинация — это skip(page * size).limit(size) после сортировки. "
                    + "Отсортируйте по убыванию и верните нужную страницу.",
                "List<Integer> page(List<Integer> nums, int page, int size)", "page", List.of("List<Integer>", "int", "int"))
                .starterCode(starter("import java.util.Comparator;\nimport java.util.List;",
                    "List<Integer> page(List<Integer> nums, int page, int size)", "List.of()"))
                .solution(solution("import java.util.Comparator;\nimport java.util.List;", """
                    public static List<Integer> page(List<Integer> nums, int page, int size) {
                        return nums.stream()
                            .sorted(Comparator.reverseOrder())
                            .skip((long) page * size)
                            .limit(size)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("первая", "[5, 3]", "[5, 1, 3, 2]", "0", "2"),
                    test("вторая", "[2, 1]", "[5, 1, 3, 2]", "1", "2"),
                    test("за границей", "[]", "[5, 1, 3, 2]", "5", "2")))
                .build(),

            task("p-stream-flatmap", "Stream: flatMap",
                "flatMap разворачивает коллекцию коллекций в один плоский поток. "
                    + "Слейте список списков строк.",
                "List<String> flatten(List<List<String>> lists)", "flatten", List.of("List<List<String>>"))
                .starterCode(starter("import java.util.List;", "List<String> flatten(List<List<String>> lists)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> flatten(List<List<String>> lists) {
                        return lists.stream()
                            .flatMap(List::stream)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три группы", "[a, b, c, d]", "[[\"a\", \"b\"], [\"c\"], [\"d\"]]"),
                    test("пусто", "[]", "[]"),
                    test("пустые группы", "[]", "[[], []]")))
                .build(),

            task("p-stream-join", "Stream: joining",
                "Обрежьте пробелы, приведите строки к нижнему регистру, уберите пустые, "
                    + "отсортируйте и склейте через запятую с пробелом. "
                    + "Collectors.joining не добавляет разделитель в начало и конец.",
                "String join(List<String> words)", "join", List.of("List<String>"))
                .starterCode(starter("import java.util.List;\nimport java.util.stream.Collectors;",
                    "String join(List<String> words)", "\"\""))
                .solution(solution("import java.util.List;\nimport java.util.stream.Collectors;", """
                    public static String join(List<String> words) {
                        return words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(word -> !word.isEmpty())
                            .sorted()
                            .collect(Collectors.joining(", "));
                    }
                    """))
                .tests(List.of(
                    test("три", "anna, boris, ivan", "[\"Ivan\", \" Anna \", \"\", \"boris\"]"),
                    test("пусто", "", "[]"),
                    test("одно", "java", "[\" Java \"]")))
                .build(),

            task("p-stream-group", "Stream: groupingBy и counting",
                "Обрежьте пробелы, приведите слова к нижнему регистру и уберите пустые. "
                    + "Затем сгруппируйте по слову и посчитайте количество в каждой группе. "
                    + "TreeMap сортирует ключи по алфавиту, LinkedHashMap сохранил бы порядок появления. "
                    + "Пробелы и регистр важно нормализовать до группировки.",
                "Map<String, Long> countWords(List<String> words)", "countWords", List.of("List<String>"))
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<String, Long> countWords(List<String> words)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countWords(List<String> words) {
                        return words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(word -> !word.isEmpty())
                            .collect(Collectors.groupingBy(
                                word -> word,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("микс", "{java=2, sql=1}", "[\"Java\", \"java\", \" SQL \"]"),
                    test("порядок ключей", "{java=2, sql=1}", "[\"SQL\", \"Java\", \"java\"]"),
                    test("пусто", "{}", "[]"),
                    test("одно", "{a=1}", "[\"a\"]")))
                .build(),

            task("p-stream-squares", "Stream: filter → mapToInt → sum",
                "Числовые агрегации лучше делать на IntStream: mapToInt, затем sum. "
                    + "Просуммируйте квадраты чётных чисел.",
                "int sumEvenSquares(List<Integer> nums)", "sumEvenSquares", List.of("List<Integer>"))
                .starterCode(starter("import java.util.List;", "int sumEvenSquares(List<Integer> nums)", "0"))
                .solution(solution("import java.util.List;", """
                    public static int sumEvenSquares(List<Integer> nums) {
                        return nums.stream()
                            .filter(num -> num % 2 == 0)
                            .mapToInt(num -> num * num)
                            .sum();
                    }
                    """))
                .tests(List.of(
                    test("1..4", "20", "[1, 2, 3, 4]"),
                    test("отрицательное", "4", "[-2, 0, 5]"),
                    test("пусто", "0", "[]")))
                .build());
    }

    private static List<TaskDef> mathAndDp() {
        return List.of(
            task("p-fib", "Динамика: числа Фибоначчи",
                "Каждое следующее значение — сумма двух предыдущих. "
                    + "Обойдитесь двумя переменными вместо массива.",
                "int fib(int n)", "fib", List.of("int"))
                .starterCode(starter("", "int fib(int n)", "0"))
                .solution(solution("", """
                    public static int fib(int n) {
                        if (n <= 1) {
                            return n;
                        }
                        int previous = 0;
                        int current = 1;
                        for (int i = 2; i <= n; i++) {
                            int next = previous + current;
                            previous = current;
                            current = next;
                        }
                        return current;
                    }
                    """))
                .tests(List.of(
                    test("0", "0", "0"),
                    test("5", "5", "5"),
                    test("10", "55", "10")))
                .build(),

            task("p-kadane", "Динамика: алгоритм Кадане",
                "current — лучшая сумма отрезка, заканчивающегося здесь. "
                    + "На каждом шаге выбирайте: продолжить или начать заново.",
                "int maxSubarray(int[] nums)", "maxSubarray", List.of("int[]"))
                .starterCode(starter("", "int maxSubarray(int[] nums)", "0"))
                .solution(solution("", """
                    public static int maxSubarray(int[] nums) {
                        int best = nums[0];
                        int current = nums[0];
                        for (int i = 1; i < nums.length; i++) {
                            current = Math.max(nums[i], current + nums[i]);
                            best = Math.max(best, current);
                        }
                        return best;
                    }
                    """))
                .tests(List.of(
                    test("классика", "6", "[-2, 1, -3, 4, -1, 2, 1, -5, 4]"),
                    test("один", "1", "[1]"),
                    test("отрицательные", "-1", "[-3, -1, -2]")))
                .build(),

            task("p-digits-squares", "Извлечение цифр числа",
                "Последняя цифра — n % 10, остаток числа — n / 10. "
                    + "Просуммируйте квадраты цифр.",
                "int sumSquareDigits(int n)", "sumSquareDigits", List.of("int"))
                .starterCode(starter("", "int sumSquareDigits(int n)", "0"))
                .solution(solution("", """
                    public static int sumSquareDigits(int n) {
                        int sum = 0;
                        while (n > 0) {
                            int digit = n % 10;
                            sum += digit * digit;
                            n /= 10;
                        }
                        return sum;
                    }
                    """))
                .tests(List.of(
                    test("19", "82", "19"),
                    test("123", "14", "123"),
                    test("0", "0", "0")))
                .build(),

            task("p-xor", "XOR: найти одиночку",
                "a ^ a = 0 и a ^ 0 = a. Если все числа парные, XOR всех элементов "
                    + "оставит единственное непарное.",
                "int singleNumber(int[] nums)", "singleNumber", List.of("int[]"))
                .starterCode(starter("", "int singleNumber(int[] nums)", "0"))
                .solution(solution("", """
                    public static int singleNumber(int[] nums) {
                        int result = 0;
                        for (int num : nums) {
                            result ^= num;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("2 2 1", "1", "[2, 2, 1]"),
                    test("4 1 2 1 2", "4", "[4, 1, 2, 1, 2]"),
                    test("один", "7", "[7]")))
                .build(),

            task("p-arithmetic-sum", "Сумма арифметической прогрессии",
                "Сумма 0..n равна n * (n + 1) / 2. "
                    + "Верните эту сумму без цикла.",
                "int sumTo(int n)", "sumTo", List.of("int"))
                .starterCode(starter("", "int sumTo(int n)", "0"))
                .solution(solution("", """
                    public static int sumTo(int n) {
                        return n * (n + 1) / 2;
                    }
                    """))
                .tests(List.of(
                    test("3", "6", "3"),
                    test("1", "1", "1"),
                    test("10", "55", "10")))
                .build(),

            task("p-prefix-suffix", "Префиксные и суффиксные произведения",
                "Первый проход копит произведение слева, второй домножает на произведение справа. "
                    + "Верните произведения всех элементов, кроме текущего.",
                "int[] productExceptSelf(int[] nums)", "productExceptSelf", List.of("int[]"))
                .starterCode(starter("", "int[] productExceptSelf(int[] nums)", "new int[0]"))
                .solution(solution("", """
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
                    """))
                .tests(List.of(
                    test("1 2 3 4", "[24, 12, 8, 6]", "[1, 2, 3, 4]"),
                    test("с нулём", "[0, 0, -3, 0]", "[-1, 1, 0, 3]"),
                    test("два", "[3, 2]", "[2, 3]")))
                .build(),

            task("p-stock", "Один проход с минимумом",
                "Для каждого дня храните минимальную цену до него и считайте прибыль. "
                    + "Верните лучшую прибыль или 0.",
                "int maxProfit(int[] prices)", "maxProfit", List.of("int[]"))
                .starterCode(starter("", "int maxProfit(int[] prices)", "0"))
                .solution(solution("", """
                    public static int maxProfit(int[] prices) {
                        int minPrice = Integer.MAX_VALUE;
                        int best = 0;
                        for (int price : prices) {
                            if (price < minPrice) {
                                minPrice = price;
                            } else {
                                best = Math.max(best, price - minPrice);
                            }
                        }
                        return best;
                    }
                    """))
                .tests(List.of(
                    test("рост", "5", "[7, 1, 5, 3, 6, 4]"),
                    test("падение", "0", "[7, 6, 4, 3, 1]"),
                    test("один", "0", "[5]")))
                .build(),

            task("p-merge", "Слияние двух отсортированных массивов",
                "Держите по указателю на каждый массив и берите меньший фронт. "
                    + "Остаток допишите без сравнений.",
                "int[] mergeSorted(int[] a, int[] b)", "mergeSorted", List.of("int[]", "int[]"))
                .starterCode(starter("", "int[] mergeSorted(int[] a, int[] b)", "new int[0]"))
                .solution(solution("", """
                    public static int[] mergeSorted(int[] a, int[] b) {
                        int[] result = new int[a.length + b.length];
                        int i = 0;
                        int j = 0;
                        int k = 0;
                        while (i < a.length && j < b.length) {
                            if (a[i] <= b[j]) {
                                result[k++] = a[i++];
                            } else {
                                result[k++] = b[j++];
                            }
                        }
                        while (i < a.length) {
                            result[k++] = a[i++];
                        }
                        while (j < b.length) {
                            result[k++] = b[j++];
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("равные", "[1, 2, 3, 4]", "[1, 3]", "[2, 4]"),
                    test("первый пуст", "[1, 2]", "[]", "[1, 2]"),
                    test("оба пусты", "[]", "[]", "[]")))
                .build(),

            task("p-rotate", "Циклический сдвиг по модулю",
                "Новый индекс элемента — (i + k) % n. Сначала нормализуйте k. "
                    + "Верните сдвинутый массив.",
                "int[] rotate(int[] nums, int k)", "rotate", List.of("int[]", "int"))
                .starterCode(starter("", "int[] rotate(int[] nums, int k)", "new int[0]"))
                .solution(solution("", """
                    public static int[] rotate(int[] nums, int k) {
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
                    """))
                .tests(List.of(
                    test("сдвиг 3", "[5, 6, 7, 1, 2, 3, 4]", "[1, 2, 3, 4, 5, 6, 7]", "3"),
                    test("k больше", "[1]", "[1]", "5"),
                    test("пустой", "[]", "[]", "2")))
                .build(),

            task("p-sqrt", "Бинарный поиск по ответу",
                "Ищите максимальный mid, для которого mid * mid <= x. "
                    + "Используйте long, чтобы избежать переполнения.",
                "int mySqrt(int x)", "mySqrt", List.of("int"))
                .starterCode(starter("", "int mySqrt(int x)", "0"))
                .solution(solution("", """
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
                    """))
                .tests(List.of(
                    test("4", "2", "4"),
                    test("8", "2", "8"),
                    test("большое", "46339", "2147395599")))
                .build(),

            task("p-majority", "Голосование Бойера-Мура",
                "Кандидат и счётчик: совпал — плюс, не совпал — минус, при нуле меняем кандидата. "
                    + "Элемент большинства переживёт все пары.",
                "int majority(int[] nums)", "majority", List.of("int[]"))
                .starterCode(starter("", "int majority(int[] nums)", "0"))
                .solution(solution("", """
                    public static int majority(int[] nums) {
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
                    """))
                .tests(List.of(
                    test("3 2 3", "3", "[3, 2, 3]"),
                    test("длинный", "2", "[2, 2, 1, 1, 1, 2, 2]"),
                    test("один", "1", "[1]")))
                .build(),

            task("p-pascal-row", "Строка треугольника Паскаля",
                "Края равны 1, внутренний элемент — сумма двух над ним. "
                    + "Постройте строку с номером row (нумерация с 0).",
                "List<Integer> pascalRow(int row)", "pascalRow", List.of("int"))
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<Integer> pascalRow(int row)", "List.of()"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static List<Integer> pascalRow(int row) {
                        List<Integer> current = new ArrayList<>();
                        current.add(1);
                        for (int i = 1; i <= row; i++) {
                            List<Integer> next = new ArrayList<>();
                            next.add(1);
                            for (int j = 1; j < current.size(); j++) {
                                next.add(current.get(j - 1) + current.get(j));
                            }
                            next.add(1);
                            current = next;
                        }
                        return current;
                    }
                    """))
                .tests(List.of(
                    test("0", "[1]", "0"),
                    test("3", "[1, 3, 3, 1]", "3"),
                    test("4", "[1, 4, 6, 4, 1]", "4")))
                .build());
    }

    private static List<TaskDef> extras() {
        return List.of(
            task("p-reverse-number", "Сборка числа из цифр",
                "Извлекайте цифру через % 10 и собирайте новое число: result = result * 10 + digit. "
                    + "Верните перевёрнутое число.",
                "int reverseNumber(int x)", "reverseNumber", List.of("int"))
                .starterCode(starter("", "int reverseNumber(int x)", "0"))
                .solution(solution("", """
                    public static int reverseNumber(int x) {
                        int result = 0;
                        while (x != 0) {
                            result = result * 10 + x % 10;
                            x /= 10;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("123", "321", "123"),
                    test("отрицательное", "-321", "-123"),
                    test("с нулём", "21", "1200")))
                .build(),

            task("p-palindrome-number", "Палиндром через разворот",
                "Отрицательные числа палиндромами не бывают. Сравните число с его разворотом.",
                "boolean isPalindromeNumber(int x)", "isPalindromeNumber", List.of("int"))
                .starterCode(starter("", "boolean isPalindromeNumber(int x)", "false"))
                .solution(solution("", """
                    public static boolean isPalindromeNumber(int x) {
                        if (x < 0) {
                            return false;
                        }
                        int original = x;
                        int reversed = 0;
                        while (x != 0) {
                            reversed = reversed * 10 + x % 10;
                            x /= 10;
                        }
                        return original == reversed;
                    }
                    """))
                .tests(List.of(
                    test("121", "true", "121"),
                    test("отрицательное", "false", "-121"),
                    test("10", "false", "10")))
                .build(),

            task("p-roman", "Римские числа",
                "Если текущий символ меньше следующего, он вычитается. "
                    + "Во всех остальных случаях значение прибавляется.",
                "int romanToInt(String s)", "romanToInt", List.of("String"))
                .starterCode(starter("", "int romanToInt(String s)", "0"))
                .solution(solution("", """
                    public static int romanToInt(String s) {
                        int[] values = new int[128];
                        values['I'] = 1;
                        values['V'] = 5;
                        values['X'] = 10;
                        values['L'] = 50;
                        values['C'] = 100;
                        values['D'] = 500;
                        values['M'] = 1000;
                        int total = 0;
                        for (int i = 0; i < s.length(); i++) {
                            int value = values[s.charAt(i)];
                            if (i + 1 < s.length() && value < values[s.charAt(i + 1)]) {
                                total -= value;
                            } else {
                                total += value;
                            }
                        }
                        return total;
                    }
                    """))
                .tests(List.of(
                    test("IV", "4", "\"IV\""),
                    test("MCMXCIV", "1994", "\"MCMXCIV\""),
                    test("LVIII", "58", "\"LVIII\"")))
                .build(),

            task("p-longest-substring", "Скользящее окно без повторов",
                "Окно расширяется вправо и сжимается слева при повторе. "
                    + "last[c] хранит последнюю позицию символа.",
                "int longestUnique(String s)", "longestUnique", List.of("String"))
                .starterCode(starter("", "int longestUnique(String s)", "0"))
                .solution(solution("", """
                    public static int longestUnique(String s) {
                        int[] last = new int[128];
                        java.util.Arrays.fill(last, -1);
                        int left = 0;
                        int best = 0;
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
                    """))
                .tests(List.of(
                    test("abcabcbb", "3", "\"abcabcbb\""),
                    test("bbbbb", "1", "\"bbbbb\""),
                    test("pwwkew", "3", "\"pwwkew\"")))
                .build(),

            task("p-generate-parentheses", "Backtracking со скобками",
                "Добавляйте открывающую, пока open < n, и закрывающую, пока close < open. "
                    + "Так невалидные ветки не появляются.",
                "List<String> generateParenthesis(int n)", "generateParenthesis", List.of("int"))
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<String> generateParenthesis(int n)", "List.of()"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static List<String> generateParenthesis(int n) {
                        List<String> result = new ArrayList<>();
                        backtrack(result, "", 0, 0, n);
                        return result;
                    }

                    private static void backtrack(List<String> result, String current,
                                                  int open, int close, int n) {
                        if (current.length() == 2 * n) {
                            result.add(current);
                            return;
                        }
                        if (open < n) {
                            backtrack(result, current + "(", open + 1, close, n);
                        }
                        if (close < open) {
                            backtrack(result, current + ")", open, close + 1, n);
                        }
                    }
                    """))
                .tests(List.of(
                    test("n=1", "[()]", "1"),
                    test("n=2", "[(()), ()()]", "2"),
                    test("n=3", "[((())), (()()), (())(), ()(()), ()()()]", "3")))
                .build(),

            task("p-group-anagrams", "Группировка анаграмм",
                "Отсортированные буквы — канонический ключ. Сложите слова в Map по этому ключу.",
                "List<List<String>> groupAnagrams(String[] words)", "groupAnagrams", List.of("String[]"))
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.Arrays;\nimport java.util.HashMap;\nimport java.util.List;\nimport java.util.Map;",
                    "List<List<String>> groupAnagrams(String[] words)", "List.of()"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.Arrays;\nimport java.util.Collections;\nimport java.util.Comparator;\nimport java.util.HashMap;\nimport java.util.List;\nimport java.util.Map;", """
                    public static List<List<String>> groupAnagrams(String[] words) {
                        Map<String, List<String>> groups = new HashMap<>();
                        for (String word : words) {
                            char[] chars = word.toCharArray();
                            Arrays.sort(chars);
                            groups.computeIfAbsent(new String(chars), key -> new ArrayList<>()).add(word);
                        }
                        List<List<String>> result = new ArrayList<>();
                        for (List<String> group : groups.values()) {
                            Collections.sort(group);
                            result.add(group);
                        }
                        result.sort(Comparator.comparing(group -> group.get(0)));
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("классика", "[[ate, eat, tea], [bat], [nat, tan]]",
                        "[\"eat\", \"tea\", \"tan\", \"ate\", \"nat\", \"bat\"]"),
                    test("одно", "[[a]]", "[\"a\"]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("p-plus-one", "Прибавление единицы с переносом",
                "Идите с конца: цифра меньше 9 увеличивается сразу. "
                    + "Все девятки становятся нулями, и появляется новый разряд.",
                "int[] plusOne(int[] digits)", "plusOne", List.of("int[]"))
                .starterCode(starter("", "int[] plusOne(int[] digits)", "new int[0]"))
                .solution(solution("", """
                    public static int[] plusOne(int[] digits) {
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
                    """))
                .tests(List.of(
                    test("123", "[1, 2, 4]", "[1, 2, 3]"),
                    test("99", "[1, 0, 0]", "[9, 9]"),
                    test("0", "[1]", "[0]")))
                .build(),

            task("p-stable-partition", "Стабильное разбиение на группы",
                "Два прохода: первый пишет одну группу, второй — другую. "
                    + "Порядок внутри каждой группы сохраняется.",
                "int[] oddsThenEvens(int[] nums)", "oddsThenEvens", List.of("int[]"))
                .starterCode(starter("", "int[] oddsThenEvens(int[] nums)", "new int[0]"))
                .solution(solution("", """
                    public static int[] oddsThenEvens(int[] nums) {
                        int[] result = new int[nums.length];
                        int pos = 0;
                        for (int num : nums) {
                            if (num % 2 != 0) {
                                result[pos++] = num;
                            }
                        }
                        for (int num : nums) {
                            if (num % 2 == 0) {
                                result[pos++] = num;
                            }
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("1..6", "[1, 3, 5, 2, 4, 6]", "[1, 2, 3, 4, 5, 6]"),
                    test("все чётные", "[2, 4]", "[2, 4]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("p-second-largest", "Второй максимум за один проход",
                "Храните два лучших значения. Новый максимум сдвигает старый на второе место. "
                    + "Дубликаты максимума не считаются вторым значением.",
                "int secondLargest(int[] nums)", "secondLargest", List.of("int[]"))
                .starterCode(starter("", "int secondLargest(int[] nums)", "-1"))
                .solution(solution("", """
                    public static int secondLargest(int[] nums) {
                        if (nums == null || nums.length < 2) {
                            return -1;
                        }
                        int big = Integer.MIN_VALUE;
                        int second = Integer.MIN_VALUE;
                        for (int num : nums) {
                            if (num > big) {
                                second = big;
                                big = num;
                            } else if (num > second && num != big) {
                                second = num;
                            }
                        }
                        return second == Integer.MIN_VALUE ? -1 : second;
                    }
                    """))
                .tests(List.of(
                    test("обычный", "44", "[10, 44, 66, 1]"),
                    test("дубли максимума", "3", "[5, 5, 3]"),
                    test("все равны", "-1", "[7, 7, 7]")))
                .build(),

            task("p-move-zeroes", "Нули в конец",
                "Указатель записи заполняет ненулевые элементы, а хвост нового массива "
                    + "остаётся нулевым.",
                "int[] moveZeroes(int[] nums)", "moveZeroes", List.of("int[]"))
                .starterCode(starter("", "int[] moveZeroes(int[] nums)", "new int[0]"))
                .solution(solution("", """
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
                    """))
                .tests(List.of(
                    test("микс", "[1, 3, 12, 0, 0]", "[0, 1, 0, 3, 12]"),
                    test("без нулей", "[1, 2]", "[1, 2]"),
                    test("только нули", "[0, 0]", "[0, 0]")))
                .build(),

            task("p-tree-diameter", "Дерево: диаметр через глобальный best",
                "Функция возвращает высоту, а по пути обновляет best = left + right. "
                    + "Так один проход находит самый длинный путь.",
                "int diameter(TreeNode root)", "diameter", List.of("TreeNode"))
                .starterCode(treeStarter("", "int diameter(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    private static int best;

                    public static int diameter(TreeNode root) {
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
                    test("один", "0", "[1]")))
                .build(),

            task("p-tree-leaves", "Дерево: подсчёт листьев",
                "Лист — узел без детей. Проверяйте оба ребёнка и складывайте количество.",
                "int countLeaves(TreeNode root)", "countLeaves", List.of("TreeNode"))
                .starterCode(treeStarter("", "int countLeaves(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countLeaves(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        if (root.left == null && root.right == null) {
                            return 1;
                        }
                        return countLeaves(root.left) + countLeaves(root.right);
                    }
                    """))
                .tests(List.of(
                    test("полное", "3", "[1, 2, 3, 4, 5]"),
                    test("один", "1", "[1]"),
                    test("пусто", "0", "null")))
                .build(),

            task("p-tree-count-even", "Дерево: счётчик по условию",
                "Вклад узла — 1 или 0, затем он складывается с результатами детей. "
                    + "Посчитайте чётные значения.",
                "int countEven(TreeNode root)", "countEven", List.of("TreeNode"))
                .starterCode(treeStarter("", "int countEven(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countEven(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int own = root.val % 2 == 0 ? 1 : 0;
                        return own + countEven(root.left) + countEven(root.right);
                    }
                    """))
                .tests(List.of(
                    test("все чётные", "4", "[10, 8, 4, null, 6]"),
                    test("микс", "2", "[1, 2, 3, 4, 5]"),
                    test("пусто", "0", "null")))
                .build(),

            task("p-tree-bst-range", "BST: проверка диапазона",
                "Каждому узлу передаётся допустимый диапазон (min, max). "
                    + "Влево диапазон сужается сверху, вправо — снизу.",
                "boolean isValidBst(TreeNode root)", "isValidBst", List.of("TreeNode"))
                .starterCode(treeStarter("", "boolean isValidBst(TreeNode root)", "false"))
                .solution(treeSolution("", """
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
                    test("ошибка", "false", "[5, 1, 4, null, null, 3, 6]"),
                    test("пусто", "true", "null")))
                .build(),

            task("p-tree-path-sum", "Дерево: путь к сумме",
                "Вычитайте значение узла из цели. На листе достаточно сравнить остаток. "
                    + "Так не нужен отдельный накопитель.",
                "boolean hasPathSum(TreeNode root, int targetSum)", "hasPathSum", List.of("TreeNode", "int"))
                .starterCode(treeStarter("", "boolean hasPathSum(TreeNode root, int targetSum)", "false"))
                .solution(treeSolution("", """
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
                    test("есть", "true", "[5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1]", "22"),
                    test("нет", "false", "[1, 2, 3]", "5"),
                    test("пусто", "false", "null", "0")))
                .build());
    }

    private static List<TaskDef> trees() {
        return List.of(
            task("p-tree-count", "Дерево: рекурсивный подсчёт",
                "Каждый вызов возвращает 1 за текущий узел плюс результаты детей. "
                    + "Посчитайте количество узлов.",
                "int countNodes(TreeNode root)", "countNodes", List.of("TreeNode"))
                .starterCode(treeStarter("", "int countNodes(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countNodes(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 1 + countNodes(root.left) + countNodes(root.right);
                    }
                    """))
                .tests(List.of(
                    test("три", "3", "[1, 2, 3]"),
                    test("один", "1", "[1]"),
                    test("пусто", "0", "null")))
                .build(),

            task("p-tree-height", "Дерево: высота через max",
                "Высота — 1 плюс максимум из высот двух поддеревьев. "
                    + "Пустое дерево имеет высоту 0.",
                "int height(TreeNode root)", "height", List.of("TreeNode"))
                .starterCode(treeStarter("", "int height(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int height(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 1 + Math.max(height(root.left), height(root.right));
                    }
                    """))
                .tests(List.of(
                    test("полное", "3", "[3, 9, 20, null, null, 15, 7]"),
                    test("ветка", "2", "[1, null, 2]"),
                    test("пусто", "0", "null")))
                .build(),

            task("p-tree-all-positive", "Дерево: проверка всех узлов",
                "Условие текущего узла соединяется с проверками детей через &&. "
                    + "Пустое дерево считается подходящим.",
                "boolean allPositive(TreeNode root)", "allPositive", List.of("TreeNode"))
                .starterCode(treeStarter("", "boolean allPositive(TreeNode root)", "false"))
                .solution(treeSolution("", """
                    public static boolean allPositive(TreeNode root) {
                        if (root == null) {
                            return true;
                        }
                        return root.val > 0
                            && allPositive(root.left)
                            && allPositive(root.right);
                    }
                    """))
                .tests(List.of(
                    test("да", "true", "[5, 3, 8]"),
                    test("нет", "false", "[5, -3, 8]"),
                    test("пусто", "true", "null")))
                .build(),

            task("p-tree-levels", "Дерево: BFS по уровням",
                "Очередь хранит узлы уровня. Запомните size до цикла, "
                    + "чтобы дети попали в следующий уровень.",
                "List<List<Integer>> levels(TreeNode root)", "levels", List.of("TreeNode"))
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.LinkedList;\nimport java.util.List;\nimport java.util.Queue;",
                    "List<List<Integer>> levels(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.LinkedList;\nimport java.util.List;\nimport java.util.Queue;", """
                    public static List<List<Integer>> levels(TreeNode root) {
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
                    test("один", "[[1]]", "[1]"),
                    test("пусто", "[]", "null")))
                .build(),

            task("p-tree-inorder", "Дерево: in-order обход",
                "Порядок in-order: левое поддерево, корень, правое. "
                    + "Для BST он даёт возрастающий список.",
                "List<Integer> inorder(TreeNode root)", "inorder", List.of("TreeNode"))
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<Integer> inorder(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static List<Integer> inorder(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        collect(root, result);
                        return result;
                    }

                    private static void collect(TreeNode node, List<Integer> result) {
                        if (node == null) {
                            return;
                        }
                        collect(node.left, result);
                        result.add(node.val);
                        collect(node.right, result);
                    }
                    """))
                .tests(List.of(
                    test("BST", "[1, 3, 5, 8]", "[5, 3, 8, 1]"),
                    test("один", "[1]", "[1]"),
                    test("пусто", "[]", "null")))
                .build());
    }
}
