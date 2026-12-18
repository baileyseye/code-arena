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
        tasks.addAll(extraSteps());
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
                "Дан массив целых чисел nums (может быть null или пустым). Верните его первый элемент, "
                    + "а если массив null или пуст — 0. Примеры: [5, 7] → 5, [] → 0, null → 0.",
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
                "Дана строка s (может быть null или пустой). Верните её длину, "
                    + "а для null — 0. Примеры: 'abc' → 3, '' → 0, null → 0.",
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
                "Дан список целых чисел nums (может быть null или пустым). Верните количество элементов, "
                    + "а для null — 0. Примеры: [1, 2] → 2, [] → 0, null → 0.",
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
                "Дано бинарное дерево root (может быть null; дерево передаётся списком уровней с null). "
                    + "Верните значение корня, а для пустого дерева — 0. Примеры: [7] → 7, null → 0.",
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
                "Даны два целых числа value и target (могут быть отрицательными). "
                    + "Верните модуль их разницы |value - target|. Примеры: 5 и -3 → 8, -2 и -7 → 5, 3 и 0 → 3.",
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
                "Дан массив целых nums и число target. Возьмите первый элемент массива и верните "
                    + "модуль разницы nums[0] и target. Для null или пустого массива верните 0. "
                    + "Примеры: [-150, 1000, 78], target -1 → 149; [5, 1], target 5 → 0; [], target 7 → 0.",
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
                "Дан массив целых nums и число target; числа могут быть отрицательными. Верните элемент "
                    + "массива, ближайший к target по модулю разницы; при равном расстоянии — первый встреченный. "
                    + "Для null или пустого массива верните 0. Примеры: [-150, 1000, 78], target -1 → 78; "
                    + "[1, 2, 3], target 2 → 2; [], target 5 → 0.",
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
                "Дан массив целых чисел nums (элементы могут быть отрицательными). "
                    + "Верните сумму всех элементов; для пустого массива верните 0. "
                    + "Примеры: [1, 2, 3] → 6, [-1, 1] → 0, [] → 0.",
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
                "Дан непустой массив целых чисел nums (числа могут быть отрицательными). "
                    + "Верните максимальный элемент. Примеры: [3, 9, 2] → 9, [-5, -1, -3] → -1, [4] → 4.",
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
                "Дан массив целых чисел nums (ноль считается чётным, отрицательные тоже бывают). "
                    + "Верните количество чётных элементов (делящихся на 2 без остатка). "
                    + "Примеры: [1, 2, 4, 3] → 2, [2, 4, 6] → 3, [] → 0.",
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
                "Дан отсортированный по возрастанию массив целых nums и число target. Найдите два элемента "
                    + "с разными индексами, сумма которых равна target, и верните их индексы [i, j] (i < j). "
                    + "Если пары нет — пустой массив. Примеры: [1, 2, 3, 4, 6], target 10 → [3, 4]; "
                    + "[1, 3, 5], target 6 → [0, 2]; [1, 2, 3], target 100 → [].",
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
                "Дан массив целых чисел nums. Верните новый массив с элементами в обратном порядке, "
                    + "не изменяя исходный. Примеры: [1, 2, 3] → [3, 2, 1], [1, 2, 3, 4] → [4, 3, 2, 1], "
                    + "[] → [].",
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
                "Дан отсортированный по неубыванию массив целых nums. Удалите дубликаты на месте так, "
                    + "чтобы первые k элементов содержали уникальные значения в исходном порядке, "
                    + "а остальное содержимое массива не важно; верните k — количество уникальных элементов. "
                    + "Для пустого массива верните 0. Примеры: [1, 1, 2] → 2 (начало [1, 2]); "
                    + "[0, 0, 1, 1, 2, 3, 3, 4] → 5; [] → 0.",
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
                "Дан массив неотрицательных целых height — высоты вертикальных стен. Выберите две стены "
                    + "с разными индексами i < j; объём сосуда равен min(height[i], height[j]) * (j - i). "
                    + "Верните максимальный возможный объём; если стен меньше двух — 0. "
                    + "Примеры: [1, 8, 6, 2, 5, 4, 8, 3, 7] → 49, [1, 1] → 1, [4, 3, 2, 1, 4] → 16.",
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
                "Дан массив целых чисел nums. Верните true, если какое-либо значение встречается "
                    + "в массиве хотя бы дважды, и false, если все элементы уникальны. "
                    + "Примеры: [1, 2, 3, 1] → true, [1, 2, 3] → false, [] → false.",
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
                "Дан массив целых nums и число target. Найдите два элемента с разными индексами, "
                    + "сумма которых равна target, и верните их индексы [i, j] (i < j). "
                    + "Если пары нет — пустой массив. Примеры: [2, 7, 11, 15], target 9 → [0, 1]; "
                    + "[3, 2, 4], target 6 → [1, 2]; [3, 3], target 6 → [0, 1].",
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
                "Дан список строк words. Посчитайте, сколько раз встречается каждое слово, и верните "
                    + "Map, где ключ — слово, а значение — количество его вхождений (Integer). "
                    + "Ключи в Map должны идти по алфавиту. Для пустого списка верните пустой Map. "
                    + "Примеры: [a, b, a] → {a=2, b=1}; [java] → {java=1}; [] → {}.",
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
                "Даны две строки a и b из строчных латинских букв. Верните true, если одна строка "
                    + "является анаграммой другой (те же буквы с тем же количеством повторений, в любом порядке), "
                    + "иначе false. Примеры: 'anagram' и 'nagaram' → true, 'rat' и 'car' → false, "
                    + "'ab' и 'a' → false.",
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
                "Дан массив строк words (может быть null или пустым; слова из строчных латинских букв). "
                    + "Верните самый длинный общий префикс всех строк; если общего префикса нет или массив пуст — "
                    + "пустую строку. Примеры: ['flower', 'flow', 'flight'] → 'fl'; ['dog', 'car'] → ''; [] → ''.",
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
                "Дана строка s, состоящая из символов ()[]{} (возможно, пустая). Верните true, если "
                    + "скобки расставлены корректно: каждой открывающей соответствует закрывающая того же типа "
                    + "в правильном порядке, иначе false. Примеры: '()[]{}' → true, '{[]}' → true, "
                    + "'([)]' → false, '(' → false.",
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
                "Дан список строк words. Для каждой строки удалите пробелы по краям, приведите к нижнему "
                    + "регистру, уберите пустые строки, удалите дубликаты и отсортируйте результат по алфавиту. "
                    + "Верните новый список. Примеры: ['Ivan', ' anna ', '', 'ANNA'] → [anna, ivan]; "
                    + "[] → []; [' Java '] → [java].",
                "List<String> normalize(List<String> words)", "normalize", List.of("List<String>"))
                .starterCode(starter("import java.util.List;", "List<String> normalize(List<String> words)",
                    "List.of()"))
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
                "Дан массив целых чисел nums. Верните новый массив с теми же элементами, отсортированными "
                    + "по возрастанию, не изменяя исходный массив. Примеры: [5, 1, 3, 2] → [1, 2, 3, 5]; "
                    + "[1, -5, -2] → [-5, -2, 1]; [] → [].",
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
                "Дан отсортированный по возрастанию массив целых nums и число target. Верните индекс "
                    + "элемента, равного target, или -1, если такого элемента нет (если target встречается "
                    + "несколько раз, подойдёт индекс любого вхождения). Примеры: [-1, 0, 3, 5, 9, 12], "
                    + "target 9 → 4; [-1, 0, 3, 5, 9, 12], target 2 → -1; [1, 3, 5], target 1 → 0.",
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
                "Дан список целых чисел nums. Верните новый список только положительных чисел (строго > 0) "
                    + "в том же порядке, что и во входе; отрицательные числа и нули отбросьте. "
                    + "Примеры: [5, -3, 8, 0, 12] → [5, 8, 12]; [-1, -2] → []; [] → [].",
                "List<Integer> positives(List<Integer> nums)", "positives", List.of("List<Integer>"))
                .starterCode(starter("import java.util.List;", "List<Integer> positives(List<Integer> nums)",
                    "List.of()"))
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
                "Дан список целых чисел nums. Верните новый список уникальных значений, отсортированных "
                    + "по убыванию (каждое значение встречается в результате один раз). "
                    + "Примеры: [5, 3, 5, 1] → [5, 3, 1]; [7] → [7]; [] → [].",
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
                "Дан список целых чисел nums, номер страницы page (с 0) и размер страницы size. "
                    + "Отсортируйте все числа по убыванию (дубликаты сохраняются) и верните элементы страницы "
                    + "page: пропустите page * size первых элементов и возьмите до size следующих. "
                    + "Если элементов не осталось — пустой список. Примеры: [5, 1, 3, 2], page 0, size 2 → "
                    + "[5, 3]; [5, 1, 3, 2], page 1, size 2 → [2, 1]; [5, 1, 3, 2], page 5, size 2 → [].",
                "List<Integer> page(List<Integer> nums, int page, int size)", "page",
                List.of("List<Integer>", "int", "int"))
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
                "Дан список списков строк lists. Объедините все вложенные списки в один плоский список "
                    + "строк, сохраняя исходный порядок элементов. Пустые списки и пустой внешний список "
                    + "дают пустой результат. Примеры: [['a', 'b'], ['c'], ['d']] → ['a', 'b', 'c', 'd']; "
                    + "[[], []] → []; [] → [].",
                "List<String> flatten(List<List<String>> lists)", "flatten", List.of("List<List<String>>"))
                .starterCode(starter("import java.util.List;", "List<String> flatten(List<List<String>> lists)",
                    "List.of()"))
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
                "Дан список строк words. Для каждой строки удалите пробелы по краям, приведите к нижнему "
                    + "регистру и уберите пустые строки; оставшиеся строки отсортируйте по алфавиту "
                    + "(дубликаты сохраняются) и склейте через запятую с пробелом ', ' без разделителя "
                    + "в начале и конце. Если строк нет — верните ''. Примеры: ['Ivan', ' Anna ', '', 'boris'] → "
                    + "'anna, boris, ivan'; [' Java '] → 'java'; [] → ''.",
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
                "Дан список строк words. Удалите пробелы по краям, приведите слова к нижнему регистру "
                    + "и отбросьте пустые; затем посчитайте количество вхождений каждого слова и верните "
                    + "Map, где ключ — слово (String), а значение — количество (Long), с ключами по алфавиту. "
                    + "Для пустого списка — пустой Map. Примеры: ['Java', 'java', ' SQL '] → {java=2, sql=1}; "
                    + "['a'] → {a=1}; [] → {}.",
                "Map<String, Long> countWords(List<String> words)", "countWords", List.of("List<String>"))
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<String, Long> countWords(List<String> words)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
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
                "Дан список целых чисел nums. Найдите сумму квадратов всех чётных чисел "
                    + "(отрицательные чётные тоже учитываются, ноль даёт 0). "
                    + "Примеры: [1, 2, 3, 4] → 20 (4 + 16), [-2, 0, 5] → 4, [] → 0.",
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
                "Дано целое неотрицательное n. Верните n-е число Фибоначчи, где fib(0) = 0, fib(1) = 1, "
                    + "а каждое следующее равно сумме двух предыдущих: 0, 1, 1, 2, 3, 5, 8, ... "
                    + "Примеры: n = 0 → 0, n = 5 → 5, n = 10 → 55.",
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
                "Дан непустой массив целых чисел nums (числа могут быть отрицательными). Верните "
                    + "максимальную сумму непрерывного подмассива, который содержит хотя бы один элемент. "
                    + "Примеры: [-2, 1, -3, 4, -1, 2, 1, -5, 4] → 6 (подмассив [4, -1, 2, 1]); "
                    + "[1] → 1; [-3, -1, -2] → -1.",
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
                "Дано целое неотрицательное число n. Представьте его в десятичной записи и верните "
                    + "сумму квадратов всех его цифр; для n = 0 сумма равна 0. "
                    + "Примеры: 19 → 82 (1 + 81), 123 → 14 (1 + 4 + 9), 0 → 0.",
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
                "Дан непустой массив целых чисел nums, в котором каждое число встречается дважды, "
                    + "кроме одного числа, встречающегося один раз. Верните это единственное число. "
                    + "Примеры: [2, 2, 1] → 1, [4, 1, 2, 1, 2] → 4, [7] → 7.",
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
                "Дано неотрицательное целое n. Верните сумму всех целых чисел от 0 до n включительно "
                    + "(0 + 1 + ... + n). Примеры: n = 3 → 6, n = 1 → 1, n = 10 → 55.",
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
                "Дан массив целых чисел nums (элементы могут быть отрицательными и нулевыми). "
                    + "Верните новый массив той же длины, где result[i] — произведение всех элементов nums, "
                    + "кроме nums[i]; для массива из одного элемента произведение пустого набора равно 1. "
                    + "Примеры: [1, 2, 3, 4] → [24, 12, 8, 6]; [-1, 1, 0, 3] → [0, 0, -3, 0]; [2, 3] → [3, 2].",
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
                "Дан массив целых prices, где prices[i] — цена акции в день i. Можно купить акцию "
                    + "в один день и продать её в любой следующий день (не в тот же). Верните максимальную "
                    + "возможную прибыль или 0, если прибыли нет; для пустого массива или одного дня — 0. "
                    + "Примеры: [7, 1, 5, 3, 6, 4] → 5 (купить за 1, продать за 6); "
                    + "[7, 6, 4, 3, 1] → 0; [5] → 0.",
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
                "Даны два массива целых a и b, каждый отсортирован по возрастанию (могут быть пустыми). "
                    + "Верните новый отсортированный по возрастанию массив со всеми элементами обоих массивов; "
                    + "дубликаты сохраняются. Примеры: [1, 3] и [2, 4] → [1, 2, 3, 4]; [] и [1, 2] → [1, 2]; "
                    + "[] и [] → [].",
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
                "Дан массив целых nums и целое k. Сдвиньте массив вправо на k позиций: элемент с индексом i "
                    + "переходит на (i + k) % nums.length, при k больше длины берётся остаток, отрицательный k "
                    + "сдвигает влево. Верните новый массив той же длины; пустой массив → пустой. "
                    + "Примеры: [1, 2, 3, 4, 5, 6, 7], k = 3 → [5, 6, 7, 1, 2, 3, 4]; [1], k = 5 → [1]; [] → [].",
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
                "Дано целое неотрицательное число x. Верните целую часть квадратного корня из x — "
                    + "наибольшее целое r, для которого r * r <= x. "
                    + "Примеры: x = 4 → 2, x = 8 → 2, x = 2147395599 → 46339.",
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
                "Дан непустой массив целых nums. Гарантируется, что в нём есть элемент большинства — "
                    + "значение, встречающееся строго больше половины длины массива. Верните это значение. "
                    + "Примеры: [3, 2, 3] → 3, [2, 2, 1, 1, 1, 2, 2] → 2, [1] → 1.",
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
                "Дано целое неотрицательное row — номер строки треугольника Паскаля (нумерация с 0). "
                    + "Верните список чисел этой строки: края равны 1, каждое внутреннее число — сумма двух "
                    + "чисел над ним. Примеры: row = 0 → [1]; row = 3 → [1, 3, 3, 1]; "
                    + "row = 4 → [1, 4, 6, 4, 1].",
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
                "Дано целое число x (может быть отрицательным и заканчиваться нулями). Верните число "
                    + "с цифрами в обратном порядке; знак сохраняется, ведущие нули после разворота "
                    + "отбрасываются. Перевёрнутая запись помещается в int, поэтому переполнение "
                    + "обрабатывать не нужно. Примеры: 123 → 321, -123 → -321, 1200 → 21, 0 → 0.",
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
                "Дано целое число x. Верните true, если его десятичная запись читается одинаково слева "
                    + "направо и справа налево; отрицательные числа палиндромами не считаются. "
                    + "Примеры: 121 → true, -121 → false, 10 → false, 0 → true.",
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
                "Дана строка s — корректная запись числа римскими цифрами заглавными латинскими буквами "
                    + "(I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000; вычитание меньшего символа "
                    + "перед большим, например IV = 4, IX = 9). Верните целое значение числа. "
                    + "Примеры: 'IV' → 4, 'MCMXCIV' → 1994, 'LVIII' → 58.",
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
                "Дана строка s из ASCII-символов (коды меньше 128), возможно, пустая. Верните длину самой "
                    + "длинной непрерывной подстроки, в которой все символы различны; для пустой строки "
                    + "верните 0. Примеры: 'abcabcbb' → 3 ('abc'), 'bbbbb' → 1, 'pwwkew' → 3 ('wke').",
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
                "Дано целое n (n >= 1) — число пар скобок. Верните все строки из n пар '(' и ')', в которых "
                    + "скобки расставлены корректно (каждая открывающая закрыта в правильном порядке). "
                    + "Порядок строк в результате — лексикографический (символ '(' раньше ')'). "
                    + "Примеры: n = 1 → [()]; n = 2 → [(()), ()()]; "
                    + "n = 3 → [((())), (()()), (())(), ()(()), ()()()].",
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
                "Дан массив строк words из строчных латинских букв. Сгруппируйте слова, являющиеся "
                    + "анаграммами друг друга (состоящие из одних и тех же букв). Верните список групп: "
                    + "слова внутри каждой группы отсортируйте по алфавиту, сами группы расположите "
                    + "по первому слову группы по алфавиту. Для пустого массива верните пустой список. "
                    + "Примеры: ['eat', 'tea', 'tan', 'ate', 'nat', 'bat'] → "
                    + "[[ate, eat, tea], [bat], [nat, tan]]; ['a'] → [[a]]; [] → [].",
                "List<List<String>> groupAnagrams(String[] words)", "groupAnagrams", List.of("String[]"))
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.Arrays;\n"
                    + "import java.util.HashMap;\nimport java.util.List;\nimport java.util.Map;",
                    "List<List<String>> groupAnagrams(String[] words)", "List.of()"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.Arrays;\n"
                    + "import java.util.Collections;\nimport java.util.Comparator;\n"
                    + "import java.util.HashMap;\nimport java.util.List;\nimport java.util.Map;", """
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
                "Дан непустой массив цифр digits, задающий неотрицательное целое число в десятичной "
                    + "записи: старшая цифра первая, каждая цифра от 0 до 9. Верните массив цифр числа, "
                    + "увеличенного на 1 (с учётом переноса разряда, при необходимости длина растёт); "
                    + "входной массив можно изменять и вернуть его же. "
                    + "Примеры: [1, 2, 3] → [1, 2, 4]; [9, 9] → [1, 0, 0]; [0] → [1].",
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
                "Дан массив целых чисел nums (числа могут быть отрицательными; ноль считается чётным). "
                    + "Верните новый массив: сначала все нечётные числа в том же порядке, что и во входе, "
                    + "затем все чётные в том же порядке. Для пустого массива верните пустой массив. "
                    + "Примеры: [1, 2, 3, 4] → [1, 3, 2, 4]; [1, 2, 3, 4, 5, 6] → [1, 3, 5, 2, 4, 6]; "
                    + "[2, 4] → [2, 4]; [] → [].",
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
                    test("отрицательные", "[-3, 1, -2, 0, 2]", "[-3, -2, 0, 1, 2]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("p-second-largest", "Второй максимум за один проход",
                "Дан массив целых nums (может быть null). Верните второе по величине уникальное значение: "
                    + "наибольшее число, строго меньшее максимума; дубликаты максимума вторым значением "
                    + "не считаются. Если второго уникального значения нет (null, меньше двух элементов, "
                    + "все значения равны) — верните -1. Примеры: [10, 44, 66, 1] → 44; [5, 5, 3] → 3; "
                    + "[7, 7, 7] → -1; [0, -2147483648] → -2147483648.",
                "int secondLargest(int[] nums)", "secondLargest", List.of("int[]"))
                .starterCode(starter("", "int secondLargest(int[] nums)", "-1"))
                .solution(solution("", """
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
                    """))
                .tests(List.of(
                    test("обычный", "44", "[10, 44, 66, 1]"),
                    test("дубли максимума", "3", "[5, 5, 3]"),
                    test("все равны", "-1", "[7, 7, 7]"),
                    test("MIN_VALUE", "-2147483648", "[0, -2147483648]")))
                .build(),

            task("p-move-zeroes", "Нули в конец",
                "Дан массив целых чисел nums. Верните новый массив той же длины, в котором сначала идут "
                    + "все ненулевые элементы в исходном порядке, а в конце — все нули. "
                    + "Примеры: [0, 1, 0, 3, 12] → [1, 3, 12, 0, 0]; [1, 2] → [1, 2]; [0, 0] → [0, 0].",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните диаметр дерева — число рёбер в самом длинном пути между двумя узлами "
                    + "(путь не обязан проходить через корень). Для пустого дерева и одного узла верните 0. "
                    + "Примеры: [1, 2, 3, 4, 5] → 3; [1, 2] → 1; [1] → 0.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Лист — узел без детей. Верните количество листьев; для пустого дерева верните 0. "
                    + "Примеры: [1, 2, 3, 4, 5] → 3 (листья 4, 5, 3); [1] → 1; null → 0.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните количество узлов с чётным значением (0 считается чётным). "
                    + "Примеры: [10, 8, 4, null, 6] → 4; [1, 2, 3, 4, 5] → 2; null → 0.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните true, если дерево является корректным BST: для каждого узла все значения "
                    + "в левом поддереве строго меньше него, а в правом — строго больше (дубликаты недопустимы). "
                    + "Пустое дерево считается корректным. Примеры: [2, 1, 3] → true; "
                    + "[5, 1, 4, null, null, 3, 6] → false; null → true.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null) и целое targetSum. Верните true, если "
                    + "существует путь от корня до листа "
                    + "(лист — узел без детей), сумма значений узлов которого равна targetSum, иначе false. "
                    + "Примеры: [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1], targetSum 22 → true; "
                    + "[1, 2, 3], targetSum 5 → false; null, targetSum 0 → false.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните общее количество узлов дерева; для пустого дерева верните 0. "
                    + "Примеры: [1, 2, 3] → 3, [1] → 1, null → 0.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните высоту дерева — количество узлов на самом длинном пути от корня до листа "
                    + "(высота пустого дерева 0, одного узла — 1). "
                    + "Примеры: [3, 9, 20, null, null, 15, 7] → 3; [1, null, 2] → 2; null → 0.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните true, если значения всех узлов строго положительны (> 0); ноль и "
                    + "отрицательные делают результат false. Пустое дерево считается подходящим (true). "
                    + "Примеры: [5, 3, 8] → true; [5, -3, 8] → false; null → true.",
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните уровни дерева сверху вниз: список списков, где каждый внутренний список "
                    + "содержит значения узлов одного уровня слева направо. Для пустого дерева верните пустой "
                    + "список. Примеры: [3, 9, 20, null, null, 15, 7] → [[3], [9, 20], [15, 7]]; "
                    + "[1] → [[1]]; null → [].",
                "List<List<Integer>> levels(TreeNode root)", "levels", List.of("TreeNode"))
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.LinkedList;\n"
                    + "import java.util.List;\nimport java.util.Queue;",
                    "List<List<Integer>> levels(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.LinkedList;\n"
                    + "import java.util.List;\nimport java.util.Queue;", """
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
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). "
                    + "Верните список значений узлов при симметричном обходе (in-order): сначала левое "
                    + "поддерево, затем корень, затем правое поддерево. Для пустого дерева верните пустой список. "
                    + "Примеры: [5, 3, 8, 1] → [1, 3, 5, 8]; [1] → [1]; null → [].",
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

    private static List<TaskDef> extraSteps() {
        return List.of(
            task("p-gcd", "НОД через алгоритм Евклида",
                "Даны два неотрицательных целых числа a и b. Верните их наибольший общий делитель по "
                    + "алгоритму Евклида: пока b != 0, заменяйте пару на (b, a % b). НОД(0, b) = b, "
                    + "НОД(a, 0) = a. Примеры: 48 и 18 → 6; 7 и 0 → 7; 17 и 13 → 1.",
                "int gcd(int a, int b)", "gcd", List.of("int", "int"))
                .starterCode(starter("", "int gcd(int a, int b)", "0"))
                .solution(solution("", """
                    public static int gcd(int a, int b) {
                        while (b != 0) {
                            int remainder = a % b;
                            a = b;
                            b = remainder;
                        }
                        return a;
                    }
                    """))
                .tests(List.of(
                    test("48 и 18", "6", "48", "18"),
                    test("7 и 0", "7", "7", "0"),
                    test("17 и 13", "1", "17", "13"),
                    test("0 и 5", "5", "0", "5")))
                .build(),

            task("p-count-primes", "Решето Эратосфена",
                "Дано целое n >= 0. Посчитайте количество простых чисел строго меньше n. Заведите "
                    + "boolean[] isPrime длины n, заполненный true, вычеркните 0 и 1 и для каждого p до "
                    + "корня из n вычёркивайте кратные p. Примеры: n = 10 → 4 (2, 3, 5, 7); n = 2 → 0; "
                    + "n = 1 → 0; n = 30 → 10.",
                "int countPrimes(int n)", "countPrimes", List.of("int"))
                .starterCode(starter("", "int countPrimes(int n)", "0"))
                .solution(solution("", """
                    public static int countPrimes(int n) {
                        if (n < 3) {
                            return 0;
                        }
                        boolean[] composite = new boolean[n];
                        int count = 0;
                        for (int i = 2; i < n; i++) {
                            if (!composite[i]) {
                                count++;
                                if ((long) i * i < n) {
                                    for (int j = i * i; j < n; j += i) {
                                        composite[j] = true;
                                    }
                                }
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("10", "4", "10"),
                    test("2", "0", "2"),
                    test("1", "0", "1"),
                    test("30", "10", "30")))
                .build(),

            task("p-is-prime", "Проверка простого числа",
                "Дано целое число n. Верните true, если n простое (делится только на 1 и на себя), "
                    + "иначе false. Числа меньше 2 не простые; перебирайте делители d от 2 до d * d <= n "
                    + "и при первом делении без остатка верните false. Примеры: 17 → true; 1 → false; "
                    + "25 → false; 2 → true.",
                "boolean isPrime(int n)", "isPrime", List.of("int"))
                .starterCode(starter("", "boolean isPrime(int n)", "false"))
                .solution(solution("", """
                    public static boolean isPrime(int n) {
                        if (n < 2) {
                            return false;
                        }
                        for (int d = 2; (long) d * d <= n; d++) {
                            if (n % d == 0) {
                                return false;
                            }
                        }
                        return true;
                    }
                    """))
                .tests(List.of(
                    test("17", "true", "17"),
                    test("1", "false", "1"),
                    test("25", "false", "25"),
                    test("2", "true", "2")))
                .build(),

            task("p-fizzbuzz", "FizzBuzz по порядку условий",
                "Дано целое n >= 0. Верните список строк для чисел от 1 до n: для кратных и 3, и 5 — "
                    + "\"FizzBuzz\", для кратных только 3 — \"Fizz\", только 5 — \"Buzz\", для остальных — "
                    + "само число строкой. Для n <= 0 верните пустой список. Примеры: n = 3 → "
                    + "[1, 2, Fizz]; n = 5 → [1, 2, Fizz, 4, Buzz].",
                "List<String> fizzBuzz(int n)", "fizzBuzz", List.of("int"))
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<String> fizzBuzz(int n)", "List.of()"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static List<String> fizzBuzz(int n) {
                        List<String> result = new ArrayList<>();
                        for (int i = 1; i <= n; i++) {
                            if (i % 15 == 0) {
                                result.add("FizzBuzz");
                            } else if (i % 3 == 0) {
                                result.add("Fizz");
                            } else if (i % 5 == 0) {
                                result.add("Buzz");
                            } else {
                                result.add(String.valueOf(i));
                            }
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("3", "[1, 2, Fizz]", "3"),
                    test("5", "[1, 2, Fizz, 4, Buzz]", "5"),
                    test("15", "[1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz]",
                        "15"),
                    test("ноль", "[]", "0")))
                .build(),

            task("p-stream-find-first", "Stream: findFirst",
                "Дан список целых чисел nums. Верните первое чётное число в порядке списка как "
                    + "Optional<Integer>, а если чётных нет — Optional.empty(). Используйте filter и "
                    + "findFirst. Примеры: [3, 4, 5, 6] → 4; [1, 3] → пустой Optional; [] → пустой Optional.",
                "Optional<Integer> firstEven(List<Integer> nums)", "firstEven", List.of("List<Integer>"))
                .starterCode(starter("import java.util.List;\nimport java.util.Optional;",
                    "Optional<Integer> firstEven(List<Integer> nums)", "Optional.empty()"))
                .solution(solution("import java.util.List;\nimport java.util.Optional;", """
                    public static Optional<Integer> firstEven(List<Integer> nums) {
                        return nums.stream()
                            .filter(num -> num % 2 == 0)
                            .findFirst();
                    }
                    """))
                .tests(List.of(
                    test("есть чётное", "4", "[3, 4, 5, 6]"),
                    test("нет", "null", "[1, 3]"),
                    test("пусто", "null", "[]")))
                .build(),

            task("p-stream-entry-sort", "Stream: сортировка Map.Entry",
                "Дана строка из слов, разделённых пробелами. Посчитайте частоту каждого слова (пустые "
                    + "слова пропускайте) и верните слова по убыванию частоты, а при равной частоте — по "
                    + "алфавиту. Используйте groupingBy(..., counting()), entrySet().stream() и "
                    + "компаратор Map.Entry.comparingByValue().reversed().thenComparing(...). "
                    + "Примеры: 'b a b c a' → [a, b, c]; 'x y y' → [y, x]; '' → [].",
                "List<String> wordsByFrequency(String text)", "wordsByFrequency", List.of("String"))
                .starterCode(starter(
                    "import java.util.Arrays;\nimport java.util.List;\nimport java.util.Map;\n"
                        + "import java.util.stream.Collectors;",
                    "List<String> wordsByFrequency(String text)", "List.of()"))
                .solution(solution(
                    "import java.util.Arrays;\nimport java.util.List;\nimport java.util.Map;\n"
                        + "import java.util.stream.Collectors;", """
                    public static List<String> wordsByFrequency(String text) {
                        if (text == null || text.isBlank()) {
                            return List.of();
                        }
                        return Arrays.stream(text.trim().split("\\\\s+"))
                            .collect(Collectors.groupingBy(word -> word, Collectors.counting()))
                            .entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .map(Map.Entry::getKey)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("частоты", "[a, b, c]", "\"b a b c a\""),
                    test("ничья", "[y, x]", "\"x y y\""),
                    test("пусто", "[]", "\"\"")))
                .build(),

            task("p-happy-number", "Счастливое число через Set",
                "Дано целое n > 0. Заменяйте число суммой квадратов его цифр, пока не получится 1 "
                    + "(тогда верните true) или пока число не повторится (тогда false). Храните "
                    + "посещённые значения в Set. Примеры: 19 → true (19 → 82 → 68 → 100 → 1); 2 → false; "
                    + "1 → true; 7 → true.",
                "boolean isHappy(int n)", "isHappy", List.of("int"))
                .starterCode(starter("import java.util.HashSet;\nimport java.util.Set;",
                    "boolean isHappy(int n)", "false"))
                .solution(solution("import java.util.HashSet;\nimport java.util.Set;", """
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
                    """))
                .tests(List.of(
                    test("19", "true", "19"),
                    test("2", "false", "2"),
                    test("1", "true", "1"),
                    test("7", "true", "7")))
                .build(),

            task("p-tree-min", "Дерево: минимум через рекурсию",
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). Верните минимальное значение среди "
                    + "узлов дерева; для пустого дерева верните 0. Учитывайте отрицательные значения и не "
                    + "инициализируйте минимум нулём. Примеры: [5, -3, 8] → -3; [-7, -2, -9] → -9; null → 0.",
                "int minValue(TreeNode root)", "minValue", List.of("TreeNode"))
                .starterCode(treeStarter("", "int minValue(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int minValue(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int min = root.val;
                        if (root.left != null) {
                            min = Math.min(min, minValue(root.left));
                        }
                        if (root.right != null) {
                            min = Math.min(min, minValue(root.right));
                        }
                        return min;
                    }
                    """))
                .tests(List.of(
                    test("микс", "-3", "[5, -3, 8]"),
                    test("отрицательные", "-9", "[-7, -2, -9]"),
                    test("пусто", "0", "null")))
                .build(),

            task("p-tree-level-sum", "Дерево: сумма на уровне",
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null) и номер уровня level (корень — "
                    + "уровень 0). Просуммируйте значения узлов на этом уровне; если уровня нет, верните 0. "
                    + "Примеры: [1, 2, 3, 4, 5], level 1 → 5; [1, 2, 3], level 0 → 1; null → 0.",
                "int sumAtLevel(TreeNode root, int level)", "sumAtLevel", List.of("TreeNode", "int"))
                .starterCode(treeStarter("", "int sumAtLevel(TreeNode root, int level)", "0"))
                .solution(treeSolution("", """
                    public static int sumAtLevel(TreeNode root, int level) {
                        if (root == null) {
                            return 0;
                        }
                        if (level == 0) {
                            return root.val;
                        }
                        return sumAtLevel(root.left, level - 1) + sumAtLevel(root.right, level - 1);
                    }
                    """))
                .tests(List.of(
                    test("уровень 1", "5", "[1, 2, 3, 4, 5]", "1"),
                    test("корень", "1", "[1, 2, 3]", "0"),
                    test("уровень 2", "9", "[1, 2, 3, 4, 5]", "2"),
                    test("нет уровня", "0", "[1]", "3"),
                    test("пусто", "0", "null", "0")))
                .build(),

            task("p-tree-lca", "Дерево: наименьший общий предок",
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел) и два значения p и q. Оба узла гарантированно есть в "
                    + "дереве, значения уникальны. Верните значение наименьшего общего предка p и q. "
                    + "Примеры: [3, 5, 1, 6, 2, 0, 8, null, null, 7, 4], p=5, q=1 → 3; p=5, q=4 → 5; "
                    + "[1, 2], p=1, q=2 → 1.",
                "int lowestCommonAncestor(TreeNode root, int p, int q)", "lowestCommonAncestor",
                List.of("TreeNode", "int", "int"))
                .starterCode(treeStarter("", "int lowestCommonAncestor(TreeNode root, int p, int q)", "0"))
                .solution(treeSolution("", """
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
                    test("разные ветки", "3",
                        "[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]", "5", "1"),
                    test("один предок", "5",
                        "[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]", "5", "4"),
                    test("корень", "1", "[1, 2]", "1", "2")))
                .build(),

            task("p-tree-paths", "Дерево: пути от корня к листьям",
                "Дано бинарное дерево с корнем root (в тестах оно записывается level-order списком, где "
                    + "null — отсутствующий узел; root может быть null). Верните все пути от корня до "
                    + "листьев в виде строк вида \"1->2->5\" в порядке слева направо; для пустого дерева "
                    + "верните пустой список. Примеры: [1, 2, 3, null, 5] → [1->2->5, 1->3]; [1] → [1]; "
                    + "null → [].",
                "List<String> binaryTreePaths(TreeNode root)", "binaryTreePaths", List.of("TreeNode"))
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<String> binaryTreePaths(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.List;", """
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
                    test("классика", "[1->2->5, 1->3]", "[1, 2, 3, null, 5]"),
                    test("один", "[1]", "[1]"),
                    test("пусто", "[]", "null")))
                .build());
    }
}
