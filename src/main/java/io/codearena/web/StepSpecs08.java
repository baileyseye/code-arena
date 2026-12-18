package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs08 {

    private StepSpecs08() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-count-vowels", List.of(
            new StepSpec("Проверить null во входе", "Если строка s равна null, верните 0 — пустой вход не содержит гласных. Для остальных строк верните 0 как заглушку, пока подсчёт не реализован.", """
                public static int countVowels(String s) {
                    if (s == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик гласных", "Заведите int count = 0 для числа подходящих символов. Верните count — на этом шаге он ещё равен 0.", """
                public static int countVowels(String s) {
                    if (s == null) {
                        return 0;
                    }
                    int count = 0;
                    return count;
                }
                """),
            new StepSpec("Пройти по индексам строки", "Добавьте цикл for (int i = 0; i < s.length(); i++) и берите очередной символ s.charAt(i). Подсчёт пока не ведётся, верните count, равный 0.", """
                public static int countVowels(String s) {
                    if (s == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int i = 0; i < s.length(); i++) {
                        char c = s.charAt(i);
                    }
                    return count;
                }
                """),
            new StepSpec("Привести символ к нижнему регистру", "Внутри цикла приводите очередной символ к нижнему регистру через Character.toLowerCase(s.charAt(i)). Верните count — он всё ещё 0, подсчёт будет на следующем шаге.", """
                public static int countVowels(String s) {
                    if (s == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int i = 0; i < s.length(); i++) {
                        char lower = Character.toLowerCase(s.charAt(i));
                    }
                    return count;
                }
                """),
            new StepSpec("Считать гласные буквы", "Если \"aeiou\".indexOf(lower) >= 0, увеличивайте count; остальные символы пропускайте. После цикла пока верните 0 как заглушку — готовое количество вернём на следующем шаге.", """
                public static int countVowels(String s) {
                    if (s == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int i = 0; i < s.length(); i++) {
                        char lower = Character.toLowerCase(s.charAt(i));
                        if ("aeiou".indexOf(lower) >= 0) {
                            count++;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть итоговое количество", "После цикла верните count: для Education подойдут e, u, a, i, o, и ответ будет 5. Подсчёт гласных латинских букв без учёта регистра завершён.", """
                public static int countVowels(String s) {
                    if (s == null) {
                        return 0;
                    }
                    int count = 0;
                    for (int i = 0; i < s.length(); i++) {
                        char lower = Character.toLowerCase(s.charAt(i));
                        if ("aeiou".indexOf(lower) >= 0) {
                            count++;
                        }
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-is-sorted", List.of(
            new StepSpec("Обработать короткий массив", "Если nums == null или в массиве меньше двух элементов, проверять нечего — верните true. Для остальных массивов верните true как заглушку.", """
                public static boolean isSorted(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return true;
                    }
                    return true;
                }
                """),
            new StepSpec("Пройти по соседним элементам", "Идите по индексам for (int i = 1; i < nums.length; i++), чтобы сравнивать текущий элемент с предыдущим. Проверка ещё не добавлена, верните true.", """
                public static boolean isSorted(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return true;
                    }
                    for (int i = 1; i < nums.length; i++) {
                    }
                    return true;
                }
                """),
            new StepSpec("Ловить нарушение порядка", "Если nums[i] < nums[i - 1], порядок нарушен — сразу верните false; равные соседи допустимы. Для массивов длиной от 2 элементов без нарушений временно возвращайте false; для null и массивов длиной < 2 по-прежнему true из шага 1.", """
                public static boolean isSorted(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return true;
                    }
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < nums[i - 1]) {
                            return false;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Вернуть результат проверки", "Если цикл прошёл без нарушений, массив отсортирован по неубыванию — верните true. Проверка массива завершена.", """
                public static boolean isSorted(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return true;
                    }
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < nums[i - 1]) {
                            return false;
                        }
                    }
                    return true;
                }
                """)
        ));

        specs.put("algo-rotate", List.of(
            new StepSpec("Проверить пустой массив и k", "Если nums == null или массив пуст, верните new int[0]; при k == 0 верните копию nums.clone(). Для остальных случаев верните массив нужной длины с нулями как заглушку.", """
                public static int[] rotateArray(int[] nums, int k) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    if (k == 0) {
                        return nums.clone();
                    }
                    return new int[nums.length];
                }
                """),
            new StepSpec("Нормализовать сдвиг k", "Сохраните n = nums.length и нормализуйте сдвиг формулой k = ((k % n) + n) % n, чтобы убрать лишние обороты и сделать отрицательный k неотрицательным. Верните массив из n нулей — поворот ещё не выполнен.", """
                public static int[] rotateArray(int[] nums, int k) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    if (k == 0) {
                        return nums.clone();
                    }
                    int n = nums.length;
                    k = ((k % n) + n) % n;
                    return new int[n];
                }
                """),
            new StepSpec("Создать массив результата", "Создайте result = new int[n] для повёрнутого массива. Пока элементы не заполнены — верните result с нулями.", """
                public static int[] rotateArray(int[] nums, int k) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    if (k == 0) {
                        return nums.clone();
                    }
                    int n = nums.length;
                    k = ((k % n) + n) % n;
                    int[] result = new int[n];
                    return result;
                }
                """),
            new StepSpec("Сдвинуть элементы вправо", "Пройдите for (int i = 0; i < n; i++) и запишите result[(i + k) % n] = nums[i], сдвигая элемент с индексом i вправо на k. После заполнения пока верните new int[n] с нулями как заглушку — готовый result вернём на следующем шаге.", """
                public static int[] rotateArray(int[] nums, int k) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    if (k == 0) {
                        return nums.clone();
                    }
                    int n = nums.length;
                    k = ((k % n) + n) % n;
                    int[] result = new int[n];
                    for (int i = 0; i < n; i++) {
                        result[(i + k) % n] = nums[i];
                    }
                    return new int[n];
                }
                """),
            new StepSpec("Вернуть повёрнутый массив", "Верните result — массив уже сдвинут вправо на нормализованный k; пустой вход остаётся пустым, а k == 0 возвращает копию.", """
                public static int[] rotateArray(int[] nums, int k) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    if (k == 0) {
                        return nums.clone();
                    }
                    int n = nums.length;
                    k = ((k % n) + n) % n;
                    int[] result = new int[n];
                    for (int i = 0; i < n; i++) {
                        result[(i + k) % n] = nums[i];
                    }
                    return result;
                }
                """)
        ));

        specs.put("algo-sum-odd", List.of(
            new StepSpec("Обработать null", "Если nums == null, верните 0. Для остальных массивов верните 0 как заглушку, пока суммирование не реализовано.", """
                public static int sumOdd(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести накопитель суммы", "Заведите int sum = 0 — накопитель нечётных чисел. Верните sum, который пока равен 0.", """
                public static int sumOdd(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    return sum;
                }
                """),
            new StepSpec("Пройти по элементам массива", "Пройдите по массиву циклом for (int num : nums). Внутри пока ничего не делайте и верните sum, равный 0.", """
                public static int sumOdd(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                    }
                    return sum;
                }
                """),
            new StepSpec("Проверить нечётность", "Внутри цикла проверяйте нечётность как num % 2 != 0 — у отрицательных нечётных остаток равен -1, поэтому сравнивать с 1 нельзя. Сумму пока не меняйте, верните 0.", """
                public static int sumOdd(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                        }
                    }
                    return sum;
                }
                """),
            new StepSpec("Прибавлять нечётные к сумме", "Для нечётного элемента прибавляйте num к sum через sum += num. После цикла пока верните 0 как заглушку — готовую сумму вернём на следующем шаге.", """
                public static int sumOdd(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                            sum += num;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму нечётных", "После цикла верните sum; пустой массив или массив из одних чётных дадут 0. Суммирование нечётных элементов завершено.", """
                public static int sumOdd(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                            sum += num;
                        }
                    }
                    return sum;
                }
                """)
        ));

        specs.put("os-employee-lowest-paid-name", List.of(
            new StepSpec("Найти минимум по зарплате", "Откройте employees.stream() и найдите минимум по зарплате через min с компаратором Integer.compare(first.salary, second.salary). На этом шаге верните пустую строку как заглушку вместо имени.", """
                public static String lowestPaidName(List<Employee> employees) {
                    return employees.stream()
                        .min((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> "")
                        .orElse("");
                }
                """),
            new StepSpec("Извлечь имя сотрудника", "Извлеките имя через .map(employee -> employee.name). Для пустого списка пока верните null — обработку пустого списка добавим на следующем шаге.", """
                public static String lowestPaidName(List<Employee> employees) {
                    return employees.stream()
                        .min((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> employee.name)
                        .orElse(null);
                }
                """),
            new StepSpec("Обработать пустой список", "Если сотрудника нет, подставьте пустую строку через .orElse(\"\"). Сохраните результат в переменную result, но пока верните пустую строку как заглушку.", """
                public static String lowestPaidName(List<Employee> employees) {
                    String result = employees.stream()
                        .min((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> employee.name)
                        .orElse("");
                    return "";
                }
                """),
            new StepSpec("Вернуть имя сотрудника", "Верните result — имя сотрудника с минимальной зарплатой; при равной зарплате min оставит первого в списке. Поведение совпадает с эталонным.", """
                public static String lowestPaidName(List<Employee> employees) {
                    String result = employees.stream()
                        .min((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> employee.name)
                        .orElse("");
                    return result;
                }
                """)
        ));

        specs.put("os-employee-names", List.of(
            new StepSpec("Открыть поток сотрудников", "Откройте employees.stream() и верните список пустых строк той же длины как заглушку — имена пока не извлекаются.", """
                public static List<String> employeeNames(List<Employee> employees) {
                    return employees.stream()
                        .map(employee -> "")
                        .toList();
                }
                """),
            new StepSpec("Извлечь имена сотрудников", "Примените к потоку сотрудников .map(employee -> employee.name). Список пока не собирайте — верните List.of() как заглушку.", """
                public static List<String> employeeNames(List<Employee> employees) {
                    employees.stream()
                        .map(employee -> employee.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть имена", "Соберите имена через .toList() и верните результат; пустой список сотрудников даст пустой список.", """
                public static List<String> employeeNames(List<Employee> employees) {
                    return employees.stream()
                        .map(employee -> employee.name)
                        .toList();
                }
                """)
        ));

        specs.put("os-user-names-by-city", List.of(
            new StepSpec("Отсортировать пользователей по имени", "Откройте users.stream() и отсортируйте пользователей по имени через .sorted((first, second) -> first.name.compareTo(second.name)). На этом шаге верните пустую Map как заглушку.", """
                public static Map<String, List<String>> namesByCity(List<User> users) {
                    users.stream()
                        .sorted((first, second) -> first.name.compareTo(second.name));
                    return Map.of();
                }
                """),
            new StepSpec("Сгруппировать по городам", "Начните .collect(Collectors.groupingBy(...)) с классификатором user -> user.city. Результат пока не собирайте — верните пустую Map.", """
                public static Map<String, List<String>> namesByCity(List<User> users) {
                    users.stream()
                        .sorted((first, second) -> first.name.compareTo(second.name))
                        .collect(Collectors.groupingBy((User user) -> user.city));
                    return Map.of();
                }
                """),
            new StepSpec("Сортировать ключи через TreeMap", "Вторым аргументом groupingBy передайте фабрику TreeMap::new, чтобы города-ключи шли по алфавиту. Третьим аргументом пока используйте Collectors.mapping(user -> \"\", Collectors.toList()) — верните Map с пустыми именами как заглушку.", """
                public static Map<String, List<String>> namesByCity(List<User> users) {
                    return users.stream()
                        .sorted((first, second) -> first.name.compareTo(second.name))
                        .collect(Collectors.groupingBy(
                            (User user) -> user.city,
                            TreeMap::new,
                            Collectors.mapping(user -> "", Collectors.toList())));
                }
                """),
            new StepSpec("Собрать имена в группы", "Третьим аргументом передайте Collectors.mapping(user -> user.name, Collectors.toList()), чтобы в каждой группе оказались имена пользователей. Сохраните готовую Map в переменную result, но пока верните Map.of() как заглушку.", """
                public static Map<String, List<String>> namesByCity(List<User> users) {
                    Map<String, List<String>> result = users.stream()
                        .sorted((first, second) -> first.name.compareTo(second.name))
                        .collect(Collectors.groupingBy(
                            (User user) -> user.city,
                            TreeMap::new,
                            Collectors.mapping((User user) -> user.name, Collectors.toList())));
                    return Map.of();
                }
                """),
            new StepSpec("Вернуть имена по городам", "Верните result — Map<String, List<String>>, где города и имена внутри групп идут по алфавиту; для пустого входа он будет пустым.", """
                public static Map<String, List<String>> namesByCity(List<User> users) {
                    Map<String, List<String>> result = users.stream()
                        .sorted((first, second) -> first.name.compareTo(second.name))
                        .collect(Collectors.groupingBy(
                            (User user) -> user.city,
                            TreeMap::new,
                            Collectors.mapping((User user) -> user.name, Collectors.toList())));
                    return result;
                }
                """)
        ));

        specs.put("queue-sliding-window-max", List.of(
            new StepSpec("Проверить входные параметры", "Если nums == null или пуст, k <= 0 или k > nums.length, верните new int[0]. Для корректных входов на этом шаге тоже верните пустой массив.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Выделить массив результата", "Создайте int[] result = new int[nums.length - k + 1] — по одному максимуму на каждое окно. Верните result, заполненный нулями.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length - k + 1];
                    return result;
                }
                """),
            new StepSpec("Создать монотонную очередь", "Создайте Deque<Integer> deque = new ArrayDeque<>() для индексов элементов окна; максимум будет храниться в голове очереди. Верните result с нулями — обработка ещё не идёт.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length - k + 1];
                    Deque<Integer> deque = new ArrayDeque<>();
                    return result;
                }
                """),
            new StepSpec("Завести позицию и цикл по массиву", "Заведите int pos = 0 для записи ответа и цикл for (int i = 0; i < nums.length; i++). Внутри цикла пока ничего не делайте и верните result.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length - k + 1];
                    Deque<Integer> deque = new ArrayDeque<>();
                    int pos = 0;
                    for (int i = 0; i < nums.length; i++) {
                    }
                    return result;
                }
                """),
            new StepSpec("Убирать устаревшие индексы", "В начале итерации удаляйте из головы индексы, вышедшие из окна: while (!deque.isEmpty() && deque.peekFirst() <= i - k) deque.pollFirst(). Верните result — он ещё заполнен нулями.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length - k + 1];
                    Deque<Integer> deque = new ArrayDeque<>();
                    int pos = 0;
                    for (int i = 0; i < nums.length; i++) {
                        while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                            deque.pollFirst();
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Поддерживать убывание в очереди", "Убирайте из хвоста индексы с nums[deque.peekLast()] <= nums[i], чтобы значения в deque убывали. Верните result — запись максимумов ещё не добавлена.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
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
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить текущий индекс в хвост", "Добавьте текущий индекс в хвост очереди: deque.addLast(i). Верните result — он всё ещё заполнен нулями.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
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
                    }
                    return result;
                }
                """),
            new StepSpec("Записывать максимум окна", "Когда окно набрано (i >= k - 1), запишите максимум окна: result[pos++] = nums[deque.peekFirst()]. После цикла пока верните new int[nums.length - k + 1] с нулями как заглушку — готовый result вернём на следующем шаге.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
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
                    return new int[nums.length - k + 1];
                }
                """),
            new StepSpec("Вернуть максимумы окон", "После цикла верните result: при k = 1 это сам nums, при k = nums.length — один максимум. Обработка скользящего окна завершена.", """
                public static int[] maxSlidingWindow(int[] nums, int k) {
                    if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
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
                """)
        ));

        specs.put("stack-next-greater", List.of(
            new StepSpec("Проверить пустой массив", "Если nums == null или nums.length == 0, верните new int[0], чтобы не индексировать пустой массив. Для остальных входов на этом шаге верните пустой массив.", """
                public static int[] nextGreater(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Заполнить результат значением -1", "Создайте int[] result = new int[nums.length] и заполните его -1 циклом — -1 значит, что большего справа нет. Верните result.", """
                public static int[] nextGreater(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    for (int i = 0; i < result.length; i++) {
                        result[i] = -1;
                    }
                    return result;
                }
                """),
            new StepSpec("Создать стек индексов", "Создайте Deque<Integer> stack = new ArrayDeque<>() — стек будет хранить индексы, а не значения. Верните result, заполненный -1.", """
                public static int[] nextGreater(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    for (int i = 0; i < result.length; i++) {
                        result[i] = -1;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    return result;
                }
                """),
            new StepSpec("Пройти по массиву слева направо", "Добавьте цикл for (int i = 0; i < nums.length; i++). Внутри пока ничего не делайте и верните result.", """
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
                    }
                    return result;
                }
                """),
            new StepSpec("Найти больший элемент для стека", "Пока стек не пуст и nums[stack.peek()] < nums[i], снимайте index = stack.pop() и пишите result[index] = nums[i] — текущее число станет первым большим справа. Стек пока пуст, потому что push ещё не добавлен, поэтому result остаётся заполненным -1; верните result.", """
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
                            int index = stack.pop();
                            result[index] = nums[i];
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Положить индекс в стек", "После обработки стековых кандидатов положите текущий индекс в стек: stack.push(i). После цикла пока верните new int[nums.length] с нулями как заглушку — готовый result вернём на следующем шаге.", """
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
                            int index = stack.pop();
                            result[index] = nums[i];
                        }
                        stack.push(i);
                    }
                    return new int[nums.length];
                }
                """),
            new StepSpec("Вернуть массив ответов", "После цикла верните result: у индексов, оставшихся в стеке, большего справа не нашлось, и у них сохранилась -1.", """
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
                            int index = stack.pop();
                            result[index] = nums[i];
                        }
                        stack.push(i);
                    }
                    return result;
                }
                """)
        ));

        specs.put("stream-all-longer-than", List.of(
            new StepSpec("Обработать null-список", "Если words == null, верните false — null не считается пустым списком. Для остальных списков на этом шаге тоже верните false.", """
                public static boolean allLongerThan(List<String> words, int minLength) {
                    if (words == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Открыть поток слов", "Откройте поток words.stream(). Проверку пока не выполняйте, верните false.", """
                public static boolean allLongerThan(List<String> words, int minLength) {
                    if (words == null) {
                        return false;
                    }
                    words.stream();
                    return false;
                }
                """),
            new StepSpec("Проверить длину каждого слова", "Вызовите allMatch(word -> word.length() > minLength) — сравнение строгое, слово ровно длины minLength нарушает условие. Сохраните результат в переменную result, но пока верните false как заглушку.", """
                public static boolean allLongerThan(List<String> words, int minLength) {
                    if (words == null) {
                        return false;
                    }
                    boolean result = words.stream()
                        .allMatch(word -> word.length() > minLength);
                    return false;
                }
                """),
            new StepSpec("Вернуть результат проверки", "Верните result — true, если все слова длиннее minLength; пустой список даст true по определению allMatch. Проверка всех слов завершена.", """
                public static boolean allLongerThan(List<String> words, int minLength) {
                    if (words == null) {
                        return false;
                    }
                    boolean result = words.stream()
                        .allMatch(word -> word.length() > minLength);
                    return result;
                }
                """)
        ));

        specs.put("stream-corporate", List.of(
            new StepSpec("Обработать пустой вход", "Если mailingLists == null или пуст, верните List.of(). Для непустого входа тоже верните пустой список как заглушку.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Расплющить списки рассылки", "Расплющьте вложенные списки через mailingLists.stream().flatMap(List::stream). Соберите адреса через toList() и верните их без обработки.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return mailingLists.stream()
                        .flatMap(List::stream)
                        .toList();
                }
                """),
            new StepSpec("Привести адреса к единому виду", "Обрежьте пробелы через .map(String::trim) и приведите к нижнему регистру через .map(String::toLowerCase). Верните преобразованный список.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return mailingLists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .toList();
                }
                """),
            new StepSpec("Отбросить пустые строки", "Добавьте .filter(mail -> !mail.isEmpty()), чтобы пустые адреса не попадали в результат. Верните отфильтрованный список.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return mailingLists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(mail -> !mail.isEmpty())
                        .toList();
                }
                """),
            new StepSpec("Оставить домен company.com", "Оставьте только адреса с суффиксом @company.com через .filter(mail -> mail.endsWith(\"@company.com\")) — это отсечёт mycompany.com. Верните результат фильтрации.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return mailingLists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(mail -> !mail.isEmpty())
                        .filter(mail -> mail.endsWith("@company.com"))
                        .toList();
                }
                """),
            new StepSpec("Убрать повторяющиеся адреса", "Добавьте .distinct(), чтобы одинаковые адреса встречались один раз. Верните список без повторов.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return mailingLists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(mail -> !mail.isEmpty())
                        .filter(mail -> mail.endsWith("@company.com"))
                        .distinct()
                        .toList();
                }
                """),
            new StepSpec("Отсортировать адреса по алфавиту", "Добавьте .sorted(), чтобы адреса шли по алфавиту. Сборку через toList() пока не выполняйте — верните List.of() как заглушку.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    mailingLists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(mail -> !mail.isEmpty())
                        .filter(mail -> mail.endsWith("@company.com"))
                        .distinct()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать итоговый список", "Соберите поток через .toList() и верните результат: уникальные адреса домена @company.com в нижнем регистре, по алфавиту.", """
                public static List<String> corporateRecipients(List<List<String>> mailingLists) {
                    if (mailingLists == null || mailingLists.isEmpty()) {
                        return List.of();
                    }
                    return mailingLists.stream()
                        .flatMap(List::stream)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(mail -> !mail.isEmpty())
                        .filter(mail -> mail.endsWith("@company.com"))
                        .distinct()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("stream-flatten", List.of(
            new StepSpec("Проверить null-список", "Если listOfLists == null, верните пустой список. Для непустого входа тоже верните пустой список как заглушку.", """
                public static List<String> flatten(List<List<String>> listOfLists) {
                    if (listOfLists == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Слить вложенные списки в поток", "Откройте listOfLists.stream() и примените flatMap(List::stream) — каждый вложенный список станет частью одного потока. Пока верните List.of() как заглушку, сборку через toList() добавим на следующем шаге.", """
                public static List<String> flatten(List<List<String>> listOfLists) {
                    if (listOfLists == null) {
                        return List.of();
                    }
                    listOfLists.stream()
                        .flatMap(List::stream);
                    return List.of();
                }
                """),
            new StepSpec("Собрать плоский список", "Соберите элементы через toList() и верните плоский список; пустые вложенные списки просто ничего не добавят.", """
                public static List<String> flatten(List<List<String>> listOfLists) {
                    if (listOfLists == null) {
                        return List.of();
                    }
                    return listOfLists.stream()
                        .flatMap(List::stream)
                        .toList();
                }
                """)
        ));

        specs.put("stream-lengths", List.of(
            new StepSpec("Проверить null-список", "Если words == null, верните List.of(). Для непустого списка тоже верните пустой список как заглушку.", """
                public static List<Integer> lengths(List<String> words) {
                    if (words == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток строк", "Откройте поток words.stream() и верните список нулей той же длины как заглушку — длины пока не считаются.", """
                public static List<Integer> lengths(List<String> words) {
                    if (words == null) {
                        return List.of();
                    }
                    return words.stream()
                        .map(word -> 0)
                        .toList();
                }
                """),
            new StepSpec("Заменить строки длинами", "Примените map(String::length) — каждая строка станет числом своих символов, пустая строка даст 0. Пока верните List.of() как заглушку, сборку через toList() добавим на следующем шаге.", """
                public static List<Integer> lengths(List<String> words) {
                    if (words == null) {
                        return List.of();
                    }
                    words.stream()
                        .map(String::length);
                    return List.of();
                }
                """),
            new StepSpec("Вернуть список длин", "Соберите длины через toList() и верните список; пустой вход даст пустой список.", """
                public static List<Integer> lengths(List<String> words) {
                    if (words == null) {
                        return List.of();
                    }
                    return words.stream()
                        .map(String::length)
                        .toList();
                }
                """)
        ));

        specs.put("tree-count-even-leaves", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните 0 — пустое поддерево листьев не содержит. Для остальных деревьев на этом шаге тоже верните 0.", """
                public static int countEvenLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Проверить лист на чётность", "Если root — лист (root.left == null && root.right == null), верните 1 при root.val % 2 == 0 и 0 иначе. Для внутренних узлов пока верните 0.", """
                public static int countEvenLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val % 2 == 0 ? 1 : 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно обойти детей", "Для внутреннего узла рекурсивно вызовите countEvenLeaves для левого и правого ребёнка: int left = ... и int right = .... Пока верните 0 как заглушку вместо суммы.", """
                public static int countEvenLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val % 2 == 0 ? 1 : 0;
                    }
                    int left = countEvenLeaves(root.left);
                    int right = countEvenLeaves(root.right);
                    return 0;
                }
                """),
            new StepSpec("Сложить результаты детей", "Верните left + right — значение внутреннего узла не проверяется, даже если оно чётное. Подсчёт чётных листьев завершён.", """
                public static int countEvenLeaves(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    if (root.left == null && root.right == null) {
                        return root.val % 2 == 0 ? 1 : 0;
                    }
                    int left = countEvenLeaves(root.left);
                    int right = countEvenLeaves(root.right);
                    return left + right;
                }
                """)
        ));

        specs.put("tree-max-value", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните 0 — это отдельный случай пустого дерева. Для непустого дерева пока верните 0 как заглушку.", """
                public static int maxValue(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести помощник maxNode", "Добавьте вспомогательную функцию maxNode(node), которая для null возвращает Integer.MIN_VALUE, а для непустого узла пока возвращает node.val. Публичный метод при непустом корне вызывает maxNode(root).", """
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
                    return node.val;
                }
                """),
            new StepSpec("Получить максимумы детей", "В maxNode для непустого узла получите максимумы детей: int left = maxNode(node.left) и int right = maxNode(node.right). Пока верните node.val как заглушку.", """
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
                    int left = maxNode(node.left);
                    int right = maxNode(node.right);
                    return node.val;
                }
                """),
            new StepSpec("Вернуть максимум дерева", "Верните Math.max(node.val, Math.max(left, right)); публичный метод возвращает maxNode(root). Максимум дерева найден.", """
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
                    int left = maxNode(node.left);
                    int right = maxNode(node.right);
                    return Math.max(node.val, Math.max(left, right));
                }
                """)
        ));

        specs.put("tree-postorder", List.of(
            new StepSpec("Создать список и вызвать обход", "Создайте List<Integer> result = new ArrayList<>(); если root == null, сразу верните пустой список, иначе вызовите вспомогательный метод collect(root, result). Сам collect пока пустой, поэтому вернётся пустой список.", """
                public static List<Integer> postorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, result);
                    return result;
                }

                private static void collect(TreeNode node, List<Integer> result) {
                }
                """),
            new StepSpec("Добавить проверку null в обход", "В методе collect(node, result) при node == null просто делайте return. Пока список результата остаётся пустым.", """
                public static List<Integer> postorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, result);
                    return result;
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                }
                """),
            new StepSpec("Обойти левое поддерево", "Сначала рекурсивно вызовите collect(node.left, result) — левое поддерево обрабатывается целиком. Значения пока не добавляйте, верните пустой список.", """
                public static List<Integer> postorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, result);
                    return result;
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    collect(node.left, result);
                }
                """),
            new StepSpec("Обойти правое поддерево", "Затем рекурсивно вызовите collect(node.right, result) — правое поддерево обрабатывается после левого. Значения пока не добавляйте.", """
                public static List<Integer> postorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, result);
                    return result;
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    collect(node.left, result);
                    collect(node.right, result);
                }
                """),
            new StepSpec("Добавить значение узла после детей", "В методе collect после обхода детей добавьте значение узла: result.add(node.val) — порядок обхода станет левое поддерево, правое поддерево, корень. Внешний метод postorder пока возвращает пустой список List.of() как заглушку — готовый result вернём на следующем шаге.", """
                public static List<Integer> postorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    collect(root, result);
                    return List.of();
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    collect(node.left, result);
                    collect(node.right, result);
                    result.add(node.val);
                }
                """),
            new StepSpec("Вернуть post-order обход", "Верните result: для root == null список пуст, иначе значения идут в порядке левое поддерево, правое поддерево, корень.", """
                public static List<Integer> postorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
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
                """)
        ));
    }
}
