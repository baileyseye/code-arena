package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs01 {

    private StepSpecs01() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-capitalize-words", List.of(
            new StepSpec("Проверить null и вернуть заглушку",
                "Если s == null, верните пустую строку. Пока для любого входа метод возвращает пустую строку-заглушку.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    return "";
                }
                """),
            new StepSpec("Обрезать пробелы и проверить пустоту",
                "Обрежьте края строки через trim() и при пустом результате верните пустую строку. Для непустой строки пока возвращайте пустую строку-заглушку.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return "";
                    }
                    return "";
                }
                """),
            new StepSpec("Разбить строку на слова",
                "Разбейте обрезанную строку по серии пробелов через split с регулярным выражением. Слова пока не обрабатывайте — метод возвращает пустую строку-заглушку.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return "";
                    }
                    String[] words = trimmed.split("\\\\s+");
                    return "";
                }
                """),
            new StepSpec("Выделить массив под слова",
                "Создайте массив parts той же длины, что и words, по одному месту под каждое слово. Результат пока не формируйте — верните пустую строку-заглушку.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return "";
                    }
                    String[] words = trimmed.split("\\\\s+");
                    String[] parts = new String[words.length];
                    return "";
                }
                """),
            new StepSpec("Привести слова к нижнему регистру",
                "Пройдите по словам циклом for и приводите каждое слово к нижнему регистру через toLowerCase в локальную переменную lower. Метод пока возвращает пустую строку-заглушку.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return "";
                    }
                    String[] words = trimmed.split("\\\\s+");
                    String[] parts = new String[words.length];
                    for (int i = 0; i < words.length; i++) {
                        String lower = words[i].toLowerCase();
                    }
                    return "";
                }
                """),
            new StepSpec("Собрать слова с заглавной буквой",
                "В цикле собирайте каждое слово в parts: первую букву сделайте заглавной через Character.toUpperCase, остаток возьмите через substring. Метод пока возвращает пустую строку-заглушку.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return "";
                    }
                    String[] words = trimmed.split("\\\\s+");
                    String[] parts = new String[words.length];
                    for (int i = 0; i < words.length; i++) {
                        String lower = words[i].toLowerCase();
                        parts[i] = Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
                    }
                    return "";
                }
                """),
            new StepSpec("Склеить слова через пробел",
                "Соберите части через String.join с пробелом и верните полученную строку. Для пустой или null-строки должен остаться пустой результат.", """
                public static String capitalizeWords(String s) {
                    if (s == null) {
                        return "";
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return "";
                    }
                    String[] words = trimmed.split("\\\\s+");
                    String[] parts = new String[words.length];
                    for (int i = 0; i < words.length; i++) {
                        String lower = words[i].toLowerCase();
                        parts[i] = Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
                    }
                    return String.join(" ", parts);
                }
                """)
        ));

        specs.put("algo-count-positives", List.of(
            new StepSpec("Проверить null и вернуть ноль",
                "Если nums == null, верните 0. Для непустых массивов пока тоже возвращайте 0-заглушку.", """
                public static int countPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик положительных",
                "Создайте переменную count = 0 для подсчёта положительных элементов. Пока верните значение счётчика — на этом этапе это 0.", """
                public static int countPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    return count;
                }
                """),
            new StepSpec("Пройти массив циклом",
                "Пройдите по всем элементам массива циклом for-each, пока ничего не меняя в счётчике. Верните 0, так как условие подсчёта ещё не добавлено.", """
                public static int countPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                    }
                    return count;
                }
                """),
            new StepSpec("Увеличивать счётчик для положительных",
                "Внутри цикла увеличивайте count на единицу, если элемент num > 0; ноль и отрицательные не учитываются. Пока верните 0-заглушку, не возвращая накопленный счётчик.", """
                public static int countPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num > 0) {
                            count++;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть итоговый счётчик",
                "После цикла верните накопленный count. Для пустого массива и массива без положительных получится 0.", """
                public static int countPositives(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int num : nums) {
                        if (num > 0) {
                            count++;
                        }
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-max-element", List.of(
            new StepSpec("Обработать пустой массив",
                "Если nums == null или nums.length == 0, верните 0. Для непустых массивов пока возвращайте 0-заглушку.", """
                public static int findMax(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Взять первый элемент за максимум",
                "Сохраните nums[0] в переменную best как текущий максимум. Верните best — для непустого массива это его первый элемент.", """
                public static int findMax(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int best = nums[0];
                    return best;
                }
                """),
            new StepSpec("Пройти оставшиеся элементы",
                "Запустите цикл по индексам от 1 до конца массива, пока без обновления максимума. Верните best, то есть по-прежнему первый элемент.", """
                public static int findMax(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int best = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                    }
                    return best;
                }
                """),
            new StepSpec("Обновлять максимум при большем значении",
                "Если очередной элемент nums[i] больше best, присвойте его в best. После цикла верните best — при равенстве значение можно не менять.", """
                public static int findMax(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int best = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] > best) {
                            best = nums[i];
                        }
                    }
                    return best;
                }
                """),
            new StepSpec("Вернуть максимум после цикла",
                "Верните итоговое значение best после завершения цикла. Для отрицательного массива максимумом остаётся ближайшее к нулю отрицательное число.", """
                public static int findMax(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int best = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] > best) {
                            best = nums[i];
                        }
                    }
                    return best;
                }
                """)
        ));

        specs.put("algo-running-sum", List.of(
            new StepSpec("Обработать null пустым массивом",
                "Если nums == null, верните new int[0]. Для непустых массивов пока возвращайте пустой массив-заглушку.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Создать массив результата",
                "Создайте массив result длины nums.length и верните его. Пока он заполнен нулями — это заготовка результата.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    return result;
                }
                """),
            new StepSpec("Завести накопленную сумму",
                "Создайте переменную sum = 0 для накопления суммы элементов. Верните массив result из нулей.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int sum = 0;
                    return result;
                }
                """),
            new StepSpec("Пройти по индексам массива",
                "Добавьте цикл for по индексам от 0 до nums.length, пока не меняя sum и result. Верните массив result из нулей.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int sum = 0;
                    for (int i = 0; i < nums.length; i++) {
                    }
                    return result;
                }
                """),
            new StepSpec("Накапливать сумму элементов",
                "Внутри цикла прибавляйте nums[i] к sum. Массив result пока не заполняйте и верните его нулевым.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int sum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        sum += nums[i];
                    }
                    return result;
                }
                """),
            new StepSpec("Записывать сумму в результат",
                "Внутри цикла после обновления sum записывайте накопленное значение в result[i]. Верните заполненный массив result.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int sum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        sum += nums[i];
                        result[i] = sum;
                    }
                    return result;
                }
                """),
            new StepSpec("Вернуть массив нарастающих сумм",
                "Верните result после завершения цикла; для [1, 2, 3, 4] должны получиться [1, 3, 6, 10], а для пустого массива — пустой массив.", """
                public static int[] runningSum(int[] nums) {
                    if (nums == null) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int sum = 0;
                    for (int i = 0; i < nums.length; i++) {
                        sum += nums[i];
                        result[i] = sum;
                    }
                    return result;
                }
                """)
        ));

        specs.put("lc-group-anagrams", List.of(
            new StepSpec("Обработать пустой вход",
                "Если strs == null или длина массива равна нулю, верните пустой список. Для непустых входов пока возвращайте пустой список-заглушку.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Создать таблицу групп",
                "Создайте HashMap groups для группировки слов по ключу-анаграмме. Итоговый список пока не собирайте — верните пустой список-заглушку.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать буквы каждого слова",
                "В цикле по strs превращайте слово в массив символов и сортируйте его через Arrays.sort. Слова в группы пока не добавляйте — верните пустой список-заглушку.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                    }
                    return List.of();
                }
                """),
            new StepSpec("Построить ключ из отсортированных букв",
                "Сформируйте строковый ключ key из отсортированного массива символов через new String(chars). Группы пока не заполняйте — метод возвращает пустой список-заглушку.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                    }
                    return List.of();
                }
                """),
            new StepSpec("Добавить слово в группу ключа",
                "Добавляйте слово в список группы через groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word). Итоговый список пока не формируйте — верните пустой список-заглушку.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
                    }
                    return List.of();
                }
                """),
            new StepSpec("Создать список результата",
                "Создайте пустой список result = new ArrayList<>() для будущих групп. Верните его — на этом этапе список пуст.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
                    }
                    List<List<String>> result = new ArrayList<>();
                    return result;
                }
                """),
            new StepSpec("Отсортировать слова внутри групп",
                "Пройдите по всем группам из groups.values() и отсортируйте слова внутри каждой через Collections.sort. Верните пока пустой result.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
                    }
                    List<List<String>> result = new ArrayList<>();
                    for (List<String> group : groups.values()) {
                        Collections.sort(group);
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить группы в результат",
                "Добавьте каждую отсортированную группу в result. На этом этапе верните пустой список-заглушку: порядок групп ещё не отсортирован.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
                    }
                    List<List<String>> result = new ArrayList<>();
                    for (List<String> group : groups.values()) {
                        Collections.sort(group);
                        result.add(group);
                    }
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать группы по первому слову",
                "Отсортируйте result компаратором по первому слову каждой группы через group.get(0). Верните result с упорядоченными группами.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
                    }
                    List<List<String>> result = new ArrayList<>();
                    for (List<String> group : groups.values()) {
                        Collections.sort(group);
                        result.add(group);
                    }
                    result.sort(Comparator.comparing(group -> group.get(0)));
                    return result;
                }
                """),
            new StepSpec("Вернуть сгруппированные анаграммы",
                "Верните готовый result после всех сортировок. Поведение совпадает с эталонным решением задачи.", """
                public static List<List<String>> groupAnagrams(String[] strs) {
                    if (strs == null || strs.length == 0) {
                        return List.of();
                    }
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : strs) {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        String key = new String(chars);
                        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
                    }
                    List<List<String>> result = new ArrayList<>();
                    for (List<String> group : groups.values()) {
                        Collections.sort(group);
                        result.add(group);
                    }
                    result.sort(Comparator.comparing(group -> group.get(0)));
                    return result;
                }
                """)
        ));

        specs.put("os-order-ids-by-status", List.of(
            new StepSpec("Отсортировать заказы по id",
                "Откройте поток orders.stream() и отсортируйте заказы по возрастанию id до группировки. Пока верните пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> idsByStatus(List<Order> orders) {
                    orders.stream()
                        .sorted((first, second) -> first.id.compareTo(second.id))
                        .collect(Collectors.toList());
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Добавить группировку по статусу",
                "Начните collect с Collectors.groupingBy и классификатора order -> order.status. Итоговую таблицу пока не возвращайте — верните пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> idsByStatus(List<Order> orders) {
                    orders.stream()
                        .sorted((first, second) -> first.id.compareTo(second.id))
                        .collect(Collectors.groupingBy(order -> order.status));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Задать TreeMap для ключей-статусов",
                "Добавьте второй аргумент groupingBy — фабрику TreeMap::new, а третьим пока передайте Collectors.toList(). Метод возвращает пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> idsByStatus(List<Order> orders) {
                    orders.stream()
                        .sorted((first, second) -> first.id.compareTo(second.id))
                        .collect(Collectors.groupingBy(
                            order -> order.status,
                            TreeMap::new,
                            Collectors.toList()));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Собрать id через mapping",
                "Замените третий аргумент на Collectors.mapping, который берёт order.id и собирает его в список. Пока верните пустую TreeMap-заглушку, не отдавая собранную таблицу.", """
                public static Map<String, List<String>> idsByStatus(List<Order> orders) {
                    orders.stream()
                        .sorted((first, second) -> first.id.compareTo(second.id))
                        .collect(Collectors.groupingBy(
                            order -> order.status,
                            TreeMap::new,
                            Collectors.mapping(order -> order.id, Collectors.toList())));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Вернуть таблицу id по статусам",
                "Верните результат collect с группировкой по статусам и id внутри групп по алфавиту. Для пустого списка заказов должна получиться пустая таблица.", """
                public static Map<String, List<String>> idsByStatus(List<Order> orders) {
                    return orders.stream()
                        .sorted((first, second) -> first.id.compareTo(second.id))
                        .collect(Collectors.groupingBy(
                            order -> order.status,
                            TreeMap::new,
                            Collectors.mapping(order -> order.id, Collectors.toList())));
                }
                """)
        ));

        specs.put("os-student-best", List.of(
            new StepSpec("Найти студента с максимальной оценкой",
                "Откройте students.stream() и найдите максимум компаратором по полю grade. Результат Optional пока не извлекайте — верните пустую строку-заглушку.", """
                public static String bestStudent(List<Student> students) {
                    students.stream()
                        .max((first, second) -> Integer.compare(first.grade, second.grade));
                    return "";
                }
                """),
            new StepSpec("Извлечь имя лучшего студента",
                "Добавьте .map(student -> student.name), чтобы получить Optional с именем. Пока верните пустую строку-заглушку без извлечения значения.", """
                public static String bestStudent(List<Student> students) {
                    students.stream()
                        .max((first, second) -> Integer.compare(first.grade, second.grade))
                        .map(student -> student.name);
                    return "";
                }
                """),
            new StepSpec("Обработать пустой список через orElse",
                "Закройте Optional через .orElse с пустой строкой по умолчанию и верните имя. Для пустого списка студентов вернётся пустая строка.", """
                public static String bestStudent(List<Student> students) {
                    return students.stream()
                        .max((first, second) -> Integer.compare(first.grade, second.grade))
                        .map(student -> student.name)
                        .orElse("");
                }
                """),
            new StepSpec("Вернуть имя лучшего студента",
                "Верните результат цепочки; при равной оценке stream.max оставит первого студента из списка.", """
                public static String bestStudent(List<Student> students) {
                    return students.stream()
                        .max((first, second) -> Integer.compare(first.grade, second.grade))
                        .map(student -> student.name)
                        .orElse("");
                }
                """)
        ));

        specs.put("os-user-adults", List.of(
            new StepSpec("Отфильтровать совершеннолетних пользователей",
                "Откройте users.stream() и оставьте пользователей с age >= 18, включая ровно 18 лет. Список имён пока не собирайте — верните пустой список-заглушку.", """
                public static List<String> adultNames(List<User> users) {
                    users.stream()
                        .filter(user -> user.age >= 18);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь имена совершеннолетних",
                "Добавьте .map(user -> user.name), чтобы получить поток имён. Пока верните пустой список-заглушку без сбора результата.", """
                public static List<String> adultNames(List<User> users) {
                    users.stream()
                        .filter(user -> user.age >= 18)
                        .map(user -> user.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать имена в список",
                "Соберите поток через .toList() и верните список имён в исходном порядке. Если совершеннолетних нет, вернётся пустой список.", """
                public static List<String> adultNames(List<User> users) {
                    return users.stream()
                        .filter(user -> user.age >= 18)
                        .map(user -> user.name)
                        .toList();
                }
                """)
        ));

        specs.put("stream-distinct", List.of(
            new StepSpec("Обработать null пустым списком",
                "Если numbers == null, верните пустой список List.of(). Для непустых входов пока тоже возвращайте пустой список-заглушку.", """
                public static List<Integer> distinctValues(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток чисел",
                "Откройте поток numbers.stream(); пока он ничего не собирает. Верните пустой список-заглушку.", """
                public static List<Integer> distinctValues(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream();
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторы через distinct",
                "Добавьте к потоку вызов distinct(), который оставляет первое вхождение каждого значения в исходном порядке. Сборку результата ещё не делайте — верните пустой список-заглушку.", """
                public static List<Integer> distinctValues(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream()
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Собрать уникальные значения в список",
                "Соберите поток через toList() и верните результат; для [1, 2, 1, 3, 2] получится [1, 2, 3].", """
                public static List<Integer> distinctValues(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return numbers.stream()
                        .distinct()
                        .toList();
                }
                """)
        ));

        specs.put("stream-group-letter", List.of(
            new StepSpec("Обработать null пустой картой",
                "Если words == null, верните новую пустую TreeMap. Для непустых входов пока тоже возвращайте пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Нормализовать слова в потоке",
                "Откройте words.stream(), обрежьте пробелы через String::trim и приведите слова к нижнему регистру через String::toLowerCase. Карту пока не собирайте — верните пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    words.stream()
                        .map(String::trim)
                        .map(String::toLowerCase);
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Отбросить пустые строки",
                "Добавьте filter, оставляющий только непустые слова после нормализации. Результат пока не собирайте — верните пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    words.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(w -> !w.isEmpty());
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Убрать повторяющиеся слова",
                "Добавьте distinct(), чтобы в потоке осталось по одному вхождению каждого слова. Карту пока не стройте — верните пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    words.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(w -> !w.isEmpty())
                        .distinct();
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Отсортировать слова до группировки",
                "Добавьте sorted(), чтобы слова шли по алфавиту; этот порядок сохранится внутри каждой группы. Метод пока возвращает пустую TreeMap-заглушку.", """
                public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    words.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(w -> !w.isEmpty())
                        .distinct()
                        .sorted();
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Сгруппировать слова по первой букве",
                "Соберите поток через Collectors.groupingBy по первой букве слова с фабрикой TreeMap::new и Collectors.toList(). Верните готовую Map, где ключи и значения отсортированы.", """
                public static Map<String, List<String>> groupByFirstLetter(List<String> words) {
                    if (words == null) {
                        return new TreeMap<>();
                    }
                    return words.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(w -> !w.isEmpty())
                        .distinct()
                        .sorted()
                        .collect(Collectors.groupingBy(
                            w -> w.substring(0, 1),
                            TreeMap::new,
                            Collectors.toList()));
                }
                """)
        ));

        specs.put("stream-sort-desc", List.of(
            new StepSpec("Обработать null пустым списком",
                "Если numbers == null, верните List.of(). Для непустых списков пока возвращайте пустой список-заглушку.", """
                public static List<Integer> sortDesc(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток чисел",
                "Откройте numbers.stream(); пока без сортировки. Верните пустой список-заглушку.", """
                public static List<Integer> sortDesc(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать поток по убыванию",
                "Добавьте sorted(Comparator.reverseOrder()), чтобы получить убывающий порядок с сохранением дубликатов. Список пока не собирайте — верните пустой список-заглушку.", """
                public static List<Integer> sortDesc(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream()
                        .sorted(Comparator.reverseOrder());
                    return List.of();
                }
                """),
            new StepSpec("Собрать убывающий список",
                "Соберите отсортированный поток через toList() и верните список по убыванию. Для пустого входа вернётся пустой список.", """
                public static List<Integer> sortDesc(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return numbers.stream()
                        .sorted(Comparator.reverseOrder())
                        .toList();
                }
                """)
        ));

        specs.put("tree-count-single-child", List.of(
            new StepSpec("Обработать пустое дерево",
                "Если root == null, верните 0. Для непустого дерева пока тоже возвращайте 0-заглушку.", """
                public static int countSingleChild(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить вклад текущего узла",
                "Вычислите contribution: 1, если у узла ровно один ребёнок (только левый или только правый), иначе 0. Верните вклад текущего корня.", """
                public static int countSingleChild(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = ((root.left == null) != (root.right == null)) ? 1 : 0;
                    return contribution;
                }
                """),
            new StepSpec("Рекурсивно обойти поддеревья",
                "Получите количества подходящих узлов в левом и правом поддеревьях рекурсивными вызовами countSingleChild. Пока верните только contribution текущего узла.", """
                public static int countSingleChild(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = ((root.left == null) != (root.right == null)) ? 1 : 0;
                    int left = countSingleChild(root.left);
                    int right = countSingleChild(root.right);
                    return contribution;
                }
                """),
            new StepSpec("Сложить вклад узла и поддеревьев",
                "Верните сумму contribution, left и right, чтобы учесть текущий узел и оба поддерева. Для пустого дерева результат остаётся 0.", """
                public static int countSingleChild(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = ((root.left == null) != (root.right == null)) ? 1 : 0;
                    int left = countSingleChild(root.left);
                    int right = countSingleChild(root.right);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-inorder", List.of(
            new StepSpec("Создать список результата",
                "Создайте пустой список result = new ArrayList<>() в inorderTraversal и верните его. Обход пока не выполняйте.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    return result;
                }
                """),
            new StepSpec("Завести helper обхода inorder",
                "Добавьте приватный helper inorder(TreeNode node, List<Integer> result), который просто выходит, если node == null. Основной метод пока возвращает пустой result.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    return result;
                }

                private static void inorder(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                }
                """),
            new StepSpec("Обходить левое поддерево",
                "В helper перед обработкой узла рекурсивно вызовите inorder(node.left, result). Значения пока не добавляйте — список остаётся пустым.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    return result;
                }

                private static void inorder(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, result);
                }
                """),
            new StepSpec("Добавить значение текущего узла",
                "После обхода левого поддерева добавьте node.val в result. Основной метод пока не вызывает helper, поэтому возвращается пустой список.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    return result;
                }

                private static void inorder(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, result);
                    result.add(node.val);
                }
                """),
            new StepSpec("Обходить правое поддерево",
                "После добавления значения узла рекурсивно вызовите inorder(node.right, result). Helper уже описывает полный in-order обход, но основной метод его пока не вызывает.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    return result;
                }

                private static void inorder(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, result);
                    result.add(node.val);
                    inorder(node.right, result);
                }
                """),
            new StepSpec("Вызвать обход из основного метода",
                "В inorderTraversal вызовите inorder(root, result) и верните заполненный список. Для null-корня helper ничего не добавит, и список останется пустым.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    inorder(root, result);
                    return result;
                }

                private static void inorder(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, result);
                    result.add(node.val);
                    inorder(node.right, result);
                }
                """),
            new StepSpec("Вернуть результат обхода",
                "Верните result после вызова helper; для BST значения идут по возрастанию, а для пустого дерева список пуст.", """
                public static List<Integer> inorderTraversal(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    inorder(root, result);
                    return result;
                }

                private static void inorder(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    inorder(node.left, result);
                    result.add(node.val);
                    inorder(node.right, result);
                }
                """)
        ));

        specs.put("tree-max-leaf", List.of(
            new StepSpec("Обработать пустое дерево",
                "Если root == null, верните 0. Для непустого дерева пока возвращайте 0-заглушку.", """
                public static int maxLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести helper для обхода листьев",
                "Добавьте приватный helper maxLeafNode(TreeNode node): для null он возвращает Integer.MIN_VALUE, а для остальных узлов пока также Integer.MIN_VALUE как заглушку. Публичный maxLeaf по-прежнему возвращает 0-заглушку.", """
                public static int maxLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }

                private static int maxLeafNode(TreeNode node) {
                    if (node == null) {
                        return Integer.MIN_VALUE;
                    }
                    return Integer.MIN_VALUE;
                }
                """),
            new StepSpec("Возвращать значение листа",
                "В helper проверьте, что node — лист (оба ребёнка null), и верните node.val. Для внутренних узлов пока возвращайте Integer.MIN_VALUE, публичный метод возвращает 0-заглушку.", """
                public static int maxLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }

                private static int maxLeafNode(TreeNode node) {
                    if (node == null) {
                        return Integer.MIN_VALUE;
                    }
                    if (node.left == null && node.right == null) {
                        return node.val;
                    }
                    return Integer.MIN_VALUE;
                }
                """),
            new StepSpec("Получить ответы детей рекурсивно",
                "Для внутреннего узла вычислите left = maxLeafNode(node.left) и right = maxLeafNode(node.right). Возврат результата из helper и подключение helper в maxLeaf пока отложены — метод возвращает 0-заглушку.", """
                public static int maxLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }

                private static int maxLeafNode(TreeNode node) {
                    if (node == null) {
                        return Integer.MIN_VALUE;
                    }
                    if (node.left == null && node.right == null) {
                        return node.val;
                    }
                    int left = maxLeafNode(node.left);
                    int right = maxLeafNode(node.right);
                    return Integer.MIN_VALUE;
                }
                """),
            new StepSpec("Вернуть максимальный лист",
                "В helper верните Math.max(left, right), а в публичном maxLeaf для непустого корня вызовите maxLeafNode(root). Для пустого дерева остаётся 0, значения внутренних узлов не учитываются.", """
                public static int maxLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return maxLeafNode(root);
                }

                private static int maxLeafNode(TreeNode node) {
                    if (node == null) {
                        return Integer.MIN_VALUE;
                    }
                    if (node.left == null && node.right == null) {
                        return node.val;
                    }
                    int left = maxLeafNode(node.left);
                    int right = maxLeafNode(node.right);
                    return Math.max(left, right);
                }
                """)
        ));

        specs.put("tree-sum-leaves", List.of(
            new StepSpec("Обработать пустое дерево",
                "Если root == null, верните 0. Для непустого дерева пока возвращайте 0-заглушку.", """
                public static int sumLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Возвращать значение листа",
                "Если узел — лист (оба ребёнка null), верните его значение node.val; корень без детей тоже считается листом. Для внутреннего узла пока возвращайте 0-заглушку.", """
                public static int sumLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val;
                    }
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно посчитать листья детей",
                "Для внутреннего узла получите суммы листьев левого и правого поддеревьев рекурсивными вызовами sumLeaves. Пока верните 0-заглушку вместо их сложения.", """
                public static int sumLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val;
                    }
                    int left = sumLeaves(root.left);
                    int right = sumLeaves(root.right);
                    return 0;
                }
                """),
            new StepSpec("Сложить суммы листьев поддеревьев",
                "Верните left + right, не учитывая значение внутреннего узла. Для пустого дерева результатом остаётся 0.", """
                public static int sumLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val;
                    }
                    int left = sumLeaves(root.left);
                    int right = sumLeaves(root.right);
                    return left + right;
                }
                """)
        ));
    }
}
