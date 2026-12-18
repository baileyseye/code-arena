package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs05 {

    private StepSpecs05() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-brackets", List.of(
            new StepSpec("Создать стек для скобок", "Заведите пустой стек Deque<Character> на базе ArrayDeque для открывающих скобок. На этом этапе метод ещё не разбирает строку и всегда возвращает false.", """
                public static boolean isValid(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    return false;
                }
                """),
            new StepSpec("Класть открывающие скобки в стек", "Пройдите по символам строки через s.toCharArray(): если символ — '(', '[' или '{', положите его в стек через push и переходите к следующему. Закрывающие скобки пока не обрабатываются, метод возвращает false.", """
                public static boolean isValid(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{') {
                            stack.push(c);
                            continue;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Отклонять лишнюю закрывающую", "Если встречается закрывающая скобка при пустом стеке, сразу верните false. После цикла метод пока возвращает false.", """
                public static boolean isValid(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{') {
                            stack.push(c);
                            continue;
                        }
                        if (stack.isEmpty()) {
                            return false;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Извлечь вершину стека", "Для очередной закрывающей скобки извлеките последнюю открывающую через stack.pop() в переменную open. Сравнение пары ещё не выполняется, после цикла возвращается false.", """
                public static boolean isValid(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{') {
                            stack.push(c);
                            continue;
                        }
                        if (stack.isEmpty()) {
                            return false;
                        }
                        char open = stack.pop();
                    }
                    return false;
                }
                """),
            new StepSpec("Проверить парность скобок", "Сверьте извлечённую вершину с закрывающей скобкой: для ')' нужна '(', для ']' — '[', для '}' — '{'; при несовпадении верните false. После цикла по-прежнему возвращается false.", """
                public static boolean isValid(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{') {
                            stack.push(c);
                            continue;
                        }
                        if (stack.isEmpty()) {
                            return false;
                        }
                        char open = stack.pop();
                        if (c == ')' && open != '(') {
                            return false;
                        }
                        if (c == ']' && open != '[') {
                            return false;
                        }
                        if (c == '}' && open != '{') {
                            return false;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Вернуть пустоту стека", "В конце верните stack.isEmpty(): строка валидна только тогда, когда все открывающие скобки закрыты, а пустая строка даёт true.", """
                public static boolean isValid(String s) {
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (c == '(' || c == '[' || c == '{') {
                            stack.push(c);
                            continue;
                        }
                        if (stack.isEmpty()) {
                            return false;
                        }
                        char open = stack.pop();
                        if (c == ')' && open != '(') {
                            return false;
                        }
                        if (c == ']' && open != '[') {
                            return false;
                        }
                        if (c == '}' && open != '{') {
                            return false;
                        }
                    }
                    return stack.isEmpty();
                }
                """)
        ));

        specs.put("algo-max-consecutive-ones", List.of(
            new StepSpec("Обработать пустой массив", "Если nums равен null или массив пуст, верните 0. Для непустого массива метод пока тоже возвращает 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчики current и best", "Заведите current = 0 для текущей серии единиц и best = 0 для лучшей серии за всё время. Пока метод возвращает best, то есть 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = 0;
                    int best = 0;
                    return best;
                }
                """),
            new StepSpec("Пройти циклом по массиву", "Пройдите по массиву циклом for (int i = 0; i < nums.length; i++). Тело цикла пока пустое, метод возвращает 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = 0;
                    int best = 0;
                    for (int i = 0; i < nums.length; i++) {
                    }
                    return best;
                }
                """),
            new StepSpec("Увеличивать current на единицах", "Если nums[i] == 1, увеличивайте current++. Серия при этом ещё не сохраняется в best, поэтому метод возвращает 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = 0;
                    int best = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (nums[i] == 1) {
                            current++;
                        }
                    }
                    return best;
                }
                """),
            new StepSpec("Сбрасывать current на нуле", "В ветке else для встретившегося нуля сбрасывайте current = 0, чтобы прервать текущую серию. Метод по-прежнему возвращает 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = 0;
                    int best = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (nums[i] == 1) {
                            current++;
                        } else {
                            current = 0;
                        }
                    }
                    return best;
                }
                """),
            new StepSpec("Обновлять лучшую серию best", "На каждой единице обновляйте best = Math.max(best, current), чтобы не потерять серию, тянущуюся до конца массива. Возврат best добавим на следующем шаге, пока метод возвращает 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = 0;
                    int best = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (nums[i] == 1) {
                            current++;
                            best = Math.max(best, current);
                        } else {
                            current = 0;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть лучшую серию", "После цикла верните best — максимальную длину непрерывного отрезка из единиц; для массива без единиц это 0.", """
                public static int findMaxConsecutiveOnes(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return 0;
                    }
                    int current = 0;
                    int best = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (nums[i] == 1) {
                            current++;
                            best = Math.max(best, current);
                        } else {
                            current = 0;
                        }
                    }
                    return best;
                }
                """)
        ));

        specs.put("algo-product", List.of(
            new StepSpec("Проверить null и вернуть 1", "Если nums == null, верните 1 — нейтральный элемент умножения. Для любого другого входа метод на этом шаге тоже возвращает 1.", """
                public static int product(int[] nums) {
                    if (nums == null) {
                        return 1;
                    }
                    return 1;
                }
                """),
            new StepSpec("Завести накопитель result", "Заведите int result = 1 в качестве накопителя произведения. Пока он не меняется и возвращается из метода.", """
                public static int product(int[] nums) {
                    if (nums == null) {
                        return 1;
                    }
                    int result = 1;
                    return result;
                }
                """),
            new StepSpec("Пройти по массиву", "Пройдите по элементам массива циклом for (int num : nums). Тело цикла пока пустое, метод возвращает 1.", """
                public static int product(int[] nums) {
                    if (nums == null) {
                        return 1;
                    }
                    int result = 1;
                    for (int num : nums) {
                    }
                    return result;
                }
                """),
            new StepSpec("Умножать result на элементы", "На каждом шаге умножайте накопитель: result *= num, ноль сразу обнулит всё произведение. Возврат накопленного значения будет на следующем шаге, пока метод возвращает 1.", """
                public static int product(int[] nums) {
                    if (nums == null) {
                        return 1;
                    }
                    int result = 1;
                    for (int num : nums) {
                        result *= num;
                    }
                    return 1;
                }
                """),
            new StepSpec("Вернуть произведение", "После цикла верните result: для пустого массива цикл не выполнится и вернётся 1, для остальных входов — произведение элементов.", """
                public static int product(int[] nums) {
                    if (nums == null) {
                        return 1;
                    }
                    int result = 1;
                    for (int num : nums) {
                        result *= num;
                    }
                    return result;
                }
                """)
        ));

        specs.put("algo-second", List.of(
            new StepSpec("Отсечь короткие массивы", "Если nums == null или в массиве меньше двух элементов, верните -1. Для остальных входов метод пока тоже возвращает -1.", """
                public static int secondLargest(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return -1;
                    }
                    return -1;
                }
                """),
            new StepSpec("Завести маркеры big и second", "Заведите два маркера long big = Long.MIN_VALUE и long second = Long.MIN_VALUE, означающие «значение ещё не встречено». Метод пока возвращает -1.", """
                public static int secondLargest(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return -1;
                    }
                    long big = Long.MIN_VALUE;
                    long second = Long.MIN_VALUE;
                    return -1;
                }
                """),
            new StepSpec("Пройти по массиву", "Пройдите по элементам массива циклом for (int num : nums). Тело цикла пока пустое, метод возвращает -1.", """
                public static int secondLargest(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return -1;
                    }
                    long big = Long.MIN_VALUE;
                    long second = Long.MIN_VALUE;
                    for (int num : nums) {
                    }
                    return -1;
                }
                """),
            new StepSpec("Обновлять максимум big", "Если num > big, старый максимум уходит на второе место (second = big), а big становится num: second обновляется только при смене максимума. Отдельной ветки для num <= big пока нет, метод возвращает -1.", """
                public static int secondLargest(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return -1;
                    }
                    long big = Long.MIN_VALUE;
                    long second = Long.MIN_VALUE;
                    for (int num : nums) {
                        if (num > big) {
                            second = big;
                            big = num;
                        }
                    }
                    return -1;
                }
                """),
            new StepSpec("Обновлять второе значение", "В ветке else if при условии num > second && num != big обновляйте second = num — дубликат максимума не займёт второе место. Метод пока возвращает -1.", """
                public static int secondLargest(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return -1;
                    }
                    long big = Long.MIN_VALUE;
                    long second = Long.MIN_VALUE;
                    for (int num : nums) {
                        if (num > big) {
                            second = big;
                            big = num;
                        } else if (num > second && num != big) {
                            second = num;
                        }
                    }
                    return -1;
                }
                """),
            new StepSpec("Вернуть second или -1", "После цикла верните (int) second, если second не равен маркеру Long.MIN_VALUE, иначе -1 — так массив без двух различных значений даст -1.", """
                public static int secondLargest(int[] nums) {
                    if (nums == null || nums.length < 2) {
                        return -1;
                    }
                    long big = Long.MIN_VALUE;
                    long second = Long.MIN_VALUE;
                    for (int num : nums) {
                        if (num > big) {
                            second = big;
                            big = num;
                        } else if (num > second && num != big) {
                            second = num;
                        }
                    }
                    return second == Long.MIN_VALUE ? -1 : (int) second;
                }
                """)
        ));

        specs.put("lc-palindrome", List.of(
            new StepSpec("Отклонить отрицательные числа", "Если x < 0, сразу верните false — минус нарушает симметрию. Для неотрицательных чисел метод пока тоже возвращает false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Сохранить копию и разворот", "Сохраните исходное значение int original = x и заведите int reversed = 0 для разворота цифр. Метод пока возвращает false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    int original = x;
                    int reversed = 0;
                    return false;
                }
                """),
            new StepSpec("Запустить цикл while", "Запустите цикл while (x > 0); пока его тело содержит заглушку break, чтобы цикл завершался, а метод возвращает false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    int original = x;
                    int reversed = 0;
                    while (x > 0) {
                        break;
                    }
                    return false;
                }
                """),
            new StepSpec("Извлечь последнюю цифру", "Внутри цикла получите последнюю цифру числа: int digit = x % 10. Пока цифра не используется, цикл завершается после одной итерации, метод возвращает false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    int original = x;
                    int reversed = 0;
                    while (x > 0) {
                        int digit = x % 10;
                        break;
                    }
                    return false;
                }
                """),
            new StepSpec("Приклеить цифру к развороту", "Добавьте цифру к развороту: reversed = reversed * 10 + digit. После одной итерации цикл пока останавливается, метод возвращает false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    int original = x;
                    int reversed = 0;
                    while (x > 0) {
                        int digit = x % 10;
                        reversed = reversed * 10 + digit;
                        break;
                    }
                    return false;
                }
                """),
            new StepSpec("Отбросить обработанную цифру", "После накопления разворота отбросьте последнюю цифру делением x /= 10, чтобы цикл дошёл до 0 и обработал все цифры. Сравнение ещё не выполняется, метод возвращает false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    int original = x;
                    int reversed = 0;
                    while (x > 0) {
                        int digit = x % 10;
                        reversed = reversed * 10 + digit;
                        x /= 10;
                    }
                    return false;
                }
                """),
            new StepSpec("Сравнить original и reversed", "После цикла верните original == reversed: для 0 цикл не выполнится и результат будет true, для отрицательных уже вернулось false.", """
                public static boolean isPalindrome(int x) {
                    if (x < 0) {
                        return false;
                    }
                    int original = x;
                    int reversed = 0;
                    while (x > 0) {
                        int digit = x % 10;
                        reversed = reversed * 10 + digit;
                        x /= 10;
                    }
                    return original == reversed;
                }
                """)
        ));

        specs.put("os-student-average-by-subject", List.of(
            new StepSpec("Открыть поток и groupingBy", "Откройте students.stream() и вызовите Collectors.groupingBy(...), пока с заглушками: классификатор ключа — student -> \"\" (пустая строка), downstream — среднее от 0. Для непустого списка вернётся Map с ключом-заглушкой и значением 0.0, для пустого — пустая Map.", """
                public static Map<String, Double> averageBySubject(List<Student> students) {
                    return students.stream()
                        .collect(Collectors.groupingBy(
                            student -> "",
                            Collectors.averagingInt(student -> 0)));
                }
                """),
            new StepSpec("Классифицировать по предмету", "Замените классификатор ключа на student -> student.subject, чтобы группировка шла по названию предмета. Downstream пока возвращает 0.0 для каждой группы, фабрика Map ещё стандартная.", """
                public static Map<String, Double> averageBySubject(List<Student> students) {
                    return students.stream()
                        .collect(Collectors.groupingBy(
                            student -> student.subject,
                            Collectors.averagingInt(student -> 0)));
                }
                """),
            new StepSpec("Собирать в TreeMap", "Укажите фабрику Map — TreeMap::new, чтобы предметы шли по алфавиту. Значения средних пока остаются 0.0, для пустого входа вернётся пустой TreeMap.", """
                public static Map<String, Double> averageBySubject(List<Student> students) {
                    return students.stream()
                        .collect(Collectors.groupingBy(
                            student -> student.subject,
                            TreeMap::new,
                            Collectors.averagingInt(student -> 0)));
                }
                """),
            new StepSpec("Считать среднее через averagingInt", "Передайте в downstream Collectors.averagingInt(student -> student.grade), чтобы для каждой группы считалось среднее как Double. Верните посчитанную Map result: для тестовых данных это {Math=85.0, Physics=90.0}, для пустого списка — {}.", """
                public static Map<String, Double> averageBySubject(List<Student> students) {
                    Map<String, Double> result = students.stream()
                        .collect(Collectors.groupingBy(
                            student -> student.subject,
                            TreeMap::new,
                            Collectors.averagingInt(student -> student.grade)));
                    return result;
                }
                """),
            new StepSpec("Вернуть карту средних", "Финальная проверка: верните Map<String, Double> со средними по каждому предмету в TreeMap — пустой список студентов даёт пустую таблицу, а для тестовых данных результат {Math=85.0, Physics=90.0}.", """
                public static Map<String, Double> averageBySubject(List<Student> students) {
                    return students.stream()
                        .collect(Collectors.groupingBy(
                            student -> student.subject,
                            TreeMap::new,
                            Collectors.averagingInt(student -> student.grade)));
                }
                """)
        ));

        specs.put("os-user-name-lengths", List.of(
            new StepSpec("Получить длины имён через map", "Откройте users.stream() и примените map(user -> user.name.length()), чтобы получить длины имён. На этом этапе собранный список отбрасывается и возвращается пустой List.of().", """
                public static List<Integer> nameLengths(List<User> users) {
                    List<Integer> lengths = users.stream()
                        .map(user -> user.name.length())
                        .toList();
                    return List.of();
                }
                """),
            new StepSpec("Собрать результат через toList", "Завершите поток вызовом toList() и верните полученный список — порядок и количество элементов совпадут с входным списком пользователей.", """
                public static List<Integer> nameLengths(List<User> users) {
                    return users.stream()
                        .map(user -> user.name.length())
                        .toList();
                }
                """),
            new StepSpec("Финально вернуть длины имён", "Финальная проверка: верните длины имён в исходном порядке через users.stream().map(user -> user.name.length()).toList() — на тестовых данных Anna и Ivan дают [4, 4], Al и Bob — [2, 3].", """
                public static List<Integer> nameLengths(List<User> users) {
                    return users.stream()
                        .map(user -> user.name.length())
                        .toList();
                }
                """)
        ));

        specs.put("os-user-oldest-name", List.of(
            new StepSpec("Найти максимум по возрасту", "Откройте users.stream() и найдите самого старшего через max((first, second) -> Integer.compare(first.age, second.age)). Найденный Optional пока не используется, метод возвращает пустую строку.", """
                public static String oldestName(List<User> users) {
                    var oldest = users.stream()
                        .max((first, second) -> Integer.compare(first.age, second.age));
                    return "";
                }
                """),
            new StepSpec("Извлечь имя через map", "Добавьте .map(user -> user.name), чтобы перейти от Optional<User> к Optional<String>. Метод пока возвращает пустую строку.", """
                public static String oldestName(List<User> users) {
                    var oldest = users.stream()
                        .max((first, second) -> Integer.compare(first.age, second.age))
                        .map(user -> user.name);
                    return "";
                }
                """),
            new StepSpec("Обработать пустой список через orElse", "Закройте Optional через .orElse с пустой строкой — для пустого списка получится пустая строка. Результат пока не возвращается, метод отдаёт пустую строку-заглушку.", """
                public static String oldestName(List<User> users) {
                    var oldest = users.stream()
                        .max((first, second) -> Integer.compare(first.age, second.age))
                        .map(user -> user.name)
                        .orElse("");
                    return "";
                }
                """),
            new StepSpec("Вернуть имя старшего", "Верните найденное имя: при равном возрасте max оставит первого в списке, а пустой список даст пустую строку.", """
                public static String oldestName(List<User> users) {
                    return users.stream()
                        .max((first, second) -> Integer.compare(first.age, second.age))
                        .map(user -> user.name)
                        .orElse("");
                }
                """)
        ));

        specs.put("stream-flat-numbers", List.of(
            new StepSpec("Обработать null", "Если lists == null, верните пустой список List.of(). Для непустого входа метод пока тоже возвращает пустой список.", """
                public static List<Integer> flattenNumbers(List<List<Integer>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток lists.stream()", "Откройте поток по внешнему списку через lists.stream(). Пока поток только создаётся, а метод возвращает пустой список.", """
                public static List<Integer> flattenNumbers(List<List<Integer>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    lists.stream();
                    return List.of();
                }
                """),
            new StepSpec("Склеить внутренние списки через flatMap", "Примените flatMap(List::stream), чтобы превратить каждый внутренний список в поток и склеить их в один. Собранный результат пока не возвращается, метод отдаёт пустой список.", """
                public static List<Integer> flattenNumbers(List<List<Integer>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    List<Integer> result = lists.stream()
                        .flatMap(List::stream)
                        .toList();
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть toList()", "Завершите поток вызовом toList() и верните результат: порядок групп и элементов сохраняется, пустой внешний список даёт пустой результат.", """
                public static List<Integer> flattenNumbers(List<List<Integer>> lists) {
                    if (lists == null) {
                        return List.of();
                    }
                    return lists.stream()
                        .flatMap(List::stream)
                        .toList();
                }
                """)
        ));

        specs.put("stream-without-nulls", List.of(
            new StepSpec("Обработать null", "Если values == null, верните пустой список List.of(). Для непустого входа метод пока тоже возвращает пустой список.", """
                public static List<String> withoutNulls(List<String> values) {
                    if (values == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток values.stream()", "Откройте поток по входному списку через values.stream(). Пока поток не фильтруется, метод возвращает пустой список.", """
                public static List<String> withoutNulls(List<String> values) {
                    if (values == null) {
                        return List.of();
                    }
                    values.stream();
                    return List.of();
                }
                """),
            new StepSpec("Отфильтровать null через Objects::nonNull", "Примените filter(Objects::nonNull), чтобы убрать null-элементы с сохранением порядка остальных. Собранный список пока не возвращается, метод отдаёт пустой список.", """
                public static List<String> withoutNulls(List<String> values) {
                    if (values == null) {
                        return List.of();
                    }
                    List<String> result = values.stream()
                        .filter(Objects::nonNull)
                        .toList();
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть toList()", "Соберите поток через toList() и верните результат: список из одних null даст пустой список, порядок строк сохранится.", """
                public static List<String> withoutNulls(List<String> values) {
                    if (values == null) {
                        return List.of();
                    }
                    return values.stream()
                        .filter(Objects::nonNull)
                        .toList();
                }
                """)
        ));

        specs.put("tree-count-greater-root", List.of(
            new StepSpec("Обработать null-корень", "Если root == null, верните 0 — пустое дерево не содержит узлов. Для непустого дерева метод пока тоже возвращает 0.", """
                public static int countGreaterThanRoot(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Запомнить значение корня", "Сохраните порог int rootValue = root.val, с которым будут сравниваться остальные узлы. Метод пока возвращает 0.", """
                public static int countGreaterThanRoot(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int rootValue = root.val;
                    return 0;
                }
                """),
            new StepSpec("Добавить вспомогательный метод count", "Опишите рекурсивный вспомогательный метод count(node, rootValue), который для node == null возвращает 0. Публичный метод вызывает count с сохранённым rootValue, но вспомогательный метод пока возвращает 0 для любого узла.", """
                public static int countGreaterThanRoot(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int rootValue = root.val;
                    return count(root, rootValue);
                }

                private static int count(TreeNode node, int rootValue) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Посчитать вклад узла", "Во вспомогательном методе count определите contribution = node.val > rootValue ? 1 : 0 — сам корень вклада не даёт. Вспомогательный метод пока возвращает только contribution.", """
                public static int countGreaterThanRoot(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int rootValue = root.val;
                    return count(root, rootValue);
                }

                private static int count(TreeNode node, int rootValue) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = node.val > rootValue ? 1 : 0;
                    return contribution;
                }
                """),
            new StepSpec("Рекурсивно обойти детей", "Вызовите count для node.left и node.right с тем же rootValue в переменные left и right. Вспомогательный метод пока возвращает только contribution, без суммирования.", """
                public static int countGreaterThanRoot(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int rootValue = root.val;
                    return count(root, rootValue);
                }

                private static int count(TreeNode node, int rootValue) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = node.val > rootValue ? 1 : 0;
                    int left = count(node.left, rootValue);
                    int right = count(node.right, rootValue);
                    return contribution;
                }
                """),
            new StepSpec("Сложить вклад и поддеревья", "Верните из вспомогательного метода count contribution + left + right, а публичный метод — результат count(root, rootValue).", """
                public static int countGreaterThanRoot(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int rootValue = root.val;
                    return count(root, rootValue);
                }

                private static int count(TreeNode node, int rootValue) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = node.val > rootValue ? 1 : 0;
                    int left = count(node.left, rootValue);
                    int right = count(node.right, rootValue);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-left-leaves", List.of(
            new StepSpec("Добавить helper collect с базой", "Опишите helper collect(node, isLeft), который для node == null возвращает 0. Публичный метод пока возвращает 0-заглушку.", """
                public static int sumOfLeftLeaves(TreeNode root) {
                    return 0;
                }

                private static int collect(TreeNode node, boolean isLeft) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Учитывать только левый лист", "Если node — лист (оба ребёнка null), helper возвращает isLeft ? node.val : 0. Публичный метод пока возвращает 0.", """
                public static int sumOfLeftLeaves(TreeNode root) {
                    return 0;
                }

                private static int collect(TreeNode node, boolean isLeft) {
                    if (node == null) {
                        return 0;
                    }
                    if (node.left == null && node.right == null) {
                        return isLeft ? node.val : 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Спускаться по детям рекурсивно", "Иначе helper возвращает collect(node.left, true) + collect(node.right, false), передавая признак левого ребёнка вниз. Публичный метод всё ещё возвращает 0.", """
                public static int sumOfLeftLeaves(TreeNode root) {
                    return 0;
                }

                private static int collect(TreeNode node, boolean isLeft) {
                    if (node == null) {
                        return 0;
                    }
                    if (node.left == null && node.right == null) {
                        return isLeft ? node.val : 0;
                    }
                    return collect(node.left, true) + collect(node.right, false);
                }
                """),
            new StepSpec("Вернуть сумму левых листьев", "В sumOfLeftLeaves верните collect(root, false) — сам корень левым ребёнком не считается. Для дерева из одного узла и пустого дерева результат 0.", """
                public static int sumOfLeftLeaves(TreeNode root) {
                    return collect(root, false);
                }

                private static int collect(TreeNode node, boolean isLeft) {
                    if (node == null) {
                        return 0;
                    }
                    if (node.left == null && node.right == null) {
                        return isLeft ? node.val : 0;
                    }
                    return collect(node.left, true) + collect(node.right, false);
                }
                """)
        ));

        specs.put("tree-level-order", List.of(
            new StepSpec("Создать result и проверить root", "Создайте List<List<Integer>> result = new ArrayList<>(); при root == null сразу верните пустой result. Для непустого дерева пока тоже возвращается пустой список.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    return result;
                }
                """),
            new StepSpec("Завести очередь и положить корень", "Создайте Queue<TreeNode> queue = new LinkedList<>() и добавьте корень через queue.add(root). Обход ещё не запущен, метод возвращает пустой result.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    return result;
                }
                """),
            new StepSpec("Открыть внешний цикл по уровням", "Откройте внешний цикл while (!queue.isEmpty()), который будет обрабатывать уровни по очереди. Пока цикл сразу прерывается заглушкой break, а result остаётся пустым.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Запомнить размер уровня и создать level", "В начале уровня сохраните int size = queue.size() и создайте список List<Integer> level = new ArrayList<>(). Цикл пока прерывается, result пустой.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Пройти уровень внутренним циклом", "Запустите внутренний цикл for (int i = 0; i < size; i++) и извлекайте узел через TreeNode node = queue.poll(). Узлы ещё не добавляются в уровень, result пустой.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        for (int i = 0; i < size; i++) {
                            TreeNode node = queue.poll();
                        }
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить значение узла в level", "Добавляйте значение извлечённого узла в текущий уровень через level.add(node.val). Уровень пока не попадает в result, поэтому возвращается пустой список.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        for (int i = 0; i < size; i++) {
                            TreeNode node = queue.poll();
                            level.add(node.val);
                        }
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить левого ребёнка в очередь", "Если node.left != null, добавляйте левого ребёнка в очередь через queue.add(node.left), чтобы обработать его на следующем уровне. В result уровни пока не попадают.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        for (int i = 0; i < size; i++) {
                            TreeNode node = queue.poll();
                            level.add(node.val);
                            if (node.left != null) {
                                queue.add(node.left);
                            }
                        }
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить правого ребёнка в очередь", "Если node.right != null, добавляйте правого ребёнка через queue.add(node.right) — вместе с левым это даст обход слева направо. Возвращается всё ещё пустой result.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        for (int i = 0; i < size; i++) {
                            TreeNode node = queue.poll();
                            level.add(node.val);
                            if (node.left != null) {
                                queue.add(node.left);
                            }
                            if (node.right != null) {
                                queue.add(node.right);
                            }
                        }
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Добавить уровень в result", "После внутреннего цикла добавляйте собранный уровень через result.add(level). Внешний цикл пока остановлен заглушкой после первого уровня, поэтому возвращается только первый уровень.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        for (int i = 0; i < size; i++) {
                            TreeNode node = queue.poll();
                            level.add(node.val);
                            if (node.left != null) {
                                queue.add(node.left);
                            }
                            if (node.right != null) {
                                queue.add(node.right);
                            }
                        }
                        result.add(level);
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Завершить цикл и вернуть result", "Снимите временную остановку цикла и верните result после обхода всех уровней — для пустого дерева вернётся пустой список, для непустого — значения уровней сверху вниз.", """
                public static List<List<Integer>> levelOrder(TreeNode root) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        int size = queue.size();
                        List<Integer> level = new ArrayList<>();
                        for (int i = 0; i < size; i++) {
                            TreeNode node = queue.poll();
                            level.add(node.val);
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
                """)
        ));

        specs.put("tree-sum-odd-levels", List.of(
            new StepSpec("Публичный вызов sum(root, 0)", "Публичный метод возвращает sum(root, 0), передавая уровень корня 0. Helper на этом шаге возвращает 0 для любого узла, поэтому метод пока всегда отдаёт 0.", """
                public static int sumOddLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    return 0;
                }
                """),
            new StepSpec("Добавить базу для null", "В helper sum(node, level) добавьте проверку: если node == null, верните 0. Для ненулевого узла helper пока возвращает 0-заглушку.", """
                public static int sumOddLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить вклад нечётного уровня", "Посчитайте int contribution = level % 2 != 0 ? node.val : 0 — на чётных уровнях вклад нулевой. Helper пока возвращает только contribution, без обхода детей.", """
                public static int sumOddLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = level % 2 != 0 ? node.val : 0;
                    return contribution;
                }
                """),
            new StepSpec("Рекурсивно вызвать sum для детей", "Получите суммы детей на следующем уровне: int left = sum(node.left, level + 1) и int right = sum(node.right, level + 1). Helper пока возвращает только contribution.", """
                public static int sumOddLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = level % 2 != 0 ? node.val : 0;
                    int left = sum(node.left, level + 1);
                    int right = sum(node.right, level + 1);
                    return contribution;
                }
                """),
            new StepSpec("Вернуть сумму нечётных уровней", "Верните contribution + left + right: например, для [1, 2, 3] корень 1 не войдёт, а узлы 2 и 3 уровня 1 дадут 5.", """
                public static int sumOddLevels(TreeNode root) {
                    return sum(root, 0);
                }

                private static int sum(TreeNode node, int level) {
                    if (node == null) {
                        return 0;
                    }
                    int contribution = level % 2 != 0 ? node.val : 0;
                    int left = sum(node.left, level + 1);
                    int right = sum(node.right, level + 1);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-valid-bst", List.of(
            new StepSpec("Вызвать проверку с границами long", "В isValidBst вызовите helper isValid(root, Long.MIN_VALUE, Long.MAX_VALUE): границы long вмещают любое int-значение. Helper пока возвращает true-заглушку.", """
                public static boolean isValidBst(TreeNode root) {
                    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
                }

                private static boolean isValid(TreeNode node, long min, long max) {
                    return true;
                }
                """),
            new StepSpec("Добавить базу для пустого узла", "В helper isValid(node, min, max) для node == null верните true — пустое дерево корректно. Для непустого узла helper пока возвращает true.", """
                public static boolean isValidBst(TreeNode root) {
                    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
                }

                private static boolean isValid(TreeNode node, long min, long max) {
                    if (node == null) {
                        return true;
                    }
                    return true;
                }
                """),
            new StepSpec("Отсекать выход за границы", "Если node.val <= min || node.val >= max, верните false — строгие неравенства отсекают дубликаты и нарушения границ предков. Для узла в границах helper пока возвращает true без спуска к детям.", """
                public static boolean isValidBst(TreeNode root) {
                    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
                }

                private static boolean isValid(TreeNode node, long min, long max) {
                    if (node == null) {
                        return true;
                    }
                    if (node.val <= min || node.val >= max) {
                        return false;
                    }
                    return true;
                }
                """),
            new StepSpec("Проверить оба поддерева", "Верните isValid(node.left, min, node.val) && isValid(node.right, node.val, max): слева верхняя граница становится node.val, справа нижняя.", """
                public static boolean isValidBst(TreeNode root) {
                    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
                }

                private static boolean isValid(TreeNode node, long min, long max) {
                    if (node == null) {
                        return true;
                    }
                    if (node.val <= min || node.val >= max) {
                        return false;
                    }
                    return isValid(node.left, min, node.val)
                        && isValid(node.right, node.val, max);
                }
                """)
        ));
    }
}
