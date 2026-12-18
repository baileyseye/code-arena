package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs14 {

    private StepSpecs14() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-average-positive", List.of(
            new StepSpec("Обработать null-массив",
                "Проверьте, что nums не равен null. Если массив null, сразу верните 0.0; для остальных входов пока верните заглушку 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Завести сумму положительных",
                "После проверки на null заведите переменную double sum = 0.0 для суммы положительных элементов. Метод пока возвращает 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    return 0.0;
                }
                """),
            new StepSpec("Завести счётчик положительных",
                "Заведите int count = 0, чтобы считать количество положительных элементов. Результат на этом шаге всё ещё заглушка 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    int count = 0;
                    return 0.0;
                }
                """),
            new StepSpec("Пройти массив циклом",
                "Добавьте цикл for (int num : nums) для обхода всех элементов массива. Пока цикл ничего не накапливает, верните 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    int count = 0;
                    for (int num : nums) {
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Суммировать положительные элементы",
                "Внутри цикла при num > 0 прибавляйте num к sum и увеличивайте count на единицу; ноль и отрицательные пропускайте. Метод пока возвращает заглушку 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    int count = 0;
                    for (int num : nums) {
                        if (num > 0) {
                            sum += num;
                            count++;
                        }
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Обработать отсутствие положительных",
                "После цикла проверьте, что count равен нулю: в этом случае верните 0.0. Если положительные есть, пока верните заглушку 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    int count = 0;
                    for (int num : nums) {
                        if (num > 0) {
                            sum += num;
                            count++;
                        }
                    }
                    if (count == 0) {
                        return 0.0;
                    }
                    return 0.0;
                }
                """),
            new StepSpec("Вернуть среднее арифметическое",
                "Верните sum / count: деление вещественное, потому что sum имеет тип double. Для массива без положительных должен вернуться 0.0.", """
                public static double averagePositive(int[] nums) {
                    if (nums == null) {
                        return 0.0;
                    }
                    double sum = 0.0;
                    int count = 0;
                    for (int num : nums) {
                        if (num > 0) {
                            sum += num;
                            count++;
                        }
                    }
                    if (count == 0) {
                        return 0.0;
                    }
                    return sum / count;
                }
                """)
        ));

        specs.put("algo-count-even", List.of(
            new StepSpec("Проверить nums на null",
                "Если nums == null, сразу верните 0. Для остальных входов пока верните заглушку 0.", """
                public static int countEvenNumbers(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик чётных",
                "Заведите int count = 0 — счётчик чётных элементов. Метод пока возвращает 0.", """
                public static int countEvenNumbers(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    return 0;
                }
                """),
            new StepSpec("Пройти массив циклом",
                "Пройдите по всем элементам циклом for (int num : nums). Результат на этом шаге остаётся заглушкой 0.", """
                public static int countEvenNumbers(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Увеличивать счётчик для чётных",
                "Внутри цикла при num % 2 == 0 увеличивайте count на единицу; отрицательные чётные и ноль тоже подходят. Пока верните заглушку 0.", """
                public static int countEvenNumbers(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num % 2 == 0) {
                            count++;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть количество чётных",
                "После цикла верните посчитанное значение count. Для пустого массива или массива без чётных результат будет 0.", """
                public static int countEvenNumbers(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num % 2 == 0) {
                            count++;
                        }
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-gcd", List.of(
            new StepSpec("Взять модули чисел",
                "Приведите оба числа к неотрицательным значениям: int x = Math.abs(a) и int y = Math.abs(b). Пока верните заглушку 0.", """
                public static int gcd(int a, int b) {
                    int x = Math.abs(a);
                    int y = Math.abs(b);
                    return 0;
                }
                """),
            new StepSpec("Вычислить остаток в цикле",
                "Пока y != 0, вычисляйте остаток int remainder = x % y. На этом этапе цикл должен завершиться после первого прохода, а метод возвращает заглушку 0.", """
                public static int gcd(int a, int b) {
                    int x = Math.abs(a);
                    int y = Math.abs(b);
                    while (y != 0) {
                        int remainder = x % y;
                        break;
                    }
                    return 0;
                }
                """),
            new StepSpec("Сдвинуть первое число",
                "Внутри цикла заменяйте x на y (x = y), сохраняя НОД пары. Так как y ещё не обновляется, цикл по-прежнему завершается после одной итерации, а метод возвращает 0.", """
                public static int gcd(int a, int b) {
                    int x = Math.abs(a);
                    int y = Math.abs(b);
                    while (y != 0) {
                        int remainder = x % y;
                        x = y;
                        break;
                    }
                    return 0;
                }
                """),
            new StepSpec("Заменить второе остатком",
                "Присваивайте y = remainder, чтобы цикл Евклида шёл до конца. Метод пока возвращает заглушку 0.", """
                public static int gcd(int a, int b) {
                    int x = Math.abs(a);
                    int y = Math.abs(b);
                    while (y != 0) {
                        int remainder = x % y;
                        x = y;
                        y = remainder;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть оставшееся число",
                "Когда цикл закончится из-за y == 0, верните x — это и есть наибольший общий делитель. Для неотрицательных аргументов поведение совпадает с эталоном.", """
                public static int gcd(int a, int b) {
                    int x = Math.abs(a);
                    int y = Math.abs(b);
                    while (y != 0) {
                        int remainder = x % y;
                        x = y;
                        y = remainder;
                    }
                    return x;
                }
                """)
        ));

        specs.put("algo-product-except-self", List.of(
            new StepSpec("Проверить пустой массив",
                "Если nums == null или массив пуст, верните new int[0]. Иначе создайте int[] result длины nums.length и верните его (пока заполнен нулями).", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    return result;
                }
                """),
            new StepSpec("Завести prefix и прямой цикл",
                "Заведите int prefix = 1 и цикл for (int i = 0; i < nums.length; i++) для прохода слева направо. Пока возвращайте массив result из нулей.", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int prefix = 1;
                    for (int i = 0; i < nums.length; i++) {
                    }
                    return result;
                }
                """),
            new StepSpec("Записать prefix в result",
                "В начале каждой итерации прямого прохода записывайте result[i] = prefix — произведение элементов левее i. Возвращайте result.", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int prefix = 1;
                    for (int i = 0; i < nums.length; i++) {
                        result[i] = prefix;
                    }
                    return result;
                }
                """),
            new StepSpec("Обновить prefix",
                "После записи в result[i] умножайте prefix на nums[i], чтобы подготовить его для следующей позиции. Возвращайте result.", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int prefix = 1;
                    for (int i = 0; i < nums.length; i++) {
                        result[i] = prefix;
                        prefix *= nums[i];
                    }
                    return result;
                }
                """),
            new StepSpec("Завести suffix и обратный цикл",
                "Заведите int suffix = 1 и цикл for (int i = nums.length - 1; i >= 0; i--) для прохода справа налево. Возвращайте result.", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int prefix = 1;
                    for (int i = 0; i < nums.length; i++) {
                        result[i] = prefix;
                        prefix *= nums[i];
                    }
                    int suffix = 1;
                    for (int i = nums.length - 1; i >= 0; i--) {
                    }
                    return result;
                }
                """),
            new StepSpec("Домножить result на suffix",
                "На каждой итерации обратного прохода умножайте result[i] на suffix, затем обновляйте suffix *= nums[i]. Возвращайте result.", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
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
                """),
            new StepSpec("Вернуть итоговый массив",
                "Верните result, в котором для каждой позиции собрано произведение всех элементов, кроме текущего. Деление не используется.", """
                public static int[] productExceptSelf(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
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
                """)
        ));

        specs.put("lc-sqrt", List.of(
            new StepSpec("Обработать x меньше двух",
                "Если x < 2, верните x — для 0 и 1 корень совпадает с числом. Для остальных x пока верните заглушку 0.", """
                public static int mySqrt(int x) {
                    if (x < 2) {
                        return x;
                    }
                    return 0;
                }
                """),
            new StepSpec("Задать границы и answer",
                "Заведите long left = 1, long right = x / 2 и long answer = 0. Метод пока возвращает 0.", """
                public static int mySqrt(int x) {
                    if (x < 2) {
                        return x;
                    }
                    long left = 1;
                    long right = x / 2;
                    long answer = 0;
                    return 0;
                }
                """),
            new StepSpec("Искать середину в цикле",
                "Откройте цикл while (left <= right) и считайте long mid = left + (right - left) / 2. Чтобы цикл завершался, на этом этапе выходите из него после первой итерации и возвращайте 0.", """
                public static int mySqrt(int x) {
                    if (x < 2) {
                        return x;
                    }
                    long left = 1;
                    long right = x / 2;
                    long answer = 0;
                    while (left <= right) {
                        long mid = left + (right - left) / 2;
                        break;
                    }
                    return 0;
                }
                """),
            new StepSpec("Сдвигать left при подходящем mid",
                "Если mid * mid <= x, запоминайте answer = mid и сдвигайте left = mid + 1. В ветке else пока прерывайте цикл, а метод возвращает заглушку 0.", """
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
                            break;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Сдвигать right при большом mid",
                "Если квадрат mid слишком велик, уменьшайте границу: right = mid - 1. После цикла пока верните заглушку 0.", """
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
                    return 0;
                }
                """),
            new StepSpec("Вернуть целый корень",
                "После завершения бинарного поиска верните (int) answer — целую часть квадратного корня. Math.sqrt не используется.", """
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
                """)
        ));

        specs.put("os-employee-salary-by-department", List.of(
            new StepSpec("Открыть поток сотрудников",
                "Откройте employees.stream() и соберите элементы через Collectors.groupingBy с временным классификатором. Пока верните заглушку Map.of().", """
                public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
                    Map<String, List<Employee>> grouped = employees.stream()
                        .collect(Collectors.groupingBy(employee -> ""));
                    return Map.of();
                }
                """),
            new StepSpec("Задать ключ по отделу",
                "Передайте в groupingBy классификатор employee -> employee.department, чтобы группировать сотрудников по отделам. Результат пока остаётся заглушкой Map.of().", """
                public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
                    Map<String, List<Employee>> grouped = employees.stream()
                        .collect(Collectors.groupingBy(employee -> employee.department));
                    return Map.of();
                }
                """),
            new StepSpec("Использовать TreeMap как фабрику",
                "Добавьте фабрику TreeMap::new, чтобы отделы шли по алфавиту; временным downstream передайте Collectors.toList(). Пока верните заглушку Map.of().", """
                public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
                    Map<String, List<Employee>> grouped = employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            TreeMap::new,
                            Collectors.toList()));
                    return Map.of();
                }
                """),
            new StepSpec("Сложить зарплаты через summingInt",
                "Добавьте downstream Collectors.summingInt(employee -> employee.salary), чтобы внутри каждой группы складывались зарплаты в Integer. Пока верните заглушку Map.of().", """
                public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
                    Map<String, Integer> grouped = employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            TreeMap::new,
                            Collectors.summingInt(employee -> employee.salary)));
                    return Map.of();
                }
                """),
            new StepSpec("Вернуть карту фондов",
                "Верните собранную Map<String, Integer> с суммами зарплат по отделам. Пустой список сотрудников даёт пустой TreeMap.", """
                public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
                    return employees.stream()
                        .collect(Collectors.groupingBy(
                            employee -> employee.department,
                            TreeMap::new,
                            Collectors.summingInt(employee -> employee.salary)));
                }
                """)
        ));

        specs.put("os-product-categories", List.of(
            new StepSpec("Извлечь категории товаров",
                "Откройте products.stream() и преобразуйте каждый товар в его категорию через .map(product -> product.category). Поток пока не собирается в список — верните заглушку List.of().", """
                public static List<String> categories(List<Product> products) {
                    products.stream()
                        .map(product -> product.category);
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторяющиеся категории",
                "Добавьте к потоку категорий .distinct(), чтобы оставить каждую категорию только один раз. Сборки через .toList() ещё нет — верните заглушку List.of().", """
                public static List<String> categories(List<Product> products) {
                    products.stream()
                        .map(product -> product.category)
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать категории",
                "Добавьте .sorted(), чтобы категории шли по алфавиту. Метод пока возвращает заглушку List.of().", """
                public static List<String> categories(List<Product> products) {
                    products.stream()
                        .map(product -> product.category)
                        .distinct()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать список и вернуть",
                "Завершите поток методом .toList() и верните получившийся список уникальных отсортированных категорий. Пустой список товаров даёт пустой список.", """
                public static List<String> categories(List<Product> products) {
                    return products.stream()
                        .map(product -> product.category)
                        .distinct()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("os-product-inventory-value", List.of(
            new StepSpec("Преобразовать товары во вклады",
                "Откройте products.stream() и получите вклад каждого товара через .mapToDouble(product -> product.price * product.stock). Пока верните заглушку 0.0.", """
                public static double inventoryValue(List<Product> products) {
                    var contributions = products.stream()
                        .mapToDouble(product -> product.price * product.stock);
                    return 0.0;
                }
                """),
            new StepSpec("Суммировать вклады",
                "Сложите все вклады методом .sum() — для пустого потока он даёт 0.0. Метод пока возвращает заглушку 0.0.", """
                public static double inventoryValue(List<Product> products) {
                    var contributions = products.stream()
                        .mapToDouble(product -> product.price * product.stock);
                    double total = contributions.sum();
                    return 0.0;
                }
                """),
            new StepSpec("Вернуть стоимость склада",
                "Верните сумму price * stock по всем товарам. Для пустого списка должно получиться 0.0.", """
                public static double inventoryValue(List<Product> products) {
                    return products.stream()
                        .mapToDouble(product -> product.price * product.stock)
                        .sum();
                }
                """)
        ));

        specs.put("stream-count-by-first-letter", List.of(
            new StepSpec("Обработать null-список",
                "Если words == null, верните пустую TreeMap<String, Long>. Для остальных входов пока верните пустую TreeMap.", """
                public static Map<String, Long> countByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Отфильтровать пустые строки",
                "Откройте words.stream() и отбросьте пустые строки фильтром word -> !word.isEmpty(). Пока верните заглушку — пустую TreeMap.", """
                public static Map<String, Long> countByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    List<String> nonEmpty = words.stream()
                        .filter(word -> !word.isEmpty())
                        .toList();
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Сгруппировать по первой букве",
                "Соберите поток через Collectors.groupingBy(word -> word.substring(0, 1), TreeMap::new, Collectors.counting()). Пока верните пустую TreeMap-заглушку.", """
                public static Map<String, Long> countByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    Map<String, Long> counts = words.stream()
                        .filter(word -> !word.isEmpty())
                        .collect(Collectors.groupingBy(
                            word -> word.substring(0, 1),
                            TreeMap::new,
                            Collectors.counting()));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Вернуть карту счётчиков",
                "Верните Map<String, Long>, где ключи — первые буквы в алфавитном порядке, а значения — количество слов. Пустые строки в подсчёт не попадают.", """
                public static Map<String, Long> countByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    return words.stream()
                        .filter(word -> !word.isEmpty())
                        .collect(Collectors.groupingBy(
                            word -> word.substring(0, 1),
                            TreeMap::new,
                            Collectors.counting()));
                }
                """)
        ));

        specs.put("stream-partition-even", List.of(
            new StepSpec("Обработать null-список",
                "Если numbers == null, замените его пустым списком List.of(). Пока верните заглушку Map.of().", """
                public static Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers) {
                    if (numbers == null) {
                        numbers = List.of();
                    }
                    return Map.of();
                }
                """),
            new StepSpec("Собрать разбиение через partitioningBy",
                "Откройте numbers.stream() и соберите разбиение в переменную parts через Collectors.partitioningBy(n -> n % 2 == 0). Пока верните заглушку Map.of().", """
                public static Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers) {
                    if (numbers == null) {
                        numbers = List.of();
                    }
                    Map<Boolean, List<Integer>> parts = numbers.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));
                    return Map.of();
                }
                """),
            new StepSpec("Учесть обе группы разбиения",
                "Верните parts напрямую: partitioningBy создаёт обе группы даже для пустого потока — true для чётных, false для нечётных, а порядок элементов внутри групп сохраняется. Обёртка TreeMap появится на следующем шаге.", """
                public static Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers) {
                    if (numbers == null) {
                        numbers = List.of();
                    }
                    Map<Boolean, List<Integer>> parts = numbers.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));
                    return parts;
                }
                """),
            new StepSpec("Вернуть TreeMap с группами",
                "Верните new TreeMap<>(parts), чтобы ключи false и true шли по порядку. Для пустого входа обе группы должны остаться ключами с пустыми списками.", """
                public static Map<Boolean, List<Integer>> partitionEven(List<Integer> numbers) {
                    if (numbers == null) {
                        numbers = List.of();
                    }
                    Map<Boolean, List<Integer>> parts = numbers.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));
                    return new TreeMap<>(parts);
                }
                """)
        ));

        specs.put("stream-sum-by-parity", List.of(
            new StepSpec("Обработать null-список",
                "Если numbers == null, верните пустую TreeMap<String, Integer>. Для остальных входов пока верните пустую TreeMap.", """
                public static Map<String, Integer> sumByParity(List<Integer> numbers) {
                    if (numbers == null) {
                        return new TreeMap<>();
                    }
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Открыть поток чисел",
                "Откройте numbers.stream() для обхода чисел. Результат на этом шаге — заглушка в виде пустой TreeMap.", """
                public static Map<String, Integer> sumByParity(List<Integer> numbers) {
                    if (numbers == null) {
                        return new TreeMap<>();
                    }
                    List<Integer> values = numbers.stream().toList();
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Задать ключи even и odd",
                "Сгруппируйте числа через Collectors.groupingBy с классификатором n -> n % 2 == 0 ? \"even\" : \"odd\". Пока верните пустую TreeMap-заглушку.", """
                public static Map<String, Integer> sumByParity(List<Integer> numbers) {
                    if (numbers == null) {
                        return new TreeMap<>();
                    }
                    Map<String, List<Integer>> groups = numbers.stream()
                        .collect(Collectors.groupingBy(n -> n % 2 == 0 ? "even" : "odd"));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Передать фабрику TreeMap",
                "Добавьте фабрику TreeMap::new, чтобы ключи even и odd шли по алфавиту; временным downstream передайте Collectors.toList(). Пока верните пустую TreeMap.", """
                public static Map<String, Integer> sumByParity(List<Integer> numbers) {
                    if (numbers == null) {
                        return new TreeMap<>();
                    }
                    Map<String, List<Integer>> groups = numbers.stream()
                        .collect(Collectors.groupingBy(
                            n -> n % 2 == 0 ? "even" : "odd",
                            TreeMap::new,
                            Collectors.toList()));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Просуммировать группы и вернуть",
                "Добавьте третьим аргументом Collectors.summingInt(Integer::intValue), соберите результат и верните его. Если чисел какой-то чётности нет, соответствующего ключа в карте не будет.", """
                public static Map<String, Integer> sumByParity(List<Integer> numbers) {
                    if (numbers == null) {
                        return new TreeMap<>();
                    }
                    return numbers.stream()
                        .collect(Collectors.groupingBy(
                            n -> n % 2 == 0 ? "even" : "odd",
                            TreeMap::new,
                            Collectors.summingInt(Integer::intValue)));
                }
                """)
        ));

        specs.put("stream-top-k-words", List.of(
            new StepSpec("Проверить граничные случаи",
                "Если words == null или k <= 0, верните пустой список List.of(). В остальных случаях пока тоже верните List.of() как заглушку.", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Посчитать частоты слов",
                "Соберите Map<String, Long> counts через words.stream().collect(Collectors.groupingBy(word -> word, TreeMap::new, Collectors.counting())). Пока верните заглушку List.of().", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
                    Map<String, Long> counts = words.stream()
                        .collect(Collectors.groupingBy(
                            word -> word,
                            TreeMap::new,
                            Collectors.counting()));
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток записей",
                "Откройте counts.entrySet().stream() для последующей сортировки записей. Результат пока остаётся заглушкой List.of().", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
                    Map<String, Long> counts = words.stream()
                        .collect(Collectors.groupingBy(
                            word -> word,
                            TreeMap::new,
                            Collectors.counting()));
                    var entries = counts.entrySet().stream();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать по частоте и слову",
                "Отсортируйте записи по частоте по убыванию, а при равенстве — по ключу по алфавиту. Пока верните заглушку List.of().", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
                    Map<String, Long> counts = words.stream()
                        .collect(Collectors.groupingBy(
                            word -> word,
                            TreeMap::new,
                            Collectors.counting()));
                    var sortedEntries = counts.entrySet().stream()
                        .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                            .thenComparing(Map.Entry.comparingByKey()));
                    return List.of();
                }
                """),
            new StepSpec("Ограничить выборку k словами",
                "Добавьте limit(k), чтобы взять не больше k записей; если уникальных слов меньше k, вернутся все. Пока верните заглушку List.of().", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
                    Map<String, Long> counts = words.stream()
                        .collect(Collectors.groupingBy(
                            word -> word,
                            TreeMap::new,
                            Collectors.counting()));
                    var limited = counts.entrySet().stream()
                        .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                            .thenComparing(Map.Entry.comparingByKey()))
                        .limit(k);
                    return List.of();
                }
                """),
            new StepSpec("Оставить только слова",
                "Преобразуйте поток записей в поток слов через map(Map.Entry::getKey). Пока верните заглушку List.of().", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
                    Map<String, Long> counts = words.stream()
                        .collect(Collectors.groupingBy(
                            word -> word,
                            TreeMap::new,
                            Collectors.counting()));
                    var topWords = counts.entrySet().stream()
                        .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                            .thenComparing(Map.Entry.comparingByKey()))
                        .limit(k)
                        .map(Map.Entry::getKey);
                    return List.of();
                }
                """),
            new StepSpec("Собрать список и вернуть",
                "Соберите слова методом toList() и верните список k самых частых слов. При равной частоте слова идут по алфавиту.", """
                public static List<String> topKWords(List<String> words, int k) {
                    if (words == null || k <= 0) {
                        return List.of();
                    }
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
                """)
        ));

        specs.put("tree-count-nodes", List.of(
            new StepSpec("Обработать пустое дерево",
                "Если root == null, верните 0 — пустое дерево не содержит узлов. Для непустого дерева пока верните заглушку 0.", """
                public static int countNodes(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Сложить узлы поддеревьев",
                "Верните 1 + countNodes(root.left) + countNodes(root.right): единицу за текущий узел и количество узлов в обоих поддеревьях.", """
                public static int countNodes(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 1 + countNodes(root.left) + countNodes(root.right);
                }
                """)
        ));

        specs.put("tree-count-odd-leaves", List.of(
            new StepSpec("Обработать пустой узел",
                "Если root == null, верните 0 — пустое поддерево листьев не содержит. Для непустого root пока верните заглушку 0.", """
                public static int countOddLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Проверить лист на нечётность",
                "Если root — лист (root.left == null && root.right == null), верните 1 при root.val % 2 != 0 и 0 иначе. Для внутреннего root пока верните заглушку 0.", """
                public static int countOddLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val % 2 != 0 ? 1 : 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Обойти детей узла",
                "Для внутреннего root рекурсивно вызовите countOddLeaves(root.left) и countOddLeaves(root.right), сохранив результаты в left и right. Пока верните заглушку 0.", """
                public static int countOddLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val % 2 != 0 ? 1 : 0;
                    }
                    int left = countOddLeaves(root.left);
                    int right = countOddLeaves(root.right);
                    return 0;
                }
                """),
            new StepSpec("Сложить результаты детей",
                "Верните left + right — количество нечётных листьев в обоих поддеревьях. Значение самого внутреннего узла не учитывается.", """
                public static int countOddLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val % 2 != 0 ? 1 : 0;
                    }
                    int left = countOddLeaves(root.left);
                    int right = countOddLeaves(root.right);
                    return left + right;
                }
                """)
        ));

        specs.put("tree-same-structure", List.of(
            new StepSpec("Обработать оба пустых дерева",
                "Если first == null и second == null, верните true — структуры совпали. В остальных случаях пока верните false.", """
                public static boolean sameStructure(TreeNode first, TreeNode second) {
                    if (first == null && second == null) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Обработать одно пустое дерево",
                "Если ровно одно из деревьев null, верните false — формы различаются. Для двух непустых узлов пока верните false.", """
                public static boolean sameStructure(TreeNode first, TreeNode second) {
                    if (first == null && second == null) {
                        return true;
                    }
                    if (first == null || second == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Сравнить левые поддеревья",
                "Рекурсивно проверьте левые поддеревья: boolean left = sameStructure(first.left, second.left). Результат пока остаётся заглушкой false.", """
                public static boolean sameStructure(TreeNode first, TreeNode second) {
                    if (first == null && second == null) {
                        return true;
                    }
                    if (first == null || second == null) {
                        return false;
                    }
                    boolean left = sameStructure(first.left, second.left);
                    return false;
                }
                """),
            new StepSpec("Сравнить правые поддеревья",
                "Если левые поддеревья не совпали, верните false; иначе верните результат sameStructure(first.right, second.right). Значения узлов не сравниваются.", """
                public static boolean sameStructure(TreeNode first, TreeNode second) {
                    if (first == null && second == null) {
                        return true;
                    }
                    if (first == null || second == null) {
                        return false;
                    }
                    boolean left = sameStructure(first.left, second.left);
                    if (!left) {
                        return false;
                    }
                    return sameStructure(first.right, second.right);
                }
                """)
        ));

        specs.put("tree-zigzag", List.of(
            new StepSpec("Создать result и проверить root",
                "Создайте List<List<Integer>> result = new ArrayList<>(). Если root == null, сразу верните пустой result; для непустого дерева пока тоже верните пустой result.", """
                public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    return result;
                }
                """),
            new StepSpec("Создать очередь и флаг reversed",
                "Создайте Queue<TreeNode> queue = new LinkedList<>(), добавьте в неё root и заведите boolean reversed = false. Пока верните пустой result.", """
                public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    boolean reversed = false;
                    return result;
                }
                """),
            new StepSpec("Завести обход уровней",
                "Откройте while (!queue.isEmpty()), запомните size = queue.size() и создайте LinkedList<Integer> level. Чтобы цикл не зависел от ещё не добавленных шагов, временно поставьте break после создания переменных и верните пустой result.", """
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
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Извлекать узлы уровня",
                "Уберите временный break — цикл обрабатывает все уровни: во внутреннем цикле for (int i = 0; i < size; i++) извлекайте TreeNode node = queue.poll(). Пока верните пустой result.", """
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
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять значения в нужный конец",
                "При reversed == true добавляйте значение в начало level через addFirst, иначе в конец через addLast. Пока верните пустой result.", """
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
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить непустых детей в очередь",
                "Добавляйте в очередь только непустых детей: сначала left, затем right. Сам level пока в result не попадает, поэтому верните пустой result.", """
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
                    }
                    return result;
                }
                """),
            new StepSpec("Сохранить уровень в result",
                "После внутреннего цикла добавляйте level в result. Направление пока не переключается, поэтому уровни идут слева направо; верните result.", """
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
                    }
                    return result;
                }
                """),
            new StepSpec("Переключить направление",
                "После добавления уровня переключайте направление: reversed = !reversed. Возврат накопленного результата ещё не добавлен: для непустого дерева верните заглушку List.of(), а для root == null остаётся ранний возврат пустого result.", """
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
                    return List.of();
                }
                """),
            new StepSpec("Вернуть уровни зигзагом",
                "После обхода всех уровней верните result: первый уровень идёт слева направо, второй справа налево и так далее. Для пустого дерева возвращается пустой список.", """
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
                """)
        ));
    }
}
