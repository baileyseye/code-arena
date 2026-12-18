package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs16 {

    private StepSpecs16() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-count-occurrences", List.of(
            new StepSpec("Проверить массив на null", "Если nums равен null, верните 0. Для непустого массива на этом шаге тоже верните 0 — подсчёт появится позже.", """
                public static int countOccurrences(int[] nums, int target) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик совпадений", "Заведите int count = 0 — счётчик совпадений с target. Пока метод возвращает count, то есть 0 для любого входа.", """
                public static int countOccurrences(int[] nums, int target) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    return count;
                }
                """),
            new StepSpec("Пройти массив циклом", "Пройдите по всем элементам массива циклом for (int num : nums). Совпадения пока не считайте и верните count, равный 0.", """
                public static int countOccurrences(int[] nums, int target) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                    }
                    return count;
                }
                """),
            new StepSpec("Увеличивать count при совпадении", "Если num == target, увеличивайте count++. После цикла верните count — на этом шаге уже считается итоговое количество вхождений.", """
                public static int countOccurrences(int[] nums, int target) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num == target) {
                            count++;
                        }
                    }
                    return count;
                }
                """),
            new StepSpec("Проверить итоговый count", "Финальная проверка: код цикла уже готов, убедитесь, что метод возвращает count. Пустой массив и массив без target при этом дают 0.", """
                public static int countOccurrences(int[] nums, int target) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num == target) {
                            count++;
                        }
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-fizzbuzz", List.of(
            new StepSpec("Обработать неположительное n", "Если n <= 0, верните пустой список. Для положительного n на этом шаге тоже верните пустой список List.of().", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Создать список result", "Создайте изменяемый List<String> result = new ArrayList<>() для ответа по числам. Пока список пуст, верните его.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
                    List<String> result = new ArrayList<>();
                    return result;
                }
                """),
            new StepSpec("Пройти числа от 1 до n", "Пройдите циклом for (int i = 1; i <= n; i++) все числа от 1 до n включительно. Тело цикла пока пустое, метод возвращает пустой result.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
                    List<String> result = new ArrayList<>();
                    for (int i = 1; i <= n; i++) {
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять FizzBuzz для кратных 15", "Первым проверяйте i % 15 == 0 и для таких чисел добавляйте в result строку \"FizzBuzz\". Верните result; остальные числа пока не обрабатываются.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
                    List<String> result = new ArrayList<>();
                    for (int i = 1; i <= n; i++) {
                        if (i % 15 == 0) {
                            result.add("FizzBuzz");
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять Fizz для кратных 3", "Иначе, если i % 3 == 0, добавляйте в result строку \"Fizz\". Верните result; кратные 5 и обычные числа пока пропускаются.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
                    List<String> result = new ArrayList<>();
                    for (int i = 1; i <= n; i++) {
                        if (i % 15 == 0) {
                            result.add("FizzBuzz");
                        } else if (i % 3 == 0) {
                            result.add("Fizz");
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять Buzz для кратных 5", "Иначе, если i % 5 == 0, добавляйте в result строку \"Buzz\". Верните result; обычные числа пока не добавляются.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
                    List<String> result = new ArrayList<>();
                    for (int i = 1; i <= n; i++) {
                        if (i % 15 == 0) {
                            result.add("FizzBuzz");
                        } else if (i % 3 == 0) {
                            result.add("Fizz");
                        } else if (i % 5 == 0) {
                            result.add("Buzz");
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять обычные числа строкой", "В оставшемся случае добавляйте String.valueOf(i) — число строкой. После цикла верните result с полным ответом.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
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
                """),
            new StepSpec("Проверить итоговый result", "Финальная проверка: код цикла уже готов, убедитесь, что метод возвращает result с числами от 1 до n по порядку. Для неположительного n остаётся пустой список.", """
                public static List<String> fizzBuzz(int n) {
                    if (n <= 0) {
                        return List.of();
                    }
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
                """)
        ));

        specs.put("algo-majority", List.of(
            new StepSpec("Завести кандидата и счётчик", "Заведите кандидата int candidate = nums[0] и счётчик int count = 0. Пока метод возвращает заглушку 0.", """
                public static int majorityElement(int[] nums) {
                    int candidate = nums[0];
                    int count = 0;
                    return 0;
                }
                """),
            new StepSpec("Пройти массив по элементам", "Пройдите по массиву циклом for (int num : nums). Голосование пока не выполняйте и верните 0.", """
                public static int majorityElement(int[] nums) {
                    int candidate = nums[0];
                    int count = 0;
                    for (int num : nums) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Назначать кандидата при count == 0", "Если count == 0, назначайте кандидатом текущий элемент: candidate = num. Метод пока возвращает 0.", """
                public static int majorityElement(int[] nums) {
                    int candidate = nums[0];
                    int count = 0;
                    for (int num : nums) {
                        if (count == 0) {
                            candidate = num;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Обновлять счётчик голосов", "Если num == candidate, увеличивайте count, иначе уменьшайте его на 1: голоса взаимно уничтожаются. Метод пока возвращает 0.", """
                public static int majorityElement(int[] nums) {
                    int candidate = nums[0];
                    int count = 0;
                    for (int num : nums) {
                        if (count == 0) {
                            candidate = num;
                        }
                        if (num == candidate) {
                            count++;
                        } else {
                            count--;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть кандидата большинства", "После цикла верните candidate — элемент большинства не может быть полностью уничтожен. Это финальное поведение задачи.", """
                public static int majorityElement(int[] nums) {
                    int candidate = nums[0];
                    int count = 0;
                    for (int num : nums) {
                        if (count == 0) {
                            candidate = num;
                        }
                        if (num == candidate) {
                            count++;
                        } else {
                            count--;
                        }
                    }
                    return candidate;
                }
                """)
        ));

        specs.put("algo-replace-elements", List.of(
            new StepSpec("Обработать null и пустой массив", "Если nums == null или nums.length == 0, верните new int[0]. Для непустого массива пока верните массив нулей той же длины.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    return new int[nums.length];
                }
                """),
            new StepSpec("Создать result и задать последний элемент", "Создайте int[] result длины nums.length и запишите result[nums.length - 1] = -1. Остальные элементы пока остаются нулями, верните result.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    result[nums.length - 1] = -1;
                    return result;
                }
                """),
            new StepSpec("Запомнить maxRight", "Заведите int maxRight = nums[nums.length - 1] — максимум справа от позиции length - 2. Возвращаемый result пока не меняется.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    result[nums.length - 1] = -1;
                    int maxRight = nums[nums.length - 1];
                    return result;
                }
                """),
            new StepSpec("Пройти справа налево", "Пройдите по индексам справа налево: for (int i = nums.length - 2; i >= 0; i--). Тело цикла пока пустое, верните result.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    result[nums.length - 1] = -1;
                    int maxRight = nums[nums.length - 1];
                    for (int i = nums.length - 2; i >= 0; i--) {
                    }
                    return result;
                }
                """),
            new StepSpec("Заполнять result максимумом справа", "В цикле записывайте уже известный максимум: result[i] = maxRight. Обновление максимума появится на следующем шаге, верните result.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    result[nums.length - 1] = -1;
                    int maxRight = nums[nums.length - 1];
                    for (int i = nums.length - 2; i >= 0; i--) {
                        result[i] = maxRight;
                    }
                    return result;
                }
                """),
            new StepSpec("Обновлять максимум с учётом nums[i]", "После записи обновляйте maxRight = Math.max(maxRight, nums[i]). Верните result — теперь он заполнен полностью.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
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
                """),
            new StepSpec("Проверить итоговый result", "Финальная проверка: код цикла уже готов, убедитесь, что метод возвращает result, где последний элемент равен -1, а остальные — максимум справа.", """
                public static int[] replaceElements(int[] nums) {
                    if (nums == null || nums.length == 0) {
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
                """)
        ));

        specs.put("algo-union-sorted", List.of(
            new StepSpec("Заменить null на пустой массив", "Если first или second равен null, замените его на new int[0]. Пока метод возвращает пустой массив new int[0].", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Завести указатели и список", "Заведите указатели int i = 0 и int j = 0, а также List<Integer> result = new ArrayList<>(). Метод пока возвращает пустой массив.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    return new int[0];
                }
                """),
            new StepSpec("Запустить цикл слияния", "Пока i < first.length && j < second.length, прочитайте first[i] и second[j] в left и right. На этом шаге цикл сразу прерывается, а метод возвращает пустой массив.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    while (i < first.length && j < second.length) {
                        int left = first[i];
                        int right = second[j];
                        break;
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Добавлять меньший из first", "Если first[i] < second[j], добавляйте first[i] в result (если он отличается от последнего) и сдвигайте i. Остальные случаи пока не обрабатываются, метод возвращает пустой массив.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    while (i < first.length && j < second.length) {
                        if (first[i] < second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Добавлять меньший из second", "Если first[i] > second[j], аналогично добавляйте second[j] при отличии от последнего в result и сдвигайте j. Метод пока возвращает пустой массив.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    while (i < first.length && j < second.length) {
                        if (first[i] < second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                        } else if (first[i] > second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != second[j]) {
                                result.add(second[j]);
                            }
                            j++;
                        } else {
                            break;
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Обрабатывать равные элементы", "Если first[i] == second[j], добавляйте значение один раз при отличии от последнего и сдвигайте оба указателя. Метод пока возвращает пустой массив.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    while (i < first.length && j < second.length) {
                        if (first[i] < second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                        } else if (first[i] > second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != second[j]) {
                                result.add(second[j]);
                            }
                            j++;
                        } else {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                            j++;
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Дописать остаток массивов", "Когда один массив закончился, пройдите остаток второго циклом while с той же проверкой на последний элемент result. Метод пока возвращает пустой массив.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    while (i < first.length && j < second.length) {
                        if (first[i] < second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                        } else if (first[i] > second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != second[j]) {
                                result.add(second[j]);
                            }
                            j++;
                        } else {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                            j++;
                        }
                    }
                    while (i < first.length) {
                        if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                            result.add(first[i]);
                        }
                        i++;
                    }
                    while (j < second.length) {
                        if (result.isEmpty() || result.get(result.size() - 1) != second[j]) {
                            result.add(second[j]);
                        }
                        j++;
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Скопировать список в массив", "Создайте int[] merged длины result.size(), скопируйте элементы и верните его — результат идёт по возрастанию без повторов.", """
                public static int[] unionSorted(int[] first, int[] second) {
                    if (first == null) {
                        first = new int[0];
                    }
                    if (second == null) {
                        second = new int[0];
                    }
                    int i = 0;
                    int j = 0;
                    List<Integer> result = new ArrayList<>();
                    while (i < first.length && j < second.length) {
                        if (first[i] < second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                        } else if (first[i] > second[j]) {
                            if (result.isEmpty() || result.get(result.size() - 1) != second[j]) {
                                result.add(second[j]);
                            }
                            j++;
                        } else {
                            if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                                result.add(first[i]);
                            }
                            i++;
                            j++;
                        }
                    }
                    while (i < first.length) {
                        if (result.isEmpty() || result.get(result.size() - 1) != first[i]) {
                            result.add(first[i]);
                        }
                        i++;
                    }
                    while (j < second.length) {
                        if (result.isEmpty() || result.get(result.size() - 1) != second[j]) {
                            result.add(second[j]);
                        }
                        j++;
                    }
                    int[] merged = new int[result.size()];
                    for (int k = 0; k < result.size(); k++) {
                        merged[k] = result.get(k);
                    }
                    return merged;
                }
                """)
        ));

        specs.put("os-order-count-by-customer", List.of(
            new StepSpec("Открыть поток и вернуть заглушку", "Откройте orders.stream() как основу для будущей группировки. На этом шаге верните пустую заготовку new TreeMap<>(); вызов collect(Collectors.groupingBy(...)) появится на следующем шаге.", """
                public static Map<String, Long> countByCustomer(List<Order> orders) {
                    orders.stream();
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Сгруппировать заказы по customer", "Классификатор ключа — order -> order.customer: сгруппируйте заказы через .collect(Collectors.groupingBy(order -> order.customer)). Метод по-прежнему возвращает пустую таблицу TreeMap.", """
                public static Map<String, Long> countByCustomer(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(order -> order.customer));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Задать фабрику TreeMap", "Передайте в groupingBy фабрику TreeMap::new, чтобы клиенты шли по алфавиту; временно используйте downstream Collectors.toList(). Метод пока возвращает пустую таблицу.", """
                public static Map<String, Long> countByCustomer(List<Order> orders) {
                    Map<String, List<Order>> grouped = orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.customer,
                            TreeMap::new,
                            Collectors.toList()));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Посчитать количество через counting", "Замените downstream на Collectors.counting(), чтобы получить Long с числом заказов клиента. Верните полученную Map<String, Long>.", """
                public static Map<String, Long> countByCustomer(List<Order> orders) {
                    Map<String, Long> counts = orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.customer,
                            TreeMap::new,
                            Collectors.counting()));
                    return counts;
                }
                """),
            new StepSpec("Вернуть таблицу подсчётов", "Верните Map<String, Long> из потока; пустой вход даст пустую таблицу TreeMap. Это финальное поведение задачи.", """
                public static Map<String, Long> countByCustomer(List<Order> orders) {
                    return orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.customer,
                            TreeMap::new,
                            Collectors.counting()));
                }
                """)
        ));

        specs.put("os-student-average-grade", List.of(
            new StepSpec("Извлечь оценки через mapToInt", "Откройте students.stream() и извлеките оценки через .mapToInt(student -> student.grade). Пока метод возвращает заглушку 0.0.", """
                public static double averageGrade(List<Student> students) {
                    students.stream()
                        .mapToInt(student -> student.grade);
                    return 0.0;
                }
                """),
            new StepSpec("Вызвать average", "Вызовите .average() у потока оценок — он вернёт OptionalDouble, пустой для пустого списка. Метод пока возвращает 0.0.", """
                public static double averageGrade(List<Student> students) {
                    students.stream()
                        .mapToInt(student -> student.grade)
                        .average();
                    return 0.0;
                }
                """),
            new StepSpec("Закрыть пустой случай через orElse", "Добавьте .orElse(0.0), чтобы пустой поток давал 0.0. Верните полученное среднее значение.", """
                public static double averageGrade(List<Student> students) {
                    double result = students.stream()
                        .mapToInt(student -> student.grade)
                        .average()
                        .orElse(0.0);
                    return result;
                }
                """),
            new StepSpec("Проверить итоговое среднее", "Финальная проверка: верните значение, полученное из .average().orElse(0.0); для пустого списка это 0.0, деление вещественное.", """
                public static double averageGrade(List<Student> students) {
                    double result = students.stream()
                        .mapToInt(student -> student.grade)
                        .average()
                        .orElse(0.0);
                    return result;
                }
                """)
        ));

        specs.put("os-user-active-names", List.of(
            new StepSpec("Отфильтровать активных пользователей", "Откройте users.stream() и оставьте только активных: .filter(user -> user.active). Метод пока возвращает пустой список List.of().", """
                public static List<String> activeNames(List<User> users) {
                    users.stream()
                        .filter(user -> user.active);
                    return List.of();
                }
                """),
            new StepSpec("Преобразовать пользователей в имена", "Преобразуйте каждого пользователя в имя через .map(user -> user.name). Метод пока возвращает пустой список.", """
                public static List<String> activeNames(List<User> users) {
                    users.stream()
                        .filter(user -> user.active)
                        .map(user -> user.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать имена через toList", "Соберите имена через .toList() и верните список; при пустом входе или отсутствии активных получится пустой список.", """
                public static List<String> activeNames(List<User> users) {
                    return users.stream()
                        .filter(user -> user.active)
                        .map(user -> user.name)
                        .toList();
                }
                """)
        ));

        specs.put("stream-concat", List.of(
            new StepSpec("Обработать null во входе", "Если names == null, верните пустую строку. Для непустого списка на этом шаге тоже верните пустую строку.", """
                public static String concatNames(List<String> names) {
                    if (names == null) {
                        return "";
                    }
                    return "";
                }
                """),
            new StepSpec("Обрезать пробелы через trim", "Откройте поток names.stream() и обрежьте пробелы: .map(String::trim). Метод пока возвращает пустую строку.", """
                public static String concatNames(List<String> names) {
                    if (names == null) {
                        return "";
                    }
                    names.stream()
                        .map(String::trim);
                    return "";
                }
                """),
            new StepSpec("Привести имена к нижнему регистру", "Добавьте .map(String::toLowerCase), чтобы имена стали нижним регистром. Метод пока возвращает пустую строку.", """
                public static String concatNames(List<String> names) {
                    if (names == null) {
                        return "";
                    }
                    names.stream()
                        .map(String::trim)
                        .map(String::toLowerCase);
                    return "";
                }
                """),
            new StepSpec("Отбросить пустые строки", "Добавьте .filter(s -> !s.isEmpty()), чтобы пустые после trim строки не попадали в результат. Метод пока возвращает пустую строку.", """
                public static String concatNames(List<String> names) {
                    if (names == null) {
                        return "";
                    }
                    names.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty());
                    return "";
                }
                """),
            new StepSpec("Отсортировать имена по алфавиту", "Добавьте .sorted() для сортировки имён по алфавиту. Метод пока возвращает пустую строку.", """
                public static String concatNames(List<String> names) {
                    if (names == null) {
                        return "";
                    }
                    names.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .sorted();
                    return "";
                }
                """),
            new StepSpec("Склеить имена через запятую", "Соберите имена через .collect(Collectors.joining(\", \")) и верните строку; для пустого потока получится пустая строка.", """
                public static String concatNames(List<String> names) {
                    if (names == null) {
                        return "";
                    }
                    return names.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .sorted()
                        .collect(Collectors.joining(", "));
                }
                """)
        ));

        specs.put("stream-count-starting-with", List.of(
            new StepSpec("Проверить words и prefix на null", "Если words == null или prefix == null, верните 0L. Для остальных входов на этом шаге тоже верните 0L.", """
                public static long countStartingWith(List<String> words, String prefix) {
                    if (words == null || prefix == null) {
                        return 0L;
                    }
                    return 0L;
                }
                """),
            new StepSpec("Открыть поток words.stream", "Откройте поток words.stream(). Подсчёт пока не выполняйте и верните 0L.", """
                public static long countStartingWith(List<String> words, String prefix) {
                    if (words == null || prefix == null) {
                        return 0L;
                    }
                    words.stream();
                    return 0L;
                }
                """),
            new StepSpec("Отфильтровать слова по префиксу", "Примените .filter(word -> word.startsWith(prefix)); проверка чувствительна к регистру, пустой prefix подходит любому слову. Метод пока возвращает 0L.", """
                public static long countStartingWith(List<String> words, String prefix) {
                    if (words == null || prefix == null) {
                        return 0L;
                    }
                    words.stream()
                        .filter(word -> word.startsWith(prefix));
                    return 0L;
                }
                """),
            new StepSpec("Посчитать совпадения через count", "Вызовите .count() и верните полученный long; пустой список даст 0L. Это финальное поведение задачи.", """
                public static long countStartingWith(List<String> words, String prefix) {
                    if (words == null || prefix == null) {
                        return 0L;
                    }
                    return words.stream()
                        .filter(word -> word.startsWith(prefix))
                        .count();
                }
                """)
        ));

        specs.put("stream-reverse-list", List.of(
            new StepSpec("Обработать null списка numbers", "Если numbers == null, верните пустой список List.of(). Для непустого списка на этом шаге тоже верните пустой список.", """
                public static List<Integer> reverseList(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Создать поток индексов", "Создайте поток индексов результата через IntStream.range(0, numbers.size()). Метод пока возвращает пустой список List.of().", """
                public static List<Integer> reverseList(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    IntStream.range(0, numbers.size());
                    return List.of();
                }
                """),
            new StepSpec("Брать элементы с конца", "Для каждого индекса i берите элемент с конца: .mapToObj(i -> numbers.get(numbers.size() - 1 - i)). Метод пока возвращает пустой список.", """
                public static List<Integer> reverseList(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    IntStream.range(0, numbers.size())
                        .mapToObj(i -> numbers.get(numbers.size() - 1 - i));
                    return List.of();
                }
                """),
            new StepSpec("Собрать развёрнутый список", "Соберите элементы через .toList() и верните результат; пустой список даст пустой диапазон и пустой результат. Исходный список не меняется.", """
                public static List<Integer> reverseList(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return IntStream.range(0, numbers.size())
                        .mapToObj(i -> numbers.get(numbers.size() - 1 - i))
                        .toList();
                }
                """)
        ));

        specs.put("tree-count-right-children", List.of(
            new StepSpec("Обработать пустое поддерево", "Если root == null, верните 0 — пустое поддерево правых ссылок не содержит. Для непустого дерева пока верните 0.", """
                public static int countRightChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить вклад узла", "Определите вклад узла: int contribution = root.right != null ? 1 : 0. Метод пока возвращает только этот вклад без обхода детей.", """
                public static int countRightChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.right != null ? 1 : 0;
                    return contribution;
                }
                """),
            new StepSpec("Обойти оба поддерева", "Рекурсивно вызовите countRightChildren для root.left и root.right и сохраните результаты в left и right. Метод пока возвращает только contribution текущего узла.", """
                public static int countRightChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.right != null ? 1 : 0;
                    int left = countRightChildren(root.left);
                    int right = countRightChildren(root.right);
                    return contribution;
                }
                """),
            new StepSpec("Сложить вклад и поддеревья", "Верните contribution + left + right — количество непустых правых ссылок во всём дереве. Это финальное поведение задачи.", """
                public static int countRightChildren(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.right != null ? 1 : 0;
                    int left = countRightChildren(root.left);
                    int right = countRightChildren(root.right);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-diameter", List.of(
            new StepSpec("Завести поле best и сбросить", "Поле private static int best = 0 уже объявлено в классе до метода diameterOfBinaryTree — объявлять его в теле метода не нужно. В методе сбросьте best = 0 и пока верните 0.", """
                public static int diameterOfBinaryTree(TreeNode root) {
                    best = 0;
                    return 0;
                }
                """),
            new StepSpec("Описать helper height", "Опишите вспомогательный метод height(TreeNode node): если node == null, верните 0. Для непустого узла пока верните 0, а diameterOfBinaryTree возвращает 0.", """
                public static int diameterOfBinaryTree(TreeNode root) {
                    best = 0;
                    return 0;
                }

                private static int height(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Получить высоты детей", "В height получите высоты детей: int left = height(node.left) и int right = height(node.right). Пока возвращайте 0; diameterOfBinaryTree по-прежнему возвращает 0.", """
                public static int diameterOfBinaryTree(TreeNode root) {
                    best = 0;
                    return 0;
                }

                private static int height(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = height(node.left);
                    int right = height(node.right);
                    return 0;
                }
                """),
            new StepSpec("Обновлять best через left + right", "В height обновите диаметр через текущий узел: best = Math.max(best, left + right). height пока возвращает 0, а diameterOfBinaryTree — заглушку 0.", """
                public static int diameterOfBinaryTree(TreeNode root) {
                    best = 0;
                    return 0;
                }

                private static int height(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = height(node.left);
                    int right = height(node.right);
                    best = Math.max(best, left + right);
                    return 0;
                }
                """),
            new StepSpec("Вернуть высоту поддерева", "В height верните высоту поддерева в узлах: 1 + Math.max(left, right). diameterOfBinaryTree пока возвращает 0.", """
                public static int diameterOfBinaryTree(TreeNode root) {
                    best = 0;
                    return 0;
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
                """),
            new StepSpec("Сбросить best и вызвать height", "В diameterOfBinaryTree сбросьте best = 0 и вызовите height(root) для обхода дерева. Метод пока возвращает 0.", """
                public static int diameterOfBinaryTree(TreeNode root) {
                    best = 0;
                    height(root);
                    return 0;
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
                """),
            new StepSpec("Вернуть лучший диаметр", "После вызова height верните best: путь мог проходить не через корень, поэтому диаметр накапливался в поле. Это финальное поведение задачи.", """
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
                """)
        ));

        specs.put("tree-good-nodes", List.of(
            new StepSpec("Описать helper count", "Опишите вспомогательный метод count(TreeNode node, int maxSoFar): если node == null, верните 0. goodNodes пока возвращает заглушку 0.", """
                public static int goodNodes(TreeNode root) {
                    return 0;
                }

                private static int count(TreeNode node, int maxSoFar) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить хороший узел", "В count определите вклад узла: good = (maxSoFar == Integer.MIN_VALUE || node.val >= maxSoFar) ? 1 : 0. Возвращайте good, а goodNodes пока возвращает 0.", """
                public static int goodNodes(TreeNode root) {
                    return 0;
                }

                private static int count(TreeNode node, int maxSoFar) {
                    if (node == null) {
                        return 0;
                    }
                    int good = (maxSoFar == Integer.MIN_VALUE || node.val >= maxSoFar) ? 1 : 0;
                    return good;
                }
                """),
            new StepSpec("Посчитать новый максимум", "Посчитайте новый максимум для детей: int nextMax = Math.max(maxSoFar, node.val). count по-прежнему возвращает только good, goodNodes — 0.", """
                public static int goodNodes(TreeNode root) {
                    return 0;
                }

                private static int count(TreeNode node, int maxSoFar) {
                    if (node == null) {
                        return 0;
                    }
                    int good = (maxSoFar == Integer.MIN_VALUE || node.val >= maxSoFar) ? 1 : 0;
                    int nextMax = Math.max(maxSoFar, node.val);
                    return good;
                }
                """),
            new StepSpec("Просуммировать вклад и детей", "В count верните good + count(node.left, nextMax) + count(node.right, nextMax). goodNodes пока возвращает 0.", """
                public static int goodNodes(TreeNode root) {
                    return 0;
                }

                private static int count(TreeNode node, int maxSoFar) {
                    if (node == null) {
                        return 0;
                    }
                    int good = (maxSoFar == Integer.MIN_VALUE || node.val >= maxSoFar) ? 1 : 0;
                    int nextMax = Math.max(maxSoFar, node.val);
                    return good + count(node.left, nextMax) + count(node.right, nextMax);
                }
                """),
            new StepSpec("Запустить обход из goodNodes", "В goodNodes верните count(root, Integer.MIN_VALUE) — до корня максимума ещё нет. Это финальное поведение задачи.", """
                public static int goodNodes(TreeNode root) {
                    return count(root, Integer.MIN_VALUE);
                }

                private static int count(TreeNode node, int maxSoFar) {
                    if (node == null) {
                        return 0;
                    }
                    int good = (maxSoFar == Integer.MIN_VALUE || node.val >= maxSoFar) ? 1 : 0;
                    int nextMax = Math.max(maxSoFar, node.val);
                    return good + count(node.left, nextMax) + count(node.right, nextMax);
                }
                """)
        ));

        specs.put("tree-sum-even", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните 0 — пустое поддерево суммы не даёт. Для непустого дерева пока верните 0.", """
                public static int sumEven(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить вклад чётного узла", "Определите вклад узла: int contribution = root.val % 2 == 0 ? root.val : 0. Метод пока возвращает только вклад корня без обхода детей.", """
                public static int sumEven(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val % 2 == 0 ? root.val : 0;
                    return contribution;
                }
                """),
            new StepSpec("Обойти левое и правое поддерево", "Рекурсивно получите суммы для детей: int left = sumEven(root.left) и int right = sumEven(root.right). Метод пока возвращает только contribution корня.", """
                public static int sumEven(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val % 2 == 0 ? root.val : 0;
                    int left = sumEven(root.left);
                    int right = sumEven(root.right);
                    return contribution;
                }
                """),
            new StepSpec("Сложить вклад и суммы детей", "Верните contribution + left + right — сумму чётных узлов всего дерева. Значение нечётного узла не добавляется, но его дети проверяются.", """
                public static int sumEven(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val % 2 == 0 ? root.val : 0;
                    int left = sumEven(root.left);
                    int right = sumEven(root.right);
                    return contribution + left + right;
                }
                """)
        ));
    }
}
