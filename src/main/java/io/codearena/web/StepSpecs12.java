package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs12 {

    private StepSpecs12() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-average", List.of(
            new StepSpec("Обработать пустой массив",
                "Проверьте, что массив не null и не пуст: для таких входов сразу верните 0.0. Для непустого массива пока верните заглушку 0.0, не выполняя деление.",
                """
                public static double average(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0.0;
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Завести double sum",
                "После проверки пустого массива заведите накопитель `double sum = 0.0`, чтобы сохранить дробную часть. Метод на этом шаге по-прежнему возвращает заглушку 0.0.",
                """
                public static double average(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    return 0.0;
                }
                """),
            new StepSpec("Просуммировать элементы массива",
                "Пройдите по массиву циклом for-each и накапливайте сумму в `sum`. Среднее ещё не вычисляйте — верните заглушку 0.0.",
                """
                public static double average(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    for (int num : nums) {
                        sum += num;
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Разделить сумму на длину",
                "Вычислите среднее как `double average = sum / nums.length`; так как `sum` типа double, деление будет вещественным. На этом шаге ещё не возвращайте результат — верните заглушку 0.0.",
                """
                public static double average(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    for (int num : nums) {
                        sum += num;
                    }
                    double average = sum / nums.length;
                    return 0.0;
                }
                """),
            new StepSpec("Вернуть среднее значение",
                "Верните вычисленное на предыдущем шаге значение `average`; для массива `[1, 2]` получится 1.5.",
                """
                public static double average(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    for (int num : nums) {
                        sum += num;
                    }
                    double average = sum / nums.length;
                    return average;
                }
                """)
        ));

        specs.put("algo-duplicate", List.of(
            new StepSpec("Отсечь короткие массивы",
                "Если массив null или содержит меньше двух элементов, верните false. Для остальных входов пока верните заглушку false.",
                """
                public static boolean containsDuplicate(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Создать множество seen",
                "Создайте пустое множество `Set<Integer> seen = new HashSet<>()` для уже просмотренных чисел. Поиск дубликатов ещё не выполняйте — верните заглушку false.",
                """
                public static boolean containsDuplicate(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    return false;
                }
                """),
            new StepSpec("Перебрать массив",
                "Пройдите по массиву циклом for-each и складывайте числа в `seen`, пока не проверяя повторы. Метод на этом шаге всё ещё возвращает false.",
                """
                public static boolean containsDuplicate(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    for (int num : nums) {
                        seen.add(num);
                    }
                    return false;
                }
                """),
            new StepSpec("Вернуть true при повторе",
                "Если `seen.add(num)` вернул false, число уже встречалось — сразу верните true. Если цикл завершился без повторов, пока верните заглушку true; финальный возврат false добавим на следующем шаге.",
                """
                public static boolean containsDuplicate(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    for (int num : nums) {
                        if (!seen.add(num)) {
                            return true;
                        }
                    }
                    return true;
                }
                """),
            new StepSpec("Вернуть false без повторов",
                "После цикла верните false, если ни одно число не повторилось; пустой массив и массив из одного элемента тоже дают false.",
                """
                public static boolean containsDuplicate(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return false;
                    }
                    Set<Integer> seen = new HashSet<>();
                    for (int num : nums) {
                        if (!seen.add(num)) {
                            return true;
                        }
                    }
                    return false;
                }
                """)
        ));

        specs.put("algo-merge", List.of(
            new StepSpec("Создать result и указатели",
                "Создайте массив `result` длиной `first.length + second.length` и три указателя `i`, `j`, `k`, равные нулю. Пока верните `result` с нулями.",
                """
                public static int[] mergeSorted(int[] first, int[] second) {
                    int[] result = new int[first.length + second.length];
                    int i = 0;
                    int j = 0;
                    int k = 0;
                    return result;
                }
                """),
            new StepSpec("Сравнивать элементы в цикле",
                "Запустите цикл `while`, пока `i < first.length` и `j < second.length`, сравнивая `first[i]` и `second[j]` и продвигая указатель меньшего элемента. В `result` пока не записывайте — верните массив нужной длины с нулями.",
                """
                public static int[] mergeSorted(int[] first, int[] second) {
                    int[] result = new int[first.length + second.length];
                    int i = 0;
                    int j = 0;
                    int k = 0;
                    while (i < first.length && j < second.length) {
                        if (first[i] <= second[j]) {
                            i++;
                        } else {
                            j++;
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Записывать меньший элемент",
                "В цикле записывайте в `result[k++]` меньший из `first[i]` и `second[j]`, сдвигая соответствующий указатель; при равенстве выбирайте элемент из `first`. Остатки массивов пока не дописывайте — верните частично заполненный `result`.",
                """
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
                    return result;
                }
                """),
            new StepSpec("Дописать остаток first",
                "После основного цикла скопируйте оставшиеся элементы `first`, пока `i < first.length`. Остаток `second` ещё не дописывайте и верните `result`.",
                """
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
                    return result;
                }
                """),
            new StepSpec("Дописать остаток second",
                "Допишите оставшиеся элементы `second`, пока `j < second.length`, чтобы `result` заполнился целиком. Возврат результата оставьте на следующий шаг — пока верните пустую заглушку `new int[0]`.",
                """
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
                    return new int[0];
                }
                """),
            new StepSpec("Вернуть готовый result",
                "Верните `result`: оба остатка уже скопированы, поэтому массив отсортирован и содержит все элементы обоих входных массивов.",
                """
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
                """)
        ));

        specs.put("lc-parentheses-generate", List.of(
            new StepSpec("Создать result и проверить n",
                "Создайте пустой список `result` и при `n < 0` сразу верните его. Для неотрицательных `n` пока верните пустой список-заглушку.",
                """
                public static List<String> generateParenthesis(int n) {
                    List<String> result = new ArrayList<>();
                    if (n < 0) {
                        return result;
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить базовый случай backtrack",
                "Опишите вспомогательный метод `backtrack`: когда длина `current` равна `2 * max`, добавьте строку в `result` и выйдите из рекурсии. Основной метод пока не вызывает helper и возвращает пустой список.",
                """
                public static List<String> generateParenthesis(int n) {
                    List<String> result = new ArrayList<>();
                    if (n < 0) {
                        return result;
                    }
                    return result;
                }

                private static void backtrack(List<String> result, String current, int open, int close, int max) {
                    if (current.length() == max * 2) {
                        result.add(current);
                        return;
                    }
                }
                """),
            new StepSpec("Открывать новую скобку",
                "В `backtrack` добавьте ветку с открывающей скобкой: если `open < max`, рекурсивно вызовите helper, добавив символ открывающей скобки и увеличив `open`. Основной метод всё ещё возвращает пустой `result` без вызова helper.",
                """
                public static List<String> generateParenthesis(int n) {
                    List<String> result = new ArrayList<>();
                    if (n < 0) {
                        return result;
                    }
                    return result;
                }

                private static void backtrack(List<String> result, String current, int open, int close, int max) {
                    if (current.length() == max * 2) {
                        result.add(current);
                        return;
                    }
                    if (open < max) {
                        backtrack(result, current + "(", open + 1, close, max);
                    }
                }
                """),
            new StepSpec("Закрывать открытую скобку",
                "Добавьте в `backtrack` ветку с закрывающей скобкой: если `close < open`, рекурсивно вызовите helper, добавив закрывающую скобку и увеличив `close`. Основной метод по-прежнему не вызывает helper и возвращает пустой список.",
                """
                public static List<String> generateParenthesis(int n) {
                    List<String> result = new ArrayList<>();
                    if (n < 0) {
                        return result;
                    }
                    return result;
                }

                private static void backtrack(List<String> result, String current, int open, int close, int max) {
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
                """),
            new StepSpec("Запустить backtrack в generateParenthesis",
                "В `generateParenthesis` после проверки `n < 0` вызовите `backtrack(result, \"\", 0, 0, n)`, чтобы заполнить `result`. Возврат списка оставьте на следующий шаг — пока верните пустой список-заглушку `List.of()`.",
                """
                public static List<String> generateParenthesis(int n) {
                    List<String> result = new ArrayList<>();
                    if (n < 0) {
                        return result;
                    }
                    backtrack(result, "", 0, 0, n);
                    return List.of();
                }

                private static void backtrack(List<String> result, String current, int open, int close, int max) {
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
                """),
            new StepSpec("Вернуть список комбинаций",
                "Верните заполненный `result`: при `n = 0` базовый случай сразу добавит пустую строку, а при положительном `n` список содержит все корректные комбинации скобок.",
                """
                public static List<String> generateParenthesis(int n) {
                    List<String> result = new ArrayList<>();
                    if (n < 0) {
                        return result;
                    }
                    backtrack(result, "", 0, 0, n);
                    return result;
                }

                private static void backtrack(List<String> result, String current, int open, int close, int max) {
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
                """)
        ));

        specs.put("os-employee-count-by-department", List.of(
            new StepSpec("Открыть поток и вызвать groupingBy",
                "Откройте `employees.stream()` и вызовите `collect(Collectors.groupingBy(...))`, используя временные заглушки для классификатора и подсчёта, чтобы код компилировался. Результат пока не возвращайте — верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Long> countByDepartment(List<Employee> employees) {
                    employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> "",
                            Collectors.summingLong(employee -> 0L)));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Указать классификатор отдела",
                "Замените классификатор на `employee -> employee.department`, чтобы ключом карты стал отдел сотрудника. Подсчёт всё ещё заглушечный, а метод возвращает пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Long> countByDepartment(List<Employee> employees) {
                    employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            Collectors.summingLong(employee -> 0L)));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Передать фабрику TreeMap",
                "Добавьте фабрику `TreeMap::new`, чтобы ключи-отделы шли по алфавиту. Значения пока равны нулю из-за заглушки вместо подсчёта; верните полученную карту.",
                """
                public static Map<String, Long> countByDepartment(List<Employee> employees) {
                    return employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            TreeMap::new,
                            Collectors.summingLong(employee -> 0L)));
                }
                """),
            new StepSpec("Заменить downstream на counting",
                "Замените заглушку на `Collectors.counting()`, чтобы получить `Long` с количеством сотрудников в каждом отделе, и сохраните карту в переменную `result`. Возврат оставьте на следующий шаг — пока верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Long> countByDepartment(List<Employee> employees) {
                    Map<String, Long> result = employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            TreeMap::new,
                            Collectors.counting()));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Вернуть таблицу отделов",
                "Верните сохранённую `Map<String, Long>` с количеством сотрудников по отделам; для пустого списка сотрудников результат будет пустой `TreeMap`.",
                """
                public static Map<String, Long> countByDepartment(List<Employee> employees) {
                    Map<String, Long> result = employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            TreeMap::new,
                            Collectors.counting()));
                    return result;
                }
                """)
        ));

        specs.put("os-order-max-amount", List.of(
            new StepSpec("Извлечь суммы заказов",
                "Откройте `orders.stream()` и примените `mapToInt(order -> order.amount)`, чтобы получить поток сумм заказов. Терминальную операцию ещё не вызывайте — верните заглушку 0.",
                """
                public static int maxAmount(List<Order> orders) {
                    orders.stream()
                        .mapToInt(order -> order.amount);
                    return 0;
                }
                """),
            new StepSpec("Вызвать max для OptionalInt",
                "Добавьте к потоку сумм операцию `.max()`, которая возвращает `OptionalInt` и пуста для пустого списка. Результат пока не используйте — верните заглушку 0.",
                """
                public static int maxAmount(List<Order> orders) {
                    orders.stream()
                        .mapToInt(order -> order.amount)
                        .max();
                    return 0;
                }
                """),
            new StepSpec("Закрыть пустой случай через orElse",
                "Добавьте `.orElse(0)`: для пустого потока получится 0, а для непустого — реальный максимум, даже если он отрицательный, и сохраните результат в переменную `result`. Возврат оставьте на следующий шаг — пока верните заглушку 0.",
                """
                public static int maxAmount(List<Order> orders) {
                    int result = orders.stream()
                        .mapToInt(order -> order.amount)
                        .max()
                        .orElse(0);
                    return 0;
                }
                """),
            new StepSpec("Вернуть максимальную сумму",
                "Верните сохранённый в `result` максимум; если список заказов пуст, метод должен вернуть 0.",
                """
                public static int maxAmount(List<Order> orders) {
                    int result = orders.stream()
                        .mapToInt(order -> order.amount)
                        .max()
                        .orElse(0);
                    return result;
                }
                """)
        ));

        specs.put("os-product-cheap-names", List.of(
            new StepSpec("Отфильтровать товары по цене",
                "Откройте `products.stream()` и оставьте товары с ценой не больше `maxPrice` включительно через `.filter(...)`. Названия ещё не извлекайте — верните пустой список-заглушку.",
                """
                public static List<String> cheapNames(List<Product> products, double maxPrice) {
                    products.stream()
                        .filter(product -> product.price <= maxPrice);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь названия товаров",
                "Добавьте `.map(product -> product.name)`, чтобы получить поток названий подходящих товаров. Собирать результат в список ещё рано — верните пустой список-заглушку.",
                """
                public static List<String> cheapNames(List<Product> products, double maxPrice) {
                    products.stream()
                        .filter(product -> product.price <= maxPrice)
                        .map(product -> product.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать названия в список",
                "Соберите поток названий в список через `.toList()` и верните его; для пустого списка товаров результат будет пустым.",
                """
                public static List<String> cheapNames(List<Product> products, double maxPrice) {
                    return products.stream()
                        .filter(product -> product.price <= maxPrice)
                        .map(product -> product.name)
                        .toList();
                }
                """)
        ));

        specs.put("stream-characters", List.of(
            new StepSpec("Проверить строку на null",
                "Если строка равна null, верните пустой список `List.of()`. Для не-null строк пока тоже возвращайте пустой список-заглушку.",
                """
                public static List<String> characters(String s) {
                    if (s == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Получить коды символов",
                "После проверки на null вызовите `s.chars()`, чтобы получить `IntStream` числовых кодов символов. Список пока не собирайте — верните пустой список-заглушку.",
                """
                public static List<String> characters(String s) {
                    if (s == null) {
                        return List.of();
                    }
                    s.chars();
                    return List.of();
                }
                """),
            new StepSpec("Преобразовать коды в строки",
                "Преобразуйте каждый код обратно в односимвольную строку через `mapToObj(c -> String.valueOf((char) c))`. Терминальную сборку ещё не выполняйте — верните пустой список-заглушку.",
                """
                public static List<String> characters(String s) {
                    if (s == null) {
                        return List.of();
                    }
                    s.chars().mapToObj(c -> String.valueOf((char) c));
                    return List.of();
                }
                """),
            new StepSpec("Собрать список символов",
                "Соберите поток в список через `.toList()` и верните его; пустая строка даст пустой результат.",
                """
                public static List<String> characters(String s) {
                    if (s == null) {
                        return List.of();
                    }
                    return s.chars()
                        .mapToObj(c -> String.valueOf((char) c))
                        .toList();
                }
                """)
        ));

        specs.put("stream-first-even", List.of(
            new StepSpec("Обработать null во входе",
                "Если список равен null, верните `Optional.empty()`. Для не-null списка пока тоже возвращайте `Optional.empty()` как заглушку. Пустой `Optional` в тестах и примерах показывается как `null`.",
                """
                public static Optional<Integer> firstEven(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    return Optional.empty();
                }
                """),
            new StepSpec("Открыть поток чисел",
                "После проверки на null откройте поток `numbers.stream()`. Поиск чётного ещё не выполняйте — верните `Optional.empty()` как заглушку. Пустой `Optional` в тестах и примерах показывается как `null`.",
                """
                public static Optional<Integer> firstEven(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    numbers.stream();
                    return Optional.empty();
                }
                """),
            new StepSpec("Отфильтровать чётные числа",
                "Оставьте в потоке только чётные числа через `filter(n -> n % 2 == 0)` — ноль и отрицательные чётные тоже подходят. Пока возвращайте `Optional.empty()` как заглушку. Пустой `Optional` в тестах и примерах показывается как `null`.",
                """
                public static Optional<Integer> firstEven(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    numbers.stream()
                        .filter(n -> n % 2 == 0);
                    return Optional.empty();
                }
                """),
            new StepSpec("Найти первый чётный",
                "Вызовите `findFirst()`, чтобы получить первый чётный по порядку списка в виде `Optional`, и сохраните его в переменную `result`; возврат оставьте на следующий шаг, пока вернув заглушку `Optional.empty()`. Пустой `Optional` в тестах и примерах показывается как `null`.",
                """
                public static Optional<Integer> firstEven(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    Optional<Integer> result = numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .findFirst();
                    return Optional.empty();
                }
                """),
            new StepSpec("Вернуть найденный Optional",
                "Верните сохранённый в `result` `Optional` как есть: для пустого списка и списка без чётных он останется пустым, а для списка с чётными содержит первое подходящее число. Пустой `Optional` в тестах и примерах показывается как `null`.",
                """
                public static Optional<Integer> firstEven(List<Integer> numbers) {
                    if (numbers == null) {
                        return Optional.empty();
                    }
                    Optional<Integer> result = numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .findFirst();
                    return result;
                }
                """)
        ));

        specs.put("stream-frequent", List.of(
            new StepSpec("Отсечь пустой ввод",
                "Если список событий null или пуст, сразу верните `List.of()`. Для непустого списка пока возвращайте пустой список-заглушку.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Нормализовать строки логинов",
                "Откройте поток `loginEvents.stream()` и нормализуйте каждую строку: обрежьте пробелы `trim()` и приведите к нижнему регистру `toLowerCase()`. Возвращайте пустой список-заглушку.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase);
                    return List.of();
                }
                """),
            new StepSpec("Отбросить пустые строки",
                "Отбросьте пустые после обрезки строки через `.filter(s -> !s.isEmpty())`. Результат пока не собирайте — верните пустой список.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty());
                    return List.of();
                }
                """),
            new StepSpec("Посчитать частоты логинов",
                "Посчитайте частоты нормализованных строк через `.collect(Collectors.groupingBy(s -> s, Collectors.counting()))` и сохраните карту в `counts`. Пока возвращайте пустой список-заглушку.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    Map<String, Long> counts = loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                    return List.of();
                }
                """),
            new StepSpec("Перейти к потоку пар",
                "Перейдите к потоку пар из полученной карты через `counts.entrySet().stream()`. Фильтрацию и сборку ещё не выполняйте — верните пустой список-заглушку.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    Map<String, Long> counts = loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                    counts.entrySet().stream();
                    return List.of();
                }
                """),
            new StepSpec("Отфильтровать по порогу minCount",
                "Оставьте только записи с частотой не меньше `minCount` через `.filter(e -> e.getValue() >= minCount)`. Пока возвращайте пустой список-заглушку.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    Map<String, Long> counts = loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                    counts.entrySet().stream()
                        .filter(e -> e.getValue() >= minCount);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь логины из пар",
                "Извлеките из каждой пары логин через `.map(Map.Entry::getKey)`. Сортировку и сборку ещё не выполняйте — верните пустой список.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    Map<String, Long> counts = loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                    counts.entrySet().stream()
                        .filter(e -> e.getValue() >= minCount)
                        .map(Map.Entry::getKey);
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать логины по алфавиту",
                "Отсортируйте логины по алфавиту через `.sorted()`. Пока не собирайте поток в список — верните пустой список-заглушку.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    Map<String, Long> counts = loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                    counts.entrySet().stream()
                        .filter(e -> e.getValue() >= minCount)
                        .map(Map.Entry::getKey)
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать частые логины в список",
                "Соберите отсортированные логины через `.toList()` и верните результат; если подходящих логинов нет, вернётся пустой список.",
                """
                public static List<String> frequentUsers(List<String> loginEvents, int minCount) {
                    if (loginEvents == null || loginEvents.isEmpty()) {
                        return List.of();
                    }
                    Map<String, Long> counts = loginEvents.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                    return counts.entrySet().stream()
                        .filter(e -> e.getValue() >= minCount)
                        .map(Map.Entry::getKey)
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("stream-none-empty", List.of(
            new StepSpec("Проверить список на null",
                "Если список равен null, верните false. Для не-null списков пока возвращайте заглушку false.",
                """
                public static boolean noneEmpty(List<String> words) {
                    if (words == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Открыть поток слов",
                "После проверки на null откройте поток `words.stream()`. Проверку элементов ещё не выполняйте — верните заглушку false.",
                """
                public static boolean noneEmpty(List<String> words) {
                    if (words == null) {
                        return false;
                    }
                    words.stream();
                    return false;
                }
                """),
            new StepSpec("Проверить отсутствие пустых строк",
                "Вызовите `noneMatch(String::isEmpty)` у потока и сохраните результат в переменную `result`: true только если ни одна строка не пуста, при этом строка из пробелов считается непустой. Возврат оставьте на следующий шаг — пока верните заглушку false.",
                """
                public static boolean noneEmpty(List<String> words) {
                    if (words == null) {
                        return false;
                    }
                    boolean result = words.stream()
                        .noneMatch(String::isEmpty);
                    return false;
                }
                """),
            new StepSpec("Вернуть итоговый результат",
                "Верните сохранённый в `result` результат проверки `noneMatch`: пустой список даёт true, а список с пустой строкой — false.",
                """
                public static boolean noneEmpty(List<String> words) {
                    if (words == null) {
                        return false;
                    }
                    boolean result = words.stream()
                        .noneMatch(String::isEmpty);
                    return result;
                }
                """)
        ));

        specs.put("stream-salary-dept", List.of(
            new StepSpec("Обработать null-список записей",
                "Если `records == null`, верните пустую `TreeMap`. Для непустого списка пока возвращайте пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Обрезать пробелы в строках",
                "Откройте поток `records.stream()` и обрежьте пробелы по краям каждой строки через `.map(String::trim)`. Записи пока не разбирайте — верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    records.stream()
                        .map(String::trim);
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Отбросить пустые строки",
                "Отбросьте пустые после обрезки строки через `.filter(s -> !s.isEmpty())`. Результат пока не собирайте — верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    records.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty());
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Разбить записи по точке с запятой",
                "Разбейте каждую запись на части через `.map(s -> s.split(\";\"))`. Проверку количества частей ещё не делайте — верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    records.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(s -> s.split(";"));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Оставить записи с тремя полями",
                "Оставьте только строки, где частей не меньше трёх, через `.filter(parts -> parts.length >= 3)`. Сборку отчёта ещё не выполняйте — верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    records.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(s -> s.split(";"))
                        .filter(parts -> parts.length >= 3);
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Сгруппировать зарплаты по отделам",
                "Соберите отчёт через `Collectors.groupingBy`: ключ — отдел в нижнем регистре без лишних пробелов, фабрика карты — `TreeMap::new`, downstream — сумма зарплат `Collectors.summingInt`, и сохраните карту в переменную `result`. Возврат оставьте на следующий шаг — пока верните пустую `TreeMap`-заглушку.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    Map<String, Integer> result = records.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(s -> s.split(";"))
                        .filter(parts -> parts.length >= 3)
                        .collect(Collectors.groupingBy(
                            parts -> parts[0].trim().toLowerCase(java.util.Locale.ROOT),
                            TreeMap::new,
                            Collectors.summingInt(parts -> Integer.parseInt(parts[2].trim()))));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Вернуть TreeMap по отделам",
                "Верните сохранённый в `result` `TreeMap` с суммарным фондом оплаты по отделам: пустой список даст пустую таблицу, а ключи-отделы идут по алфавиту.",
                """
                public static Map<String, Integer> totalSalaryByDepartment(List<String> records) {
                    if (records == null) {
                        return new TreeMap<>();
                    }
                    Map<String, Integer> result = records.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(s -> s.split(";"))
                        .filter(parts -> parts.length >= 3)
                        .collect(Collectors.groupingBy(
                            parts -> parts[0].trim().toLowerCase(java.util.Locale.ROOT),
                            TreeMap::new,
                            Collectors.summingInt(parts -> Integer.parseInt(parts[2].trim()))));
                    return result;
                }
                """)
        ));

        specs.put("tree-count-level", List.of(
            new StepSpec("Проверить root и level",
                "Если `root == null` или `level < 0`, верните 0. Для остальных случаев пока возвращайте заглушку 0.",
                """
                public static int countAtLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть единицу на уровне ноль",
                "Добавьте базовый случай: если `level == 0`, этот узел стоит на нужном уровне, поэтому верните 1. Для уровней больше нуля пока возвращайте заглушку 0.",
                """
                public static int countAtLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    if (level == 0) {
                        return 1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно обойти детей",
                "В оставшемся случае рекурсивно вызовите `countAtLevel` для левого и правого ребёнка с уровнем `level - 1` и сохраните результаты в `left` и `right`. Сумму пока не возвращайте — верните заглушку 0.",
                """
                public static int countAtLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    if (level == 0) {
                        return 1;
                    }
                    int left = countAtLevel(root.left, level - 1);
                    int right = countAtLevel(root.right, level - 1);
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму left и right",
                "Верните сумму `left + right`: если уровень глубже дерева, обе ветки вернут 0 и метод вернёт 0.",
                """
                public static int countAtLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    if (level == 0) {
                        return 1;
                    }
                    int left = countAtLevel(root.left, level - 1);
                    int right = countAtLevel(root.right, level - 1);
                    return left + right;
                }
                """)
        ));

        specs.put("tree-max-path-sum", List.of(
            new StepSpec("Объявить поле best",
                "Поле `private static int best` для максимума объявлено в классе, поэтому в теле метода объявлять его повторно не нужно. В `maxPathSum` сбросьте `best` в 0 и пока верните заглушку 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    best = 0;
                    return 0;
                }
                """),
            new StepSpec("Описать helper gain",
                "Опишите вспомогательный метод `gain(TreeNode node)`: для `node == null` он возвращает 0, а для непустого узла пока возвращает его значение `node.val`. Метод `maxPathSum` всё ещё возвращает заглушку 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    return 0;
                }

                private static int gain(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    return node.val;
                }
                """),
            new StepSpec("Добавить левую ветку",
                "В `gain` получите вклад левой ветки и отбросьте отрицательный через `int left = Math.max(gain(node.left), 0)`. Пока возвращайте из helper `node.val + left`, а `maxPathSum` оставьте заглушкой 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    return 0;
                }

                private static int gain(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = Math.max(gain(node.left), 0);
                    return node.val + left;
                }
                """),
            new StepSpec("Добавить правую ветку",
                "Добавьте вклад правой ветки: `int right = Math.max(gain(node.right), 0)`. Пока helper по-прежнему возвращает `node.val + left`, а `maxPathSum` возвращает заглушку 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    return 0;
                }

                private static int gain(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = Math.max(gain(node.left), 0);
                    int right = Math.max(gain(node.right), 0);
                    return node.val + left;
                }
                """),
            new StepSpec("Обновить максимум через узел",
                "Обновите `best` путём через текущий узел: `best = Math.max(best, node.val + left + right)`. Возврат из helper пока оставьте `node.val + left`, а `maxPathSum` — заглушкой 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    return 0;
                }

                private static int gain(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = Math.max(gain(node.left), 0);
                    int right = Math.max(gain(node.right), 0);
                    best = Math.max(best, node.val + left + right);
                    return node.val + left;
                }
                """),
            new StepSpec("Вернуть лучшую ветку наверх",
                "Верните из `gain` вклад одной ветки наверх выражением `node.val + Math.max(left, right)`, чтобы родительский узел мог продолжить путь. `maxPathSum` пока возвращает заглушку 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    return 0;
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
                """),
            new StepSpec("Запустить gain из maxPathSum",
                "В `maxPathSum` инициализируйте `best = Integer.MIN_VALUE` и вызовите `gain(root)`, чтобы обойти дерево и обновить максимум — иначе путь из одних отрицательных узлов потеряется. Возврат результата оставьте на следующий шаг — пока верните заглушку 0.",
                """
                public static int maxPathSum(TreeNode root) {
                    best = Integer.MIN_VALUE;
                    gain(root);
                    return 0;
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
                """),
            new StepSpec("Вернуть максимум best",
                "Верните `best` с максимальной суммой пути; дерево не пустое, поэтому значение гарантированно обновляется во время обхода `gain`.",
                """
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
                """)
        ));

        specs.put("tree-path-sum", List.of(
            new StepSpec("Проверить пустое дерево",
                "Если `root == null`, верните false — пустое дерево пути не содержит. Для непустого дерева пока возвращайте заглушку false.",
                """
                public static boolean hasPathSum(TreeNode root, int targetSum) {
                    if (root == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Обработать лист дерева",
                "Если `root` — лист (оба ребёнка null), путь состоит из одного узла: верните `root.val == targetSum`. Для не-листа пока возвращайте заглушку false.",
                """
                public static boolean hasPathSum(TreeNode root, int targetSum) {
                    if (root == null) {
                        return false;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val == targetSum;
                    }
                    return false;
                }
                """),
            new StepSpec("Рекурсивно проверить детей",
                "Верните `true`, если подходит левое или правое поддерево с целью, уменьшенной на `root.val`: `hasPathSum(root.left, targetSum - root.val) || hasPathSum(root.right, targetSum - root.val)`.",
                """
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
                """)
        ));

        specs.put("tree-range-sum", List.of(
            new StepSpec("Проверить пустой узел",
                "Если `root == null`, верните 0. Для непустого дерева пока возвращайте заглушку 0.",
                """
                public static int rangeSumBst(TreeNode root, int low, int high) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Идти вправо при малом значении",
                "Если `root.val < low`, всё левое поддерево меньше `low`, поэтому верните `rangeSumBst(root.right, low, high)`. В остальных случаях пока возвращайте заглушку 0.",
                """
                public static int rangeSumBst(TreeNode root, int low, int high) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.val < low) {
                        return rangeSumBst(root.right, low, high);
                    }
                    return 0;
                }
                """),
            new StepSpec("Идти влево при большом значении",
                "Если `root.val > high`, всё правое поддерево больше `high`, поэтому верните `rangeSumBst(root.left, low, high)`. Для узлов внутри диапазона пока возвращайте заглушку 0.",
                """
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
                    return 0;
                }
                """),
            new StepSpec("Суммировать узлы в диапазоне",
                "Если значение узла попадает в `[low, high]`, верните `root.val` плюс суммы по левому и правому поддеревьям. Для узлов вне диапазона продолжайте спускаться только в нужную сторону.",
                """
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
                """)
        ));
    }
}
