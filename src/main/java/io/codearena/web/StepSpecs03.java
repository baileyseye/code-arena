package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs03 {

    private StepSpecs03() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-anagram", List.of(
            new StepSpec("Проверить null и длину",
                "Верните false, если хотя бы одна строка равна null или длины строк различаются. "
                    + "Для остальных входов на этом этапе метод возвращает false-заглушку.", """
                public static boolean isAnagram(String first, String second) {
                    if (first == null || second == null || first.length() != second.length()) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Создать массив частот",
                "Создайте массив counts из 26 нулей для подсчёта букв. "
                    + "Пока метод возвращает false-заглушку.", """
                public static boolean isAnagram(String first, String second) {
                    if (first == null || second == null || first.length() != second.length()) {
                        return false;
                    }
                    int[] counts = new int[26];
                    return false;
                }
                """),
            new StepSpec("Посчитать буквы первой строки",
                "Пройдите по символам first и увеличивайте счётчик counts[c - 'a'] для каждой буквы. "
                    + "На этом этапе метод по-прежнему возвращает false.", """
                public static boolean isAnagram(String first, String second) {
                    if (first == null || second == null || first.length() != second.length()) {
                        return false;
                    }
                    int[] counts = new int[26];
                    for (char c : first.toCharArray()) {
                        counts[c - 'a']++;
                    }
                    return false;
                }
                """),
            new StepSpec("Вычесть буквы второй строки",
                "Пройдите по символам second и уменьшайте счётчик counts[c - 'a'] для каждой буквы. "
                    + "Метод на этом этапе возвращает false-заглушку.", """
                public static boolean isAnagram(String first, String second) {
                    if (first == null || second == null || first.length() != second.length()) {
                        return false;
                    }
                    int[] counts = new int[26];
                    for (char c : first.toCharArray()) {
                        counts[c - 'a']++;
                    }
                    for (char c : second.toCharArray()) {
                        counts[c - 'a']--;
                    }
                    return false;
                }
                """),
            new StepSpec("Проверить счётчики на ноль",
                "Пройдите по массиву counts и верните false, если хотя бы один счётчик не равен нулю. "
                    + "Если все счётчики обнулились, на этом этапе метод пока возвращает false.", """
                public static boolean isAnagram(String first, String second) {
                    if (first == null || second == null || first.length() != second.length()) {
                        return false;
                    }
                    int[] counts = new int[26];
                    for (char c : first.toCharArray()) {
                        counts[c - 'a']++;
                    }
                    for (char c : second.toCharArray()) {
                        counts[c - 'a']--;
                    }
                    for (int count : counts) {
                        if (count != 0) {
                            return false;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Вернуть true для анаграммы",
                "Если после проверки ни один счётчик не отличается от нуля, верните true. "
                    + "Метод завершает проверку анаграммы.", """
                public static boolean isAnagram(String first, String second) {
                    if (first == null || second == null || first.length() != second.length()) {
                        return false;
                    }
                    int[] counts = new int[26];
                    for (char c : first.toCharArray()) {
                        counts[c - 'a']++;
                    }
                    for (char c : second.toCharArray()) {
                        counts[c - 'a']--;
                    }
                    for (int count : counts) {
                        if (count != 0) {
                            return false;
                        }
                    }
                    return true;
                }
                """)
        ));

        specs.put("algo-fibonacci", List.of(
            new StepSpec("Вернуть 0 для неположительных n",
                "Если n <= 0, верните 0. "
                    + "Для положительных n на этом этапе возвращается 0-заглушка.", """
                public static int fib(int n) {
                    if (n <= 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Обработать n равное 1",
                "Если n == 1, верните 1. "
                    + "Для n больше 1 метод пока возвращает 0-заглушку.", """
                public static int fib(int n) {
                    if (n <= 0) {
                        return 0;
                    }
                    if (n == 1) {
                        return 1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести previous и current",
                "Заведите previous = 0 и current = 1 для двух последних чисел Фибоначчи. "
                    + "Для n > 1 (после ранних возвратов) метод пока возвращает 0-заглушку.", """
                public static int fib(int n) {
                    if (n <= 0) {
                        return 0;
                    }
                    if (n == 1) {
                        return 1;
                    }
                    int previous = 0;
                    int current = 1;
                    return 0;
                }
                """),
            new StepSpec("Запустить цикл от 2 до n",
                "Добавьте цикл for от i = 2 до n включительно. "
                    + "Тело цикла пока пустое, а для n > 1 метод возвращает 0-заглушку.", """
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
                    }
                    return 0;
                }
                """),
            new StepSpec("Считать следующее число Фибоначчи",
                "На каждой итерации вычисляйте next как сумму previous и current. "
                    + "Для n > 1 метод на этом этапе всё ещё возвращает 0-заглушку.", """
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
                    }
                    return 0;
                }
                """),
            new StepSpec("Сдвинуть окно значений",
                "После вычисления next сдвигайте окно: previous = current, затем current = next. "
                    + "После цикла для n > 1 метод пока возвращает 0-заглушку.", """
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
                    return 0;
                }
                """),
            new StepSpec("Вернуть текущее число Фибоначчи",
                "После завершения цикла верните current — в нём находится fib(n).", """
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
                """)
        ));

        specs.put("algo-move-zeroes", List.of(
            new StepSpec("Обработать null и пустой массив",
                "Если nums равен null или пуст, верните пустой массив new int[0]. "
                    + "Для непустого массива на этом этапе тоже возвращается пустой массив-заглушка.", """
                public static int[] moveZeroes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Создать result и указатель pos",
                "Создайте массив result длины nums.length и указатель записи pos = 0. "
                    + "На этом этапе верните result — массив из одних нулей.", """
                public static int[] moveZeroes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    return result;
                }
                """),
            new StepSpec("Пройти по исходному массиву",
                "Добавьте цикл for-each по элементам nums. "
                    + "Цикл пока ничего не делает, метод возвращает массив нулей result.", """
                public static int[] moveZeroes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                    }
                    return result;
                }
                """),
            new StepSpec("Записать ненулевые в начало",
                "Если элемент не равен нулю, запишите его в result[pos++] — так сохраняется порядок ненулевых, "
                    + "а хвост остаётся нулевым. На этом этапе верните массив нулей-заглушку new int[nums.length].", """
                public static int[] moveZeroes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                        if (num != 0) {
                            result[pos++] = num;
                        }
                    }
                    return new int[nums.length];
                }
                """),
            new StepSpec("Вернуть собранный массив",
                "Верните result: ненулевые элементы стоят в начале в исходном порядке, "
                    + "оставшиеся позиции заполнены нулями.", """
                public static int[] moveZeroes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int pos = 0;
                    for (int num : nums) {
                        if (num != 0) {
                            result[pos++] = num;
                        }
                    }
                    return result;
                }
                """)
        ));

        specs.put("algo-range", List.of(
            new StepSpec("Обработать пустой массив",
                "Если nums равен null или пуст, верните 0. "
                    + "Для непустого массива на этом этапе метод возвращает 0-заглушку.", """
                public static int range(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Запомнить первый элемент",
                "Инициализируйте min и max первым элементом nums[0]. "
                    + "Метод пока возвращает 0.", """
                public static int range(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int min = nums[0];
                    int max = nums[0];
                    return 0;
                }
                """),
            new StepSpec("Пройти остальные элементы",
                "Добавьте цикл for с индексом от 1 до конца массива. "
                    + "Тело цикла пока пустое, метод возвращает 0-заглушку.", """
                public static int range(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int min = nums[0];
                    int max = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Обновлять минимум",
                "Если очередной элемент меньше min, обновите min. "
                    + "После цикла метод пока возвращает 0-заглушку.", """
                public static int range(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int min = nums[0];
                    int max = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < min) {
                            min = nums[i];
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Обновлять максимум",
                "Если очередной элемент больше max, обновите max. "
                    + "На этом этапе метод всё ещё возвращает 0.", """
                public static int range(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int min = nums[0];
                    int max = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < min) {
                            min = nums[i];
                        }
                        if (nums[i] > max) {
                            max = nums[i];
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть разницу max и min",
                "После цикла верните max - min; для массива из одного элемента получится 0.", """
                public static int range(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int min = nums[0];
                    int max = nums[0];
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < min) {
                            min = nums[i];
                        }
                        if (nums[i] > max) {
                            max = nums[i];
                        }
                    }
                    return max - min;
                }
                """)
        ));

        specs.put("algo-three-consecutive-odds", List.of(
            new StepSpec("Отсечь null и короткий массив",
                "Если nums равен null или в нём меньше трёх элементов, верните false. "
                    + "Для остальных входов на этом этапе возвращается false-заглушка.", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Завести счётчик серии streak",
                "Заведите int streak = 0 — длину текущей серии нечётных чисел. "
                    + "Метод пока возвращает false.", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    int streak = 0;
                    return false;
                }
                """),
            new StepSpec("Пройти по массиву циклом",
                "Добавьте for-each цикл по элементам nums. "
                    + "Тело цикла пустое, метод возвращает false-заглушку.", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    int streak = 0;
                    for (int num : nums) {
                    }
                    return false;
                }
                """),
            new StepSpec("Увеличивать streak на нечётных",
                "Если num % 2 != 0, увеличивайте streak на единицу. "
                    + "На этом этапе метод всё ещё возвращает false.", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    int streak = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                            streak++;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Сбрасывать streak на чётных",
                "Если число чётное, сбрасывайте streak в 0 — чётное число разрывает серию. "
                    + "После цикла верните false-заглушку.", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    int streak = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                            streak++;
                        } else {
                            streak = 0;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Возвращать true при streak == 3",
                "Как только streak достигает 3, сразу верните true. "
                    + "Если цикл завершился без такой серии, на этом этапе после цикла возвращается true-заглушка "
                    + "(короткие массивы по-прежнему отсекаются ранним false).", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    int streak = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                            streak++;
                        } else {
                            streak = 0;
                        }
                        if (streak == 3) {
                            return true;
                        }
                    }
                    return true;
                }
                """),
            new StepSpec("Вернуть false после цикла",
                "После завершения цикла верните false — трёх нечётных подряд в массиве не нашлось.", """
                public static boolean threeConsecutiveOdds(int[] nums) {
                    if (nums == null || nums.length < 3) {
                        return false;
                    }
                    int streak = 0;
                    for (int num : nums) {
                        if (num % 2 != 0) {
                            streak++;
                        } else {
                            streak = 0;
                        }
                        if (streak == 3) {
                            return true;
                        }
                    }
                    return false;
                }
                """)
        ));

        specs.put("os-order-total-by-customer", List.of(
            new StepSpec("Открыть поток заказов",
                "Откройте orders.stream() и вызовите collect с groupingBy. "
                    + "На этом этапе результат группировки не используется — метод возвращает пустую TreeMap-заглушку.", """
                public static Map<String, Integer> totalByCustomer(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(order -> "all"));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Сгруппировать по полю customer",
                "Укажите классификатор ключа order -> order.customer в groupingBy. "
                    + "Результат по-прежнему не возвращается — метод отдаёт пустую TreeMap-заглушку.", """
                public static Map<String, Integer> totalByCustomer(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(order -> order.customer));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Добавить фабрику TreeMap::new",
                "Передайте TreeMap::new как фабрику Map, чтобы клиенты шли по алфавиту. "
                    + "Вместо суммы пока используется заглушка summingInt(order -> 0), поэтому метод возвращает нули по каждому клиенту.", """
                public static Map<String, Integer> totalByCustomer(List<Order> orders) {
                    return orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.customer,
                            TreeMap::new,
                            Collectors.summingInt(order -> 0)));
                }
                """),
            new StepSpec("Суммировать amount по клиентам",
                "Замените заглушку на Collectors.summingInt(order -> order.amount), "
                    + "чтобы для каждого клиента считалась сумма его заказов. "
                    + "На этом этапе результат сохраняется в totals, но метод возвращает пустую TreeMap-заглушку.", """
                public static Map<String, Integer> totalByCustomer(List<Order> orders) {
                    Map<String, Integer> totals = orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.customer,
                            TreeMap::new,
                            Collectors.summingInt(order -> order.amount)));
                    return new TreeMap<>();
                }
                """),
            new StepSpec("Вернуть итоговую таблицу сумм",
                "Верните собранную таблицу totals: ключи-клиенты идут по алфавиту, "
                    + "а пустой список заказов даёт пустую таблицу.", """
                public static Map<String, Integer> totalByCustomer(List<Order> orders) {
                    Map<String, Integer> totals = orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.customer,
                            TreeMap::new,
                            Collectors.summingInt(order -> order.amount)));
                    return totals;
                }
                """)
        ));

        specs.put("os-student-sorted-names", List.of(
            new StepSpec("Извлечь имена студентов",
                "Откройте students.stream() и извлеките имя каждого студента через .map(student -> student.name). "
                    + "На этом этапе метод возвращает пустой список-заглушку.", """
                public static List<String> sortedNames(List<Student> students) {
                    students.stream()
                        .map(student -> student.name);
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать имена по алфавиту",
                "Добавьте .sorted() к потоку имён — повторы сохраняются, а порядок становится алфавитным. "
                    + "Метод пока возвращает пустой список.", """
                public static List<String> sortedNames(List<Student> students) {
                    students.stream()
                        .map(student -> student.name)
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать имена через toList",
                "Соберите отсортированные имена в список с помощью .toList(). "
                    + "На этом этапе результат сохраняется в переменной, а метод возвращает пустой список-заглушку.", """
                public static List<String> sortedNames(List<Student> students) {
                    List<String> sorted = students.stream()
                        .map(student -> student.name)
                        .sorted()
                        .toList();
                    return List.of();
                }
                """),
            new StepSpec("Вернуть отсортированный список",
                "Верните собранный список имён; для пустого входного списка получится пустой список.", """
                public static List<String> sortedNames(List<Student> students) {
                    return students.stream()
                        .map(student -> student.name)
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("os-user-any-adult", List.of(
            new StepSpec("Открыть поток пользователей",
                "Откройте users.stream(). "
                    + "На этом этапе метод возвращает false-заглушку.", """
                public static boolean anyAdult(List<User> users) {
                    users.stream();
                    return false;
                }
                """),
            new StepSpec("Проверить возраст через anyMatch",
                "Добавьте .anyMatch(user -> user.age >= 18) — проверка остановится на первом совершеннолетнем. "
                    + "Результат сохраните в переменной, но пока верните false-заглушку.", """
                public static boolean anyAdult(List<User> users) {
                    boolean found = users.stream().anyMatch(user -> user.age >= 18);
                    return false;
                }
                """),
            new StepSpec("Вернуть результат проверки",
                "Верните найденный результат; для пустого списка anyMatch автоматически даст false.", """
                public static boolean anyAdult(List<User> users) {
                    return users.stream().anyMatch(user -> user.age >= 18);
                }
                """)
        ));

        specs.put("stack-baseball-game", List.of(
            new StepSpec("Обработать пустой ввод",
                "Если operations равен null или массив пуст, верните 0. "
                    + "Для непустого ввода на этом этапе тоже возвращается 0-заглушка.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Создать стек очков",
                "Создайте Deque<Integer> stack = new ArrayDeque<>() для хранения истории очков. "
                    + "Метод пока возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    return 0;
                }
                """),
            new StepSpec("Пройти по операциям",
                "Добавьте цикл for по всем строкам operations. "
                    + "Тело цикла пока пустое, метод возвращает 0.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Обработать отмену C",
                "Для операции «C» снимите последнее очко со стека через stack.pop(). "
                    + "На промежуточном этапе стек ещё может быть пустым, поэтому проверяйте его на пустоту; "
                    + "метод возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C") && !stack.isEmpty()) {
                            stack.pop();
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Обработать удвоение D",
                "Для операции «D» удвойте последнее очко и положите результат обратно через stack.push(stack.peek() * 2). "
                    + "Проверяйте стек на пустоту; метод возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C")) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        } else if (op.equals("D") && !stack.isEmpty()) {
                            stack.push(stack.peek() * 2);
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Начать обработку плюса",
                "Для операции «+» снимите верхний элемент last = stack.pop() и запомните новое верхнее значение b = stack.peek(). "
                    + "Проверяйте, что в стеке минимум два элемента; метод пока возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C")) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        } else if (op.equals("D")) {
                            if (!stack.isEmpty()) {
                                stack.push(stack.peek() * 2);
                            }
                        } else if (op.equals("+") && stack.size() >= 2) {
                            int last = stack.pop();
                            int b = stack.peek();
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть last и положить сумму",
                "После снятия last верните его обратно через stack.push(last), затем положите сумму stack.push(last + b). "
                    + "Оба старых очка снова в стеке, а сверху сумма; метод пока возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C")) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        } else if (op.equals("D")) {
                            if (!stack.isEmpty()) {
                                stack.push(stack.peek() * 2);
                            }
                        } else if (op.equals("+") && stack.size() >= 2) {
                            int last = stack.pop();
                            int b = stack.peek();
                            stack.push(last);
                            stack.push(last + b);
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Положить число в стек",
                "Для всех остальных операций разберите число через Integer.parseInt(op) и положите его в стек. "
                    + "Метод на этом этапе всё ещё возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C")) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        } else if (op.equals("D")) {
                            if (!stack.isEmpty()) {
                                stack.push(stack.peek() * 2);
                            }
                        } else if (op.equals("+")) {
                            if (stack.size() >= 2) {
                                int last = stack.pop();
                                int b = stack.peek();
                                stack.push(last);
                                stack.push(last + b);
                            }
                        } else {
                            stack.push(Integer.parseInt(op));
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Просуммировать очки в стеке",
                "После цикла просуммируйте все оставшиеся в стеке очки в переменную total циклом for. "
                    + "На этом этапе метод пока возвращает 0-заглушку.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C")) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        } else if (op.equals("D")) {
                            if (!stack.isEmpty()) {
                                stack.push(stack.peek() * 2);
                            }
                        } else if (op.equals("+")) {
                            if (stack.size() >= 2) {
                                int last = stack.pop();
                                int b = stack.peek();
                                stack.push(last);
                                stack.push(last + b);
                            }
                        } else {
                            stack.push(Integer.parseInt(op));
                        }
                    }
                    int total = 0;
                    for (int score : stack) {
                        total += score;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму очков",
                "После цикла верните total — сумму всех очков, оставшихся в стеке.", """
                public static int calPoints(String[] operations) {
                    if (operations == null || operations.length == 0) {
                        return 0;
                    }
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String op : operations) {
                        if (op.equals("C")) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                        } else if (op.equals("D")) {
                            if (!stack.isEmpty()) {
                                stack.push(stack.peek() * 2);
                            }
                        } else if (op.equals("+")) {
                            if (stack.size() >= 2) {
                                int last = stack.pop();
                                int b = stack.peek();
                                stack.push(last);
                                stack.push(last + b);
                            }
                        } else {
                            stack.push(Integer.parseInt(op));
                        }
                    }
                    int total = 0;
                    for (int score : stack) {
                        total += score;
                    }
                    return total;
                }
                """)
        ));

        specs.put("stream-drop-while-negative", List.of(
            new StepSpec("Обработать null-вход",
                "Если список numbers равен null, верните пустой список List.of(). "
                    + "Для непустого списка на этом этапе тоже возвращается пустой список-заглушка.", """
                public static List<Integer> dropWhileNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток чисел",
                "Откройте numbers.stream(). "
                    + "На этом этапе метод возвращает пустой список-заглушку.", """
                public static List<Integer> dropWhileNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream();
                    return List.of();
                }
                """),
            new StepSpec("Отбросить отрицательный префикс",
                "Добавьте .dropWhile(n -> n < 0) — отбрасывается только начальный отрезок отрицательных чисел. "
                    + "На этом этапе метод пока возвращает пустой список-заглушку.", """
                public static List<Integer> dropWhileNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream()
                        .dropWhile(n -> n < 0);
                    return List.of();
                }
                """),
            new StepSpec("Собрать остаток в список",
                "Соберите оставшиеся элементы через .toList() и верните список; "
                    + "для полностью отрицательного или пустого входа получится пустой список.", """
                public static List<Integer> dropWhileNegative(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return numbers.stream()
                        .dropWhile(n -> n < 0)
                        .toList();
                }
                """)
        ));

        specs.put("stream-page", List.of(
            new StepSpec("Проверить входные параметры",
                "Если numbers равен null, page отрицателен или pageSize не положителен, верните List.of(). "
                    + "Для корректных параметров на этом этапе возвращается пустой список-заглушка.", """
                public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                    if (numbers == null || page < 0 || pageSize <= 0) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Оставить положительные числа",
                "Откройте numbers.stream() и оставьте только положительные числа через .filter(n -> n > 0). "
                    + "На этом этапе метод возвращает пустой список-заглушку.", """
                public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                    if (numbers == null || page < 0 || pageSize <= 0) {
                        return List.of();
                    }
                    numbers.stream()
                        .filter(n -> n > 0);
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторы через distinct",
                "Добавьте .distinct(), чтобы в выборке не было повторяющихся чисел. "
                    + "Метод пока возвращает пустой список-заглушку.", """
                public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                    if (numbers == null || page < 0 || pageSize <= 0) {
                        return List.of();
                    }
                    numbers.stream()
                        .filter(n -> n > 0)
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать по убыванию",
                "Отсортируйте поток через .sorted(Comparator.reverseOrder()). "
                    + "На этом этапе метод по-прежнему возвращает пустой список.", """
                public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                    if (numbers == null || page < 0 || pageSize <= 0) {
                        return List.of();
                    }
                    numbers.stream()
                        .filter(n -> n > 0)
                        .distinct()
                        .sorted(Comparator.reverseOrder());
                    return List.of();
                }
                """),
            new StepSpec("Пропустить предыдущие страницы",
                "Пропустите элементы предыдущих страниц через .skip((long) page * pageSize). "
                    + "Приведение к long защищает произведение от переполнения; метод пока возвращает пустой список-заглушку.", """
                public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                    if (numbers == null || page < 0 || pageSize <= 0) {
                        return List.of();
                    }
                    numbers.stream()
                        .filter(n -> n > 0)
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip((long) page * pageSize);
                    return List.of();
                }
                """),
            new StepSpec("Взять страницу и собрать",
                "Ограничьте выборку .limit(pageSize) и соберите результат через .toList(). "
                    + "Метод возвращает запрошенную страницу; если элементов не хватает, список будет пустым или короче.", """
                public static List<Integer> getPage(List<Integer> numbers, int page, int pageSize) {
                    if (numbers == null || page < 0 || pageSize <= 0) {
                        return List.of();
                    }
                    return numbers.stream()
                        .filter(n -> n > 0)
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip((long) page * pageSize)
                        .limit(pageSize)
                        .toList();
                }
                """)
        ));

        specs.put("stream-take-while-positive", List.of(
            new StepSpec("Проверить null-список",
                "Если numbers равен null, верните пустой список List.of(). "
                    + "Для непустого входа на этом этапе возвращается пустой список-заглушка.", """
                public static List<Integer> takeWhilePositive(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток чисел",
                "Откройте numbers.stream(). "
                    + "Метод пока возвращает пустой список-заглушку.", """
                public static List<Integer> takeWhilePositive(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream();
                    return List.of();
                }
                """),
            new StepSpec("Брать элементы пока положительные",
                "Добавьте .takeWhile(n -> n > 0) — поток остановится на первом нуле или отрицательном числе. "
                    + "На этом этапе метод возвращает пустой список-заглушку.", """
                public static List<Integer> takeWhilePositive(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream()
                        .takeWhile(n -> n > 0);
                    return List.of();
                }
                """),
            new StepSpec("Собрать положительный префикс",
                "Соберите полученный префикс через .toList() и верните его; "
                    + "если первый элемент не положителен, список будет пустым.", """
                public static List<Integer> takeWhilePositive(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return numbers.stream()
                        .takeWhile(n -> n > 0)
                        .toList();
                }
                """)
        ));

        specs.put("tree-has-even", List.of(
            new StepSpec("Проверить корень на null",
                "Если root равен null, верните false — в пустом поддереве чётных узлов нет. "
                    + "Для непустого дерева на этом этапе возвращается false-заглушка.", """
                public static boolean hasEven(TreeNode root) {
                    if (root == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Проверить чётность корня",
                "Если root.val % 2 == 0 (ноль тоже чётный), сразу верните true. "
                    + "Иначе на этом этапе метод возвращает false-заглушку, не заходя в детей.", """
                public static boolean hasEven(TreeNode root) {
                    if (root == null) {
                        return false;
                    }
                    if (root.val % 2 == 0) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Проверить левое поддерево",
                "Рекурсивно проверьте левое поддерево: boolean left = hasEven(root.left). "
                    + "Для нечётного корня результат left пока не используется — метод возвращает false-заглушку, "
                    + "а чётный корень по-прежнему сразу даёт true.", """
                public static boolean hasEven(TreeNode root) {
                    if (root == null) {
                        return false;
                    }
                    if (root.val % 2 == 0) {
                        return true;
                    }
                    boolean left = hasEven(root.left);
                    return false;
                }
                """),
            new StepSpec("Вернуть результат по детям",
                "Если left равно true, верните true, иначе верните hasEven(root.right). "
                    + "Метод полностью проверяет дерево на наличие чётного узла.", """
                public static boolean hasEven(TreeNode root) {
                    if (root == null) {
                        return false;
                    }
                    if (root.val % 2 == 0) {
                        return true;
                    }
                    boolean left = hasEven(root.left);
                    if (left) {
                        return true;
                    }
                    return hasEven(root.right);
                }
                """)
        ));

        specs.put("tree-sum-even-levels", List.of(
            new StepSpec("Передать корень с уровнем 0",
                "Публичный метод должен вызвать sum(root, 0), чтобы корень оказался на уровне 0. "
                    + "Вспомогательный метод sum на этом этапе возвращает 0-заглушку для любого узла, включая null.", """
                public static int sumEvenLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    return 0;
                }
                """),
            new StepSpec("Добавить базу для null",
                "В методе sum верните 0, если node равен null. "
                    + "Для непустого узла на этом этапе тоже возвращается 0-заглушка.", """
                public static int sumEvenLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Посчитать вклад узла",
                "Определите вклад узла: int contribution = level % 2 == 0 ? node.val : 0. "
                    + "На этом этапе метод пока возвращает 0-заглушку.", """
                public static int sumEvenLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = level % 2 == 0 ? node.val : 0;
                    return 0;
                }
                """),
            new StepSpec("Получить суммы детей",
                "Рекурсивно вызовите sum для левого и правого детей с уровнем level + 1 "
                    + "и сохраните суммы в left и right. На этом этапе метод возвращает 0-заглушку.", """
                public static int sumEvenLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = level % 2 == 0 ? node.val : 0;
                    int left = sum(node.left, level + 1);
                    int right = sum(node.right, level + 1);
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму чётных уровней",
                "Верните contribution + left + right; значения узлов на нечётных уровнях не учитываются, "
                    + "а их дети проверяются дальше.", """
                public static int sumEvenLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = level % 2 == 0 ? node.val : 0;
                    int left = sum(node.left, level + 1);
                    int right = sum(node.right, level + 1);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-sum-odd", List.of(
            new StepSpec("Обработать null-узел",
                "Если root равен null, верните 0 — пустое поддерево ничего не добавляет к сумме. "
                    + "Для непустого дерева на этом этапе возвращается 0-заглушка.", """
                public static int sumOdd(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вычислить вклад нечётного узла",
                "Определите contribution: root.val, если root.val % 2 != 0, иначе 0; "
                    + "отрицательные нечётные тоже подходят. На этом этапе метод возвращает 0-заглушку.", """
                public static int sumOdd(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val % 2 != 0 ? root.val : 0;
                    return 0;
                }
                """),
            new StepSpec("Просуммировать поддеревья детей",
                "Рекурсивно получите суммы для детей: int left = sumOdd(root.left) и int right = sumOdd(root.right). "
                    + "На этом этапе метод возвращает 0-заглушку.", """
                public static int sumOdd(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val % 2 != 0 ? root.val : 0;
                    int left = sumOdd(root.left);
                    int right = sumOdd(root.right);
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму нечётных узлов",
                "Верните contribution + left + right; значение чётного узла не добавляется, "
                    + "но его дети продолжают проверяться.", """
                public static int sumOdd(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val % 2 != 0 ? root.val : 0;
                    int left = sumOdd(root.left);
                    int right = sumOdd(root.right);
                    return contribution + left + right;
                }
                """)
        ));
    }
}
