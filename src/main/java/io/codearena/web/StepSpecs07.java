package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs07 {

    private StepSpecs07() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-count-digits", List.of(
            new StepSpec("Обработать ноль", "Если n == 0, верните 1 — у нуля одна цифра. Для остальных значений пока возвращайте 0-заглушку.", """
                public static int countDigits(int n) {
                    if (n == 0) {
                        return 1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Взять модуль в long", "Возьмите модуль числа в long: long value = Math.abs((long) n), чтобы минус не считался цифрой и Integer.MIN_VALUE не переполнил abs. Ноль по-прежнему возвращает 1, для остальных значений — 0-заглушка.", """
                public static int countDigits(int n) {
                    long value = Math.abs((long) n);
                    if (value == 0) {
                        return 1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести счётчик count", "Заведите int count = 0 для подсчёта цифр. Пока метод возвращает count: для нуля это 1, для остальных значений — 0-заглушка.", """
                public static int countDigits(int n) {
                    long value = Math.abs((long) n);
                    if (value == 0) {
                        return 1;
                    }
                    int count = 0;
                    return count;
                }
                """),
            new StepSpec("Добавить цикл while", "Добавьте цикл while (value > 0), в котором увеличивается count. Чтобы цикл не зациклился без отбрасывания цифры, временно прерывайте его после первого шага и возвращайте count.", """
                public static int countDigits(int n) {
                    long value = Math.abs((long) n);
                    if (value == 0) {
                        return 1;
                    }
                    int count = 0;
                    while (value > 0) {
                        count++;
                        break;
                    }
                    return count;
                }
                """),
            new StepSpec("Отбрасывать последнюю цифру", "Внутри цикла отбрасывайте последнюю цифру делением value /= 10, убрав временный break. Цикл накопит верное count, но пока для нуля по-прежнему возвращается 1, а для остальных значений — 0-заглушка.", """
                public static int countDigits(int n) {
                    long value = Math.abs((long) n);
                    if (value == 0) {
                        return 1;
                    }
                    int count = 0;
                    while (value > 0) {
                        count++;
                        value /= 10;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть количество цифр", "После цикла верните count — для -2048 получится 4.", """
                public static int countDigits(int n) {
                    long value = Math.abs((long) n);
                    if (value == 0) {
                        return 1;
                    }
                    int count = 0;
                    while (value > 0) {
                        count++;
                        value /= 10;
                    }
                    return count;
                }
                """)
        ));

        specs.put("algo-is-prime", List.of(
            new StepSpec("Отсечь числа меньше двух", "Если n < 2, верните false — 0, 1 и отрицательные числа не являются простыми. Для остальных значений пока возвращайте false-заглушку.", """
                public static boolean isPrime(int n) {
                    if (n < 2) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Добавить перебор делителей", "Добавьте цикл for (int i = 2; (long) i * i <= n; i++) с проверкой делителей до корня из n. Пока тело цикла пустое, а метод возвращает false-заглушку.", """
                public static boolean isPrime(int n) {
                    if (n < 2) {
                        return false;
                    }
                    for (int i = 2; (long) i * i <= n; i++) {
                    }
                    return false;
                }
                """),
            new StepSpec("Вернуть false при делителе", "Если n % i == 0, делитель найден — сразу верните false. Если цикл завершился без делителей, пока возвращайте false-заглушку.", """
                public static boolean isPrime(int n) {
                    if (n < 2) {
                        return false;
                    }
                    for (int i = 2; (long) i * i <= n; i++) {
                        if (n % i == 0) {
                            return false;
                        }
                    }
                    return false;
                }
                """),
            new StepSpec("Вернуть true для простого", "Если цикл завершился без делителей, верните true — это и есть финальный результат.", """
                public static boolean isPrime(int n) {
                    if (n < 2) {
                        return false;
                    }
                    for (int i = 2; (long) i * i <= n; i++) {
                        if (n % i == 0) {
                            return false;
                        }
                    }
                    return true;
                }
                """)
        ));

        specs.put("algo-reverse-string", List.of(
            new StepSpec("Обработать null", "Если s == null, верните пустую строку \"\". Для непустых строк пока возвращайте пустую строку-заглушку.", """
                public static String reverseString(String s) {
                    if (s == null) {
                        return "";
                    }
                    return "";
                }
                """),
            new StepSpec("Создать StringBuilder", "Создайте StringBuilder builder = new StringBuilder() для накопления символов. Пока метод по-прежнему возвращает пустую строку-заглушку.", """
                public static String reverseString(String s) {
                    if (s == null) {
                        return "";
                    }
                    StringBuilder builder = new StringBuilder();
                    return "";
                }
                """),
            new StepSpec("Пройти индексы с конца", "Добавьте цикл for (int i = s.length() - 1; i >= 0; i--), проходящий по символам строки с конца. Символы пока не дописывайте, метод возвращает пустую строку-заглушку.", """
                public static String reverseString(String s) {
                    if (s == null) {
                        return "";
                    }
                    StringBuilder builder = new StringBuilder();
                    for (int i = s.length() - 1; i >= 0; i--) {
                    }
                    return "";
                }
                """),
            new StepSpec("Дописывать символы в builder", "На каждой итерации дописывайте символ в builder: builder.append(s.charAt(i)). Пока после цикла возвращайте пустую строку-заглушку.", """
                public static String reverseString(String s) {
                    if (s == null) {
                        return "";
                    }
                    StringBuilder builder = new StringBuilder();
                    for (int i = s.length() - 1; i >= 0; i--) {
                        builder.append(s.charAt(i));
                    }
                    return "";
                }
                """),
            new StepSpec("Вернуть перевёрнутую строку", "Верните builder.toString() — для \"java\" получится \"avaj\", для пустой строки — \"\".", """
                public static String reverseString(String s) {
                    if (s == null) {
                        return "";
                    }
                    StringBuilder builder = new StringBuilder();
                    for (int i = s.length() - 1; i >= 0; i--) {
                        builder.append(s.charAt(i));
                    }
                    return builder.toString();
                }
                """)
        ));

        specs.put("algo-sum-even", List.of(
            new StepSpec("Обработать null", "Если nums == null, верните 0. Для непустого массива пока возвращайте 0-заглушку.", """
                public static int sumEven(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести накопитель sum", "Заведите int sum = 0 для накопления суммы чётных элементов. Пока метод просто возвращает sum, то есть 0-заглушку.", """
                public static int sumEven(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    return sum;
                }
                """),
            new StepSpec("Пройти по массиву", "Пройдите по элементам массива циклом for (int num : nums). Тело цикла пока пустое, метод возвращает 0-заглушку.", """
                public static int sumEven(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                    }
                    return sum;
                }
                """),
            new StepSpec("Проверить чётность", "Внутри цикла добавьте проверку if (num % 2 == 0) — ноль и отрицательные чётные вроде -4 тоже считаются чётными. Пока метод возвращает 0-заглушку.", """
                public static int sumEven(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                        if (num % 2 == 0) {
                        }
                    }
                    return sum;
                }
                """),
            new StepSpec("Прибавлять чётные к sum", "Для чётного элемента прибавляйте num к sum: sum += num. После цикла пока возвращайте 0-заглушку, итоговый return добавим на следующем шаге.", """
                public static int sumEven(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                        if (num % 2 == 0) {
                            sum += num;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть сумму", "После цикла верните sum — если чётных элементов нет, останется 0.", """
                public static int sumEven(int[] nums) {
                    if (nums == null) {
                        return 0;
                    }
                    int sum = 0;
                    for (int num : nums) {
                        if (num % 2 == 0) {
                            sum += num;
                        }
                    }
                    return sum;
                }
                """)
        ));

        specs.put("lc-longest-substring", List.of(
            new StepSpec("Обработать null и пустую строку", "Если s == null или строка пуста, верните 0. Для непустых строк пока возвращайте 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Создать массив last", "Создайте int[] last = new int[128] и заполните его -1 через Arrays.fill(last, -1) — это позиции последних вхождений символов. Пока возвращайте 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    return 0;
                }
                """),
            new StepSpec("Завести left и best", "Заведите левую границу окна int left = 0 и максимальную длину int best = 0. Пока метод возвращает best, то есть 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    return best;
                }
                """),
            new StepSpec("Пройти right по строке", "Добавьте цикл for (int right = 0; right < s.length(); right++) по правой границе окна. Тело цикла пока пустое, метод возвращает 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    for (int right = 0; right < s.length(); right++) {
                    }
                    return best;
                }
                """),
            new StepSpec("Взять текущий символ", "На каждой итерации берите текущий символ char c = s.charAt(right). Пока внутри цикла больше ничего нет, метод возвращает 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    for (int right = 0; right < s.length(); right++) {
                        char c = s.charAt(right);
                    }
                    return best;
                }
                """),
            new StepSpec("Сдвинуть left при повторе", "Если last[c] >= left, символ уже внутри окна — сдвиньте left = last[c] + 1. Пока метод возвращает 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    for (int right = 0; right < s.length(); right++) {
                        char c = s.charAt(right);
                        if (last[c] >= left) {
                            left = last[c] + 1;
                        }
                    }
                    return best;
                }
                """),
            new StepSpec("Запомнить позицию символа", "Запоминайте позицию символа: last[c] = right. Окно уже скользит, но best ещё не обновляется, поэтому метод возвращает 0-заглушку.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    for (int right = 0; right < s.length(); right++) {
                        char c = s.charAt(right);
                        if (last[c] >= left) {
                            left = last[c] + 1;
                        }
                        last[c] = right;
                    }
                    return best;
                }
                """),
            new StepSpec("Обновить лучшую длину", "Обновляйте длину окна: best = Math.max(best, right - left + 1). После цикла пока возвращайте 0-заглушку, итоговый return добавим на следующем шаге.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    for (int right = 0; right < s.length(); right++) {
                        char c = s.charAt(right);
                        if (last[c] >= left) {
                            left = last[c] + 1;
                        }
                        last[c] = right;
                        best = Math.max(best, right - left + 1);
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть длину подстроки", "После цикла верните best — длину самой длинной подстроки без повторов.", """
                public static int lengthOfLongestSubstring(String s) {
                    if (s == null || s.isEmpty()) {
                        return 0;
                    }
                    int[] last = new int[128];
                    Arrays.fill(last, -1);
                    int left = 0;
                    int best = 0;
                    for (int right = 0; right < s.length(); right++) {
                        char c = s.charAt(right);
                        if (last[c] >= left) {
                            left = last[c] + 1;
                        }
                        last[c] = right;
                        best = Math.max(best, right - left + 1);
                    }
                    return best;
                }
                """)
        ));

        specs.put("os-employee-experienced-names", List.of(
            new StepSpec("Отфильтровать по опыту", "Откройте employees.stream() и оставьте сотрудников с опытом не меньше порога: .filter(employee -> employee.experience >= minExperience), граница включительная. Пока метод возвращает пустой список-заглушку.", """
                public static List<String> experiencedNames(List<Employee> employees, int minExperience) {
                    employees.stream()
                        .filter(employee -> employee.experience >= minExperience);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь имена сотрудников", "Добавьте преобразование имён: .map(employee -> employee.name). Пока метод всё ещё возвращает пустой список-заглушку.", """
                public static List<String> experiencedNames(List<Employee> employees, int minExperience) {
                    employees.stream()
                        .filter(employee -> employee.experience >= minExperience)
                        .map(employee -> employee.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать имена в список", "Соберите поток в список через .toList() и верните результат — для пустого входа получится пустой список.", """
                public static List<String> experiencedNames(List<Employee> employees, int minExperience) {
                    return employees.stream()
                        .filter(employee -> employee.experience >= minExperience)
                        .map(employee -> employee.name)
                        .toList();
                }
                """)
        ));

        specs.put("os-employee-highest-paid-name", List.of(
            new StepSpec("Найти максимум по зарплате", "Откройте employees.stream() и найдите максимум по зарплате через .max((first, second) -> Integer.compare(first.salary, second.salary)). Пока метод возвращает пустую строку-заглушку.", """
                public static String highestPaidName(List<Employee> employees) {
                    employees.stream()
                        .max((first, second) -> Integer.compare(first.salary, second.salary));
                    return "";
                }
                """),
            new StepSpec("Извлечь имя из Optional", "Извлеките имя сотрудника через .map(employee -> employee.name). Пока метод возвращает пустую строку-заглушку.", """
                public static String highestPaidName(List<Employee> employees) {
                    employees.stream()
                        .max((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> employee.name);
                    return "";
                }
                """),
            new StepSpec("Подставить пустую строку", "Если сотрудника нет, подставьте пустую строку через .orElse(\"\") и сохраните результат в переменную. Пока метод возвращает пустую строку-заглушку.", """
                public static String highestPaidName(List<Employee> employees) {
                    String result = employees.stream()
                        .max((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> employee.name)
                        .orElse("");
                    return "";
                }
                """),
            new StepSpec("Вернуть имя", "Верните найденное имя — при равной зарплате max оставит первого в списке.", """
                public static String highestPaidName(List<Employee> employees) {
                    return employees.stream()
                        .max((first, second) -> Integer.compare(first.salary, second.salary))
                        .map(employee -> employee.name)
                        .orElse("");
                }
                """)
        ));

        specs.put("os-user-count-by-city", List.of(
            new StepSpec("Открыть поток пользователей", "Откройте поток users.stream() и оставьте место под вызов .collect(Collectors.groupingBy(...)). Пока метод возвращает пустую Map-заглушку.", """
                public static Map<String, Long> countByCity(List<User> users) {
                    users.stream();
                    return Map.of();
                }
                """),
            new StepSpec("Сгруппировать по городу", "Передайте классификатор ключа user -> user.city в Collectors.groupingBy. Пока метод возвращает пустую Map-заглушку.", """
                public static Map<String, Long> countByCity(List<User> users) {
                    Map<String, List<User>> grouped = users.stream()
                        .collect(Collectors.groupingBy(user -> user.city));
                    return Map.of();
                }
                """),
            new StepSpec("Задать фабрику TreeMap", "Добавьте вторым аргументом фабрику TreeMap::new, чтобы ключи-города шли по алфавиту, а вместо счётчика временно используйте Collectors.toList(). Пока метод возвращает пустую Map-заглушку.", """
                public static Map<String, Long> countByCity(List<User> users) {
                    Map<String, List<User>> grouped = users.stream()
                        .collect(Collectors.groupingBy(
                            user -> user.city,
                            TreeMap::new,
                            Collectors.toList()));
                    return Map.of();
                }
                """),
            new StepSpec("Считать элементы через counting", "Замените downstream на Collectors.counting(), чтобы каждая группа считалась в Long. Пока метод возвращает пустую Map-заглушку, а готовую Map сохраните для следующего шага.", """
                public static Map<String, Long> countByCity(List<User> users) {
                    Map<String, Long> result = users.stream()
                        .collect(Collectors.groupingBy(
                            user -> user.city,
                            TreeMap::new,
                            Collectors.counting()));
                    return Map.of();
                }
                """),
            new StepSpec("Вернуть Map по городам", "Верните полученный Map — пустой поток даст пустую таблицу TreeMap.", """
                public static Map<String, Long> countByCity(List<User> users) {
                    return users.stream()
                        .collect(Collectors.groupingBy(
                            user -> user.city,
                            TreeMap::new,
                            Collectors.counting()));
                }
                """)
        ));

        specs.put("os-user-names-starting-with", List.of(
            new StepSpec("Извлечь имена из потока", "Откройте users.stream() и извлеките имена через .map(user -> user.name). Пока метод возвращает пустой список-заглушку.", """
                public static List<String> namesStartingWith(List<User> users, String prefix) {
                    users.stream()
                        .map(user -> user.name);
                    return List.of();
                }
                """),
            new StepSpec("Отфильтровать по префиксу", "Оставьте имена, начинающиеся с prefix: .filter(name -> name.startsWith(prefix)) — регистр учитывается. Пока метод возвращает пустой список-заглушку.", """
                public static List<String> namesStartingWith(List<User> users, String prefix) {
                    users.stream()
                        .map(user -> user.name)
                        .filter(name -> name.startsWith(prefix));
                    return List.of();
                }
                """),
            new StepSpec("Собрать подходящие имена", "Соберите поток через .toList() и верните результат — если ничего не подходит или список пуст, получится пустой список.", """
                public static List<String> namesStartingWith(List<User> users, String prefix) {
                    return users.stream()
                        .map(user -> user.name)
                        .filter(name -> name.startsWith(prefix))
                        .toList();
                }
                """)
        ));

        specs.put("os-user-unique-cities", List.of(
            new StepSpec("Извлечь города пользователей", "Откройте users.stream() и извлеките города через .map(user -> user.city). Пока метод возвращает пустой список-заглушку.", """
                public static List<String> uniqueCities(List<User> users) {
                    users.stream()
                        .map(user -> user.city);
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторяющиеся города", "Добавьте .distinct(), чтобы убрать повторяющиеся города. Пока метод возвращает пустой список-заглушку.", """
                public static List<String> uniqueCities(List<User> users) {
                    users.stream()
                        .map(user -> user.city)
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать города", "Отсортируйте города по алфавиту через .sorted() — естественный порядок строк. Пока метод возвращает пустой список-заглушку.", """
                public static List<String> uniqueCities(List<User> users) {
                    users.stream()
                        .map(user -> user.city)
                        .distinct()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать уникальные города", "Соберите результат через .toList() — пустой список пользователей даст пустой список городов.", """
                public static List<String> uniqueCities(List<User> users) {
                    return users.stream()
                        .map(user -> user.city)
                        .distinct()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("stack-daily-temperatures", List.of(
            new StepSpec("Обработать null и пустой массив", "Если temperatures == null или массив пуст, верните new int[0]. Для непустого массива пока возвращайте new int[0] как заглушку.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Создать массив result", "Создайте int[] result = new int[temperatures.length] — он заполнен нулями, это ответ для дней без более тёплого дня. Пока верните этот массив нулей.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[temperatures.length];
                    return result;
                }
                """),
            new StepSpec("Создать стек индексов", "Создайте Deque<Integer> stack = new ArrayDeque<>() — стек индексов дней, которые ещё ждут тепла. Пока метод возвращает массив нулей result.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[temperatures.length];
                    Deque<Integer> stack = new ArrayDeque<>();
                    return result;
                }
                """),
            new StepSpec("Пройти дни слева направо", "Добавьте цикл for (int i = 0; i < temperatures.length; i++) по дням слева направо. Тело цикла пока пустое, метод возвращает массив нулей.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[temperatures.length];
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int i = 0; i < temperatures.length; i++) {
                    }
                    return result;
                }
                """),
            new StepSpec("Снимать дни при потеплении", "Пока стек не пуст и temperatures[stack.peek()] < temperatures[i], снимайте day = stack.pop() и пишите result[day] = i - day. Пока стек не пополняется, result остаётся нулевым.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[temperatures.length];
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int i = 0; i < temperatures.length; i++) {
                        while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                            int day = stack.pop();
                            result[day] = i - day;
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Класть день в стек", "После цикла while кладите текущий день в стек: stack.push(i) — он тоже ждёт более тёплого дня. Пока после цикла возвращайте массив нулей-заглушку, итоговый return добавим на следующем шаге.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[temperatures.length];
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int i = 0; i < temperatures.length; i++) {
                        while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                            int day = stack.pop();
                            result[day] = i - day;
                        }
                        stack.push(i);
                    }
                    return new int[temperatures.length];
                }
                """),
            new StepSpec("Вернуть ответ по дням", "После цикла верните result — у дней, оставшихся в стеке, потепления не было, поэтому у них остался 0.", """
                public static int[] dailyTemperatures(int[] temperatures) {
                    if (temperatures == null || temperatures.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[temperatures.length];
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int i = 0; i < temperatures.length; i++) {
                        while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                            int day = stack.pop();
                            result[day] = i - day;
                        }
                        stack.push(i);
                    }
                    return result;
                }
                """)
        ));

        specs.put("stack-eval-rpn", List.of(
            new StepSpec("Создать стек операндов", "Создайте Deque<Integer> stack = new ArrayDeque<>() — стек операндов. Пока метод возвращает 0-заглушку.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    return 0;
                }
                """),
            new StepSpec("Пройти по токенам", "Добавьте цикл for (String token : tokens) по токенам выражения. Тело цикла пока пустое, метод возвращает 0-заглушку.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Пушить числа из токенов", "В default для чисел (включая \"-5\") делайте stack.push(Integer.parseInt(token)), а операторы пока пропускайте. Метод на этом шаге возвращает 0-заглушку.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                        switch (token) {
                            case "+", "-", "*", "/" -> {
                            }
                            default -> stack.push(Integer.parseInt(token));
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Снять правый операнд", "Для оператора снимите верхний элемент стека — это правый операнд: int right = stack.pop(). Пока результат не вычисляйте, метод возвращает 0-заглушку.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                        switch (token) {
                            case "+", "-", "*", "/" -> {
                                int right = stack.pop();
                            }
                            default -> stack.push(Integer.parseInt(token));
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Снять левый операнд", "Снимите следующий элемент — левый операнд: int left = stack.pop(); временно верните в стек 0-заглушку, чтобы следующие операторы не упали. Метод по-прежнему возвращает 0.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                        switch (token) {
                            case "+", "-", "*", "/" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                stack.push(0);
                            }
                            default -> stack.push(Integer.parseInt(token));
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вычислить результат операции", "Вычислите результат с правильным порядком: left + right, left - right, left * right или left / right (деление целочисленное). Пока кладите в стек 0-заглушку вместо результата и возвращайте 0.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                        switch (token) {
                            case "+" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left + right;
                                stack.push(0);
                            }
                            case "-" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left - right;
                                stack.push(0);
                            }
                            case "*" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left * right;
                                stack.push(0);
                            }
                            case "/" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left / right;
                                stack.push(0);
                            }
                            default -> stack.push(Integer.parseInt(token));
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Положить результат в стек", "Положите результат обратно в стек: stack.push(result) — он станет операндом для следующих операций. После цикла пока возвращайте 0-заглушку, итоговый return добавим на следующем шаге.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                        switch (token) {
                            case "+" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left + right;
                                stack.push(result);
                            }
                            case "-" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left - right;
                                stack.push(result);
                            }
                            case "*" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left * right;
                                stack.push(result);
                            }
                            case "/" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                int result = left / right;
                                stack.push(result);
                            }
                            default -> stack.push(Integer.parseInt(token));
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть результат выражения", "После цикла верните stack.pop() — в стеке осталось единственное число, ответ выражения.", """
                public static int evalRpn(String[] tokens) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (String token : tokens) {
                        switch (token) {
                            case "+" -> stack.push(stack.pop() + stack.pop());
                            case "-" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                stack.push(left - right);
                            }
                            case "*" -> stack.push(stack.pop() * stack.pop());
                            case "/" -> {
                                int right = stack.pop();
                                int left = stack.pop();
                                stack.push(left / right);
                            }
                            default -> stack.push(Integer.parseInt(token));
                        }
                    }
                    return stack.pop();
                }
                """)
        ));

        specs.put("stream-join-words", List.of(
            new StepSpec("Обработать null", "Если words == null, верните пустую строку \"\". Для остальных списков пока возвращайте пустую строку-заглушку.", """
                public static String joinWords(List<String> words) {
                    if (words == null) {
                        return "";
                    }
                    return "";
                }
                """),
            new StepSpec("Открыть поток слов", "Откройте поток words.stream() для последующей склейки. Пока метод возвращает пустую строку-заглушку.", """
                public static String joinWords(List<String> words) {
                    if (words == null) {
                        return "";
                    }
                    words.stream();
                    return "";
                }
                """),
            new StepSpec("Склеить через Collectors.joining", "Соберите строки коллектором Collectors.joining(\", \") и сохраните результат в переменную. Пока метод возвращает пустую строку-заглушку.", """
                public static String joinWords(List<String> words) {
                    if (words == null) {
                        return "";
                    }
                    String result = words.stream()
                        .collect(Collectors.joining(", "));
                    return "";
                }
                """),
            new StepSpec("Вернуть склеенную строку", "Верните полученную строку — пустой список даст \"\", а список из одного слова — само слово без запятых.", """
                public static String joinWords(List<String> words) {
                    if (words == null) {
                        return "";
                    }
                    return words.stream()
                        .collect(Collectors.joining(", "));
                }
                """)
        ));

        specs.put("tree-all-even", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните true — пустое поддерево условию удовлетворяет. Для непустого дерева пока возвращайте false-заглушку.", """
                public static boolean allEven(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    return false;
                }
                """),
            new StepSpec("Проверить чётность узла", "Если root.val % 2 != 0, верните false — один нечётный узел нарушает утверждение (ноль и отрицательные чётные считаются чётными). Для оставшихся узлов пока возвращайте true-заглушку.", """
                public static boolean allEven(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    if (root.val % 2 != 0) {
                        return false;
                    }
                    return true;
                }
                """),
            new StepSpec("Проверить левое поддерево", "Рекурсивно проверьте левое поддерево: boolean left = allEven(root.left) и пока возвращайте left как заглушку.", """
                public static boolean allEven(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    if (root.val % 2 != 0) {
                        return false;
                    }
                    boolean left = allEven(root.left);
                    return left;
                }
                """),
            new StepSpec("Проверить правое поддерево", "Если left == false, верните false; иначе верните allEven(root.right) — это равно allEven(root.left) && allEven(root.right).", """
                public static boolean allEven(TreeNode root) {
                    if (root == null) {
                        return true;
                    }
                    if (root.val % 2 != 0) {
                        return false;
                    }
                    boolean left = allEven(root.left);
                    if (!left) {
                        return false;
                    }
                    return allEven(root.right);
                }
                """)
        ));

        specs.put("tree-lca", List.of(
            new StepSpec("Описать базу helper find", "Опишите вспомогательный метод find: если node == null или node.val == p или node.val == q, верните node; иначе пока возвращайте null. Метод lowestCommonAncestor на этом шаге возвращает 0-заглушку.", """
                public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                    return 0;
                }

                private static TreeNode find(TreeNode node, int p, int q) {
                    if (node == null || node.val == p || node.val == q) {
                        return node;
                    }
                    return null;
                }
                """),
            new StepSpec("Искать слева в find", "В find рекурсивно найдите узлы слева: TreeNode left = find(node.left, p, q) и пока возвращайте left. lowestCommonAncestor по-прежнему возвращает 0-заглушку.", """
                public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                    return 0;
                }

                private static TreeNode find(TreeNode node, int p, int q) {
                    if (node == null || node.val == p || node.val == q) {
                        return node;
                    }
                    TreeNode left = find(node.left, p, q);
                    return left;
                }
                """),
            new StepSpec("Искать справа в find", "В find добавьте рекурсивный поиск справа: TreeNode right = find(node.right, p, q). Пока возвращайте left как заглушку, а lowestCommonAncestor по-прежнему возвращает 0.", """
                public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                    return 0;
                }

                private static TreeNode find(TreeNode node, int p, int q) {
                    if (node == null || node.val == p || node.val == q) {
                        return node;
                    }
                    TreeNode left = find(node.left, p, q);
                    TreeNode right = find(node.right, p, q);
                    return left;
                }
                """),
            new StepSpec("Вернуть node при разных ветках", "Если left != null && right != null, верните node — p и q нашлись в разных ветках, это и есть LCA. Иначе пока возвращайте left, а lowestCommonAncestor возвращает 0-заглушку.", """
                public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                    return 0;
                }

                private static TreeNode find(TreeNode node, int p, int q) {
                    if (node == null || node.val == p || node.val == q) {
                        return node;
                    }
                    TreeNode left = find(node.left, p, q);
                    TreeNode right = find(node.right, p, q);
                    if (left != null && right != null) {
                        return node;
                    }
                    return left;
                }
                """),
            new StepSpec("Поднять найденный узел наверх", "Иначе верните left != null ? left : right — найденный узел поднимается наверх. lowestCommonAncestor пока возвращает 0-заглушку.", """
                public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                    return 0;
                }

                private static TreeNode find(TreeNode node, int p, int q) {
                    if (node == null || node.val == p || node.val == q) {
                        return node;
                    }
                    TreeNode left = find(node.left, p, q);
                    TreeNode right = find(node.right, p, q);
                    if (left != null && right != null) {
                        return node;
                    }
                    return left != null ? left : right;
                }
                """),
            new StepSpec("Вернуть значение предка", "В lowestCommonAncestor верните find(root, p, q).val — helper возвращает узел, а метод int.", """
                public static int lowestCommonAncestor(TreeNode root, int p, int q) {
                    return find(root, p, q).val;
                }

                private static TreeNode find(TreeNode node, int p, int q) {
                    if (node == null || node.val == p || node.val == q) {
                        return node;
                    }
                    TreeNode left = find(node.left, p, q);
                    TreeNode right = find(node.right, p, q);
                    if (left != null && right != null) {
                        return node;
                    }
                    return left != null ? left : right;
                }
                """)
        ));

        specs.put("tree-max-depth", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните 0 — пустое дерево имеет глубину 0. Для непустого дерева пока возвращайте 0-заглушку.", """
                public static int maxDepth(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Получить глубину слева", "Получите глубину левого поддерева: int left = maxDepth(root.left). Пока возвращайте left как заглушку.", """
                public static int maxDepth(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int left = maxDepth(root.left);
                    return left;
                }
                """),
            new StepSpec("Получить глубину справа", "Получите глубину правого поддерева: int right = maxDepth(root.right). Пока возвращайте left как заглушку.", """
                public static int maxDepth(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int left = maxDepth(root.left);
                    int right = maxDepth(root.right);
                    return left;
                }
                """),
            new StepSpec("Вернуть максимальную глубину", "Верните 1 + Math.max(left, right) — текущий узел плюс самая длинная ветка.", """
                public static int maxDepth(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int left = maxDepth(root.left);
                    int right = maxDepth(root.right);
                    return 1 + Math.max(left, right);
                }
                """)
        ));
    }
}
