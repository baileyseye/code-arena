package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * Дополнительный пул простых задач для тренировки базовых шаблонов live-coding.
 * Задачи сгруппированы по категориям и доводят «Алгоритмы», «Стримы» и «Деревья»
 * до одинакового объёма. Каждая задача рассчитана на 5–15 минут собеседования.
 */
final class TaskExpansion {

    private TaskExpansion() {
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

    static List<TaskDef> tasks() {
        List<TaskDef> tasks = new ArrayList<>();
        tasks.addAll(algorithms());
        tasks.addAll(streams());
        tasks.addAll(trees());
        return tasks;
    }

    private static TestCase test(String name, String expected, String... args) {
        return TestCase.builder()
            .name(name)
            .args(List.of(args))
            .expected(expected)
            .build();
    }

    private static TaskDef.TaskDefBuilder task(String id, String title, String category, String difficulty,
                                               String signature, String methodName, List<String> paramTypes,
                                               String description) {
        return TaskDef.builder()
            .id(id)
            .title(title)
            .category(category)
            .difficulty(difficulty)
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

    // ============================ АЛГОРИТМЫ ============================

    private static List<TaskDef> algorithms() {
        return List.of(
            task("algo-two-sum-sorted", "Пара с заданной суммой", "Алгоритмы", "easy",
                "int[] twoSumSorted(int[] nums, int target)", "twoSumSorted", List.of("int[]", "int"),
                "Дан отсортированный по возрастанию массив. Верните индексы двух элементов "
                    + "в возрастающем порядке, дающих в сумме target, или [-1, -1]. Если подходящих "
                    + "пар несколько, подойдёт любая. Решите за один проход двумя указателями.")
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
                        return new int[]{-1, -1};
                    }
                    """))
                .tests(List.of(
                    test("середина", "[0, 1]", "[2, 7, 11, 15]", "9"),
                    test("края", "[0, 2]", "[-3, 2, 4, 7]", "1"),
                    test("нет пары", "[-1, -1]", "[1, 2]", "4"),
                    test("последняя пара", "[1, 2]", "[1, 3, 5]", "8")))
                .build(),

            task("algo-palindrome-string", "Палиндром строки", "Строки", "easy",
                "boolean isPalindrome(String s)", "isPalindrome", List.of("String"),
                "Проверьте, читается ли строка одинаково слева направо и справа налево. "
                    + "Сравнивайте символы с двух концов, не создавая новую строку.")
                .starterCode(starter("", "boolean isPalindrome(String s)", "false"))
                .solution(solution("", """
                    public static boolean isPalindrome(String s) {
                        int left = 0;
                        int right = s.length() - 1;
                        while (left < right) {
                            if (s.charAt(left) != s.charAt(right)) {
                                return false;
                            }
                            left++;
                            right--;
                        }
                        return true;
                    }
                    """))
                .tests(List.of(
                    test("палиндром", "true", "\"level\""),
                    test("не палиндром", "false", "\"hello\""),
                    test("пустая строка", "true", "\"\""),
                    test("удвоение", "true", "\"abba\"")))
                .build(),

            task("algo-fizzbuzz", "FizzBuzz", "Алгоритмы", "easy",
                "List<String> fizzBuzz(List<String> result, int n)", "fizzBuzz", List.of("List<String>", "int"),
                "Список result уже создан и пуст — создавать его не нужно, добавьте в него ответ. "
                    + "Для чисел от 1 до n добавьте в result: для кратных 3 — \"Fizz\", для кратных 5 — "
                    + "\"Buzz\", для кратных и 3, и 5 — \"FizzBuzz\", для остальных — само число строкой. "
                    + "Верните result. Для n <= 0 верните пустой result. "
                    + "Пример: result = [] и n = 5 → [1, 2, Fizz, 4, Buzz].")
                .starterCode(starter("import java.util.List;",
                    "List<String> fizzBuzz(List<String> result, int n)", "result"))
                .solution(solution("import java.util.List;", """
                    public static List<String> fizzBuzz(List<String> result, int n) {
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
                    test("первые пять", "[1, 2, Fizz, 4, Buzz]", "[]", "5"),
                    test("до пятнадцати",
                        "[1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz]", "[]", "15"),
                    test("один", "[1]", "[]", "1"),
                    test("три", "[1, 2, Fizz]", "[]", "3")))
                .build(),

            task("algo-sum-digits", "Сумма цифр", "Алгоритмы", "easy",
                "int sumDigits(int n)", "sumDigits", List.of("int"),
                "Верните сумму цифр целого числа. Знак не влияет на сумму. "
                    + "Используйте % 10 и / 10 в цикле; для Integer.MIN_VALUE берите модуль в long.")
                .starterCode(starter("", "int sumDigits(int n)", "0"))
                .solution(solution("", """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        int sum = 0;
                        while (value > 0) {
                            sum += (int) (value % 10);
                            value /= 10;
                        }
                        return sum;
                    }
                    """))
                .tests(List.of(
                    test("пять цифр", "15", "12345"),
                    test("отрицательное", "9", "-900"),
                    test("ноль", "0", "0"),
                    test("одна цифра", "7", "7"),
                    test("MIN_VALUE", "47", "-2147483648")))
                .build(),

            task("algo-gcd", "НОД двух чисел", "Алгоритмы", "easy",
                "int gcd(int a, int b)", "gcd", List.of("int", "int"),
                "Верните наибольший общий делитель двух неотрицательных чисел. "
                    + "Используйте алгоритм Евклида: gcd(a, b) = gcd(b, a % b).")
                .starterCode(starter("", "int gcd(int a, int b)", "0"))
                .solution(solution("", """
                    public static int gcd(int a, int b) {
                        while (b != 0) {
                            int temp = b;
                            b = a % b;
                            a = temp;
                        }
                        return a;
                    }
                    """))
                .tests(List.of(
                    test("48 и 18", "6", "48", "18"),
                    test("взаимно простые", "1", "17", "5"),
                    test("ноль и число", "9", "0", "9"),
                    test("делится нацело", "100", "100", "0")))
                .build(),

            task("algo-is-power-of-two", "Степень двойки", "Алгоритмы", "easy",
                "boolean isPowerOfTwo(int n)", "isPowerOfTwo", List.of("int"),
                "Верните true, если n — степень двойки (n > 0, включая 1 = 2^0). "
                    + "Проверьте побитовое условие n > 0 && (n & (n - 1)) == 0.")
                .starterCode(starter("", "boolean isPowerOfTwo(int n)", "false"))
                .solution(solution("", """
                    public static boolean isPowerOfTwo(int n) {
                        return n > 0 && (n & (n - 1)) == 0;
                    }
                    """))
                .tests(List.of(
                    test("единица", "true", "1"),
                    test("шестнадцать", "true", "16"),
                    test("три", "false", "3"),
                    test("ноль", "false", "0"),
                    test("тысяча двадцать четыре", "true", "1024")))
                .build(),

            task("algo-count-vowels", "Гласные буквы", "Строки", "easy",
                "int countVowels(String s)", "countVowels", List.of("String"),
                "Посчитайте количество гласных латинских букв a, e, i, o, u без учёта регистра.")
                .starterCode(starter("", "int countVowels(String s)", "0"))
                .solution(solution("", """
                    public static int countVowels(String s) {
                        int count = 0;
                        String vowels = "aeiou";
                        for (char c : s.toLowerCase().toCharArray()) {
                            if (vowels.indexOf(c) >= 0) {
                                count++;
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("hello", "2", "\"hello\""),
                    test("все гласные", "5", "\"AEIOU\""),
                    test("без гласных", "0", "\"rhythm\""),
                    test("пустая", "0", "\"\"")))
                .build(),

            task("algo-reverse-string", "Разворот строки", "Строки", "easy",
                "String reverseString(String s)", "reverseString", List.of("String"),
                "Верните строку в обратном порядке. Пройдите по символам с конца "
                    + "и соберите результат в StringBuilder.")
                .starterCode(starter("", "String reverseString(String s)", "\"\""))
                .solution(solution("", """
                    public static String reverseString(String s) {
                        StringBuilder builder = new StringBuilder();
                        for (int i = s.length() - 1; i >= 0; i--) {
                            builder.append(s.charAt(i));
                        }
                        return builder.toString();
                    }
                    """))
                .tests(List.of(
                    test("abc", "cba", "\"abc\""),
                    test("пустая", "", "\"\""),
                    test("палиндром", "abba", "\"abba\""),
                    test("с пробелом", "dlrow olleh", "\"hello world\"")))
                .build(),

            task("algo-max-element", "Максимум массива", "Алгоритмы", "easy",
                "int findMax(int[] nums)", "findMax", List.of("int[]"),
                "Найдите максимальный элемент за один проход. Для пустого массива верните 0.")
                .starterCode(starter("", "int findMax(int[] nums)", "0"))
                .solution(solution("", """
                    public static int findMax(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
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
                    test("обычный", "9", "[3, 7, 2, 9, 1]"),
                    test("отрицательные", "-2", "[-5, -2, -9]"),
                    test("один", "42", "[42]"),
                    test("пустой", "0", "[]")))
                .build(),

            task("algo-remove-value", "Удалить значение", "Алгоритмы", "easy",
                "int[] removeValue(int[] nums, int val)", "removeValue", List.of("int[]", "int"),
                "Верните новый массив без всех элементов, равных val. "
                    + "Относительный порядок оставшихся элементов сохраните.")
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.List;",
                    "int[] removeValue(int[] nums, int val)", "new int[0]"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static int[] removeValue(int[] nums, int val) {
                        List<Integer> kept = new ArrayList<>();
                        for (int num : nums) {
                            if (num != val) {
                                kept.add(num);
                            }
                        }
                        int[] result = new int[kept.size()];
                        for (int i = 0; i < kept.size(); i++) {
                            result[i] = kept.get(i);
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("удалить двойки", "[3, 3]", "[3, 2, 2, 3]", "2"),
                    test("нет такого", "[1, 2, 3]", "[1, 2, 3]", "4"),
                    test("все равны", "[]", "[5, 5, 5]", "5"),
                    test("пустой", "[]", "[]", "1")))
                .build(),

            task("algo-union-sorted", "Объединение сортированных массивов", "Алгоритмы", "easy",
                "int[] unionSorted(int[] first, int[] second)", "unionSorted", List.of("int[]", "int[]"),
                "Слейте два отсортированных по возрастанию массива в один без повторов, по возрастанию. "
                    + "Любой массив может быть пустым или содержать дубликаты. Используйте два указателя "
                    + "и добавляйте значение, только если оно отличается от последнего.")
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.List;",
                    "int[] unionSorted(int[] first, int[] second)", "new int[0]"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static int[] unionSorted(int[] first, int[] second) {
                        List<Integer> merged = new ArrayList<>();
                        int i = 0;
                        int j = 0;
                        while (i < first.length || j < second.length) {
                            int next;
                            if (j >= second.length || (i < first.length && first[i] < second[j])) {
                                next = first[i++];
                            } else if (i >= first.length || second[j] < first[i]) {
                                next = second[j++];
                            } else {
                                next = first[i];
                                i++;
                                j++;
                            }
                            if (merged.isEmpty() || merged.get(merged.size() - 1) != next) {
                                merged.add(next);
                            }
                        }
                        return merged.stream().mapToInt(Integer::intValue).toArray();
                    }
                    """))
                .tests(List.of(
                    test("пересечение", "[1, 2, 3, 4, 5]", "[1, 2, 4]", "[2, 3, 4, 5]"),
                    test("второй пуст", "[1, 3]", "[1, 3]", "[]"),
                    test("оба пусты", "[]", "[]", "[]"),
                    test("дубли внутри", "[1, 2, 3]", "[1, 2, 2]", "[2, 2, 3]")))
                .build(),

            task("algo-intersect-sorted", "Пересечение сортированных массивов", "Алгоритмы", "easy",
                "int[] intersectSorted(int[] first, int[] second)", "intersectSorted",
                List.of("int[]", "int[]"),
                "Верните общие элементы двух отсортированных по возрастанию массивов с учётом кратности "
                    + "(каждое значение повторяется столько раз, сколько пар нашлось в обоих массивах), "
                    + "в порядке возрастания. Массив может быть пустым; двигайте тот указатель, элемент "
                    + "которого меньше.")
                .starterCode(starter("import java.util.ArrayList;\nimport java.util.List;",
                    "int[] intersectSorted(int[] first, int[] second)", "new int[0]"))
                .solution(solution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        List<Integer> common = new ArrayList<>();
                        int i = 0;
                        int j = 0;
                        while (i < first.length && j < second.length) {
                            if (first[i] == second[j]) {
                                common.add(first[i]);
                                i++;
                                j++;
                            } else if (first[i] < second[j]) {
                                i++;
                            } else {
                                j++;
                            }
                        }
                        return common.stream().mapToInt(Integer::intValue).toArray();
                    }
                    """))
                .tests(List.of(
                    test("повтор", "[2, 2]", "[1, 2, 2, 3]", "[2, 2]"),
                    test("нет общих", "[]", "[1, 2, 3]", "[4, 5]"),
                    test("единицы", "[1, 1]", "[1, 1, 1]", "[1, 1]"),
                    test("пустой", "[]", "[]", "[1]")))
                .build(),

            task("algo-is-subsequence", "Подпоследовательность", "Строки", "easy",
                "boolean isSubsequence(String s, String t)", "isSubsequence", List.of("String", "String"),
                "Проверьте, является ли s подпоследовательностью t: символы s должны встречаться "
                    + "в t в том же порядке, но не обязательно подряд.")
                .starterCode(starter("", "boolean isSubsequence(String s, String t)", "false"))
                .solution(solution("", """
                    public static boolean isSubsequence(String s, String t) {
                        if (s == null || s.isEmpty()) {
                            return true;
                        }
                        if (t == null) {
                            return false;
                        }
                        int i = 0;
                        for (int j = 0; j < t.length() && i < s.length(); j++) {
                            if (s.charAt(i) == t.charAt(j)) {
                                i++;
                            }
                        }
                        return i == s.length();
                    }
                    """))
                .tests(List.of(
                    test("abc в ahbgdc", "true", "\"abc\"", "\"ahbgdc\""),
                    test("axc", "false", "\"axc\"", "\"ahbgdc\""),
                    test("пустая s", "true", "\"\"", "\"abc\""),
                    test("равные", "true", "\"abc\"", "\"abc\"")))
                .build(),

            task("algo-max-consecutive-ones", "Максимум единиц подряд", "Алгоритмы", "easy",
                "int findMaxConsecutiveOnes(int[] nums)", "findMaxConsecutiveOnes", List.of("int[]"),
                "Найдите максимальную длину непрерывного отрезка из единиц в массиве из 0 и 1. "
                    + "Обнуляйте текущий счётчик при встрече нуля; для пустого массива верните 0.")
                .starterCode(starter("", "int findMaxConsecutiveOnes(int[] nums)", "0"))
                .solution(solution("", """
                    public static int findMaxConsecutiveOnes(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int best = 0;
                        int current = 0;
                        for (int num : nums) {
                            if (num == 1) {
                                current++;
                                best = Math.max(best, current);
                            } else {
                                current = 0;
                            }
                        }
                        return best;
                    }
                    """))
                .tests(List.of(
                    test("три подряд", "3", "[1, 1, 0, 1, 1, 1]"),
                    test("только нули", "0", "[0, 0]"),
                    test("одна единица", "1", "[1]"),
                    test("разрозненные", "1", "[1, 0, 1, 0, 1]")))
                .build(),

            task("algo-factorial", "Факториал", "Алгоритмы", "easy",
                "int factorial(int n)", "factorial", List.of("int"),
                "Верните n! для 0 <= n <= 12. Факториал нуля равен 1. "
                    + "Накапливайте произведение в цикле.")
                .starterCode(starter("", "int factorial(int n)", "1"))
                .solution(solution("", """
                    public static int factorial(int n) {
                        int result = 1;
                        for (int i = 2; i <= n; i++) {
                            result *= i;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("ноль", "1", "0"),
                    test("пять", "120", "5"),
                    test("один", "1", "1"),
                    test("десять", "3628800", "10")))
                .build(),

            task("algo-fibonacci", "Числа Фибоначчи", "Алгоритмы", "easy",
                "int fib(int n)", "fib", List.of("int"),
                "Верните n-е число Фибоначчи: fib(0) = 0, fib(1) = 1, fib(n) = fib(n-1) + fib(n-2). "
                    + "Обойдитесь двумя переменными без массива.")
                .starterCode(starter("", "int fib(int n)", "0"))
                .solution(solution("", """
                    public static int fib(int n) {
                        if (n <= 0) {
                            return 0;
                        }
                        if (n == 1) {
                            return 1;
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
                    test("ноль", "0", "0"),
                    test("один", "1", "1"),
                    test("десять", "55", "10"),
                    test("двадцать", "6765", "20")))
                .build(),

            task("algo-count-primes", "Количество простых чисел", "Алгоритмы", "easy",
                "int countPrimes(int n)", "countPrimes", List.of("int"),
                "Посчитайте количество простых чисел строго меньше n. "
                    + "Используйте решето Эратосфена за O(n log log n).")
                .starterCode(starter("", "int countPrimes(int n)", "0"))
                .solution(solution("", """
                    public static int countPrimes(int n) {
                        if (n < 2) {
                            return 0;
                        }
                        boolean[] composite = new boolean[n];
                        for (int i = 2; (long) i * i < n; i++) {
                            if (!composite[i]) {
                                for (int j = i * i; j < n; j += i) {
                                    composite[j] = true;
                                }
                            }
                        }
                        int count = 0;
                        for (int i = 2; i < n; i++) {
                            if (!composite[i]) {
                                count++;
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("до десяти", "4", "10"),
                    test("ноль", "0", "0"),
                    test("два", "0", "2"),
                    test("до двадцати", "8", "20")))
                .build(),

            task("algo-is-prime", "Простое число", "Алгоритмы", "easy",
                "boolean isPrime(int n)", "isPrime", List.of("int"),
                "Верните true, если n — простое число. Проверяйте делители до sqrt(n), "
                    + "а числа меньше 2 сразу считайте непростыми.")
                .starterCode(starter("", "boolean isPrime(int n)", "false"))
                .solution(solution("", """
                    public static boolean isPrime(int n) {
                        if (n < 2) {
                            return false;
                        }
                        for (int i = 2; (long) i * i <= n; i++) {
                            if (n % i == 0) {
                                return false;
                            }
                        }
                        return true;
                    }
                    """))
                .tests(List.of(
                    test("два", "true", "2"),
                    test("семнадцать", "true", "17"),
                    test("единица", "false", "1"),
                    test("девять", "false", "9"),
                    test("двадцать пять", "false", "25")))
                .build(),

            task("algo-sorted-squares", "Квадраты отсортированного массива", "Алгоритмы", "easy",
                "int[] sortedSquares(int[] nums)", "sortedSquares", List.of("int[]"),
                "Дан массив, отсортированный по возрастанию, но с отрицательными числами. "
                    + "Верните квадраты элементов, также по возрастанию, за O(n) двумя указателями.")
                .starterCode(starter("", "int[] sortedSquares(int[] nums)", "new int[0]"))
                .solution(solution("", """
                    public static int[] sortedSquares(int[] nums) {
                        int[] result = new int[nums.length];
                        int left = 0;
                        int right = nums.length - 1;
                        int pos = nums.length - 1;
                        while (left <= right) {
                            int leftSquare = nums[left] * nums[left];
                            int rightSquare = nums[right] * nums[right];
                            if (leftSquare > rightSquare) {
                                result[pos--] = leftSquare;
                                left++;
                            } else {
                                result[pos--] = rightSquare;
                                right--;
                            }
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("с отрицательными", "[0, 1, 9, 16, 100]", "[-4, -1, 0, 3, 10]"),
                    test("широкий диапазон", "[4, 9, 9, 49, 121]", "[-7, -3, 2, 3, 11]"),
                    test("только положительные", "[1, 4, 9]", "[1, 2, 3]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("algo-average", "Среднее значение", "Алгоритмы", "easy",
                "double average(int[] nums)", "average", List.of("int[]"),
                "Верните среднее арифметическое элементов. Для пустого массива верните 0.0. "
                    + "Суммируйте в double, чтобы не потерять дробную часть.")
                .starterCode(starter("", "double average(int[] nums)", "0.0"))
                .solution(solution("", """
                    public static double average(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return 0.0;
                        }
                        double sum = 0;
                        for (int num : nums) {
                            sum += num;
                        }
                        return sum / nums.length;
                    }
                    """))
                .tests(List.of(
                    test("1..4", "2.5", "[1, 2, 3, 4]"),
                    test("один", "5.0", "[5]"),
                    test("пустой", "0.0", "[]"),
                    test("с отрицательными", "0.0", "[-2, 0, 2]")))
                .build(),

            task("algo-first-unique-char", "Первый уникальный символ", "Строки", "easy",
                "int firstUniqChar(String s)", "firstUniqChar", List.of("String"),
                "Верните индекс первого символа, который встречается в строке ровно один раз. "
                    + "Если такого нет — верните -1. Строка состоит из строчных латинских букв. "
                    + "Посчитайте частоты в int[26].")
                .starterCode(starter("", "int firstUniqChar(String s)", "-1"))
                .solution(solution("", """
                    public static int firstUniqChar(String s) {
                        if (s == null || s.isEmpty()) {
                            return -1;
                        }
                        int[] counts = new int[26];
                        for (int i = 0; i < s.length(); i++) {
                            counts[s.charAt(i) - 'a']++;
                        }
                        for (int i = 0; i < s.length(); i++) {
                            if (counts[s.charAt(i) - 'a'] == 1) {
                                return i;
                            }
                        }
                        return -1;
                    }
                    """))
                .tests(List.of(
                    test("leetcode", "0", "\"leetcode\""),
                    test("loveleetcode", "2", "\"loveleetcode\""),
                    test("все повторяются", "-1", "\"aabb\""),
                    test("один символ", "0", "\"z\"")))
                .build(),

            task("algo-count-words", "Количество слов", "Строки", "easy",
                "int countWords(String s)", "countWords", List.of("String"),
                "Посчитайте слова в строке. Слова разделены произвольным количеством пробелов, "
                    + "начальные и конечные пробелы игнорируются.")
                .starterCode(starter("", "int countWords(String s)", "0"))
                .solution(solution("", """
                    public static int countWords(String s) {
                        String trimmed = s.trim();
                        if (trimmed.isEmpty()) {
                            return 0;
                        }
                        return trimmed.split("\\\\s+").length;
                    }
                    """))
                .tests(List.of(
                    test("два слова", "2", "\"hello world\""),
                    test("лишние пробелы", "3", "\"  one   two three  \""),
                    test("пустая", "0", "\"\""),
                    test("одно слово", "1", "\"single\"")))
                .build(),

            task("algo-capitalize-words", "Заглавные буквы в словах", "Строки", "easy",
                "String capitalizeWords(String s)", "capitalizeWords", List.of("String"),
                "Сделайте первую букву каждого слова заглавной, остальные — строчными. "
                    + "Слова разделены пробелами, лишние пробелы схлопните в один.")
                .starterCode(starter("", "String capitalizeWords(String s)", "\"\""))
                .solution(solution("", """
                    public static String capitalizeWords(String s) {
                        String trimmed = s.trim();
                        if (trimmed.isEmpty()) {
                            return "";
                        }
                        String[] words = trimmed.split("\\\\s+");
                        StringBuilder builder = new StringBuilder();
                        for (int i = 0; i < words.length; i++) {
                            if (i > 0) {
                                builder.append(' ');
                            }
                            String word = words[i].toLowerCase();
                            builder.append(Character.toUpperCase(word.charAt(0)));
                            builder.append(word.substring(1));
                        }
                        return builder.toString();
                    }
                    """))
                .tests(List.of(
                    test("два слова", "Hello World", "\"hello world\""),
                    test("верхний регистр", "Java Programming", "\"JAVA programming\""),
                    test("пустая", "", "\"\""),
                    test("лишние пробелы", "Test Case", "\"  test  case \"")))
                .build(),

            task("algo-hamming-weight", "Вес Хэмминга", "Алгоритмы", "easy",
                "int hammingWeight(int n)", "hammingWeight", List.of("int"),
                "Посчитайте количество единичных битов в двоичном представлении беззнакового числа. "
                    + "Сдвигайте число без сохранения знака через >>>.")
                .starterCode(starter("", "int hammingWeight(int n)", "0"))
                .solution(solution("", """
                    public static int hammingWeight(int n) {
                        int count = 0;
                        while (n != 0) {
                            count += n & 1;
                            n >>>= 1;
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("одиннадцать", "3", "11"),
                    test("степень двойки", "1", "128"),
                    test("ноль", "0", "0"),
                    test("пятнадцать", "4", "15")))
                .build(),

            task("algo-running-sum", "Нарастающая сумма", "Алгоритмы", "easy",
                "int[] runningSum(int[] nums)", "runningSum", List.of("int[]"),
                "Верните массив, где result[i] — сумма элементов nums от 0 до i включительно.")
                .starterCode(starter("", "int[] runningSum(int[] nums)", "new int[0]"))
                .solution(solution("", """
                    public static int[] runningSum(int[] nums) {
                        int[] result = new int[nums.length];
                        int sum = 0;
                        for (int i = 0; i < nums.length; i++) {
                            sum += nums[i];
                            result[i] = sum;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("1..4", "[1, 3, 6, 10]", "[1, 2, 3, 4]"),
                    test("с отрицательными", "[1, -1, 2, 0]", "[1, -2, 3, -2]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("algo-pivot-index", "Индекс равновесия", "Алгоритмы", "easy",
                "int pivotIndex(int[] nums)", "pivotIndex", List.of("int[]"),
                "Верните самый левый индекс, где сумма слева равна сумме справа. Если такого нет — -1.")
                .starterCode(starter("", "int pivotIndex(int[] nums)", "-1"))
                .solution(solution("", """
                    public static int pivotIndex(int[] nums) {
                        int total = 0;
                        for (int num : nums) {
                            total += num;
                        }
                        int left = 0;
                        for (int i = 0; i < nums.length; i++) {
                            if (left == total - left - nums[i]) {
                                return i;
                            }
                            left += nums[i];
                        }
                        return -1;
                    }
                    """))
                .tests(List.of(
                    test("центр", "3", "[1, 7, 3, 6, 5, 6]"),
                    test("левый край", "0", "[2, 1, -1]"),
                    test("нет", "-1", "[1, 2, 3]"),
                    test("один", "0", "[5]")))
                .build(),

            task("algo-count-occurrences", "Сколько раз встречается", "Алгоритмы", "easy",
                "int countOccurrences(int[] nums, int target)", "countOccurrences", List.of("int[]", "int"),
                "Посчитайте, сколько раз target встречается в массиве.")
                .starterCode(starter("", "int countOccurrences(int[] nums, int target)", "0"))
                .solution(solution("", """
                    public static int countOccurrences(int[] nums, int target) {
                        int count = 0;
                        for (int num : nums) {
                            if (num == target) {
                                count++;
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("два раза", "2", "[1, 2, 1, 3]", "1"),
                    test("нет", "0", "[1, 2, 3]", "9"),
                    test("все", "3", "[4, 4, 4]", "4"),
                    test("пустой", "0", "[]", "1")))
                .build(),

            task("algo-sum-even", "Сумма чётных", "Алгоритмы", "easy",
                "int sumEven(int[] nums)", "sumEven", List.of("int[]"),
                "Просуммируйте чётные элементы массива. Пустой массив даёт 0.")
                .starterCode(starter("", "int sumEven(int[] nums)", "0"))
                .solution(solution("", """
                    public static int sumEven(int[] nums) {
                        int sum = 0;
                        for (int num : nums) {
                            if (num % 2 == 0) {
                                sum += num;
                            }
                        }
                        return sum;
                    }
                    """))
                .tests(List.of(
                    test("1..4", "6", "[1, 2, 3, 4]"),
                    test("отрицательное", "-2", "[-2, 3]"),
                    test("нет", "0", "[1, 3, 5]"),
                    test("пустой", "0", "[]")))
                .build(),

            task("algo-sum-odd", "Сумма нечётных", "Алгоритмы", "easy",
                "int sumOdd(int[] nums)", "sumOdd", List.of("int[]"),
                "Просуммируйте нечётные элементы массива. Пустой массив даёт 0.")
                .starterCode(starter("", "int sumOdd(int[] nums)", "0"))
                .solution(solution("", """
                    public static int sumOdd(int[] nums) {
                        int sum = 0;
                        for (int num : nums) {
                            if (num % 2 != 0) {
                                sum += num;
                            }
                        }
                        return sum;
                    }
                    """))
                .tests(List.of(
                    test("1..4", "4", "[1, 2, 3, 4]"),
                    test("отрицательное", "-2", "[-2, 3, -5]"),
                    test("нет", "0", "[2, 4]"),
                    test("пустой", "0", "[]")))
                .build(),

            task("algo-range", "Размах массива", "Алгоритмы", "easy",
                "int range(int[] nums)", "range", List.of("int[]"),
                "Верните разницу между максимумом и минимумом. Для пустого массива верните 0.")
                .starterCode(starter("", "int range(int[] nums)", "0"))
                .solution(solution("", """
                    public static int range(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int min = nums[0];
                        int max = nums[0];
                        for (int num : nums) {
                            min = Math.min(min, num);
                            max = Math.max(max, num);
                        }
                        return max - min;
                    }
                    """))
                .tests(List.of(
                    test("обычный", "8", "[3, 7, 2, 9, 1]"),
                    test("отрицательные", "7", "[-5, -2, -9]"),
                    test("одинаковые", "0", "[4, 4, 4]"),
                    test("пустой", "0", "[]")))
                .build(),

            task("algo-contains-nearby-duplicate", "Близкие дубликаты", "Алгоритмы", "easy",
                "boolean containsNearbyDuplicate(int[] nums, int k)", "containsNearbyDuplicate",
                List.of("int[]", "int"),
                "Верните true, если существуют индексы i и j с одинаковыми nums[i] == nums[j] и "
                    + "|i - j| <= k (k >= 0). Пустой массив даёт false.")
                .starterCode(starter("import java.util.HashSet;\nimport java.util.Set;",
                    "boolean containsNearbyDuplicate(int[] nums, int k)", "false"))
                .solution(solution("import java.util.HashSet;\nimport java.util.Set;", """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        Set<Integer> window = new HashSet<>();
                        for (int i = 0; i < nums.length; i++) {
                            if (i > k) {
                                window.remove(nums[i - k - 1]);
                            }
                            if (!window.add(nums[i])) {
                                return true;
                            }
                        }
                        return false;
                    }
                    """))
                .tests(List.of(
                    test("рядом", "true", "[1, 2, 3, 1]", "3"),
                    test("далеко", "false", "[1, 2, 3, 1]", "2"),
                    test("нулевое окно", "false", "[1, 1, 1, 1]", "0"),
                    test("нет", "false", "[1, 2, 3]", "2")))
                .build(),

            task("algo-three-consecutive-odds", "Три нечётных подряд", "Алгоритмы", "easy",
                "boolean threeConsecutiveOdds(int[] nums)", "threeConsecutiveOdds", List.of("int[]"),
                "Верните true, если в массиве есть три подряд идущих нечётных числа.")
                .starterCode(starter("", "boolean threeConsecutiveOdds(int[] nums)", "false"))
                .solution(solution("", """
                    public static boolean threeConsecutiveOdds(int[] nums) {
                        int streak = 0;
                        for (int num : nums) {
                            streak = num % 2 != 0 ? streak + 1 : 0;
                            if (streak == 3) {
                                return true;
                            }
                        }
                        return false;
                    }
                    """))
                .tests(List.of(
                    test("есть", "true", "[2, 6, 1, 3, 5]"),
                    test("нет", "false", "[1, 2, 3, 4, 7]"),
                    test("ровно три", "true", "[1, 3, 5]"),
                    test("пустой", "false", "[]")))
                .build(),

            task("algo-replace-elements", "Заменить на максимум справа", "Алгоритмы", "easy",
                "int[] replaceElements(int[] nums)", "replaceElements", List.of("int[]"),
                "Замените каждый элемент максимальным значением справа от него. Последний элемент станет -1.")
                .starterCode(starter("", "int[] replaceElements(int[] nums)", "new int[0]"))
                .solution(solution("", """
                    public static int[] replaceElements(int[] nums) {
                        if (nums.length == 0) {
                            return new int[0];
                        }
                        int[] result = new int[nums.length];
                        result[nums.length - 1] = -1;
                        int maxRight = nums[nums.length - 1];
                        for (int i = nums.length - 2; i >= 0; i--) {
                            result[i] = maxRight;
                            maxRight = Math.max(maxRight, nums[i]);
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("обычный", "[18, 6, 6, 6, 1, -1]", "[17, 18, 5, 4, 6, 1]"),
                    test("один", "[-1]", "[5]"),
                    test("отрицательные", "[-2, -1]", "[-5, -2]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("algo-remove-duplicates-sorted", "Убрать дубликаты", "Алгоритмы", "easy",
                "int[] removeDuplicatesSorted(int[] nums)", "removeDuplicatesSorted", List.of("int[]"),
                "Верните новый массив без дубликатов из отсортированного массива.")
                .starterCode(starter("", "int[] removeDuplicatesSorted(int[] nums)", "new int[0]"))
                .solution(solution("", """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums.length == 0) {
                            return new int[0];
                        }
                        int unique = 1;
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] != nums[unique - 1]) {
                                nums[unique++] = nums[i];
                            }
                        }
                        int[] result = new int[unique];
                        System.arraycopy(nums, 0, result, 0, unique);
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("дубли", "[1, 2, 3]", "[1, 1, 2, 2, 3]"),
                    test("все равны", "[7]", "[7, 7, 7]"),
                    test("без дублей", "[1, 2, 3]", "[1, 2, 3]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("algo-count-positives", "Количество положительных", "Алгоритмы", "easy",
                "int countPositives(int[] nums)", "countPositives", List.of("int[]"),
                "Посчитайте элементы больше нуля.")
                .starterCode(starter("", "int countPositives(int[] nums)", "0"))
                .solution(solution("", """
                    public static int countPositives(int[] nums) {
                        int count = 0;
                        for (int num : nums) {
                            if (num > 0) {
                                count++;
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("микс", "2", "[1, -2, 3, 0]"),
                    test("нет", "0", "[-1, 0]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("algo-count-negatives", "Количество отрицательных", "Алгоритмы", "easy",
                "int countNegatives(int[] nums)", "countNegatives", List.of("int[]"),
                "Посчитайте элементы меньше нуля.")
                .starterCode(starter("", "int countNegatives(int[] nums)", "0"))
                .solution(solution("", """
                    public static int countNegatives(int[] nums) {
                        int count = 0;
                        for (int num : nums) {
                            if (num < 0) {
                                count++;
                            }
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("два", "2", "[-1, 2, -3, 0]"),
                    test("нет", "0", "[1, 0]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("algo-sum-positives", "Сумма положительных", "Алгоритмы", "easy",
                "int sumPositives(int[] nums)", "sumPositives", List.of("int[]"),
                "Просуммируйте только положительные элементы.")
                .starterCode(starter("", "int sumPositives(int[] nums)", "0"))
                .solution(solution("", """
                    public static int sumPositives(int[] nums) {
                        if (nums == null) {
                            return 0;
                        }
                        int sum = 0;
                        for (int num : nums) {
                            if (num > 0) {
                                sum += num;
                            }
                        }
                        return sum;
                    }
                    """))
                .tests(List.of(
                    test("микс", "4", "[1, -2, 3, 0]"),
                    test("нет", "0", "[-1, 0]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("algo-first-negative-index", "Индекс первого отрицательного", "Алгоритмы", "easy",
                "int firstNegativeIndex(int[] nums)", "firstNegativeIndex", List.of("int[]"),
                "Верните индекс первого отрицательного элемента или -1.")
                .starterCode(starter("", "int firstNegativeIndex(int[] nums)", "-1"))
                .solution(solution("", """
                    public static int firstNegativeIndex(int[] nums) {
                        if (nums == null) {
                            return -1;
                        }
                        for (int i = 0; i < nums.length; i++) {
                            if (nums[i] < 0) {
                                return i;
                            }
                        }
                        return -1;
                    }
                    """))
                .tests(List.of(
                    test("второй", "1", "[3, -1, -2]"),
                    test("нет", "-1", "[1, 2]"),
                    test("пусто", "-1", "[]")))
                .build(),

            task("algo-min-index", "Индекс минимума", "Алгоритмы", "easy",
                "int indexOfMin(int[] nums)", "indexOfMin", List.of("int[]"),
                "Верните индекс минимального элемента; если минимумов несколько — самый первый "
                    + "(наименьший индекс). Для пустого массива верните -1.")
                .starterCode(starter("", "int indexOfMin(int[] nums)", "-1"))
                .solution(solution("", """
                    public static int indexOfMin(int[] nums) {
                        if (nums.length == 0) {
                            return -1;
                        }
                        int best = 0;
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] < nums[best]) {
                                best = i;
                            }
                        }
                        return best;
                    }
                    """))
                .tests(List.of(
                    test("минимум в середине", "2", "[4, 3, 1, 2]"),
                    test("первый", "0", "[-5, 2]"),
                    test("пусто", "-1", "[]")))
                .build(),

            task("algo-product", "Произведение массива", "Алгоритмы", "easy",
                "int product(int[] nums)", "product", List.of("int[]"),
                "Верните произведение всех элементов. Для пустого массива верните 1.")
                .starterCode(starter("", "int product(int[] nums)", "1"))
                .solution(solution("", """
                    public static int product(int[] nums) {
                        if (nums == null) {
                            return 1;
                        }
                        int result = 1;
                        for (int num : nums) {
                            result *= num;
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("1..4", "24", "[1, 2, 3, 4]"),
                    test("с нулём", "0", "[2, 0, 5]"),
                    test("пусто", "1", "[]")))
                .build(),

            task("algo-is-sorted", "Отсортирован ли массив", "Алгоритмы", "easy",
                "boolean isSorted(int[] nums)", "isSorted", List.of("int[]"),
                "Проверьте, что массив отсортирован по неубыванию. "
                    + "Пустой массив считается отсортированным.")
                .starterCode(starter("", "boolean isSorted(int[] nums)", "false"))
                .solution(solution("", """
                    public static boolean isSorted(int[] nums) {
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] < nums[i - 1]) {
                                return false;
                            }
                        }
                        return true;
                    }
                    """))
                .tests(List.of(
                    test("отсортирован", "true", "[1, 2, 2, 3]"),
                    test("нет", "false", "[1, 3, 2]"),
                    test("пусто", "true", "[]")))
                .build(),

            task("algo-average-positive", "Среднее положительных", "Алгоритмы", "easy",
                "double averagePositive(int[] nums)", "averagePositive", List.of("int[]"),
                "Посчитайте среднее только положительных элементов. Если их нет — верните 0.0.")
                .starterCode(starter("", "double averagePositive(int[] nums)", "0.0"))
                .solution(solution("", """
                    public static double averagePositive(int[] nums) {
                        double sum = 0.0;
                        int count = 0;
                        for (int num : nums) {
                            if (num > 0) {
                                sum += num;
                                count++;
                            }
                        }
                        return count == 0 ? 0.0 : sum / count;
                    }
                    """))
                .tests(List.of(
                    test("1 и 3", "2.0", "[1, -2, 3]"),
                    test("нет", "0.0", "[-1, 0]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("algo-count-digits", "Количество цифр", "Алгоритмы", "easy",
                "int countDigits(int n)", "countDigits", List.of("int"),
                "Посчитайте количество цифр в числе: знак минус цифрой не считается, поэтому для "
                    + "отрицательных считайте цифры модуля; для нуля верните 1. Вход — любое значение int, "
                    + "включая Integer.MIN_VALUE.")
                .starterCode(starter("", "int countDigits(int n)", "1"))
                .solution(solution("", """
                    public static int countDigits(int n) {
                        long value = Math.abs((long) n);
                        if (value == 0) {
                            return 1;
                        }
                        int count = 0;
                        while (value > 0) {
                            count++;
                            value /= 10;
                        }
                        return count;
                    }
                    """))
                .tests(List.of(
                    test("12345", "5", "12345"),
                    test("отрицательное", "3", "-100"),
                    test("ноль", "1", "0"),
                    test("одна цифра", "1", "7"),
                    test("MIN_VALUE", "10", "-2147483648")))
                .build(),

            task("algo-count-even", "Количество чётных", "Алгоритмы", "easy",
                "int countEvenNumbers(int[] nums)", "countEvenNumbers", List.of("int[]"),
                "Посчитайте количество чётных элементов массива.")
                .starterCode(starter("", "int countEvenNumbers(int[] nums)", "0"))
                .solution(solution("", """
                    public static int countEvenNumbers(int[] nums) {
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
                    test("1..4", "2", "[1, 2, 3, 4]"),
                    test("нет", "0", "[1, 3, 5]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("algo-ast-eval", "AST: вычисление префиксного выражения", "Алгоритмы", "easy",
                "int evalPrefix(String expression)", "evalPrefix", List.of("String"),
                "Строка задаёт арифметическое выражение в префиксной записи — линейное представление "
                    + "абстрактного синтаксического дерева. Токены разделены пробелами, операторы: +, -, *, /. "
                    + "Вычислите выражение рекурсивным обходом этого неявного AST. Пустая строка даёт 0, "
                    + "деление целочисленное.")
                .starterCode(starter("", "int evalPrefix(String expression)", "0"))
                .solution(solution("", """
                    public static int evalPrefix(String expression) {
                        if (expression == null) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        if (trimmed.isEmpty()) {
                            return 0;
                        }
                        String[] tokens = trimmed.split("\\\\s+");
                        return eval(tokens, new int[]{0});
                    }

                    private static int eval(String[] tokens, int[] index) {
                        String token = tokens[index[0]++];
                        switch (token) {
                            case "+":
                                return eval(tokens, index) + eval(tokens, index);
                            case "-":
                                return eval(tokens, index) - eval(tokens, index);
                            case "*":
                                return eval(tokens, index) * eval(tokens, index);
                            case "/":
                                return eval(tokens, index) / eval(tokens, index);
                            default:
                                return Integer.parseInt(token);
                        }
                    }
                    """))
                .tests(List.of(
                    test("сложение и умножение", "14", "\"+ 2 * 3 4\""),
                    test("вложенное умножение", "9", "\"* + 1 2 3\""),
                    test("лист дерева", "42", "\"42\""),
                    test("вычитание и деление", "8", "\"- 10 / 4 2\"")))
                .build());
    }

    // ============================ СТРИМЫ ============================

    private static List<TaskDef> streams() {
        return List.of(
            task("stream-uppercase", "Верхний регистр", "Стримы", "easy",
                "List<String> toUpperCase(List<String> words)", "toUpperCase", List.of("List<String>"),
                "Приведите каждую строку к верхнему регистру через map и соберите список.")
                .starterCode(starter("import java.util.List;",
                    "List<String> toUpperCase(List<String> words)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> toUpperCase(List<String> words) {
                        return words.stream()
                            .map(String::toUpperCase)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два слова", "[AB, CD]", "[\"ab\", \"Cd\"]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-lengths", "Длины строк", "Стримы", "easy",
                "List<Integer> lengths(List<String> words)", "lengths", List.of("List<String>"),
                "Замените каждую строку её длиной. Используйте map, а не цикл.")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> lengths(List<String> words)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> lengths(List<String> words) {
                        return words.stream()
                            .map(String::length)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три слова", "[1, 2, 3]", "[\"a\", \"bb\", \"ccc\"]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-sort-names", "Сортировка имён", "Стримы", "easy",
                "List<String> sortNames(List<String> names)", "sortNames", List.of("List<String>"),
                "Отсортируйте имена по алфавиту в естественном порядке.")
                .starterCode(starter("import java.util.List;",
                    "List<String> sortNames(List<String> names)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> sortNames(List<String> names) {
                        return names.stream()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три имени", "[alice, bob, charlie]", "[\"bob\", \"alice\", \"charlie\"]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-positive-only", "Только положительные", "Стримы", "easy",
                "List<Integer> positives(List<Integer> numbers)", "positives", List.of("List<Integer>"),
                "Оставьте только числа больше нуля, сохранив порядок.")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> positives(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> positives(List<Integer> numbers) {
                        return numbers.stream()
                            .filter(n -> n > 0)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("микс", "[5, 8]", "[5, -3, 0, 8]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-distinct", "Уникальные значения", "Стримы", "easy",
                "List<Integer> distinctValues(List<Integer> numbers)", "distinctValues", List.of("List<Integer>"),
                "Уберите повторяющиеся числа, сохранив порядок первого появления.")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> distinctValues(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> distinctValues(List<Integer> numbers) {
                        return numbers.stream()
                            .distinct()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("повторы", "[1, 2, 3]", "[1, 2, 1, 3, 2]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-count-long", "Количество длинных слов", "Стримы", "easy",
                "long countLongWords(List<String> words, int minLength)", "countLongWords",
                List.of("List<String>", "int"),
                "Посчитайте слова, длина которых не меньше minLength. Используйте filter и count.")
                .starterCode(starter("import java.util.List;",
                    "long countLongWords(List<String> words, int minLength)", "0"))
                .solution(solution("import java.util.List;", """
                    public static long countLongWords(List<String> words, int minLength) {
                        return words.stream()
                            .filter(word -> word.length() >= minLength)
                            .count();
                    }
                    """))
                .tests(List.of(
                    test("минимум три", "2", "[\"a\", \"bb\", \"ccc\", \"dddd\"]", "3"),
                    test("пустой", "0", "[]", "1")))
                .build(),

            task("stream-max-value", "Максимум через Optional", "Стримы", "easy",
                "Optional<Integer> maxValue(List<Integer> numbers)", "maxValue", List.of("List<Integer>"),
                "Найдите максимум через max. Пустой список должен вернуть Optional.empty().")
                .starterCode(starter("import java.util.List;\nimport java.util.Optional;",
                    "Optional<Integer> maxValue(List<Integer> numbers)", "Optional.empty()"))
                .solution(solution("import java.util.List;\nimport java.util.Optional;", """
                    public static Optional<Integer> maxValue(List<Integer> numbers) {
                        if (numbers == null) {
                            return Optional.empty();
                        }
                        return numbers.stream()
                            .max(Integer::compareTo);
                    }
                    """))
                .tests(List.of(
                    test("обычный", "9", "[3, 9, 2]"),
                    test("пустой", "null", "[]")))
                .build(),

            task("stream-min-value", "Минимум через Optional", "Стримы", "easy",
                "Optional<Integer> minValue(List<Integer> numbers)", "minValue", List.of("List<Integer>"),
                "Найдите минимум через min. Пустой список должен вернуть Optional.empty().")
                .starterCode(starter("import java.util.List;\nimport java.util.Optional;",
                    "Optional<Integer> minValue(List<Integer> numbers)", "Optional.empty()"))
                .solution(solution("import java.util.List;\nimport java.util.Optional;", """
                    public static Optional<Integer> minValue(List<Integer> numbers) {
                        if (numbers == null) {
                            return Optional.empty();
                        }
                        return numbers.stream()
                            .min(Integer::compareTo);
                    }
                    """))
                .tests(List.of(
                    test("обычный", "2", "[3, 9, 2]"),
                    test("пустой", "null", "[]")))
                .build(),

            task("stream-average", "Среднее через stream", "Стримы", "easy",
                "double averageValue(List<Integer> numbers)", "averageValue", List.of("List<Integer>"),
                "Посчитайте среднее через mapToInt(...).average(). "
                    + "Для пустого списка верните 0.0 через orElse.")
                .starterCode(starter("import java.util.List;",
                    "double averageValue(List<Integer> numbers)", "0.0"))
                .solution(solution("import java.util.List;", """
                    public static double averageValue(List<Integer> numbers) {
                        if (numbers == null) {
                            return 0.0;
                        }
                        return numbers.stream()
                            .mapToInt(Integer::intValue)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("1..4", "2.5", "[1, 2, 3, 4]"),
                    test("пустой", "0.0", "[]"),
                    test("равные", "5.0", "[5, 5]")))
                .build(),

            task("stream-join-words", "Склейка через запятую", "Стримы", "easy",
                "String joinWords(List<String> words)", "joinWords", List.of("List<String>"),
                "Склейте слова через запятую и пробел с помощью Collectors.joining(\", \").")
                .starterCode(starter("import java.util.List;\nimport java.util.stream.Collectors;",
                    "String joinWords(List<String> words)", "\"\""))
                .solution(solution("import java.util.List;\nimport java.util.stream.Collectors;", """
                    public static String joinWords(List<String> words) {
                        return words.stream()
                            .collect(Collectors.joining(", "));
                    }
                    """))
                .tests(List.of(
                    test("три слова", "a, b, c", "[\"a\", \"b\", \"c\"]"),
                    test("пустой", "", "[]")))
                .build(),

            task("stream-any-negative", "Есть ли отрицательное", "Стримы", "easy",
                "boolean hasNegative(List<Integer> numbers)", "hasNegative", List.of("List<Integer>"),
                "Верните true, если хотя бы одно число отрицательное. Используйте anyMatch.")
                .starterCode(starter("import java.util.List;",
                    "boolean hasNegative(List<Integer> numbers)", "false"))
                .solution(solution("import java.util.List;", """
                    public static boolean hasNegative(List<Integer> numbers) {
                        if (numbers == null) {
                            return false;
                        }
                        return numbers.stream()
                            .anyMatch(n -> n < 0);
                    }
                    """))
                .tests(List.of(
                    test("есть", "true", "[-1, 2]"),
                    test("нет", "false", "[1, 2]"),
                    test("пустой", "false", "[]")))
                .build(),

            task("stream-all-positive", "Все ли положительные", "Стримы", "easy",
                "boolean allPositiveStream(List<Integer> numbers)", "allPositiveStream", List.of("List<Integer>"),
                "Верните true, если все элементы больше нуля. Для пустого списка — true.")
                .starterCode(starter("import java.util.List;",
                    "boolean allPositiveStream(List<Integer> numbers)", "false"))
                .solution(solution("import java.util.List;", """
                    public static boolean allPositiveStream(List<Integer> numbers) {
                        if (numbers == null) {
                            return false;
                        }
                        return numbers.stream()
                            .allMatch(n -> n > 0);
                    }
                    """))
                .tests(List.of(
                    test("все", "true", "[1, 2]"),
                    test("одно нет", "false", "[1, -2]"),
                    test("пустой", "true", "[]")))
                .build(),

            task("stream-none-empty", "Нет пустых строк", "Стримы", "easy",
                "boolean noneEmpty(List<String> words)", "noneEmpty", List.of("List<String>"),
                "Верните true, если среди строк нет пустых. Используйте noneMatch.")
                .starterCode(starter("import java.util.List;",
                    "boolean noneEmpty(List<String> words)", "false"))
                .solution(solution("import java.util.List;", """
                    public static boolean noneEmpty(List<String> words) {
                        return words.stream()
                            .noneMatch(String::isEmpty);
                    }
                    """))
                .tests(List.of(
                    test("есть пустая", "false", "[\"a\", \"\"]"),
                    test("все непустые", "true", "[\"a\", \"b\"]"),
                    test("пустой", "true", "[]")))
                .build(),

            task("stream-first-even", "Первое чётное", "Стримы", "easy",
                "Optional<Integer> firstEven(List<Integer> numbers)", "firstEven", List.of("List<Integer>"),
                "Верните первое чётное число в порядке списка или Optional.empty().")
                .starterCode(starter("import java.util.List;\nimport java.util.Optional;",
                    "Optional<Integer> firstEven(List<Integer> numbers)", "Optional.empty()"))
                .solution(solution("import java.util.List;\nimport java.util.Optional;", """
                    public static Optional<Integer> firstEven(List<Integer> numbers) {
                        return numbers.stream()
                            .filter(n -> n % 2 == 0)
                            .findFirst();
                    }
                    """))
                .tests(List.of(
                    test("есть чётное", "4", "[1, 3, 4, 6]"),
                    test("нет", "null", "[1, 3]"),
                    test("пустой", "null", "[]")))
                .build(),

            task("stream-drop-first", "Пропустить первый", "Стримы", "easy",
                "List<Integer> dropFirst(List<Integer> numbers)", "dropFirst", List.of("List<Integer>"),
                "Верните все элементы, кроме первого, через skip(1).")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> dropFirst(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> dropFirst(List<Integer> numbers) {
                        return numbers.stream()
                            .skip(1)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три элемента", "[2, 3]", "[1, 2, 3]"),
                    test("пустой", "[]", "[]"),
                    test("один", "[]", "[1]")))
                .build(),

            task("stream-first-three", "Первые три", "Стримы", "easy",
                "List<Integer> firstThree(List<Integer> numbers)", "firstThree", List.of("List<Integer>"),
                "Верните не более трёх первых элементов через limit(3).")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> firstThree(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> firstThree(List<Integer> numbers) {
                        return numbers.stream()
                            .limit(3)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("пять", "[1, 2, 3]", "[1, 2, 3, 4, 5]"),
                    test("два", "[1, 2]", "[1, 2]")))
                .build(),

            task("stream-take-while-positive", "Положительный префикс", "Стримы", "easy",
                "List<Integer> takeWhilePositive(List<Integer> numbers)", "takeWhilePositive",
                List.of("List<Integer>"),
                "Берите элементы, пока они положительные. На первом неположительном остановитесь.")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> takeWhilePositive(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> takeWhilePositive(List<Integer> numbers) {
                        return numbers.stream()
                            .takeWhile(n -> n > 0)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("обрыв", "[1, 2]", "[1, 2, -1, 3]"),
                    test("нет положительных", "[]", "[-1, 2]")))
                .build(),

            task("stream-drop-while-negative", "Пропустить отрицательный префикс", "Стримы", "easy",
                "List<Integer> dropWhileNegative(List<Integer> numbers)", "dropWhileNegative",
                List.of("List<Integer>"),
                "Пропускайте элементы, пока они отрицательные, затем верните остаток.")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> dropWhileNegative(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> dropWhileNegative(List<Integer> numbers) {
                        return numbers.stream()
                            .dropWhile(n -> n < 0)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два отрицательных", "[3, 4]", "[-1, -2, 3, 4]"),
                    test("без отрицательных", "[1, 2]", "[1, 2]")))
                .build(),

            task("stream-reverse-list", "Разворот списка", "Стримы", "easy",
                "List<Integer> reverseList(List<Integer> numbers)", "reverseList", List.of("List<Integer>"),
                "Разверните список, используя IntStream.range и обратный индекс. "
                    + "Не меняйте исходный список.")
                .starterCode(starter("import java.util.List;\nimport java.util.stream.IntStream;",
                    "List<Integer> reverseList(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.List;\nimport java.util.stream.IntStream;", """
                    public static List<Integer> reverseList(List<Integer> numbers) {
                        return IntStream.range(0, numbers.size())
                            .mapToObj(i -> numbers.get(numbers.size() - 1 - i))
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три", "[3, 2, 1]", "[1, 2, 3]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-characters", "Символы строки", "Стримы", "easy",
                "List<String> characters(String s)", "characters", List.of("String"),
                "Превратите строку в список односимвольных строк через s.chars(). "
                    + "Приведите int-код обратно к char.")
                .starterCode(starter("import java.util.List;",
                    "List<String> characters(String s)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> characters(String s) {
                        return s.chars()
                            .mapToObj(c -> String.valueOf((char) c))
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("abc", "[a, b, c]", "\"abc\""),
                    test("пустая", "[]", "\"\"")))
                .build(),

            task("stream-word-count", "Частоты слов", "Стримы", "easy",
                "Map<String, Long> countWords(List<String> words)", "countWords", List.of("List<String>"),
                "Посчитайте частоты слов через groupingBy(..., counting()). "
                    + "Верните TreeMap, чтобы ключи шли по алфавиту.")
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<String, Long> countWords(List<String> words)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countWords(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        return words.stream()
                            .collect(Collectors.groupingBy(
                                word -> word,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("a и b", "{a=2, b=1}", "[\"a\", \"b\", \"a\"]"),
                    test("пустой", "{}", "[]")))
                .build(),

            task("stream-group-by-length", "Группировка по длине", "Стримы", "easy",
                "Map<Integer, List<String>> groupByLength(List<String> words)", "groupByLength",
                List.of("List<String>"),
                "Сгруппируйте слова по длине в исходном порядке внутри групп. "
                    + "Ключи должны идти по возрастанию, поэтому используйте TreeMap в groupingBy.")
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<Integer, List<String>> groupByLength(List<String> words)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<Integer, List<String>> groupByLength(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        return words.stream()
                            .collect(Collectors.groupingBy(
                                String::length,
                                TreeMap::new,
                                Collectors.toList()));
                    }
                    """))
                .tests(List.of(
                    test("длины", "{1=[a, b], 2=[cc]}", "[\"a\", \"b\", \"cc\"]"),
                    test("пустой", "{}", "[]")))
                .build(),

            task("stream-longest-word", "Самое длинное слово", "Стримы", "easy",
                "Optional<String> longestWord(List<String> words)", "longestWord", List.of("List<String>"),
                "Найдите самое длинное слово через max(Comparator.comparingInt(String::length)). "
                    + "Для пустого списка верните Optional.empty(); при равной длине — первое слово.")
                .starterCode(starter("import java.util.Comparator;\nimport java.util.List;\nimport java.util.Optional;",
                    "Optional<String> longestWord(List<String> words)", "Optional.empty()"))
                .solution(solution("import java.util.Comparator;\nimport java.util.List;\n"
                    + "import java.util.Optional;", """
                    public static Optional<String> longestWord(List<String> words) {
                        if (words == null) {
                            return Optional.empty();
                        }
                        return words.stream()
                            .max(Comparator.comparingInt(String::length));
                    }
                    """))
                .tests(List.of(
                    test("среднее", "bbb", "[\"a\", \"bbb\", \"cc\"]"),
                    test("пустой", "null", "[]")))
                .build(),

            task("stream-containing", "Слова с подстрокой", "Стримы", "easy",
                "List<String> containing(List<String> words, String part)", "containing",
                List.of("List<String>", "String"),
                "Оставьте слова, содержащие part, сохранив порядок. Используйте filter и contains.")
                .starterCode(starter("import java.util.List;",
                    "List<String> containing(List<String> words, String part)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> containing(List<String> words, String part) {
                        return words.stream()
                            .filter(word -> word.contains(part))
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("ap", "[apple, grape]", "[\"apple\", \"banana\", \"grape\"]", "\"ap\""),
                    test("пустой", "[]", "[]", "\"a\"")))
                .build(),

            task("stream-unique-tags", "Уникальные теги", "Стримы", "easy",
                "List<String> uniqueTags(List<List<String>> lists)", "uniqueTags", List.of("List<List<String>>"),
                "Соберите теги из списка списков: обрежьте пробелы по краям каждого тега (trim), "
                    + "приведите к нижнему регистру, уберите повторы и отсортируйте по алфавиту.")
                .starterCode(starter("import java.util.List;",
                    "List<String> uniqueTags(List<List<String>> lists)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<String> uniqueTags(List<List<String>> lists) {
                        return lists.stream()
                            .flatMap(List::stream)
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два списка", "[a, b, java]",
                        "[[\"Java\", \" a \"], [\"b\", \"java\"]]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-join-numbers", "Склейка чисел", "Стримы", "easy",
                "String joinNumbers(List<Integer> numbers)", "joinNumbers", List.of("List<Integer>"),
                "Склейте числа через дефис: map в String, затем Collectors.joining(\"-\").")
                .starterCode(starter("import java.util.List;\nimport java.util.stream.Collectors;",
                    "String joinNumbers(List<Integer> numbers)", "\"\""))
                .solution(solution("import java.util.List;\nimport java.util.stream.Collectors;", """
                    public static String joinNumbers(List<Integer> numbers) {
                        return numbers.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining("-"));
                    }
                    """))
                .tests(List.of(
                    test("три", "1-2-3", "[1, 2, 3]"),
                    test("пустой", "", "[]")))
                .build(),

            task("stream-partition-even", "Разбиение на чётные и нечётные", "Стримы", "easy",
                "Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers)", "partitionEven",
                List.of("List<Integer>"),
                "Разбейте числа на чётные (true) и нечётные (false) через partitioningBy. "
                    + "Верните TreeMap, чтобы false шёл раньше true. Пустая группа всё равно "
                    + "остаётся ключом со списком [].")
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers) {
                        Map<Boolean, List<Integer>> parts = numbers.stream()
                            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
                        return new TreeMap<>(parts);
                    }
                    """))
                .tests(List.of(
                    test("микс", "{false=[1, 3], true=[2, 4]}", "[1, 2, 3, 4]"),
                    test("пустой", "{false=[], true=[]}", "[]")))
                .build(),

            task("stream-sum-by-parity", "Сумма по чётности", "Стримы", "easy",
                "Map<String, Integer> sumByParity(List<Integer> numbers)", "sumByParity",
                List.of("List<Integer>"),
                "Сгруппируйте числа по ключам even и odd и просуммируйте каждую группу через summingInt. "
                    + "Верните TreeMap, чтобы ключи шли по алфавиту (even раньше odd). Если чисел какой-то "
                    + "чётности нет, соответствующего ключа в результате нет.")
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<String, Integer> sumByParity(List<Integer> numbers)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Integer> sumByParity(List<Integer> numbers) {
                        return numbers.stream()
                            .collect(Collectors.groupingBy(
                                n -> n % 2 == 0 ? "even" : "odd",
                                TreeMap::new,
                                Collectors.summingInt(Integer::intValue)));
                    }
                    """))
                .tests(List.of(
                    test("1..4", "{even=6, odd=4}", "[1, 2, 3, 4]"),
                    test("пустой", "{}", "[]")))
                .build(),

            task("stream-count-by-first-letter", "Счёт по первой букве", "Стримы", "easy",
                "Map<String, Long> countByFirstLetter(List<String> words)", "countByFirstLetter",
                List.of("List<String>"),
                "Посчитайте, сколько слов начинается на каждую букву. "
                    + "Пустые строки игнорируйте, ключи сортируйте через TreeMap.")
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "Map<String, Long> countByFirstLetter(List<String> words)", "Map.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countByFirstLetter(List<String> words) {
                        return words.stream()
                            .filter(word -> !word.isEmpty())
                            .collect(Collectors.groupingBy(
                                word -> word.substring(0, 1),
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("a и b", "{a=2, b=1}", "[\"apple\", \"avocado\", \"banana\"]"),
                    test("с пустой", "{x=1}", "[\"x\", \"\"]")))
                .build(),

            task("stream-sort-desc", "Сортировка по убыванию", "Стримы", "easy",
                "List<Integer> sortDesc(List<Integer> numbers)", "sortDesc", List.of("List<Integer>"),
                "Отсортируйте числа по убыванию через Comparator.reverseOrder().")
                .starterCode(starter("import java.util.Comparator;\nimport java.util.List;",
                    "List<Integer> sortDesc(List<Integer> numbers)", "List.of()"))
                .solution(solution("import java.util.Comparator;\nimport java.util.List;", """
                    public static List<Integer> sortDesc(List<Integer> numbers) {
                        return numbers.stream()
                            .sorted(Comparator.reverseOrder())
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три", "[3, 2, 1]", "[3, 1, 2]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-without-nulls", "Без null", "Стримы", "easy",
                "List<String> withoutNulls(List<String> values)", "withoutNulls", List.of("List<String>"),
                "Уберите null из списка через filter(Objects::nonNull).")
                .starterCode(starter("import java.util.List;\nimport java.util.Objects;",
                    "List<String> withoutNulls(List<String> values)", "List.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Objects;", """
                    public static List<String> withoutNulls(List<String> values) {
                        if (values == null) {
                            return List.of();
                        }
                        return values.stream()
                            .filter(Objects::nonNull)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("с null", "[a, b]", "[\"a\", null, \"b\"]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stream-average-length", "Средняя длина слова", "Стримы", "easy",
                "double averageLength(List<String> words)", "averageLength", List.of("List<String>"),
                "Посчитайте среднюю длину слов через mapToInt(String::length).average(). "
                    + "Для пустого списка верните 0.0.")
                .starterCode(starter("import java.util.List;",
                    "double averageLength(List<String> words)", "0.0"))
                .solution(solution("import java.util.List;", """
                    public static double averageLength(List<String> words) {
                        if (words == null) {
                            return 0.0;
                        }
                        return words.stream()
                            .mapToInt(String::length)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("a и bbb", "2.0", "[\"a\", \"bbb\"]"),
                    test("пустой", "0.0", "[]")))
                .build(),

            task("stream-top-k-words", "Топ-k слов по частоте", "Стримы", "easy",
                "List<String> topKWords(List<String> words, int k)", "topKWords",
                List.of("List<String>", "int"),
                "Верните k самых частых слов. При равной частоте слова должны идти по алфавиту.")
                .starterCode(starter("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;",
                    "List<String> topKWords(List<String> words, int k)", "List.of()"))
                .solution(solution("import java.util.List;\nimport java.util.Map;\n"
                    + "import java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static List<String> topKWords(List<String> words, int k) {
                        Map<String, Long> counts = words.stream()
                            .collect(Collectors.groupingBy(
                                word -> word,
                                TreeMap::new,
                                Collectors.counting()));
                        return counts.entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(k)
                            .map(Map.Entry::getKey)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два самых частых", "[a, b]", "[\"a\", \"b\", \"a\", \"c\", \"b\", \"a\"]", "2"),
                    test("по алфавиту", "[x, y]", "[\"x\", \"y\", \"z\"]", "2")))
                .build(),

            task("stream-flat-numbers", "Выравнивание чисел", "Стримы", "easy",
                "List<Integer> flattenNumbers(List<List<Integer>> lists)", "flattenNumbers",
                List.of("List<List<Integer>>"),
                "Слейте список списков чисел в один плоский список через flatMap.")
                .starterCode(starter("import java.util.List;",
                    "List<Integer> flattenNumbers(List<List<Integer>> lists)", "List.of()"))
                .solution(solution("import java.util.List;", """
                    public static List<Integer> flattenNumbers(List<List<Integer>> lists) {
                        if (lists == null) {
                            return List.of();
                        }
                        return lists.stream()
                            .flatMap(List::stream)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("три группы", "[1, 2, 3, 4]", "[[1, 2], [3], [4]]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("stream-count-starting-with", "Слова на префикс", "Стримы", "easy",
                "long countStartingWith(List<String> words, String prefix)", "countStartingWith",
                List.of("List<String>", "String"),
                "Посчитайте слова, начинающиеся с prefix, через filter и count.")
                .starterCode(starter("import java.util.List;",
                    "long countStartingWith(List<String> words, String prefix)", "0"))
                .solution(solution("import java.util.List;", """
                    public static long countStartingWith(List<String> words, String prefix) {
                        return words.stream()
                            .filter(word -> word.startsWith(prefix))
                            .count();
                    }
                    """))
                .tests(List.of(
                    test("на a", "2", "[\"apple\", \"avocado\", \"banana\"]", "\"a\""),
                    test("нет", "0", "[\"apple\"]", "\"z\"")))
                .build(),

            task("stream-all-longer-than", "Все слова длиннее", "Стримы", "easy",
                "boolean allLongerThan(List<String> words, int minLength)", "allLongerThan",
                List.of("List<String>", "int"),
                "Верните true, если все слова длиннее minLength (строго). "
                    + "Пустой список считается подходящим.")
                .starterCode(starter("import java.util.List;",
                    "boolean allLongerThan(List<String> words, int minLength)", "false"))
                .solution(solution("import java.util.List;", """
                    public static boolean allLongerThan(List<String> words, int minLength) {
                        return words.stream()
                            .allMatch(word -> word.length() > minLength);
                    }
                    """))
                .tests(List.of(
                    test("все длиннее", "true", "[\"abc\", \"de\"]", "1"),
                    test("одно короткое", "false", "[\"a\"]", "1"),
                    test("пустой", "true", "[]", "5")))
                .build());
    }

    // ============================ ДЕРЕВЬЯ ============================

    private static List<TaskDef> trees() {
        return List.of(
            task("tree-sum-values", "Сумма значений дерева", "Деревья", "easy",
                "int sumValues(TreeNode root)", "sumValues", List.of("TreeNode"),
                "Верните сумму всех значений узлов дерева. Пустое дерево даёт 0.")
                .starterCode(treeStarter("", "int sumValues(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumValues(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return root.val + sumValues(root.left) + sumValues(root.right);
                    }
                    """))
                .tests(List.of(
                    test("три узла", "6", "[1, 2, 3]"),
                    test("неполное", "10", "[5, 2, 3]"),
                    test("пусто", "0", "null"),
                    test("одна ветка", "3", "[1, null, 2]")))
                .build(),

            task("tree-sum-even", "Сумма чётных узлов", "Деревья", "easy",
                "int sumEven(TreeNode root)", "sumEven", List.of("TreeNode"),
                "Просуммируйте значения только чётных узлов.")
                .starterCode(treeStarter("", "int sumEven(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumEven(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val % 2 == 0 ? root.val : 0;
                        return contribution + sumEven(root.left) + sumEven(root.right);
                    }
                    """))
                .tests(List.of(
                    test("все чётные", "12", "[2, 4, 6]"),
                    test("все нечётные", "0", "[1, 3, 5]"),
                    test("микс", "28", "[10, 8, 4, null, 6]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-sum-odd", "Сумма нечётных узлов", "Деревья", "easy",
                "int sumOdd(TreeNode root)", "sumOdd", List.of("TreeNode"),
                "Просуммируйте значения только нечётных узлов.")
                .starterCode(treeStarter("", "int sumOdd(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumOdd(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val % 2 != 0 ? root.val : 0;
                        return contribution + sumOdd(root.left) + sumOdd(root.right);
                    }
                    """))
                .tests(List.of(
                    test("все нечётные", "9", "[1, 3, 5]"),
                    test("все чётные", "0", "[2, 4]"),
                    test("микс", "8", "[5, 2, 3]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-max-value", "Максимум дерева", "Деревья", "easy",
                "int maxValue(TreeNode root)", "maxValue", List.of("TreeNode"),
                "Найдите максимальное значение в дереве. Пустое дерево даёт 0.")
                .starterCode(treeStarter("", "int maxValue(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int maxValue(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return maxNode(root);
                    }

                    private static int maxNode(TreeNode node) {
                        if (node == null) {
                            return Integer.MIN_VALUE;
                        }
                        return Math.max(node.val, Math.max(maxNode(node.left), maxNode(node.right)));
                    }
                    """))
                .tests(List.of(
                    test("обычное", "8", "[5, 2, 8]"),
                    test("отрицательные", "-2", "[-5, -2, -9]"),
                    test("один", "7", "[7]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-min-value", "Минимум дерева", "Деревья", "easy",
                "int minValue(TreeNode root)", "minValue", List.of("TreeNode"),
                "Найдите минимальное значение в дереве. Пустое дерево даёт 0.")
                .starterCode(treeStarter("", "int minValue(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int minValue(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return minNode(root);
                    }

                    private static int minNode(TreeNode node) {
                        if (node == null) {
                            return Integer.MAX_VALUE;
                        }
                        return Math.min(node.val, Math.min(minNode(node.left), minNode(node.right)));
                    }
                    """))
                .tests(List.of(
                    test("обычное", "2", "[5, 2, 8]"),
                    test("отрицательные", "-9", "[-5, -2, -9]"),
                    test("один", "7", "[7]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-sum-leaves", "Сумма листьев", "Деревья", "easy",
                "int sumLeaves(TreeNode root)", "sumLeaves", List.of("TreeNode"),
                "Просуммируйте значения листьев — узлов без детей.")
                .starterCode(treeStarter("", "int sumLeaves(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumLeaves(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        if (root.left == null && root.right == null) {
                            return root.val;
                        }
                        return sumLeaves(root.left) + sumLeaves(root.right);
                    }
                    """))
                .tests(List.of(
                    test("три листа", "12", "[1, 2, 3, 4, 5]"),
                    test("один корень", "1", "[1]"),
                    test("ветка", "3", "[1, 2, null, 3]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-max-leaf", "Максимальный лист", "Деревья", "easy",
                "int maxLeaf(TreeNode root)", "maxLeaf", List.of("TreeNode"),
                "Найдите максимальное значение среди листьев. Значение может быть отрицательным; "
                    + "пустое дерево даёт 0.")
                .starterCode(treeStarter("", "int maxLeaf(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int maxLeaf(TreeNode root) {
                        return root == null ? 0 : maxLeafNode(root, Integer.MIN_VALUE);
                    }

                    private static int maxLeafNode(TreeNode node, int best) {
                        if (node == null) {
                            return best;
                        }
                        if (node.left == null && node.right == null) {
                            return Math.max(best, node.val);
                        }
                        return Math.max(maxLeafNode(node.left, best), maxLeafNode(node.right, best));
                    }
                    """))
                .tests(List.of(
                    test("обычное", "5", "[1, 2, 3, 4, 5]"),
                    test("BST", "15", "[10, 5, 20, null, null, 15, 7]"),
                    test("один", "1", "[1]"),
                    test("отрицательные", "-2", "[-5, -2, -9]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-min-leaf", "Минимальный лист", "Деревья", "easy",
                "int minLeaf(TreeNode root)", "minLeaf", List.of("TreeNode"),
                "Найдите минимальное значение среди листьев. Пустое дерево даёт 0.")
                .starterCode(treeStarter("", "int minLeaf(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int minLeaf(TreeNode root) {
                        return root == null ? 0 : minLeafNode(root, Integer.MAX_VALUE);
                    }

                    private static int minLeafNode(TreeNode node, int best) {
                        if (node == null) {
                            return best;
                        }
                        if (node.left == null && node.right == null) {
                            return Math.min(best, node.val);
                        }
                        return Math.min(minLeafNode(node.left, best), minLeafNode(node.right, best));
                    }
                    """))
                .tests(List.of(
                    test("обычное", "3", "[1, 2, 3, 4, 5]"),
                    test("BST", "5", "[10, 5, 20, null, null, 15, 7]"),
                    test("один", "5", "[5]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-positive", "Положительные узлы", "Деревья", "easy",
                "int countPositive(TreeNode root)", "countPositive", List.of("TreeNode"),
                "Посчитайте узлы со значением больше нуля.")
                .starterCode(treeStarter("", "int countPositive(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countPositive(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val > 0 ? 1 : 0;
                        return contribution + countPositive(root.left) + countPositive(root.right);
                    }
                    """))
                .tests(List.of(
                    test("микс", "3", "[1, -2, 3, null, 4]"),
                    test("все отрицательные", "0", "[-1, -2]"),
                    test("ноль не считается", "1", "[0, 1]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-negative", "Отрицательные узлы", "Деревья", "easy",
                "int countNegative(TreeNode root)", "countNegative", List.of("TreeNode"),
                "Посчитайте узлы со значением меньше нуля.")
                .starterCode(treeStarter("", "int countNegative(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countNegative(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val < 0 ? 1 : 0;
                        return contribution + countNegative(root.left) + countNegative(root.right);
                    }
                    """))
                .tests(List.of(
                    test("два", "2", "[1, -2, 3, -4]"),
                    test("нет", "0", "[1, 2]"),
                    test("один", "1", "[-5]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-greater", "Узлы больше порога", "Деревья", "easy",
                "int countGreater(TreeNode root, int target)", "countGreater", List.of("TreeNode", "int"),
                "Посчитайте узлы со значением строго больше target.")
                .starterCode(treeStarter("", "int countGreater(TreeNode root, int target)", "0"))
                .solution(treeSolution("", """
                    public static int countGreater(TreeNode root, int target) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val > target ? 1 : 0;
                        return contribution + countGreater(root.left, target) + countGreater(root.right, target);
                    }
                    """))
                .tests(List.of(
                    test("BST", "3", "[5, 3, 8, 2, 4, 7, 9]", "5"),
                    test("нет", "0", "[1, 2, 3]", "3"),
                    test("один", "1", "[10]", "9"),
                    test("пусто", "0", "null", "0")))
                .build(),

            task("tree-count-value", "Сколько раз встречается", "Деревья", "easy",
                "int countValue(TreeNode root, int target)", "countValue", List.of("TreeNode", "int"),
                "Посчитайте, сколько узлов имеют значение target.")
                .starterCode(treeStarter("", "int countValue(TreeNode root, int target)", "0"))
                .solution(treeSolution("", """
                    public static int countValue(TreeNode root, int target) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val == target ? 1 : 0;
                        return contribution + countValue(root.left, target) + countValue(root.right, target);
                    }
                    """))
                .tests(List.of(
                    test("три единицы", "3", "[1, 2, 1, 1]", "1"),
                    test("все пятёрки", "3", "[5, 5, 5]", "5"),
                    test("нет", "0", "[1, 2, 3]", "4"),
                    test("пусто", "0", "null", "1")))
                .build(),

            task("tree-has-even", "Есть ли чётный узел", "Деревья", "easy",
                "boolean hasEven(TreeNode root)", "hasEven", List.of("TreeNode"),
                "Верните true, если в дереве есть хотя бы один чётный узел.")
                .starterCode(treeStarter("", "boolean hasEven(TreeNode root)", "false"))
                .solution(treeSolution("", """
                    public static boolean hasEven(TreeNode root) {
                        if (root == null) {
                            return false;
                        }
                        return root.val % 2 == 0 || hasEven(root.left) || hasEven(root.right);
                    }
                    """))
                .tests(List.of(
                    test("нет", "false", "[1, 3, 5]"),
                    test("есть", "true", "[1, 4, 5]"),
                    test("корень", "true", "[2]"),
                    test("пусто", "false", "null")))
                .build(),

            task("tree-has-odd", "Есть ли нечётный узел", "Деревья", "easy",
                "boolean hasOdd(TreeNode root)", "hasOdd", List.of("TreeNode"),
                "Верните true, если в дереве есть хотя бы один нечётный узел.")
                .starterCode(treeStarter("", "boolean hasOdd(TreeNode root)", "false"))
                .solution(treeSolution("", """
                    public static boolean hasOdd(TreeNode root) {
                        if (root == null) {
                            return false;
                        }
                        return root.val % 2 != 0 || hasOdd(root.left) || hasOdd(root.right);
                    }
                    """))
                .tests(List.of(
                    test("нет", "false", "[2, 4]"),
                    test("есть", "true", "[2, 3]"),
                    test("корень", "true", "[1]"),
                    test("пусто", "false", "null")))
                .build(),

            task("tree-all-even", "Все узлы чётные", "Деревья", "easy",
                "boolean allEven(TreeNode root)", "allEven", List.of("TreeNode"),
                "Проверьте, что все значения узлов чётные. Пустое дерево считается подходящим.")
                .starterCode(treeStarter("", "boolean allEven(TreeNode root)", "false"))
                .solution(treeSolution("", """
                    public static boolean allEven(TreeNode root) {
                        if (root == null) {
                            return true;
                        }
                        return root.val % 2 == 0 && allEven(root.left) && allEven(root.right);
                    }
                    """))
                .tests(List.of(
                    test("все", "true", "[2, 4, 6]"),
                    test("одно нечётное", "false", "[2, 3]"),
                    test("пусто", "true", "null"),
                    test("ноль чётный", "true", "[0]")))
                .build(),

            task("tree-count-full", "Узлы с двумя детьми", "Деревья", "easy",
                "int countFullNodes(TreeNode root)", "countFullNodes", List.of("TreeNode"),
                "Посчитайте узлы, у которых есть и левый, и правый ребёнок.")
                .starterCode(treeStarter("", "int countFullNodes(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countFullNodes(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.left != null && root.right != null ? 1 : 0;
                        return contribution + countFullNodes(root.left) + countFullNodes(root.right);
                    }
                    """))
                .tests(List.of(
                    test("корень и второй узел", "2", "[1, 2, 3, 4, 5]"),
                    test("полное", "3", "[1, 2, 3, 4, 5, 6, 7]"),
                    test("один", "0", "[1]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-single-child", "Узлы с одним ребёнком", "Деревья", "easy",
                "int countSingleChild(TreeNode root)", "countSingleChild", List.of("TreeNode"),
                "Посчитайте узлы ровно с одним ребёнком: либо только левым, либо только правым.")
                .starterCode(treeStarter("", "int countSingleChild(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countSingleChild(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        boolean single = (root.left == null) != (root.right == null);
                        int contribution = single ? 1 : 0;
                        return contribution + countSingleChild(root.left) + countSingleChild(root.right);
                    }
                    """))
                .tests(List.of(
                    test("ветка", "2", "[1, 2, null, 3]"),
                    test("полное", "0", "[1, 2, 3]"),
                    test("один ребёнок", "1", "[1, 2, null]"),
                    test("один", "0", "[1]")))
                .build(),

            task("tree-count-left-children", "Количество левых детей", "Деревья", "easy",
                "int countLeftChildren(TreeNode root)", "countLeftChildren", List.of("TreeNode"),
                "Посчитайте количество непустых левых ссылок во всём дереве.")
                .starterCode(treeStarter("", "int countLeftChildren(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countLeftChildren(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.left != null ? 1 : 0;
                        return contribution + countLeftChildren(root.left) + countLeftChildren(root.right);
                    }
                    """))
                .tests(List.of(
                    test("два", "2", "[1, 2, 3, 4, 5]"),
                    test("только правые", "0", "[1, null, 2]"),
                    test("корень", "1", "[1, 2, 3]"),
                    test("один", "0", "[1]")))
                .build(),

            task("tree-count-right-children", "Количество правых детей", "Деревья", "easy",
                "int countRightChildren(TreeNode root)", "countRightChildren", List.of("TreeNode"),
                "Посчитайте количество непустых правых ссылок во всём дереве.")
                .starterCode(treeStarter("", "int countRightChildren(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countRightChildren(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.right != null ? 1 : 0;
                        return contribution + countRightChildren(root.left) + countRightChildren(root.right);
                    }
                    """))
                .tests(List.of(
                    test("два", "2", "[1, 2, 3, 4, 5]"),
                    test("только левые", "0", "[1, 2, null, 3]"),
                    test("корень", "1", "[1, 2, 3]"),
                    test("один", "0", "[1]")))
                .build(),

            task("tree-sum-left-leaves", "Сумма левых листьев", "Деревья", "easy",
                "int sumLeftLeaves(TreeNode root)", "sumLeftLeaves", List.of("TreeNode"),
                "Просуммируйте значения листьев, которые являются левыми детьми.")
                .starterCode(treeStarter("", "int sumLeftLeaves(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumLeftLeaves(TreeNode root) {
                        return collectLeftLeaves(root, false);
                    }

                    private static int collectLeftLeaves(TreeNode node, boolean isLeft) {
                        if (node == null) {
                            return 0;
                        }
                        if (node.left == null && node.right == null) {
                            return isLeft ? node.val : 0;
                        }
                        return collectLeftLeaves(node.left, true) + collectLeftLeaves(node.right, false);
                    }
                    """))
                .tests(List.of(
                    test("BST", "24", "[3, 9, 20, null, null, 15, 7]"),
                    test("один левый лист", "4", "[1, 2, 3, 4, 5]"),
                    test("корень", "0", "[1]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-even-leaves", "Чётные листья", "Деревья", "easy",
                "int countEvenLeaves(TreeNode root)", "countEvenLeaves", List.of("TreeNode"),
                "Посчитайте листья с чётным значением.")
                .starterCode(treeStarter("", "int countEvenLeaves(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countEvenLeaves(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        if (root.left == null && root.right == null) {
                            return root.val % 2 == 0 ? 1 : 0;
                        }
                        return countEvenLeaves(root.left) + countEvenLeaves(root.right);
                    }
                    """))
                .tests(List.of(
                    test("все чётные", "2", "[2, 4, 6]"),
                    test("один чётный лист", "1", "[1, 2, 3]"),
                    test("все нечётные", "0", "[1, 3, 5]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-odd-leaves", "Нечётные листья", "Деревья", "easy",
                "int countOddLeaves(TreeNode root)", "countOddLeaves", List.of("TreeNode"),
                "Посчитайте листья с нечётным значением.")
                .starterCode(treeStarter("", "int countOddLeaves(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countOddLeaves(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        if (root.left == null && root.right == null) {
                            return root.val % 2 != 0 ? 1 : 0;
                        }
                        return countOddLeaves(root.left) + countOddLeaves(root.right);
                    }
                    """))
                .tests(List.of(
                    test("все нечётные", "2", "[1, 3, 5]"),
                    test("все чётные", "0", "[2, 4]"),
                    test("один нечётный лист", "1", "[1, 2, 3]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-preorder", "Pre-order обход", "Деревья", "easy",
                "List<Integer> preorder(TreeNode root)", "preorder", List.of("TreeNode"),
                "Верните значения в порядке pre-order: корень, левое поддерево, правое поддерево.")
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<Integer> preorder(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static List<Integer> preorder(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        collect(root, result);
                        return result;
                    }

                    private static void collect(TreeNode node, List<Integer> result) {
                        if (node == null) {
                            return;
                        }
                        result.add(node.val);
                        collect(node.left, result);
                        collect(node.right, result);
                    }
                    """))
                .tests(List.of(
                    test("три", "[1, 2, 3]", "[1, 2, 3]"),
                    test("полное", "[1, 2, 4, 5, 3]", "[1, 2, 3, 4, 5]"),
                    test("пусто", "[]", "null"),
                    test("одна ветка", "[1, 2]", "[1, null, 2]")))
                .build(),

            task("tree-postorder", "Post-order обход", "Деревья", "easy",
                "List<Integer> postorder(TreeNode root)", "postorder", List.of("TreeNode"),
                "Верните значения в порядке post-order: левое поддерево, правое поддерево, корень.")
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.List;",
                    "List<Integer> postorder(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.List;", """
                    public static List<Integer> postorder(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        collect(root, result);
                        return result;
                    }

                    private static void collect(TreeNode node, List<Integer> result) {
                        if (node == null) {
                            return;
                        }
                        collect(node.left, result);
                        collect(node.right, result);
                        result.add(node.val);
                    }
                    """))
                .tests(List.of(
                    test("три", "[2, 3, 1]", "[1, 2, 3]"),
                    test("полное", "[4, 5, 2, 3, 1]", "[1, 2, 3, 4, 5]"),
                    test("пусто", "[]", "null"),
                    test("одна ветка", "[2, 1]", "[1, null, 2]")))
                .build(),

            task("tree-level-flat", "Обход по уровням в список", "Деревья", "easy",
                "List<Integer> levelOrderFlat(TreeNode root)", "levelOrderFlat", List.of("TreeNode"),
                "Верните все значения в порядке BFS: уровень за уровнем, слева направо.")
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.LinkedList;\n"
                    + "import java.util.List;\nimport java.util.Queue;",
                    "List<Integer> levelOrderFlat(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.LinkedList;\n"
                    + "import java.util.List;\nimport java.util.Queue;", """
                    public static List<Integer> levelOrderFlat(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            TreeNode node = queue.poll();
                            result.add(node.val);
                            if (node.left != null) {
                                queue.add(node.left);
                            }
                            if (node.right != null) {
                                queue.add(node.right);
                            }
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("полное", "[1, 2, 3, 4, 5]", "[1, 2, 3, 4, 5]"),
                    test("BST", "[3, 9, 20, 15, 7]", "[3, 9, 20, null, null, 15, 7]"),
                    test("пусто", "[]", "null"),
                    test("один", "[1]", "[1]")))
                .build(),

            task("tree-sum-level", "Сумма на уровне", "Деревья", "easy",
                "int sumLevel(TreeNode root, int level)", "sumLevel", List.of("TreeNode", "int"),
                "Просуммируйте значения узлов на заданном уровне. Корень — уровень 0.")
                .starterCode(treeStarter("", "int sumLevel(TreeNode root, int level)", "0"))
                .solution(treeSolution("", """
                    public static int sumLevel(TreeNode root, int level) {
                        if (root == null) {
                            return 0;
                        }
                        if (level == 0) {
                            return root.val;
                        }
                        return sumLevel(root.left, level - 1) + sumLevel(root.right, level - 1);
                    }
                    """))
                .tests(List.of(
                    test("первый уровень", "5", "[1, 2, 3, 4, 5]", "1"),
                    test("второй уровень", "9", "[1, 2, 3, 4, 5]", "2"),
                    test("корень", "1", "[1, 2, 3, 4, 5]", "0"),
                    test("вне дерева", "0", "[1, 2, 3, 4, 5]", "5")))
                .build(),

            task("tree-count-level", "Количество узлов на уровне", "Деревья", "easy",
                "int countAtLevel(TreeNode root, int level)", "countAtLevel", List.of("TreeNode", "int"),
                "Посчитайте количество узлов на заданном уровне. Корень — уровень 0.")
                .starterCode(treeStarter("", "int countAtLevel(TreeNode root, int level)", "0"))
                .solution(treeSolution("", """
                    public static int countAtLevel(TreeNode root, int level) {
                        if (root == null) {
                            return 0;
                        }
                        if (level == 0) {
                            return 1;
                        }
                        return countAtLevel(root.left, level - 1) + countAtLevel(root.right, level - 1);
                    }
                    """))
                .tests(List.of(
                    test("первый уровень", "2", "[1, 2, 3, 4, 5]", "1"),
                    test("второй уровень", "2", "[1, 2, 3, 4, 5]", "2"),
                    test("корень", "1", "[1, 2, 3, 4, 5]", "0"),
                    test("вне дерева", "0", "[1, 2, 3, 4, 5]", "5")))
                .build(),

            task("tree-depth-of-value", "Глубина значения", "Деревья", "easy",
                "int depthOfValue(TreeNode root, int target)", "depthOfValue", List.of("TreeNode", "int"),
                "Верните глубину узла с значением target, где корень имеет глубину 0. "
                    + "Значения узлов уникальны. Если target нет — верните -1.")
                .starterCode(treeStarter("", "int depthOfValue(TreeNode root, int target)", "-1"))
                .solution(treeSolution("", """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        if (node == null) {
                            return -1;
                        }
                        if (node.val == target) {
                            return depth;
                        }
                        int left = find(node.left, target, depth + 1);
                        if (left != -1) {
                            return left;
                        }
                        return find(node.right, target, depth + 1);
                    }
                    """))
                .tests(List.of(
                    test("глубокий лист", "2", "[3, 9, 20, null, null, 15, 7]", "15"),
                    test("корень", "0", "[3, 9, 20, null, null, 15, 7]", "3"),
                    test("нет значения", "-1", "[3, 9, 20, null, null, 15, 7]", "99"),
                    test("пусто", "-1", "null", "1")))
                .build(),

            task("tree-search-bst", "Поиск в BST", "Деревья", "easy",
                "int searchBst(TreeNode root, int target)", "searchBst", List.of("TreeNode", "int"),
                "Найдите значение target в бинарном дереве поиска за O(h). "
                    + "Верните значение или -1, если его нет.")
                .starterCode(treeStarter("", "int searchBst(TreeNode root, int target)", "-1"))
                .solution(treeSolution("", """
                    public static int searchBst(TreeNode root, int target) {
                        TreeNode node = root;
                        while (node != null) {
                            if (node.val == target) {
                                return node.val;
                            }
                            node = target < node.val ? node.left : node.right;
                        }
                        return -1;
                    }
                    """))
                .tests(List.of(
                    test("есть", "2", "[4, 2, 7, 1, 3]", "2"),
                    test("нет", "-1", "[4, 2, 7]", "5"),
                    test("корень", "1", "[1]", "1"),
                    test("пусто", "-1", "null", "3")))
                .build(),

            task("tree-min-bst", "Минимум в BST", "Деревья", "easy",
                "int minBst(TreeNode root)", "minBst", List.of("TreeNode"),
                "В BST минимум находится в самом левом узле. Дойдите до него без полного обхода. "
                    + "Для пустого дерева верните 0.")
                .starterCode(treeStarter("", "int minBst(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int minBst(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        TreeNode node = root;
                        while (node.left != null) {
                            node = node.left;
                        }
                        return node.val;
                    }
                    """))
                .tests(List.of(
                    test("BST", "1", "[4, 2, 7, 1, 3]"),
                    test("левая ветка", "3", "[5, 3, 8]"),
                    test("один", "7", "[7]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-max-bst", "Максимум в BST", "Деревья", "easy",
                "int maxBst(TreeNode root)", "maxBst", List.of("TreeNode"),
                "В BST максимум находится в самом правом узле. Дойдите до него без полного обхода. "
                    + "Для пустого дерева верните 0.")
                .starterCode(treeStarter("", "int maxBst(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int maxBst(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        TreeNode node = root;
                        while (node.right != null) {
                            node = node.right;
                        }
                        return node.val;
                    }
                    """))
                .tests(List.of(
                    test("BST", "7", "[4, 2, 7, 1, 3]"),
                    test("правая ветка", "8", "[5, 3, 8]"),
                    test("один", "7", "[7]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-invert-level", "Инверсия дерева по уровням", "Деревья", "easy",
                "List<Integer> invertLevelOrder(TreeNode root)", "invertLevelOrder", List.of("TreeNode"),
                "Зеркально отразите дерево (поменяйте левого и правого ребёнка у каждого узла) "
                    + "и верните BFS-обход результата.")
                .starterCode(treeStarter("import java.util.ArrayList;\nimport java.util.LinkedList;\n"
                    + "import java.util.List;\nimport java.util.Queue;",
                    "List<Integer> invertLevelOrder(TreeNode root)", "List.of()"))
                .solution(treeSolution("import java.util.ArrayList;\nimport java.util.LinkedList;\n"
                    + "import java.util.List;\nimport java.util.Queue;", """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        invert(root);
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            TreeNode node = queue.poll();
                            result.add(node.val);
                            if (node.left != null) {
                                queue.add(node.left);
                            }
                            if (node.right != null) {
                                queue.add(node.right);
                            }
                        }
                        return result;
                    }

                    private static void invert(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        invert(node.left);
                        invert(node.right);
                    }
                    """))
                .tests(List.of(
                    test("три", "[1, 3, 2]", "[1, 2, 3]"),
                    test("полное", "[1, 3, 2, 5, 4]", "[1, 2, 3, 4, 5]"),
                    test("пусто", "[]", "null"),
                    test("одна ветка", "[1, 2]", "[1, null, 2]")))
                .build(),

            task("tree-same-structure", "Одинаковая структура", "Деревья", "easy",
                "boolean sameStructure(TreeNode first, TreeNode second)", "sameStructure",
                List.of("TreeNode", "TreeNode"),
                "Проверьте, совпадает ли структура двух деревьев. Значения сравнивать не нужно: "
                    + "важно только, где есть дети, а где нет.")
                .starterCode(treeStarter("", "boolean sameStructure(TreeNode first, TreeNode second)", "false"))
                .solution(treeSolution("", """
                    public static boolean sameStructure(TreeNode first, TreeNode second) {
                        if (first == null && second == null) {
                            return true;
                        }
                        if (first == null || second == null) {
                            return false;
                        }
                        return sameStructure(first.left, second.left)
                            && sameStructure(first.right, second.right);
                    }
                    """))
                .tests(List.of(
                    test("значения разные, структура одна", "true", "[1, 2, 3]", "[9, 8, 7]"),
                    test("разная структура", "false", "[1, 2, 3]", "[1, 2, null]"),
                    test("оба пусты", "true", "null", "null"),
                    test("одно пустое", "false", "[1]", "null")))
                .build(),

            task("tree-sum-even-levels", "Сумма чётных уровней", "Деревья", "easy",
                "int sumEvenLevels(TreeNode root)", "sumEvenLevels", List.of("TreeNode"),
                "Просуммируйте значения узлов на чётных уровнях. Корень — уровень 0 (чётный).")
                .starterCode(treeStarter("", "int sumEvenLevels(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumEvenLevels(TreeNode root) {
                        return sum(root, 0);
                    }

                    private static int sum(TreeNode node, int level) {
                        if (node == null) {
                            return 0;
                        }
                        int contribution = level % 2 == 0 ? node.val : 0;
                        return contribution + sum(node.left, level + 1) + sum(node.right, level + 1);
                    }
                    """))
                .tests(List.of(
                    test("полное", "10", "[1, 2, 3, 4, 5]"),
                    test("три", "1", "[1, 2, 3]"),
                    test("ветка", "1", "[1, null, 2]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-sum-odd-levels", "Сумма нечётных уровней", "Деревья", "easy",
                "int sumOddLevels(TreeNode root)", "sumOddLevels", List.of("TreeNode"),
                "Просуммируйте значения узлов на нечётных уровнях. Корень — уровень 0.")
                .starterCode(treeStarter("", "int sumOddLevels(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int sumOddLevels(TreeNode root) {
                        return sum(root, 0);
                    }

                    private static int sum(TreeNode node, int level) {
                        if (node == null) {
                            return 0;
                        }
                        int contribution = level % 2 != 0 ? node.val : 0;
                        return contribution + sum(node.left, level + 1) + sum(node.right, level + 1);
                    }
                    """))
                .tests(List.of(
                    test("полное", "5", "[1, 2, 3, 4, 5]"),
                    test("три", "5", "[1, 2, 3]"),
                    test("ветка", "2", "[1, null, 2]"),
                    test("пусто", "0", "null")))
                .build(),

            task("tree-count-greater-root", "Узлы больше корня", "Деревья", "easy",
                "int countGreaterThanRoot(TreeNode root)", "countGreaterThanRoot", List.of("TreeNode"),
                "Посчитайте узлы, значение которых строго больше значения корня.")
                .starterCode(treeStarter("", "int countGreaterThanRoot(TreeNode root)", "0"))
                .solution(treeSolution("", """
                    public static int countGreaterThanRoot(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return count(root, root.val);
                    }

                    private static int count(TreeNode node, int rootValue) {
                        if (node == null) {
                            return 0;
                        }
                        int contribution = node.val > rootValue ? 1 : 0;
                        return contribution + count(node.left, rootValue) + count(node.right, rootValue);
                    }
                    """))
                .tests(List.of(
                    test("BST", "3", "[5, 3, 8, 2, 4, 7, 9]"),
                    test("возрастающая ветка", "2", "[1, 2, 3]"),
                    test("корень", "0", "[10]"),
                    test("пусто", "0", "null")))
                .build());
    }
}
