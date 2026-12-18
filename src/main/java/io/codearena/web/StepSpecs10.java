package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs10 {

    private StepSpecs10() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-is-subsequence", List.of(
            new StepSpec("Обработать пустую s", "Проверьте, что s равна null или пуста, и в этом случае сразу верните true. Для непустой s метод пока возвращает false-заглушку и не обращается к t.", """
                public static boolean isSubsequence(String s, String t) {
                    if (s == null || s.isEmpty()) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Защитить null во второй строке", "Добавьте проверку t == null: для непустой s в этом случае верните false. Иначе метод по-прежнему возвращает false-заглушку.", """
                public static boolean isSubsequence(String s, String t) {
                    if (s == null || s.isEmpty()) {
                        return true;
                    }
                    if (t == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Завести указатель i", "Заведите счётчик i = 0 для позиции очередного символа s. Метод пока возвращает false-заглушку.", """
                public static boolean isSubsequence(String s, String t) {
                    if (s == null || s.isEmpty()) {
                        return true;
                    }
                    if (t == null) {
                        return false;
                    }
                    int i = 0;
                    return false;
                }
                """),
            new StepSpec("Пройти циклом по t", "Добавьте цикл for по индексам t от 0 до длины строки. Внутри цикла пока ничего не делайте, метод возвращает false-заглушку.", """
                public static boolean isSubsequence(String s, String t) {
                    if (s == null || s.isEmpty()) {
                        return true;
                    }
                    if (t == null) {
                        return false;
                    }
                    int i = 0;
                    for (int j = 0; j < t.length(); j++) {
                    }
                    return false;
                }
                """),
            new StepSpec("Сдвигать i при совпадении", "Внутри цикла проверяйте i < s.length() и совпадение s.charAt(i) с t.charAt(j), увеличивая i при совпадении. После цикла метод пока возвращает false-заглушку.", """
                public static boolean isSubsequence(String s, String t) {
                    if (s == null || s.isEmpty()) {
                        return true;
                    }
                    if (t == null) {
                        return false;
                    }
                    int i = 0;
                    for (int j = 0; j < t.length(); j++) {
                        if (i < s.length() && s.charAt(i) == t.charAt(j)) {
                            i++;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Сверить длину и вернуть результат", "После цикла верните i == s.length(): true, если все символы s нашлись в t в нужном порядке, иначе false.", """
                public static boolean isSubsequence(String s, String t) {
                    if (s == null || s.isEmpty()) {
                        return true;
                    }
                    if (t == null) {
                        return false;
                    }
                    int i = 0;
                    for (int j = 0; j < t.length(); j++) {
                        if (i < s.length() && s.charAt(i) == t.charAt(j)) {
                            i++;
                        }
                    }
                    return i == s.length();
                }
                """)
        ));

        specs.put("algo-sum-positives", List.of(
            new StepSpec("Обработать null-массив", "Если nums == null, верните 0. Для ненулевого массива пока верните 0-заглушку.", """
                public static int sumPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести накопитель суммы", "Объявите int sum = 0 для накопления положительных значений. Пока верните sum — он равен 0.", """
                public static int sumPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    return sum;
                }
                """),
            new StepSpec("Перебрать элементы массива", "Пройдите по всем элементам nums расширенным циклом for (int num : nums). Метод по-прежнему возвращает 0-заглушку.", """
                public static int sumPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                    }
                    return sum;
                }
                """),
            new StepSpec("Суммировать только положительные", "Внутри цикла прибавляйте num к sum, только если num > 0; ноль и отрицательные пропускаются. После цикла метод пока возвращает 0-заглушку.", """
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
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму", "После цикла верните sum: пустой массив и массив без положительных чисел дадут 0.", """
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
                """)
        ));

        specs.put("lc-container-water", List.of(
            new StepSpec("Отсечь короткий массив", "Если height == null или в массиве меньше двух столбцов, верните 0. Для остальных входов верните 0-заглушку.", """
                public static int maxArea(int[] height) {
                    if (height == null || height.length < 2) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести указатели и максимум", "Поставьте left = 0, right = height.length - 1 и best = 0. Пока метод возвращает best, то есть 0-заглушку.", """
                public static int maxArea(int[] height) {
                    if (height == null || height.length < 2) {
                        return 0;
                    }
                    int left = 0;
                    int right = height.length - 1;
                    int best = 0;
                    return best;
                }
                """),
            new StepSpec("Считать площадь в цикле", "Пока left < right, вычисляйте площадь (right - left) * Math.min(height[left], height[right]). Чтобы цикл на этом этапе не завис, временно прервите его после первого расчёта и верните 0-заглушку.", """
                public static int maxArea(int[] height) {
                    if (height == null || height.length < 2) {
                        return 0;
                    }
                    int left = 0;
                    int right = height.length - 1;
                    int best = 0;
                    while (left < right) {
                        int area = (right - left) * Math.min(height[left], height[right]);
                        break;
                    }
                    return best;
                }
                """),
            new StepSpec("Обновить максимум площади", "Внутри цикла обновляйте best = Math.max(best, area). Как и раньше, временно прервите цикл после первой итерации и верните best.", """
                public static int maxArea(int[] height) {
                    if (height == null || height.length < 2) {
                        return 0;
                    }
                    int left = 0;
                    int right = height.length - 1;
                    int best = 0;
                    while (left < right) {
                        int area = (right - left) * Math.min(height[left], height[right]);
                        best = Math.max(best, area);
                        break;
                    }
                    return best;
                }
                """),
            new StepSpec("Двигать указатель с меньшей высотой", "Замените временный break на сдвиг: если height[left] < height[right], увеличьте left, иначе уменьшите right. После цикла пока верните 0-заглушку.", """
                public static int maxArea(int[] height) {
                    if (height == null || height.length < 2) {
                        return 0;
                    }
                    int left = 0;
                    int right = height.length - 1;
                    int best = 0;
                    while (left < right) {
                        int area = (right - left) * Math.min(height[left], height[right]);
                        best = Math.max(best, area);
                        if (height[left] < height[right]) {
                            left++;
                        } else {
                            right--;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть максимальную площадь", "После завершения цикла верните best — максимальный объём контейнера.", """
                public static int maxArea(int[] height) {
                    if (height == null || height.length < 2) {
                        return 0;
                    }
                    int left = 0;
                    int right = height.length - 1;
                    int best = 0;
                    while (left < right) {
                        int area = (right - left) * Math.min(height[left], height[right]);
                        best = Math.max(best, area);
                        if (height[left] < height[right]) {
                            left++;
                        } else {
                            right--;
                        }
                    }
                    return best;
                }
                """)
        ));

        specs.put("lc-plus-one", List.of(
            new StepSpec("Обработать null и пустой массив", "Если digits == null или пуст, верните new int[]{1}. Иначе пройдите циклом по индексам от конца к началу, а пока верните digits без изменений.", """
                public static int[] plusOne(int[] digits) {
                    if (digits == null || digits.length == 0) {
                        return new int[]{1};
                    }
                    for (int i = digits.length - 1; i >= 0; i--) {
                    }
                    return digits;
                }
                """),
            new StepSpec("Увеличивать цифру меньше 9", "В цикле, если digits[i] < 9, увеличьте её на 1 и сразу верните digits. Если все цифры равны 9, метод пока возвращает исходный массив.", """
                public static int[] plusOne(int[] digits) {
                    if (digits == null || digits.length == 0) {
                        return new int[]{1};
                    }
                    for (int i = digits.length - 1; i >= 0; i--) {
                        if (digits[i] < 9) {
                            digits[i]++;
                            return digits;
                        }
                    }
                    return digits;
                }
                """),
            new StepSpec("Обнулять девятки при переносе", "Если цифра равна 9, поставьте digits[i] = 0 и продолжайте перенос к старшему разряду. После цикла пока верните digits — при переносе через все девятки там будут нули.", """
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
                    return digits;
                }
                """),
            new StepSpec("Добавить новый разряд", "После цикла создайте новый массив на 1 длиннее, поставьте его первый элемент в 1, а остальные оставьте нулями, и верните его.", """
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
                """)
        ));

        specs.put("os-order-average", List.of(
            new StepSpec("Извлечь суммы заказов", "Откройте orders.stream() и извлеките суммы через mapToInt(order -> order.amount); терминальную операцию пока не вызывайте. Пока метод возвращает 0.0-заглушку.", """
                public static double averageAmount(List<Order> orders) {
                    orders.stream()
                        .mapToInt(order -> order.amount);
                    return 0.0;
                }
                """),
            new StepSpec("Добавить вызов average", "Добавьте вызов .average(), который возвращает OptionalDouble (пустой для пустого списка). Метод пока возвращает 0.0-заглушку.", """
                public static double averageAmount(List<Order> orders) {
                    orders.stream()
                        .mapToInt(order -> order.amount)
                        .average();
                    return 0.0;
                }
                """),
            new StepSpec("Закрыть пустой случай через orElse", "Закройте пустой случай через .orElse(0.0), сохранив среднее в переменную. Пока верните 0.0-заглушку.", """
                public static double averageAmount(List<Order> orders) {
                    double avg = orders.stream()
                        .mapToInt(order -> order.amount)
                        .average()
                        .orElse(0.0);
                    return 0.0;
                }
                """),
            new StepSpec("Вернуть среднее значение", "Верните сохранённое среднее: деление внутри average() вещественное, для пустого списка возвращается 0.0.", """
                public static double averageAmount(List<Order> orders) {
                    return orders.stream()
                        .mapToInt(order -> order.amount)
                        .average()
                        .orElse(0.0);
                }
                """)
        ));

        specs.put("os-order-paid-ids", List.of(
            new StepSpec("Отфильтровать оплаченные заказы", "Оставьте в потоке только заказы с status = \"PAID\", сравнивая \"PAID\".equals(order.status) — так null в статусе не уронит код. Поток пока без терминальной операции, метод возвращает пустой список-заглушку.", """
                public static List<String> paidOrderIds(List<Order> orders) {
                    orders.stream()
                        .filter(order -> "PAID".equals(order.status));
                    return List.of();
                }
                """),
            new StepSpec("Извлечь идентификаторы заказов", "Добавьте .map(order -> order.id), чтобы поток содержал id оплаченных заказов в исходном порядке; поток всё ещё не собирается. Пока метод возвращает пустой список-заглушку.", """
                public static List<String> paidOrderIds(List<Order> orders) {
                    orders.stream()
                        .filter(order -> "PAID".equals(order.status))
                        .map(order -> order.id);
                    return List.of();
                }
                """),
            new StepSpec("Собрать список через toList", "Завершите поток через .toList() и верните полученный список; для пустого входа или без оплаченных заказов он будет пустым.", """
                public static List<String> paidOrderIds(List<Order> orders) {
                    return orders.stream()
                        .filter(order -> "PAID".equals(order.status))
                        .map(order -> order.id)
                        .toList();
                }
                """)
        ));

        specs.put("stack-backspace-compare", List.of(
            new StepSpec("Заменить null пустыми строками", "Если first или second равны null, замените их на пустую строку, чтобы дальнейшая обработка не падала. Пока метод возвращает false-заглушку.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
                }
                """),
            new StepSpec("Добавить вспомогательный метод build", "Создайте private static String build(String value), который пока возвращает пустую строку-заглушку. В backspaceCompare по-прежнему возвращайте false.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
                }

                private static String build(String value) {
                    return "";
                }
                """),
            new StepSpec("Завести стек в build", "Внутри build создайте Deque<Character> stack = new ArrayDeque<>() для буфера редактирования. Метод build пока возвращает пустую строку, а backspaceCompare — false.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
                }

                private static String build(String value) {
                    Deque<Character> stack = new ArrayDeque<>();
                    return "";
                }
                """),
            new StepSpec("Пройти по символам value", "В build добавьте цикл for (char c : value.toCharArray()) по символам строки. Тело цикла пока пустое, build возвращает пустую строку, backspaceCompare — false.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
                }

                private static String build(String value) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : value.toCharArray()) {
                    }
                    return "";
                }
                """),
            new StepSpec("Удалять символ на решётке", "Если c == '#', удаляйте последний символ из стека через stack.pop(), но только когда стек не пуст. Остальные символы пока не добавляйте; build возвращает пустую строку, backspaceCompare — false.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
                }

                private static String build(String value) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : value.toCharArray()) {
                        if (c == '#') {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        }
                    }
                    return "";
                }
                """),
            new StepSpec("Класть обычные символы в стек", "Добавьте ветку else для stack.push(c), чтобы обычные символы попадали в буфер. build пока возвращает пустую строку-заглушку, backspaceCompare — false.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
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
                    return "";
                }
                """),
            new StepSpec("Собрать строку из стека", "Создайте StringBuilder result и в цикле while (!stack.isEmpty()) добавляйте stack.removeLast(), чтобы получить символы в исходном порядке. Пока build возвращает пустую строку-заглушку.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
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
                    return "";
                }
                """),
            new StepSpec("Вернуть собранную строку из build", "Верните из build result.toString() — итоговую строку после применения всех backspace. В backspaceCompare пока остаётся false-заглушка.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    return false;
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
                """),
            new StepSpec("Сравнить обработанные строки", "Верните build(first).equals(build(second)): две пустые строки после обработки тоже считаются равными.", """
                public static boolean backspaceCompare(String first, String second) {
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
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
                """)
        ));

        specs.put("stack-valid-extended", List.of(
            new StepSpec("Создать стек скобок", "Создайте Deque<Character> stack = new ArrayDeque<>() для открывающих скобок. Метод пока возвращает false-заглушку.", """
                public static boolean isValidExtended(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    return false;
                }
                """),
            new StepSpec("Пройти по символам строки", "Добавьте цикл for (char c : s.toCharArray()) по всем символам строки. Тело цикла пока пустое, метод возвращает false-заглушку.", """
                public static boolean isValidExtended(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                    }
                    return false;
                }
                """),
            new StepSpec("Класть открывающие скобки в стек", "Если c — одна из открывающих скобок '(', '[', '{', '<', кладите её в стек через stack.push(c); закрывающие пока не обрабатывайте. Метод возвращает false-заглушку.", """
                public static boolean isValidExtended(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{' || c == '<') {
                            stack.push(c);
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Ловить закрывающую на пустом стеке", "В ветке закрывающей скобки проверьте, что стек не пуст: если stack.isEmpty(), сразу верните false. После цикла пока верните false-заглушку.", """
                public static boolean isValidExtended(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{' || c == '<') {
                            stack.push(c);
                        } else {
                            if (stack.isEmpty()) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Снимать последнюю открытую скобку", "На закрывающей скобке снимите последнюю открытую: char open = stack.pop(). Пока пары не сверяются, метод после цикла возвращает false-заглушку.", """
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
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Проверять соответствие пары", "Сверьте, что ')' закрывает '(', ']' — '[', '}' — '{', '>' — '<'; при несовпадении сразу верните false. После цикла пока верните false-заглушку.", """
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
                    return false;
                }
                """),
            new StepSpec("Проверить, что стек опустел", "После цикла верните stack.isEmpty(): пустая строка даст true, а лишняя открывающая скобка оставит стек непустым и даст false.", """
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
                """)
        ));

        specs.put("stream-any-negative", List.of(
            new StepSpec("Обработать null-список", "Если numbers == null, верните false. Для ненулевого списка пока верните false-заглушку.", """
                public static boolean hasNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Открыть поток чисел", "Откройте numbers.stream() без терминальной операции. Метод по-прежнему возвращает false-заглушку.", """
                public static boolean hasNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    numbers.stream();
                    return false;
                }
                """),
            new StepSpec("Проверить отрицательные через anyMatch", "Добавьте anyMatch(n -> n < 0): проверка остановится на первом отрицательном, ноль отрицательным не считается. Метод пока возвращает false-заглушку.", """
                public static boolean hasNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    numbers.stream()
                        .anyMatch(n -> n < 0);
                    return false;
                }
                """),
            new StepSpec("Вернуть результат проверки", "Верните результат numbers.stream().anyMatch(n -> n < 0) напрямую: для пустого списка это будет false.", """
                public static boolean hasNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    return numbers.stream()
                        .anyMatch(n -> n < 0);
                }
                """)
        ));

        specs.put("stream-average-length", List.of(
            new StepSpec("Обработать null-список слов", "Если words == null, верните 0.0. Для ненулевого списка пока верните 0.0-заглушку.", """
                public static double averageLength(List<String> words) {
                    if (words == null) {
                        return 0.0;
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Открыть поток слов", "Откройте words.stream() без терминальной операции. Метод пока возвращает 0.0-заглушку.", """
                public static double averageLength(List<String> words) {
                    if (words == null) {
                        return 0.0;
                    }
                    words.stream();
                    return 0.0;
                }
                """),
            new StepSpec("Преобразовать слова в длины", "Добавьте mapToInt(String::length), чтобы поток состоял из длин слов; пустая строка добавит длину 0. Метод пока возвращает 0.0-заглушку.", """
                public static double averageLength(List<String> words) {
                    if (words == null) {
                        return 0.0;
                    }
                    words.stream()
                        .mapToInt(String::length);
                    return 0.0;
                }
                """),
            new StepSpec("Вычислить среднее в OptionalDouble", "Вызовите average() и сохраните результат в переменную типа java.util.OptionalDouble (полное имя, чтобы не добавлять импорт). Метод пока возвращает 0.0-заглушку.", """
                public static double averageLength(List<String> words) {
                    if (words == null) {
                        return 0.0;
                    }
                    java.util.OptionalDouble avg = words.stream()
                        .mapToInt(String::length)
                        .average();
                    return 0.0;
                }
                """),
            new StepSpec("Вернуть среднее или ноль", "Верните avg.orElse(0.0): для пустого списка average() даст пустой OptionalDouble и метод вернёт 0.0.", """
                public static double averageLength(List<String> words) {
                    if (words == null) {
                        return 0.0;
                    }
                    java.util.OptionalDouble avg = words.stream()
                        .mapToInt(String::length)
                        .average();
                    return avg.orElse(0.0);
                }
                """)
        ));

        specs.put("stream-max-value", List.of(
            new StepSpec("Обработать null-список", "Если numbers == null, верните Optional.empty(). Для ненулевого списка пока тоже верните Optional.empty() как заглушку.", """
                public static Optional<Integer> maxValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    return Optional.empty();
                }
                """),
            new StepSpec("Открыть поток чисел", "Откройте numbers.stream() без терминальной операции. Метод пока возвращает Optional.empty().", """
                public static Optional<Integer> maxValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    numbers.stream();
                    return Optional.empty();
                }
                """),
            new StepSpec("Найти максимум через max", "Добавьте max(Integer::compareTo): для непустого потока получится Optional с максимумом, для пустого — пустой Optional. Пока метод возвращает Optional.empty() как заглушку.", """
                public static Optional<Integer> maxValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    numbers.stream()
                        .max(Integer::compareTo);
                    return Optional.empty();
                }
                """),
            new StepSpec("Вернуть Optional с максимумом", "Верните результат numbers.stream().max(Integer::compareTo) как есть, не разворачивая Optional: для пустого списка он будет пустым.", """
                public static Optional<Integer> maxValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    return numbers.stream()
                        .max(Integer::compareTo);
                }
                """)
        ));

        specs.put("tree-binary-paths", List.of(
            new StepSpec("Создать список результата", "Создайте List<String> result = new ArrayList<>(); если root == null, сразу верните пустой result. Иначе метод пока возвращает result без обхода дерева.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    return result;
                }
                """),
            new StepSpec("Объявить вспомогательный collect", "Добавьте private static void collect(TreeNode node, String path, List<String> result) — он будет получать путь до родителя. Пока его тело пустое, а binaryTreePaths возвращает пустой список.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    return result;
                }

                private static void collect(TreeNode node, String path, List<String> result) {
                }
                """),
            new StepSpec("Построить путь до текущего узла", "В collect постройте current: если path пуст, это String.valueOf(node.val), иначе path + \"->\" + node.val. Узлы в result пока не добавляются, binaryTreePaths возвращает пустой список.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    return result;
                }

                private static void collect(TreeNode node, String path, List<String> result) {
                    String current = path.isEmpty()
                        ? String.valueOf(node.val)
                        : path + "->" + node.val;
                }
                """),
            new StepSpec("Добавлять путь для листа", "Если у node оба ребёнка равны null, добавьте current в result и выйдите из collect через return. В binaryTreePaths collect пока не вызывается, поэтому result пуст.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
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
                }
                """),
            new StepSpec("Обходить левое поддерево", "Если node.left != null, рекурсивно вызовите collect(node.left, current, result). collect ещё не вызывается из binaryTreePaths, поэтому результат пустой.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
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
                }
                """),
            new StepSpec("Обходить правое поддерево", "После левого поддерева, если node.right != null, вызовите collect(node.right, current, result). Порядок обхода слева направо сохранится, но binaryTreePaths пока возвращает пустой список.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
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
                """),
            new StepSpec("Запустить обход из корня", "В binaryTreePaths после проверки root вызовите collect(root, \"\", result) — result заполнится путями слева направо. Пока верните пустой список-заглушку List.of().", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, "", result);
                    return List.of();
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
                """),
            new StepSpec("Вернуть список путей", "Верните result: все пути от корня до листьев собраны в порядке слева направо.", """
                public static List<String> binaryTreePaths(TreeNode root) {
                    List<String> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, "", result);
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
                """)
        ));

        specs.put("tree-contains", List.of(
            new StepSpec("Вернуть false для пустого узла", "Если node == null, верните false — в пустом дереве значения нет. Для непустого узла пока верните false-заглушку.", """
                public static boolean contains(TreeNode node, int target) {
                    if (node == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Сравнить значение узла с target", "Если node.val == target, сразу верните true. Иначе метод пока возвращает false-заглушку, не проверяя потомков.", """
                public static boolean contains(TreeNode node, int target) {
                    if (node == null) {
                        return false;
                    }
                    if (node.val == target) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Рекурсивно проверить поддеревья", "Верните contains(node.left, target) || contains(node.right, target): правая ветка не обходится, если значение нашлось в левой.", """
                public static boolean contains(TreeNode node, int target) {
                    if (node == null) {
                        return false;
                    }
                    if (node.val == target) {
                        return true;
                    }
                    return contains(node.left, target) || contains(node.right, target);
                }
                """)
        ));

        specs.put("tree-count-greater", List.of(
            new StepSpec("Вернуть 0 для пустого узла", "Если root == null, верните 0 — пустое поддерево ничего не добавляет. Для непустого дерева пока верните 0-заглушку.", """
                public static int countGreater(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Оценить вклад текущего узла", "Определите contribution = root.val > target ? 1 : 0 — равные порогу значения не считаются. Пока метод возвращает 0-заглушку.", """
                public static int countGreater(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val > target ? 1 : 0;
                    return 0;
                }
                """),
            new StepSpec("Посчитать вклады поддеревьев", "Рекурсивно вызовите countGreater для root.left и root.right с тем же target и сохраните результаты в left и right. После этого пока верните 0-заглушку.", """
                public static int countGreater(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val > target ? 1 : 0;
                    int left = countGreater(root.left, target);
                    int right = countGreater(root.right, target);
                    return 0;
                }
                """),
            new StepSpec("Сложить вклад и поддеревья", "Верните contribution + left + right — общее число узлов со значением строго больше target.", """
                public static int countGreater(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val > target ? 1 : 0;
                    int left = countGreater(root.left, target);
                    int right = countGreater(root.right, target);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-min-depth", List.of(
            new StepSpec("Вернуть 0 для пустого дерева", "Если root == null, верните 0. Для непустого дерева пока верните 0-заглушку.", """
                public static int minDepth(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Обработать отсутствие левого ребёнка", "Если root.left == null, верните 1 + minDepth(root.right) — идти можно только направо. Для узлов с левым ребёнком пока верните 0-заглушку.", """
                public static int minDepth(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null) {
                        return 1 + minDepth(root.right);
                    }
                    return 0;
                }
                """),
            new StepSpec("Обработать отсутствие правого ребёнка", "Если root.right == null, верните 1 + minDepth(root.left) — идти можно только налево. Для узла с обоими детьми пока верните 0-заглушку.", """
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
                    return 0;
                }
                """),
            new StepSpec("Взять минимум из двух глубин", "Когда оба ребёнка есть, верните 1 + Math.min(minDepth(root.left), minDepth(root.right)).", """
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
                """)
        ));

        specs.put("tree-search-bst", List.of(
            new StepSpec("Вернуть -1 для пустого дерева", "Если root == null, верните -1 — в пустом дереве значения нет. Для непустого дерева пока верните -1-заглушку.", """
                public static int searchBst(TreeNode root, int target) {
                    if (root == null) {
                        return -1;
                    }
                    return -1;
                }
                """),
            new StepSpec("Завести указатель node", "Сохраните TreeNode node = root для последующего обхода. Метод пока возвращает -1-заглушку.", """
                public static int searchBst(TreeNode root, int target) {
                    if (root == null) {
                        return -1;
                    }
                    TreeNode node = root;
                    return -1;
                }
                """),
            new StepSpec("Проверять совпадение в цикле", "Пока node != null, сравнивайте node.val с target и при равенстве возвращайте node.val. Чтобы цикл не завис без переходов, после проверки корня временно прерывайте его; после цикла возвращайте 0-заглушку.", """
                public static int searchBst(TreeNode root, int target) {
                    if (root == null) {
                        return -1;
                    }
                    TreeNode node = root;
                    while (node != null) {
                        if (node.val == target) {
                            return node.val;
                        }
                        break;
                    }
                    return 0;
                }
                """),
            new StepSpec("Уходить влево для меньшего target", "Если target < node.val, переходите к node = node.left; для остальных случаев пока прерывайте цикл. После цикла возвращайте 0-заглушку.", """
                public static int searchBst(TreeNode root, int target) {
                    if (root == null) {
                        return -1;
                    }
                    TreeNode node = root;
                    while (node != null) {
                        if (node.val == target) {
                            return node.val;
                        }
                        if (target < node.val) {
                            node = node.left;
                        } else {
                            break;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Уходить вправо для большего target", "В ветке else переходите к node = node.right — большие значения находятся справа. Если значение не найдено, после цикла пока возвращайте 0-заглушку.", """
                public static int searchBst(TreeNode root, int target) {
                    if (root == null) {
                        return -1;
                    }
                    TreeNode node = root;
                    while (node != null) {
                        if (node.val == target) {
                            return node.val;
                        }
                        if (target < node.val) {
                            node = node.left;
                        } else {
                            node = node.right;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть -1, если значения нет", "Когда node стал null и цикл завершился, верните -1; найденное значение по-прежнему возвращается из цикла как node.val.", """
                public static int searchBst(TreeNode root, int target) {
                    if (root == null) {
                        return -1;
                    }
                    TreeNode node = root;
                    while (node != null) {
                        if (node.val == target) {
                            return node.val;
                        }
                        if (target < node.val) {
                            node = node.left;
                        } else {
                            node = node.right;
                        }
                    }
                    return -1;
                }
                """)
        ));
    }
}
