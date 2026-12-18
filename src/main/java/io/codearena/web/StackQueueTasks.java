package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * Задачи на стек, очередь, монотонный стек и Deque.
 * Категория вынесена отдельно, потому что эти структуры дают узнаваемые
 * шаблоны, которые часто встречаются на собеседованиях.
 */
final class StackQueueTasks {

    private StackQueueTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(
            task("stack-next-greater", "Следующий больший элемент", "easy",
                "int[] nextGreater(int[] nums)", "nextGreater", List.of("int[]"),
                "Для каждого элемента верните ближайший элемент правее, который строго больше него. "
                    + "Если такого нет — -1; для null или пустого массива верните пустой массив.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "int[] nextGreater(int[] nums)", "new int[0]"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static int[] nextGreater(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        int[] result = new int[nums.length];
                        for (int i = 0; i < result.length; i++) {
                            result[i] = -1;
                        }
                        Deque<Integer> stack = new ArrayDeque<>();
                        for (int i = 0; i < nums.length; i++) {
                            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                                result[stack.pop()] = nums[i];
                            }
                            stack.push(i);
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("микс", "[4, 2, 4, -1, -1]", "[2, 1, 2, 4, 3]"),
                    test("возрастающий", "[2, 3, 4, -1]", "[1, 2, 3, 4]"),
                    test("убывающий", "[-1, -1, -1]", "[5, 4, 3]"),
                    test("пустой", "[]", "[]")))
                .build(),

            task("stack-daily-temperatures", "Ждать более тёплый день", "easy",
                "int[] dailyTemperatures(int[] temperatures)", "dailyTemperatures", List.of("int[]"),
                "Для каждого дня верните, через сколько дней будет температура строго выше текущей. "
                    + "Если теплее не будет — 0; для пустого массива верните пустой массив.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "int[] dailyTemperatures(int[] temperatures)", "new int[0]"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static int[] dailyTemperatures(int[] temperatures) {
                        int[] result = new int[temperatures.length];
                        Deque<Integer> stack = new ArrayDeque<>();
                        for (int i = 0; i < temperatures.length; i++) {
                            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                                int day = stack.pop();
                                result[day] = i - day;
                            }
                            stack.push(i);
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("классика", "[1, 1, 4, 2, 1, 1, 0, 0]", "[73, 74, 75, 71, 69, 72, 76, 73]"),
                    test("похолодание", "[0, 0, 0]", "[30, 25, 20]"),
                    test("один день", "[0]", "[50]")))
                .build(),

            task("stack-eval-rpn", "Обратная польская запись", "easy",
                "int evalRpn(String[] tokens)", "evalRpn", List.of("String[]"),
                "Вычислите корректное выражение в обратной польской записи (токены — целые числа и "
                    + "операторы +, -, * и /). Деление целочисленное, как в Java (с округлением к нулю); "
                    + "выражение всегда валидно и даёт один результат.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "int evalRpn(String[] tokens)", "0"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static int evalRpn(String[] tokens) {
                        Deque<Integer> stack = new ArrayDeque<>();
                        for (String token : tokens) {
                            switch (token) {
                                case "+" -> stack.push(stack.pop() + stack.pop());
                                case "-" -> {
                                    int right = stack.pop();
                                    int left = stack.pop();
                                    stack.push(left - right);
                                }
                                case "*" -> stack.push(stack.pop() * stack.pop());
                                case "/" -> {
                                    int right = stack.pop();
                                    int left = stack.pop();
                                    stack.push(left / right);
                                }
                                default -> stack.push(Integer.parseInt(token));
                            }
                        }
                        return stack.pop();
                    }
                    """))
                .tests(List.of(
                    test("умножение и сумма", "9", "[\"2\", \"1\", \"+\", \"3\", \"*\"]"),
                    test("деление", "6", "[\"4\", \"13\", \"5\", \"/\", \"+\"]"),
                    test("одно число", "42", "[\"42\"]")))
                .build(),

            task("stack-remove-adjacent-duplicates", "Удалить соседние дубликаты", "easy",
                "String removeAdjacentDuplicates(String s)", "removeAdjacentDuplicates", List.of("String"),
                "Удаляйте пары одинаковых соседних символов, пока это возможно. "
                    + "Например, \"abbaca\" превращается в \"ca\".")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "String removeAdjacentDuplicates(String s)", "\"\""))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static String removeAdjacentDuplicates(String s) {
                        if (s == null || s.isEmpty()) {
                            return "";
                        }
                        Deque<Character> stack = new ArrayDeque<>();
                        for (char c : s.toCharArray()) {
                            if (!stack.isEmpty() && stack.peek() == c) {
                                stack.pop();
                            } else {
                                stack.push(c);
                            }
                        }
                        StringBuilder result = new StringBuilder();
                        while (!stack.isEmpty()) {
                            result.append(stack.removeLast());
                        }
                        return result.toString();
                    }
                    """))
                .tests(List.of(
                    test("abbaca", "ca", "\"abbaca\""),
                    test("azxxzy", "ay", "\"azxxzy\""),
                    test("один символ", "a", "\"a\""),
                    test("пустая", "", "\"\"")))
                .build(),

            task("stack-baseball-game", "Бейсбол", "easy",
                "int calPoints(String[] operations)", "calPoints", List.of("String[]"),
                "Обработайте корректную последовательность операций: целое число (в том числе "
                    + "отрицательное) добавляет очко, C отменяет последнее очко, D удваивает последнее, "
                    + "+ добавляет сумму двух последних. Верните сумму всех очков в стеке.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "int calPoints(String[] operations)", "0"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static int calPoints(String[] operations) {
                        Deque<Integer> stack = new ArrayDeque<>();
                        for (String op : operations) {
                            switch (op) {
                                case "C" -> stack.pop();
                                case "D" -> stack.push(stack.peek() * 2);
                                case "+" -> {
                                    int last = stack.pop();
                                    int sum = last + stack.peek();
                                    stack.push(last);
                                    stack.push(sum);
                                }
                                default -> stack.push(Integer.parseInt(op));
                            }
                        }
                        int total = 0;
                        for (int score : stack) {
                            total += score;
                        }
                        return total;
                    }
                    """))
                .tests(List.of(
                    test("классика", "30", "[\"5\", \"2\", \"C\", \"D\", \"+\"]"),
                    test("длинный", "27", "[\"5\", \"-2\", \"4\", \"C\", \"D\", \"9\", \"+\", \"+\"]"),
                    test("одно", "1", "[\"1\"]")))
                .build(),

            task("stack-backspace-compare", "Сравнение с backspace", "easy",
                "boolean backspaceCompare(String first, String second)", "backspaceCompare",
                List.of("String", "String"),
                "Символ # удаляет предыдущий символ (если он есть). "
                    + "Проверьте, станут ли строки одинаковыми.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "boolean backspaceCompare(String first, String second)", "false"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static boolean backspaceCompare(String first, String second) {
                        first = first == null ? "" : first;
                        second = second == null ? "" : second;
                        return build(first).equals(build(second));
                    }

                    private static String build(String value) {
                        Deque<Character> stack = new ArrayDeque<>();
                        for (char c : value.toCharArray()) {
                            if (c == '#') {
                                if (!stack.isEmpty()) {
                                    stack.pop();
                                }
                            } else {
                                stack.push(c);
                            }
                        }
                        StringBuilder result = new StringBuilder();
                        while (!stack.isEmpty()) {
                            result.append(stack.removeLast());
                        }
                        return result.toString();
                    }
                    """))
                .tests(List.of(
                    test("одинаковые", "true", "\"ab#c\"", "\"ad#c\""),
                    test("оба пустые", "true", "\"ab##\"", "\"c#d#\""),
                    test("разные", "false", "\"a#c\"", "\"b\""),
                    test("без backspace", "true", "\"a\"", "\"a\"")))
                .build(),

            task("stack-valid-extended", "Скобки четырёх видов", "easy",
                "boolean isValidExtended(String s)", "isValidExtended", List.of("String"),
                "Проверьте корректность скобок (), [], {}, <> с учётом вложенности; строка состоит "
                    + "только из символов скобок, пустая строка считается корректной.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "boolean isValidExtended(String s)", "false"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static boolean isValidExtended(String s) {
                        Deque<Character> stack = new ArrayDeque<>();
                        for (char c : s.toCharArray()) {
                            if (c == '(' || c == '[' || c == '{' || c == '<') {
                                stack.push(c);
                            } else {
                                if (stack.isEmpty()) {
                                    return false;
                                }
                                char open = stack.pop();
                                if ((c == ')' && open != '(')
                                    || (c == ']' && open != '[')
                                    || (c == '}' && open != '{')
                                    || (c == '>' && open != '<')) {
                                    return false;
                                }
                            }
                        }
                        return stack.isEmpty();
                    }
                    """))
                .tests(List.of(
                    test("все виды", "true", "\"()<>{}\""),
                    test("пересечение", "false", "\"([)]\""),
                    test("угловые", "true", "\"<<>>\""),
                    test("незакрытая", "false", "\"<\"")))
                .build(),

            task("queue-sliding-window-max", "Максимум в окне", "middle",
                "int[] maxSlidingWindow(int[] nums, int k)", "maxSlidingWindow", List.of("int[]", "int"),
                "Верните максимум в каждом окне длины k, двигаясь слева направо. Используйте монотонный "
                    + "Deque. Если массив пуст или k <= 0 либо k > nums.length, верните пустой массив.")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "int[] maxSlidingWindow(int[] nums, int k)", "new int[0]"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static int[] maxSlidingWindow(int[] nums, int k) {
                        if (nums.length == 0 || k <= 0 || k > nums.length) {
                            return new int[0];
                        }
                        int[] result = new int[nums.length - k + 1];
                        Deque<Integer> deque = new ArrayDeque<>();
                        int pos = 0;
                        for (int i = 0; i < nums.length; i++) {
                            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                                deque.pollFirst();
                            }
                            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                                deque.pollLast();
                            }
                            deque.addLast(i);
                            if (i >= k - 1) {
                                result[pos++] = nums[deque.peekFirst()];
                            }
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("классика", "[3, 3, 5, 5, 6, 7]", "[1, 3, -1, -3, 5, 3, 6, 7]", "3"),
                    test("окно 1", "[1, -1]", "[1, -1]", "1"),
                    test("один элемент", "[1]", "[1]", "1"),
                    test("окно больше длины", "[]", "[1, 2]", "3"),
                    test("нулевое окно", "[]", "[1, 2]", "0")))
                .build(),

            task("stack-asteroid-collision", "Столкновение астероидов", "middle",
                "int[] asteroidCollision(int[] asteroids)", "asteroidCollision", List.of("int[]"),
                "Астероиды ненулевые: положительные летят вправо, отрицательные — влево. При "
                    + "столкновении меньший по модулю исчезает, равные исчезают оба; столкновения не "
                    + "меняют взаимный порядок выживших. Верните оставшиеся астероиды в исходном порядке. "
                    + "Например, [5, 10, -5] → [5, 10], [10, 2, -5] → [10].")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "int[] asteroidCollision(int[] asteroids)", "new int[0]"))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static int[] asteroidCollision(int[] asteroids) {
                        Deque<Integer> stack = new ArrayDeque<>();
                        for (int asteroid : asteroids) {
                            boolean alive = true;
                            while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                                if (stack.peek() < -asteroid) {
                                    stack.pop();
                                } else if (stack.peek() == -asteroid) {
                                    stack.pop();
                                    alive = false;
                                } else {
                                    alive = false;
                                }
                            }
                            if (alive) {
                                stack.push(asteroid);
                            }
                        }
                        int[] result = new int[stack.size()];
                        for (int i = result.length - 1; i >= 0; i--) {
                            result[i] = stack.pop();
                        }
                        return result;
                    }
                    """))
                .tests(List.of(
                    test("два вправо", "[5, 10]", "[5, 10, -5]"),
                    test("равные", "[]", "[8, -8]"),
                    test("побеждает правый", "[10]", "[10, 2, -5]"),
                    test("разлетаются", "[-2, -1, 1, 2]", "[-2, -1, 1, 2]")))
                .build(),

            task("stack-simplify-path", "Упростить Unix-путь", "middle",
                "String simplifyPath(String path)", "simplifyPath", List.of("String"),
                "Упростите путь: уберите ., обработайте .. и лишние слэши. "
                    + ".. в корне игнорируется; результат должен начинаться с / и не заканчиваться им, "
                    + "для корня верните \"/\".")
                .starterCode(starter("import java.util.ArrayDeque;\nimport java.util.Deque;",
                    "String simplifyPath(String path)", "\"/\""))
                .solution(solution("import java.util.ArrayDeque;\nimport java.util.Deque;", """
                    public static String simplifyPath(String path) {
                        Deque<String> stack = new ArrayDeque<>();
                        for (String part : path.split("/")) {
                            if (part.isEmpty() || part.equals(".")) {
                                continue;
                            }
                            if (part.equals("..")) {
                                if (!stack.isEmpty()) {
                                    stack.pop();
                                }
                            } else {
                                stack.push(part);
                            }
                        }
                        StringBuilder result = new StringBuilder();
                        while (!stack.isEmpty()) {
                            result.append('/').append(stack.removeLast());
                        }
                        return result.isEmpty() ? "/" : result.toString();
                    }
                    """))
                .tests(List.of(
                    test("домашний", "/home", "\"/home/\""),
                    test("наверх", "/", "\"/../\""),
                    test("двойные слэши", "/home/foo", "\"/home//foo/\""),
                    test("сложный", "/c", "\"/a/./b/../../c/\"")))
                .build());
    }

    private static TestCase test(String name, String expected, String... args) {
        return TestCase.builder()
            .name(name)
            .args(List.of(args))
            .expected(expected)
            .build();
    }

    private static TaskDef.TaskDefBuilder task(String id, String title, String difficulty,
                                               String signature, String methodName,
                                               List<String> paramTypes, String description) {
        return TaskDef.builder()
            .id(id)
            .title(title)
            .category("Стек и очередь")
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
}
