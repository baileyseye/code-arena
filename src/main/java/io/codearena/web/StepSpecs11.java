package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs11 {

    private StepSpecs11() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-kadane", List.of(
            new StepSpec("Проверить пустой массив", "Если nums == null или nums.length == 0, верните 0. Для непустого массива пока верните 0 как заглушку.", """
                public static int maxSubarraySum(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести current и best", "Заведите current = nums[0] и best = nums[0]. Пока верните best — обход массива ещё не реализован.", """
                public static int maxSubarraySum(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = nums[0];
                    int best = nums[0];
                    return best;
                }
                """),
            new StepSpec("Пройти циклом по массиву", "Добавьте цикл for (int i = 1; i < nums.length; i++) по остальным элементам. Внутри цикла пока ничего не меняйте и верните best.", """
                public static int maxSubarraySum(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = nums[0];
                    int best = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                    }
                    return best;
                }
                """),
            new StepSpec("Обновить current на шаге", "Внутри цикла обновите current = Math.max(nums[i], current + nums[i]). Best пока не обновляйте и верните его как заглушку.", """
                public static int maxSubarraySum(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = nums[0];
                    int best = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        current = Math.max(nums[i], current + nums[i]);
                    }
                    return best;
                }
                """),
            new StepSpec("Обновить best на шаге", "Внутри цикла после current обновите best = Math.max(best, current). Верните best — для непустого массива это уже итоговый результат.", """
                public static int maxSubarraySum(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int best = nums[0];
                    int current = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        current = Math.max(nums[i], current + nums[i]);
                        best = Math.max(best, current);
                    }
                    return best;
                }
                """),
            new StepSpec("Вернуть итоговый best", "Уберите лишнюю проверку пустого массива и верните best после обхода. Метод принимает непустой массив и возвращает максимальную сумму подмассива.", """
                public static int maxSubarraySum(int[] nums) {
                    int best = nums[0];
                    int current = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        current = Math.max(nums[i], current + nums[i]);
                        best = Math.max(best, current);
                    }
                    return best;
                }
                """)
        ));

        specs.put("lc-happy", List.of(
            new StepSpec("Проверить границы и создать seen", "Если n <= 0, верните false. Создайте Set<Integer> seen = new HashSet<>() для уже встреченных чисел; пока верните false как заглушку.", """
                public static boolean isHappy(int n) {
                    if (n <= 0) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    return false;
                }
                """),
            new StepSpec("Завести helper sumOfSquares", "Опишите вспомогательный метод sumOfSquares(int value) с суммой sum = 0 и циклом while (value > 0). Пока он возвращает sum без обработки цифр, а основной метод — false.", """
                public static boolean isHappy(int n) {
                    if (n <= 0) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    return false;
                }

                private static int sumOfSquares(int value) {
                    int sum = 0;
                    while (value > 0) {
                    }
                    return sum;
                }
                """),
            new StepSpec("Суммировать квадраты цифр", "В цикле helper берите цифру value % 10, добавляйте digit * digit к sum и уменьшайте value в 10 раз. После цикла helper возвращает sum; основной метод пока возвращает false.", """
                public static boolean isHappy(int n) {
                    if (n <= 0) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    return false;
                }

                private static int sumOfSquares(int value) {
                    int sum = 0;
                    while (value > 0) {
                        int digit = value % 10;
                        sum += digit * digit;
                        value /= 10;
                    }
                    return sum;
                }
                """),
            new StepSpec("Проверить возврат суммы helper", "Убедитесь, что helper после цикла возвращает sum: цикл и возврат суммы уже готовы, менять код helper не нужно. Основной метод по-прежнему возвращает false как заглушку — цикл seen.add будет добавлен на шаге 5.", """
                public static boolean isHappy(int n) {
                    if (n <= 0) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    return false;
                }

                private static int sumOfSquares(int value) {
                    int sum = 0;
                    while (value > 0) {
                        int digit = value % 10;
                        sum += digit * digit;
                        value /= 10;
                    }
                    return sum;
                }
                """),
            new StepSpec("Крутить цикл с seen.add", "В основном методе выполняйте цикл while (n != 1 && seen.add(n)), заменяя n = sumOfSquares(n) на каждом шаге. Пока после цикла верните false как заглушку.", """
                public static boolean isHappy(int n) {
                    if (n <= 0) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    while (n != 1 && seen.add(n)) {
                        n = sumOfSquares(n);
                    }
                    return false;
                }

                private static int sumOfSquares(int value) {
                    int sum = 0;
                    while (value > 0) {
                        int digit = value % 10;
                        sum += digit * digit;
                        value /= 10;
                    }
                    return sum;
                }
                """),
            new StepSpec("Вернуть n == 1", "После цикла верните n == 1: если цикл остановился на единице, число счастливое, а если add вернул false, найден цикл.", """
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
                """)
        ));

        specs.put("lc-remove-duplicates", List.of(
            new StepSpec("Проверить пустой массив", "Если nums == null или nums.length == 0, верните 0. Для непустого массива пока верните 0 как заглушку.", """
                public static int removeDuplicates(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик unique", "Заведите int unique = 1 — первый элемент уже уникален. Пока верните unique, обход массива ещё не добавлен.", """
                public static int removeDuplicates(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int unique = 1;
                    return unique;
                }
                """),
            new StepSpec("Пройти циклом по массиву", "Добавьте цикл for (int i = 1; i < nums.length; i++). Внутри пока ничего не делайте и верните unique.", """
                public static int removeDuplicates(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int unique = 1;
                    for (int i = 1; i < nums.length; i++) {
                    }
                    return unique;
                }
                """),
            new StepSpec("Записывать уникальные в начало", "Если nums == null или массив пуст, верните 0. Иначе при nums[i] != nums[i - 1] запишите элемент в nums[unique++] = nums[i], а пока верните 0 как заглушку — количество уникальных будет возвращено на следующем шаге.", """
                public static int removeDuplicates(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int unique = 1;
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] != nums[i - 1]) {
                            nums[unique++] = nums[i];
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть число уникальных", "Для nums == null или пустого массива верните 0. Для непустого массива верните unique — количество уникальных элементов, сдвинутых в начало nums.", """
                public static int removeDuplicates(int[] nums) {
                    if (nums == null || nums.length == 0) {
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
                """)
        ));

        specs.put("os-employee-average-salary", List.of(
            new StepSpec("Открыть поток зарплат", "Откройте employees.stream() и преобразуйте сотрудников в зарплаты через mapToInt(employee -> employee.salary). Пока верните 0.0 как заглушку.", """
                public static double averageSalary(List<Employee> employees) {
                    employees.stream()
                        .mapToInt(employee -> employee.salary);
                    return 0.0;
                }
                """),
            new StepSpec("Вызвать average у потока", "Добавьте вызов .average() — он вернёт OptionalDouble, пустой для пустого списка. Пока сохраните результат в переменную и верните 0.0.", """
                public static double averageSalary(List<Employee> employees) {
                    var average = employees.stream()
                        .mapToInt(employee -> employee.salary)
                        .average();
                    return 0.0;
                }
                """),
            new StepSpec("Закрыть пустой случай orElse", "Верните average.orElse(0.0), чтобы пустой список давал 0.0. Для непустого списка это среднее зарплат.", """
                public static double averageSalary(List<Employee> employees) {
                    var average = employees.stream()
                        .mapToInt(employee -> employee.salary)
                        .average();
                    return average.orElse(0.0);
                }
                """),
            new StepSpec("Вернуть среднее одной цепочкой", "Соберите вычисление в одну цепочку без промежуточной переменной и верните результат через .orElse(0.0).", """
                public static double averageSalary(List<Employee> employees) {
                    return employees.stream()
                        .mapToInt(employee -> employee.salary)
                        .average()
                        .orElse(0.0);
                }
                """)
        ));

        specs.put("os-order-customers", List.of(
            new StepSpec("Извлечь имена клиентов", "Откройте orders.stream() и извлеките имена через .map(order -> order.customer). Пока верните List.of() как заглушку, не завершая поток.", """
                public static List<String> customers(List<Order> orders) {
                    orders.stream()
                        .map(order -> order.customer);
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторяющихся клиентов", "Добавьте .distinct(), чтобы одинаковые имена клиентов не повторялись. Пока верните List.of() как заглушку — поток ещё не собирается.", """
                public static List<String> customers(List<Order> orders) {
                    orders.stream()
                        .map(order -> order.customer)
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать клиентов", "Добавьте .sorted(), чтобы имена шли по алфавиту. Пока верните List.of() как заглушку — поток ещё не собирается.", """
                public static List<String> customers(List<Order> orders) {
                    orders.stream()
                        .map(order -> order.customer)
                        .distinct()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать итоговый список", "Соберите поток через .toList() и верните результат: пустой список заказов даст пустой список клиентов, иначе вернутся уникальные имена по алфавиту.", """
                public static List<String> customers(List<Order> orders) {
                    return orders.stream()
                        .map(order -> order.customer)
                        .distinct()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("os-order-total", List.of(
            new StepSpec("Перейти к суммам заказов", "Откройте orders.stream() и преобразуйте заказы в их суммы через .mapToInt(order -> order.amount). Пока верните 0 как заглушку.", """
                public static int totalAmount(List<Order> orders) {
                    orders.stream()
                        .mapToInt(order -> order.amount);
                    return 0;
                }
                """),
            new StepSpec("Просуммировать суммы заказов", "Добавьте .sum() и сохраните сумму в переменную total: для пустого потока sum() вернёт 0. Пока верните 0 как заглушку — результат суммы будет возвращён на следующем шаге.", """
                public static int totalAmount(List<Order> orders) {
                    int total = orders.stream()
                        .mapToInt(order -> order.amount)
                        .sum();
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму одной цепочкой", "Верните сумму одной цепочкой: используйте mapToInt, потому что метод возвращает int (mapToLong нужен только для возврата long). Возвращается сумма amount всех заказов, для пустого списка — 0.", """
                public static int totalAmount(List<Order> orders) {
                    return orders.stream().mapToInt(order -> order.amount).sum();
                }
                """)
        ));

        specs.put("stack-simplify-path", List.of(
            new StepSpec("Разбить путь на сегменты", "Разбейте path на сегменты через path.split(\"/\"). Пока верните \"/\" как заглушку.", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    return "/";
                }
                """),
            new StepSpec("Создать стек сегментов", "Создайте Deque<String> stack = new ArrayDeque<>() для накопления сегментов пути. Пока верните \"/\".", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    return "/";
                }
                """),
            new StepSpec("Пройти циклом по сегментам", "Добавьте цикл for (String part : parts) по всем сегментам. Внутри пока ничего не делайте и верните \"/\".", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    for (String part : parts) {
                    }
                    return "/";
                }
                """),
            new StepSpec("Пропускать пустые и текущую папку", "Если part.isEmpty() или part.equals(\".\"), пропускайте сегмент через continue. После цикла пока верните \"/\".", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    for (String part : parts) {
                        if (part.isEmpty() || part.equals(".")) {
                            continue;
                        }
                    }
                    return "/";
                }
                """),
            new StepSpec("Обработать переход наверх", "Если part.equals(\"..\"), снимите последний сегмент со стека через removeLast, только если стек не пуст. После цикла пока верните \"/\".", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    for (String part : parts) {
                        if (part.isEmpty() || part.equals(".")) {
                            continue;
                        }
                        if (part.equals("..")) {
                            if (!stack.isEmpty()) {
                                stack.removeLast();
                            }
                        }
                    }
                    return "/";
                }
                """),
            new StepSpec("Добавлять обычные папки в стек", "Иначе для обычного сегмента добавляйте его в конец стека через stack.addLast(part). После цикла пока верните \"/\".", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    for (String part : parts) {
                        if (part.isEmpty() || part.equals(".")) {
                            continue;
                        }
                        if (part.equals("..")) {
                            if (!stack.isEmpty()) {
                                stack.removeLast();
                            }
                        } else {
                            stack.addLast(part);
                        }
                    }
                    return "/";
                }
                """),
            new StepSpec("Проверить пустой стек", "После цикла, если стек пуст, верните \"/\" для корня. Для непустого стека пока верните \"/\" как заглушку.", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    for (String part : parts) {
                        if (part.isEmpty() || part.equals(".")) {
                            continue;
                        }
                        if (part.equals("..")) {
                            if (!stack.isEmpty()) {
                                stack.removeLast();
                            }
                        } else {
                            stack.addLast(part);
                        }
                    }
                    if (stack.isEmpty()) {
                        return "/";
                    }
                    return "/";
                }
                """),
            new StepSpec("Собрать путь из стека", "Если стек пуст, верните \"/\" для корня. Иначе создайте StringBuilder и в цикле while (!stack.isEmpty()) добавляйте '/' и stack.removeFirst(), чтобы сегменты шли от корня; пока верните \"/\" как заглушку, готовую строку вернёте на следующем шаге.", """
                public static String simplifyPath(String path) {
                    String[] parts = path.split("/");
                    Deque<String> stack = new ArrayDeque<>();
                    for (String part : parts) {
                        if (part.isEmpty() || part.equals(".")) {
                            continue;
                        }
                        if (part.equals("..")) {
                            if (!stack.isEmpty()) {
                                stack.removeLast();
                            }
                        } else {
                            stack.addLast(part);
                        }
                    }
                    if (stack.isEmpty()) {
                        return "/";
                    }
                    StringBuilder result = new StringBuilder();
                    while (!stack.isEmpty()) {
                        result.append('/').append(stack.removeFirst());
                    }
                    return "/";
                }
                """),
            new StepSpec("Вернуть путь строкой", "Соберите сегменты через stack.push(part), переход наверх обрабатывайте через stack.pop(), а при выводе извлекайте сегменты через stack.removeLast() от корня к вложенным. Верните result.toString() или \"/\" для пустого стека — путь начинается с \"/\" и не заканчивается им.", """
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
                """)
        ));

        specs.put("stream-average", List.of(
            new StepSpec("Проверить null-список", "Если numbers == null, верните 0.0. Для непустого списка пока верните 0.0 как заглушку.", """
                public static double averageValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0.0;
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Открыть поток примитивов", "Откройте numbers.stream() и преобразуйте элементы через mapToInt(Integer::intValue). Пока верните 0.0 как заглушку.", """
                public static double averageValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0.0;
                    }
                    numbers.stream()
                        .mapToInt(Integer::intValue);
                    return 0.0;
                }
                """),
            new StepSpec("Получить OptionalDouble average", "Добавьте вызов .average() и сохраните результат в переменную типа OptionalDouble (можно через var). Пока верните 0.0.", """
                public static double averageValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0.0;
                    }
                    var average = numbers.stream()
                        .mapToInt(Integer::intValue)
                        .average();
                    return 0.0;
                }
                """),
            new StepSpec("Вернуть среднее через orElse", "Если numbers == null, верните 0.0. Иначе верните итоговую цепочку numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0): пустой список даст 0.0, непустой — среднее значение.", """
                public static double averageValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0.0;
                    }
                    return numbers.stream()
                        .mapToInt(Integer::intValue)
                        .average()
                        .orElse(0.0);
                }
                """)
        ));

        specs.put("stream-even-squares", List.of(
            new StepSpec("Проверить null-список", "Если numbers == null, верните 0. Для непустого списка пока верните 0 как заглушку.", """
                public static int sumEvenSquares(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Отфильтровать чётные числа", "Откройте numbers.stream() и оставьте только чётные через filter(n -> n % 2 == 0). Пока верните 0 как заглушку.", """
                public static int sumEvenSquares(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0;
                    }
                    numbers.stream()
                        .filter(n -> n % 2 == 0);
                    return 0;
                }
                """),
            new StepSpec("Возвести чётные в квадрат", "Добавьте mapToInt(n -> n * n), чтобы поток стал IntStream с квадратами чётных чисел. Пока верните 0 как заглушку.", """
                public static int sumEvenSquares(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0;
                    }
                    numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .mapToInt(n -> n * n);
                    return 0;
                }
                """),
            new StepSpec("Просуммировать квадраты", "Добавьте .sum() и сохраните сумму в переменную. Верните результат суммы; для пустого списка получится 0.", """
                public static int sumEvenSquares(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0;
                    }
                    int result = numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .mapToInt(n -> n * n)
                        .sum();
                    return result;
                }
                """),
            new StepSpec("Вернуть сумму одной цепочкой", "Если numbers == null, верните 0. Иначе соберите фильтр чётных, квадрат и sum() в одну цепочку и верните результат; для пустого списка получится 0.", """
                public static int sumEvenSquares(List<Integer> numbers) {
                    if (numbers == null) {
                        return 0;
                    }
                    return numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .mapToInt(n -> n * n)
                        .sum();
                }
                """)
        ));

        specs.put("stream-min-value", List.of(
            new StepSpec("Проверить null-список", "Если numbers == null, верните Optional.empty(). Для остальных случаев пока верните Optional.empty() как заглушку. В примерах тестов пустой Optional отображается как null — это формат вывода.", """
                public static Optional<Integer> minValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    return Optional.empty();
                }
                """),
            new StepSpec("Открыть поток чисел", "Откройте numbers.stream(). Пока верните Optional.empty() как заглушку; в примерах тестов пустой Optional отображается как null — это формат вывода.", """
                public static Optional<Integer> minValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    numbers.stream();
                    return Optional.empty();
                }
                """),
            new StepSpec("Найти минимум через min", "Добавьте .min(Integer::compareTo) и сохраните Optional<Integer> в переменную. Пока верните Optional.empty() как заглушку; пустой Optional в примерах тестов отображается как null — это формат вывода.", """
                public static Optional<Integer> minValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    Optional<Integer> result = numbers.stream()
                        .min(Integer::compareTo);
                    return Optional.empty();
                }
                """),
            new StepSpec("Вернуть минимум без orElse", "Если numbers == null, верните Optional.empty(). Иначе верните результат numbers.stream().min(Integer::compareTo) без orElse: для пустого списка останется Optional.empty(), который в примерах тестов отображается как null.", """
                public static Optional<Integer> minValue(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    return numbers.stream()
                        .min(Integer::compareTo);
                }
                """)
        ));

        specs.put("stream-pairs", List.of(
            new StepSpec("Проверить null-списки", "Если firstNames == null или lastNames == null, верните List.of(). Иначе пока верните пустой список как заглушку.", """
                public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                    if (firstNames == null || lastNames == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Очистить имена", "Откройте firstNames.stream(), обрежьте пробелы через String::trim и уберите пустые имена фильтром. Пока верните List.of().", """
                public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                    if (firstNames == null || lastNames == null) {
                        return List.of();
                    }
                    firstNames.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty());
                    return List.of();
                }
                """),
            new StepSpec("Раскрыть фамилии через flatMap", "Добавьте flatMap, который для каждого имени открывает lastNames.stream(). Пока верните List.of().", """
                public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                    if (firstNames == null || lastNames == null) {
                        return List.of();
                    }
                    firstNames.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .flatMap(first -> lastNames.stream());
                    return List.of();
                }
                """),
            new StepSpec("Очистить фамилии внутри flatMap", "Внутри flatMap обрежьте пробелы у фамилий и отфильтруйте пустые так же, как у имён. Пока верните List.of().", """
                public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                    if (firstNames == null || lastNames == null) {
                        return List.of();
                    }
                    firstNames.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .flatMap(first -> lastNames.stream()
                            .map(String::trim)
                            .filter(last -> !last.isEmpty()));
                    return List.of();
                }
                """),
            new StepSpec("Склеить имя и фамилию", "Добавьте .map(last -> first + \" \" + last) внутри flatMap, чтобы получить пары строк. Пока верните List.of().", """
                public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                    if (firstNames == null || lastNames == null) {
                        return List.of();
                    }
                    firstNames.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .flatMap(first -> lastNames.stream()
                            .map(String::trim)
                            .filter(last -> !last.isEmpty())
                            .map(last -> first + " " + last));
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать пары по алфавиту", "Добавьте .sorted() к внешнему потоку пар. Пока верните List.of().", """
                public static List<String> pairNames(List<String> firstNames, List<String> lastNames) {
                    if (firstNames == null || lastNames == null) {
                        return List.of();
                    }
                    firstNames.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .flatMap(first -> lastNames.stream()
                            .map(String::trim)
                            .filter(last -> !last.isEmpty())
                            .map(last -> first + " " + last))
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать все пары в список", "Если firstNames == null или lastNames == null, верните List.of(). Иначе соберите поток пар через .toList() и верните результат; пустые списки имён или фамилий дадут пустой список.", """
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
                """)
        ));

        specs.put("tree-count-leaves", List.of(
            new StepSpec("Проверить пустой узел", "Если node == null, верните 0. Для непустого узла пока верните 0 как заглушку.", """
                public static int countLeaves(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Распознать лист", "Если оба ребёнка null, узел является листом — верните 1. Для остальных узлов пока верните 0 как заглушку.", """
                public static int countLeaves(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    if (node.left == null && node.right == null) {
                        return 1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Сложить листья поддеревьев", "Верните сумму рекурсивных вызовов countLeaves(node.left) и countLeaves(node.right) для непустого узла.", """
                public static int countLeaves(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    if (node.left == null && node.right == null) {
                        return 1;
                    }
                    return countLeaves(node.left) + countLeaves(node.right);
                }
                """)
        ));

        specs.put("tree-count-left-children", List.of(
            new StepSpec("Проверить пустой узел", "Если root == null, верните 0. Для непустого дерева пока верните 0 как заглушку.", """
                public static int countLeftChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Посчитать вклад узла", "Определите contribution = root.left != null ? 1 : 0 — каждая непустая левая ссылка даёт левого ребёнка. Верните contribution как заглушку без обхода.", """
                public static int countLeftChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.left != null ? 1 : 0;
                    return contribution;
                }
                """),
            new StepSpec("Обойти оба поддерева", "Вызовите countLeftChildren для root.left и root.right и сохраните результаты в left и right. Пока верните contribution как заглушку.", """
                public static int countLeftChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.left != null ? 1 : 0;
                    int left = countLeftChildren(root.left);
                    int right = countLeftChildren(root.right);
                    return contribution;
                }
                """),
            new StepSpec("Сложить вклад и поддеревья", "Верните contribution + left + right — общее количество непустых левых ссылок во всём дереве.", """
                public static int countLeftChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.left != null ? 1 : 0;
                    int left = countLeftChildren(root.left);
                    int right = countLeftChildren(root.right);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-kth-smallest", List.of(
            new StepSpec("Создать список значений", "Создайте List<Integer> values = new ArrayList<>(), куда in-order обход сложит значения дерева по возрастанию. Пока верните 0 как заглушку.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    return 0;
                }
                """),
            new StepSpec("Завести helper inorder", "Опишите вспомогательный метод void inorder(TreeNode node, List<Integer> values): при node == null он просто возвращается. Основной метод пока возвращает 0.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    return 0;
                }

                private static void inorder(TreeNode node, List<Integer> values) {
                    if (node == null) {
                        return;
                    }
                }
                """),
            new StepSpec("Обойти левое поддерево", "В helper вызовите inorder(node.left, values) после проверки на null — сначала обрабатывается левое поддерево. Основной метод пока возвращает 0.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    return 0;
                }

                private static void inorder(TreeNode node, List<Integer> values) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, values);
                }
                """),
            new StepSpec("Добавить значение узла", "После обхода левого поддерева добавьте node.val в values. Основной метод всё ещё возвращает 0.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    return 0;
                }

                private static void inorder(TreeNode node, List<Integer> values) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, values);
                    values.add(node.val);
                }
                """),
            new StepSpec("Обойти правое поддерево", "После добавления значения вызовите inorder(node.right, values) — обход всего дерева готов. Основной метод пока возвращает 0.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    return 0;
                }

                private static void inorder(TreeNode node, List<Integer> values) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, values);
                    values.add(node.val);
                    inorder(node.right, values);
                }
                """),
            new StepSpec("Заполнить список обходом", "В kthSmallest вызовите inorder(root, values), чтобы заполнить список значениями по возрастанию. Пока верните 0 как заглушку.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    inorder(root, values);
                    return 0;
                }

                private static void inorder(TreeNode node, List<Integer> values) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, values);
                    values.add(node.val);
                    inorder(node.right, values);
                }
                """),
            new StepSpec("Проверить границы k", "Если k < 1 или k > values.size(), верните -1. Для корректного k пока верните 0 как заглушку.", """
                public static int kthSmallest(TreeNode root, int k) {
                    List<Integer> values = new ArrayList<>();
                    inorder(root, values);
                    if (k < 1 || k > values.size()) {
                        return -1;
                    }
                    return 0;
                }

                private static void inorder(TreeNode node, List<Integer> values) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, values);
                    values.add(node.val);
                    inorder(node.right, values);
                }
                """),
            new StepSpec("Вернуть k-е значение", "Сохраните проверку границ: при k < 1 или k > values.size() верните -1. Иначе верните values.get(k - 1), потому что k отсчитывается от 1, а индексы списка — от 0.", """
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
                """)
        ));

        specs.put("tree-min-value", List.of(
            new StepSpec("Проверить пустое дерево", "Если root == null, верните 0 — отдельный случай пустого дерева. Для непустого дерева пока верните 0 как заглушку.", """
                public static int minValue(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести helper minNode", "Опишите вспомогательный метод private static int minNode(TreeNode node): для null он возвращает Integer.MAX_VALUE, а для непустого узла пока возвращает node.val. Публичный метод пока возвращает 0.", """
                public static int minValue(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }

                private static int minNode(TreeNode node) {
                    if (node == null) {
                        return Integer.MAX_VALUE;
                    }
                    return node.val;
                }
                """),
            new StepSpec("Получить минимумы детей", "В minNode для непустого узла получите минимумы левого и правого детей через рекурсивные вызовы. Возвращайте node.val как заглушку, а minValue пока вернёт 0.", """
                public static int minValue(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }

                private static int minNode(TreeNode node) {
                    if (node == null) {
                        return Integer.MAX_VALUE;
                    }
                    int left = minNode(node.left);
                    int right = minNode(node.right);
                    return node.val;
                }
                """),
            new StepSpec("Вернуть минимум дерева", "Публичный minValue возвращает minNode(root), а minNode — минимум из node.val и минимумов детей через Math.min.", """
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
                """)
        ));

        specs.put("tree-symmetric", List.of(
            new StepSpec("Проверить пустое дерево", "Если root == null, верните true — пустое дерево симметрично. Для непустого дерева пока верните false как заглушку.", """
                public static boolean isSymmetric(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Завести helper mirror", "Опишите helper mirror(left, right): если оба узла null, верните true; для остальных случаев пока возвращайте false. Для непустого дерева основной метод по-прежнему возвращает false (для null — true из шага 1).", """
                public static boolean isSymmetric(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    return false;
                }

                private static boolean mirror(TreeNode left, TreeNode right) {
                    if (left == null && right == null) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Обработать один пустой узел", "Если ровно один из узлов null, верните false — зеркальной пары нет. Для непустого дерева основной метод по-прежнему возвращает false (для null — true из шага 1).", """
                public static boolean isSymmetric(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    return false;
                }

                private static boolean mirror(TreeNode left, TreeNode right) {
                    if (left == null && right == null) {
                        return true;
                    }
                    if (left == null || right == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Сравнить значения узлов", "Если left.val != right.val, верните false. Для непустого дерева основной метод по-прежнему возвращает false (для null — true из шага 1).", """
                public static boolean isSymmetric(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    return false;
                }

                private static boolean mirror(TreeNode left, TreeNode right) {
                    if (left == null && right == null) {
                        return true;
                    }
                    if (left == null || right == null) {
                        return false;
                    }
                    if (left.val != right.val) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Сравнить внешние и внутренние пары", "Верните mirror(left.left, right.right) && mirror(left.right, right.left). Для непустого дерева основной метод по-прежнему возвращает false (для null — true из шага 1).", """
                public static boolean isSymmetric(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    return false;
                }

                private static boolean mirror(TreeNode left, TreeNode right) {
                    if (left == null && right == null) {
                        return true;
                    }
                    if (left == null || right == null) {
                        return false;
                    }
                    if (left.val != right.val) {
                        return false;
                    }
                    return mirror(left.left, right.right) && mirror(left.right, right.left);
                }
                """),
            new StepSpec("Вернуть проверку зеркальности", "В isSymmetric верните root == null || mirror(root.left, root.right): пустое дерево симметрично, иначе сравниваются левое и правое поддеревья.", """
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
                """)
        ));
    }
}
