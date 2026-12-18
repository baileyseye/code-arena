package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs15 {

    private StepSpecs15() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-count-negatives", List.of(
            new StepSpec("Проверить массив на null", """
                Если nums равен null, верните 0. Для любого непустого массива пока верните 0-заглушку: подсчёт появится на следующих шагах.
                """, """
                public static int countNegatives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик отрицательных", """
                Создайте переменную int count = 0 для счётчика отрицательных элементов. Метод пока возвращает этот счётчик, то есть 0 на любом входе.
                """, """
                public static int countNegatives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    return count;
                }
                """),
            new StepSpec("Пройти по массиву циклом", """
                Пройдите по элементам массива циклом for (int num : nums). Тело цикла пока пустое, поэтому метод по-прежнему возвращает 0.
                """, """
                public static int countNegatives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                    }
                    return count;
                }
                """),
            new StepSpec("Увеличивать счётчик для отрицательных", """
                Внутри цикла проверяйте num < 0 и увеличивайте count на единицу; ноль отрицательным не считается. После цикла верните count — на этом шаге метод уже считает ответ.
                """, """
                public static int countNegatives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num < 0) {
                            count++;
                        }
                    }
                    return count;
                }
                """),
            new StepSpec("Проверить итоговое количество", """
                Проверьте финальный возврат count: если отрицательных элементов нет, получится 0, а при nums == null сразу возвращается 0.
                """, """
                public static int countNegatives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num < 0) {
                            count++;
                        }
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-count-primes", List.of(
            new StepSpec("Обработать малые n", """
                Если n <= 2, верните 0: простых чисел строго меньше n нет. Для остальных n пока верните 0-заглушку.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Создать массив composite", """
                Создайте boolean[] composite длиной n, где индекс соответствует числу, а true позже будет означать составное. Пока верните 0-заглушку.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    return 0;
                }
                """),
            new StepSpec("Запустить перебор кандидатов", """
                Добавьте цикл for (int i = 2; (long) i * i < n; i++), чтобы перебирать кандидатов до корня из n. Тело цикла пока пустое, метод возвращает 0.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    for (int i = 2; (long) i * i < n; i++) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Пропускать составных кандидатов", """
                Внутри цикла проверяйте composite[i] и при true пропускайте итерацию через continue. Пока верните 0-заглушку.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    for (int i = 2; (long) i * i < n; i++) {
                        if (composite[i]) {
                            continue;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Начать вычёркивание кратных", """
                Для простого кандидата (composite[i] == false) отметьте первое кратное composite[i * i] = true; полный проход по кратным добавится на следующем шаге. Пока верните 0-заглушку.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    for (int i = 2; (long) i * i < n; i++) {
                        if (composite[i]) {
                            continue;
                        }
                        composite[i * i] = true;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вычёркивать все кратные", """
                Замените одиночную отметку внутренним циклом for (int j = i * i; j < n; j += i) и помечайте composite[j] = true. После прохода по-прежнему верните 0-заглушку.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    for (int i = 2; (long) i * i < n; i++) {
                        if (composite[i]) {
                            continue;
                        }
                        for (int j = i * i; j < n; j += i) {
                            composite[j] = true;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Посчитать оставшиеся простые", """
                Пройдите индексы от 2 до n - 1 и посчитайте те, у которых composite[i] == false. На этом шаге верните 0-заглушку вместо результата.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    for (int i = 2; (long) i * i < n; i++) {
                        if (composite[i]) {
                            continue;
                        }
                        for (int j = i * i; j < n; j += i) {
                            composite[j] = true;
                        }
                    }
                    int count = 0;
                    for (int i = 2; i < n; i++) {
                        if (!composite[i]) {
                            count++;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть количество простых", """
                После подсчёта верните count: для n = 10 простые 2, 3, 5, 7 дают 4.
                """, """
                public static int countPrimes(int n) {
                    if (n <= 2) {
                        return 0;
                    }
                    boolean[] composite = new boolean[n];
                    for (int i = 2; (long) i * i < n; i++) {
                        if (composite[i]) {
                            continue;
                        }
                        for (int j = i * i; j < n; j += i) {
                            composite[j] = true;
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
                """)
        ));

        specs.put("algo-hamming-weight", List.of(
            new StepSpec("Завести счётчик единичных битов", """
                Создайте int count = 0 — сюда будут прибавляться единичные биты. Пока верните 0-заглушку.
                """, """
                public static int hammingWeight(int n) {
                    int count = 0;
                    return count;
                }
                """),
            new StepSpec("Выделять младший бит в цикле", """
                Пока n != 0, выделяйте младший бит через int bit = n & 1; для завершения цикла сдвигайте n вправо без знака. Счётчик пока не меняйте и верните 0.
                """, """
                public static int hammingWeight(int n) {
                    int count = 0;
                    while (n != 0) {
                        int bit = n & 1;
                        n >>>= 1;
                    }
                    return count;
                }
                """),
            new StepSpec("Прибавлять бит к счётчику", """
                Внутри цикла прибавляйте выделенный бит к счётчику: count += bit. Теперь метод возвращает count и уже считает вес Хэмминга.
                """, """
                public static int hammingWeight(int n) {
                    int count = 0;
                    while (n != 0) {
                        int bit = n & 1;
                        count += bit;
                        n >>>= 1;
                    }
                    return count;
                }
                """),
            new StepSpec("Проверить беззнаковый сдвиг", """
                Проверьте, что число сдвигается вправо через >>>= 1: для отрицательных значений старший бит не заполняется единицами, поэтому обрабатываются все 32 бита. Накопленный count уже готов к возврату.
                """, """
                public static int hammingWeight(int n) {
                    int count = 0;
                    while (n != 0) {
                        int bit = n & 1;
                        count += bit;
                        n >>>= 1;
                    }
                    return count;
                }
                """),
            new StepSpec("Проверить финальный возврат count", """
                Проверьте финальный результат: когда n стал 0, метод возвращает count; для -1 в беззнаковой трактовке должно получиться 32.
                """, """
                public static int hammingWeight(int n) {
                    int count = 0;
                    while (n != 0) {
                        int bit = n & 1;
                        count += bit;
                        n >>>= 1;
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-pivot-index", List.of(
            new StepSpec("Проверить пустой массив", """
                Если nums == null или nums.length == 0, верните -1. На остальных входах пока верните -1-заглушку.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    return -1;
                }
                """),
            new StepSpec("Посчитать общую сумму", """
                Посчитайте сумму всех элементов массива в переменной total. Пока верните -1-заглушку.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    return -1;
                }
                """),
            new StepSpec("Завести левую сумму", """
                Создайте int leftSum = 0 — сумму элементов строго левее текущего индекса. Пока верните -1-заглушку.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    int leftSum = 0;
                    return -1;
                }
                """),
            new StepSpec("Пройти по индексам массива", """
                Добавьте цикл for (int i = 0; i < nums.length; i++). Тело цикла пока пустое, метод возвращает -1.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    int leftSum = 0;
                    for (int i = 0; i < nums.length; i++) {
                    }
                    return -1;
                }
                """),
            new StepSpec("Проверить баланс сумм", """
                Внутри цикла проверяйте условие leftSum == total - leftSum - nums[i], но пока ничего не возвращайте. После цикла верните -1-заглушку.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    int leftSum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (leftSum == total - leftSum - nums[i]) {
                        }
                    }
                    return -1;
                }
                """),
            new StepSpec("Вернуть индекс при равенстве", """
                Если условие баланса выполнилось, сразу верните i — цикл идёт слева направо, поэтому это самый левый индекс. Пока leftSum не обновляется, условие сводится к nums[i] == total, поэтому подойти может не только первый индекс.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    int leftSum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (leftSum == total - leftSum - nums[i]) {
                            return i;
                        }
                    }
                    return -1;
                }
                """),
            new StepSpec("Накапливать левую сумму", """
                Если индекс не подошёл, добавляйте элемент к левой части: leftSum += nums[i]. Теперь метод находит корректный индекс равновесия.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    int leftSum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (leftSum == total - leftSum - nums[i]) {
                            return i;
                        }
                        leftSum += nums[i];
                    }
                    return -1;
                }
                """),
            new StepSpec("Вернуть -1 без равновесия", """
                После цикла верните -1: это происходит, когда ни один индекс не дал равенства сумм.
                """, """
                public static int pivotIndex(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int total = 0;
                    for (int num : nums) {
                        total += num;
                    }
                    int leftSum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (leftSum == total - leftSum - nums[i]) {
                            return i;
                        }
                        leftSum += nums[i];
                    }
                    return -1;
                }
                """)
        ));

        specs.put("algo-remove-value", List.of(
            new StepSpec("Проверить пустой массив", """
                Если nums == null или nums.length == 0, верните new int[0]. Для непустого массива пока верните пустой массив-заглушку.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Создать результирующий массив", """
                Создайте int[] result = new int[nums.length] и указатель записи int pos = 0. Пока верните пустой массив-заглушку.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    return new int[0];
                }
                """),
            new StepSpec("Пройти по элементам массива", """
                Добавьте цикл for (int num : nums). Тело цикла пока пустое, метод возвращает пустой массив-заглушку.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Пропускать элементы, равные val", """
                Если num == val, пропускайте элемент через continue. Остальные пока не записывайте и верните пустой массив-заглушку.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                        if (num == val) {
                            continue;
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Записывать подходящие элементы", """
                Иначе запишите num в result[pos] и увеличьте pos на единицу — так сохраняется относительный порядок. Пока верните пустой массив-заглушку.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                        if (num == val) {
                            continue;
                        }
                        result[pos] = num;
                        pos++;
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Скопировать заполненную часть", """
                Скопируйте только первые pos элементов через java.util.Arrays.copyOf(result, pos) в answer. Сам answer пока не возвращайте — верните пустой массив-заглушку.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                        if (num == val) {
                            continue;
                        }
                        result[pos] = num;
                        pos++;
                    }
                    int[] answer = java.util.Arrays.copyOf(result, pos);
                    return new int[0];
                }
                """),
            new StepSpec("Вернуть новый массив", """
                Верните answer: если подходящих элементов не было, pos равно 0 и вернётся пустой массив.
                """, """
                public static int[] removeValue(int[] nums, int val) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                        if (num == val) {
                            continue;
                        }
                        result[pos] = num;
                        pos++;
                    }
                    int[] answer = java.util.Arrays.copyOf(result, pos);
                    return answer;
                }
                """)
        ));

        specs.put("lc-twosum", List.of(
            new StepSpec("Создать карту seen", """
                Создайте Map<Integer, Integer> seen = new HashMap<>(), которая хранит значение и индекс его встречи. Пока верните пустой массив-заглушку.
                """, """
                public static int[] twoSum(int[] nums, int target) {
                    Map<Integer, Integer> seen = new HashMap<>();
                    return new int[0];
                }
                """),
            new StepSpec("Пройти по индексам массива", """
                Добавьте цикл for (int i = 0; i < nums.length; i++). Тело цикла пока пустое, метод возвращает пустой массив.
                """, """
                public static int[] twoSum(int[] nums, int target) {
                    Map<Integer, Integer> seen = new HashMap<>();
                    for (int i = 0; i < nums.length; i++) {
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Вычислить дополнение", """
                Внутри цикла вычислите int complement = target - nums[i]. Карта пока не проверяется, метод возвращает пустой массив.
                """, """
                public static int[] twoSum(int[] nums, int target) {
                    Map<Integer, Integer> seen = new HashMap<>();
                    for (int i = 0; i < nums.length; i++) {
                        int complement = target - nums[i];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Вернуть пару при наличии дополнения", """
                Если seen.containsKey(complement), верните new int[]{seen.get(complement), i}. Пока карта пуста, containsKey всегда false, поэтому для любого входа вернётся пустой массив.
                """, """
                public static int[] twoSum(int[] nums, int target) {
                    Map<Integer, Integer> seen = new HashMap<>();
                    for (int i = 0; i < nums.length; i++) {
                        int complement = target - nums[i];
                        if (seen.containsKey(complement)) {
                            return new int[]{seen.get(complement), i};
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Сохранять текущее число в карту", """
                Иначе сохраните текущее число и индекс: seen.put(nums[i], i) — запись идёт после проверки, чтобы не взять один индекс дважды. Теперь метод находит пару, а если её нет, возвращает пустой массив.
                """, """
                public static int[] twoSum(int[] nums, int target) {
                    Map<Integer, Integer> seen = new HashMap<>();
                    for (int i = 0; i < nums.length; i++) {
                        int complement = target - nums[i];
                        if (seen.containsKey(complement)) {
                            return new int[]{seen.get(complement), i};
                        }
                        seen.put(nums[i], i);
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Проверить возврат без пары", """
                Проверьте финальный возврат: если цикл закончился и пара не найдена, метод возвращает new int[0], а для остальных входов — найденную пару индексов в возрастающем порядке.
                """, """
                public static int[] twoSum(int[] nums, int target) {
                    Map<Integer, Integer> seen = new HashMap<>();
                    for (int i = 0; i < nums.length; i++) {
                        int complement = target - nums[i];
                        if (seen.containsKey(complement)) {
                            return new int[]{seen.get(complement), i};
                        }
                        seen.put(nums[i], i);
                    }
                    return new int[0];
                }
                """)
        ));

        specs.put("os-employee-top-earners", List.of(
            new StepSpec("Создать компаратор по зарплате", """
                Создайте Comparator<Employee>: сравнение по salary через comparingInt, затем reversed() и thenComparing по name. Пока верните пустой список-заглушку.
                """, """
                public static List<String> topEarners(List<Employee> employees, int n) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary)
                        .reversed()
                        .thenComparing(employee -> employee.name);
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать сотрудников по убыванию", """
                Откройте employees.stream() и отсортируйте поток через .sorted(comparator). Пока временно верните имена всех сотрудников в этом порядке, без ограничения limit.
                """, """
                public static List<String> topEarners(List<Employee> employees, int n) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary)
                        .reversed()
                        .thenComparing(employee -> employee.name);
                    return employees.stream()
                        .sorted(comparator)
                        .map(employee -> employee.name)
                        .toList();
                }
                """),
            new StepSpec("Ограничить выборку первыми n", """
                Добавьте .limit(Math.max(n, 0)) перед извлечением имён: при n = 0 или отрицательном n получится пустой список. Метод возвращает имена топ-n сотрудников.
                """, """
                public static List<String> topEarners(List<Employee> employees, int n) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary)
                        .reversed()
                        .thenComparing(employee -> employee.name);
                    return employees.stream()
                        .sorted(comparator)
                        .limit(Math.max(n, 0))
                        .map(employee -> employee.name)
                        .toList();
                }
                """),
            new StepSpec("Проверить извлечение имён", """
                Проверьте, что в цепочке уже есть .map(employee -> employee.name), оставляющий только имена в уже отсортированном и ограниченном порядке; повторно добавлять его не нужно.
                """, """
                public static List<String> topEarners(List<Employee> employees, int n) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary)
                        .reversed()
                        .thenComparing(employee -> employee.name);
                    return employees.stream()
                        .sorted(comparator)
                        .limit(Math.max(n, 0))
                        .map(employee -> employee.name)
                        .toList();
                }
                """),
            new StepSpec("Проверить сборку списка", """
                Проверьте, что цепочка уже завершается .toList() и метод возвращает список имён; при равных зарплатах имена идут по алфавиту.
                """, """
                public static List<String> topEarners(List<Employee> employees, int n) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary)
                        .reversed()
                        .thenComparing(employee -> employee.name);
                    return employees.stream()
                        .sorted(comparator)
                        .limit(Math.max(n, 0))
                        .map(employee -> employee.name)
                        .toList();
                }
                """)
        ));

        specs.put("os-product-most-expensive", List.of(
            new StepSpec("Найти товар с максимальной ценой", """
                Откройте products.stream() и найдите максимум по цене через .max((first, second) -> Double.compare(first.price, second.price)). Пока верните пустую строку-заглушку.
                """, """
                public static String mostExpensiveName(List<Product> products) {
                    java.util.Optional<Product> best = products.stream()
                        .max((first, second) -> Double.compare(first.price, second.price));
                    return "";
                }
                """),
            new StepSpec("Извлечь название товара", """
                Извлеките название через .map(product -> product.name), закройте Optional через .orElse("") и сразу верните результат. Для пустого списка получится пустая строка.
                """, """
                public static String mostExpensiveName(List<Product> products) {
                    return products.stream()
                        .max((first, second) -> Double.compare(first.price, second.price))
                        .map(product -> product.name)
                        .orElse("");
                }
                """),
            new StepSpec("Проверить пустой список товаров", """
                Проверьте, что для пустого списка товаров цепочка через .orElse("") возвращает пустую строку "" и не бросает исключение; повторно добавлять .orElse не нужно.
                """, """
                public static String mostExpensiveName(List<Product> products) {
                    return products.stream()
                        .max((first, second) -> Double.compare(first.price, second.price))
                        .map(product -> product.name)
                        .orElse("");
                }
                """),
            new StepSpec("Проверить выбор самого дорогого", """
                Проверьте финальное поведение: метод возвращает название товара с максимальной ценой, а при равной цене max оставляет первый товар в списке; повторно добавлять .orElse и return не нужно.
                """, """
                public static String mostExpensiveName(List<Product> products) {
                    return products.stream()
                        .max((first, second) -> Double.compare(first.price, second.price))
                        .map(product -> product.name)
                        .orElse("");
                }
                """)
        ));

        specs.put("os-product-names", List.of(
            new StepSpec("Открыть поток товаров", """
                Откройте products.stream(); терминальной операции пока нет, поэтому верните пустой список-заглушку.
                """, """
                public static List<String> productNames(List<Product> products) {
                    products.stream();
                    return List.of();
                }
                """),
            new StepSpec("Извлечь название каждого товара", """
                Добавьте к потоку .map(product -> product.name), но пока не собирайте результат и верните пустой список-заглушку.
                """, """
                public static List<String> productNames(List<Product> products) {
                    products.stream()
                        .map(product -> product.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать названия в список", """
                Завершите цепочку через .toList() и верните результат: названия идут в исходном порядке, одинаковые не удаляются.
                """, """
                public static List<String> productNames(List<Product> products) {
                    return products.stream()
                        .map(product -> product.name)
                        .toList();
                }
                """)
        ));

        specs.put("stream-count-long", List.of(
            new StepSpec("Проверить список на null", """
                Если words == null, верните 0L. Для непустого списка пока верните 0L-заглушку.
                """, """
                public static long countLongWords(List<String> words, int minLength) {
                    if (words == null) {
                        return 0L;
                    }
                    return 0L;
                }
                """),
            new StepSpec("Открыть поток слов", """
                Откройте words.stream(); терминальная операция появится позже, поэтому пока верните 0L-заглушку.
                """, """
                public static long countLongWords(List<String> words, int minLength) {
                    if (words == null) {
                        return 0L;
                    }
                    words.stream();
                    return 0L;
                }
                """),
            new StepSpec("Отфильтровать длинные слова", """
                Добавьте .filter(word -> word.length() >= minLength) — слово ровно длины minLength подходит. Пока без count() верните 0L-заглушку.
                """, """
                public static long countLongWords(List<String> words, int minLength) {
                    if (words == null) {
                        return 0L;
                    }
                    words.stream()
                        .filter(word -> word.length() >= minLength);
                    return 0L;
                }
                """),
            new StepSpec("Посчитать длину потока", """
                Вызовите терминальную операцию .count() и верните полученный long; пустой список даст 0L.
                """, """
                public static long countLongWords(List<String> words, int minLength) {
                    if (words == null) {
                        return 0L;
                    }
                    return words.stream()
                        .filter(word -> word.length() >= minLength)
                        .count();
                }
                """)
        ));

        specs.put("stream-positive-only", List.of(
            new StepSpec("Проверить список на null", """
                Если numbers == null, верните List.of(). Для непустого списка пока верните пустой список-заглушку.
                """, """
                public static List<Integer> positives(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток чисел", """
                Откройте numbers.stream(); пока верните пустой список-заглушку, потому что сборка результата появится позже.
                """, """
                public static List<Integer> positives(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream();
                    return List.of();
                }
                """),
            new StepSpec("Отфильтровать положительные числа", """
                Добавьте .filter(n -> n > 0): ноль и отрицательные отбрасываются, порядок положительных сохраняется. Пока верните пустой список-заглушку.
                """, """
                public static List<Integer> positives(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream()
                        .filter(n -> n > 0);
                    return List.of();
                }
                """),
            new StepSpec("Собрать положительные в список", """
                Соберите поток через .toList() и верните результат; если положительных нет, получится пустой список.
                """, """
                public static List<Integer> positives(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return numbers.stream()
                        .filter(n -> n > 0)
                        .toList();
                }
                """)
        ));

        specs.put("stream-unique-tags", List.of(
            new StepSpec("Проверить список списков на null", """
                Если lists == null, верните List.of(). Для непустого входа пока верните пустой список-заглушку.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Развернуть списки в один поток", """
                Добавьте .flatMap(List::stream), чтобы получить плоский поток тегов. Пока верните пустой список-заглушку.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    lists.stream()
                        .flatMap(List::stream);
                    return List.of();
                }
                """),
            new StepSpec("Обрезать пробелы у тегов", """
                Примените .map(String::trim), чтобы убрать пробелы по краям каждого тега. Пока верните пустой список-заглушку.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    lists.stream()
                        .flatMap(List::stream)
                        .map(String::trim);
                    return List.of();
                }
                """),
            new StepSpec("Привести теги к нижнему регистру", """
                Добавьте .map(String::toLowerCase): после этого " a " и "A" станут одним тегом "a". Пока верните пустой список-заглушку.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    lists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase);
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторяющиеся теги", """
                Добавьте .distinct(), чтобы убрать повторы после нормализации. Пока верните пустой список-заглушку.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    lists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать теги по алфавиту", """
                Добавьте .sorted(), чтобы теги шли по алфавиту. Пока верните пустой список-заглушку.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    lists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .distinct()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать уникальные теги в список", """
                Завершите цепочку через .toList() и верните результат; пустой вход даст пустой список.
                """, """
                public static List<String> uniqueTags(List<List<String>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    return lists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .distinct()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("tree-count-even", List.of(
            new StepSpec("Обработать пустой узел", """
                Если node == null, верните 0. Для непустого узла пока верните 0-заглушку.
                """, """
                public static int countEven(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Посчитать вклад текущего узла", """
                Определите int own = node.val % 2 == 0 ? 1 : 0; чётные отрицательные и ноль тоже подходят. Пока верните только own, без обхода детей.
                """, """
                public static int countEven(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int own = node.val % 2 == 0 ? 1 : 0;
                    return own;
                }
                """),
            new StepSpec("Посчитать чётные в левом поддереве", """
                Рекурсивно получите int left = countEven(node.left). Пока верните own + left — правые поддеревья ещё не учитываются.
                """, """
                public static int countEven(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int own = node.val % 2 == 0 ? 1 : 0;
                    int left = countEven(node.left);
                    return own + left;
                }
                """),
            new StepSpec("Посчитать чётные в правом поддереве", """
                Получите int right = countEven(node.right) и верните сумму own + left + right: теперь учитываются оба поддерева.
                """, """
                public static int countEven(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int own = node.val % 2 == 0 ? 1 : 0;
                    int left = countEven(node.left);
                    int right = countEven(node.right);
                    return own + left + right;
                }
                """),
            new StepSpec("Проверить общее количество чётных узлов", """
                Проверьте финальный результат: метод возвращает own + left + right на каждом уровне рекурсии, а для пустого дерева возвращается 0.
                """, """
                public static int countEven(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int own = node.val % 2 == 0 ? 1 : 0;
                    int left = countEven(node.left);
                    int right = countEven(node.right);
                    return own + left + right;
                }
                """)
        ));

        specs.put("tree-count-positive", List.of(
            new StepSpec("Обработать пустое дерево", """
                Если root == null, верните 0 — пустое поддерево ничего не добавляет. Для непустого узла пока верните 0-заглушку.
                """, """
                public static int countPositive(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить вклад узла", """
                Вычислите int contribution = root.val > 0 ? 1 : 0; ноль не считается положительным. Пока верните только этот вклад без обхода детей.
                """, """
                public static int countPositive(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val > 0 ? 1 : 0;
                    return contribution;
                }
                """),
            new StepSpec("Обойти левое и правое поддеревья", """
                Рекурсивно посчитайте int left = countPositive(root.left) и int right = countPositive(root.right), затем верните contribution + left + right.
                """, """
                public static int countPositive(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val > 0 ? 1 : 0;
                    int left = countPositive(root.left);
                    int right = countPositive(root.right);
                    return contribution + left + right;
                }
                """),
            new StepSpec("Проверить количество положительных узлов", """
                Проверьте финальный результат: метод возвращает contribution + left + right; пустое дерево и дерево без положительных значений дают 0.
                """, """
                public static int countPositive(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val > 0 ? 1 : 0;
                    int left = countPositive(root.left);
                    int right = countPositive(root.right);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-sum-depth", List.of(
            new StepSpec("Добавить helper с базовым случаем", """
                Опишите private static int helper(TreeNode node, int target, int current): при node == null он возвращает 0, в остальных случаях пока 0-заглушку. sumAtDepth на этом шаге тоже возвращает 0.
                """, """
                public static int sumAtDepth(TreeNode node, int depth) {
                    return 0;
                }

                private static int helper(TreeNode node, int target, int current) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Проверить совпадение глубины", """
                Если current == target, helper возвращает node.val — глубина найдена и ниже спускаться не нужно. Пока sumAtDepth не вызывает helper и возвращает 0.
                """, """
                public static int sumAtDepth(TreeNode node, int depth) {
                    return 0;
                }

                private static int helper(TreeNode node, int target, int current) {
                    if (node == null) {
                        return 0;
                    }
                    if (current == target) {
                        return node.val;
                    }
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно сложить дочерние ветви", """
                Иначе helper возвращает сумму рекурсивных вызовов для node.left и node.right с current + 1. sumAtDepth пока по-прежнему возвращает 0-заглушку.
                """, """
                public static int sumAtDepth(TreeNode node, int depth) {
                    return 0;
                }

                private static int helper(TreeNode node, int target, int current) {
                    if (node == null) {
                        return 0;
                    }
                    if (current == target) {
                        return node.val;
                    }
                    return helper(node.left, target, current + 1)
                        + helper(node.right, target, current + 1);
                }
                """),
            new StepSpec("Вызвать helper из sumAtDepth", """
                В sumAtDepth верните helper(node, depth, 0), где корень имеет глубину 0; при отрицательном depth совпадения не будет и helper вернёт 0.
                """, """
                public static int sumAtDepth(TreeNode node, int depth) {
                    return helper(node, depth, 0);
                }

                private static int helper(TreeNode node, int target, int current) {
                    if (node == null) {
                        return 0;
                    }
                    if (current == target) {
                        return node.val;
                    }
                    return helper(node.left, target, current + 1)
                        + helper(node.right, target, current + 1);
                }
                """)
        ));
    }
}
