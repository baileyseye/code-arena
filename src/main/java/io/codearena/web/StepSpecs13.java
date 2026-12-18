package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs13 {

    private StepSpecs13() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-closest", List.of(
            new StepSpec("Проверить пустой массив",
                "Если nums равен null или его длина равна нулю, сразу верните 0. Для непустого массива на этом шаге верните 0 как заглушку.",
                """
                    public static int closestToTarget(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Запомнить первого кандидата",
                "После проверки на пустоту сохраните первый элемент как лучшего кандидата int best = nums[0] и его расстояние до target в long bestDist = Math.abs((long) best - target) — приведение к long защищает вычитание от переполнения. Пока верните best.",
                """
                    public static int closestToTarget(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int best = nums[0];
                        long bestDist = Math.abs((long) best - target);
                        return best;
                    }
                    """),
            new StepSpec("Добавить проход по массиву",
                "Пройдите циклом for по остальным элементам, начиная с индекса 1, и для каждого считайте расстояние long dist = Math.abs((long) nums[i] - target). Обновление кандидата ещё не добавляйте — верните best.",
                """
                    public static int closestToTarget(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int best = nums[0];
                        long bestDist = Math.abs((long) best - target);
                        for (int i = 1; i < nums.length; i++) {
                            long dist = Math.abs((long) nums[i] - target);
                        }
                        return best;
                    }
                    """),
            new StepSpec("Обновлять лучшего кандидата",
                "Если dist строго меньше bestDist, обновите best и bestDist. При равных расстояниях победитель не меняется. После цикла пока верните 0 как заглушку.",
                """
                    public static int closestToTarget(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int best = nums[0];
                        long bestDist = Math.abs((long) best - target);
                        for (int i = 1; i < nums.length; i++) {
                            long dist = Math.abs((long) nums[i] - target);
                            if (dist < bestDist) {
                                best = nums[i];
                                bestDist = dist;
                            }
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть ближайшее число",
                "После завершения цикла верните best — само ближайшее число из массива, а не минимальную разницу.",
                """
                    public static int closestToTarget(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return 0;
                        }
                        int best = nums[0];
                        long bestDist = Math.abs((long) best - target);
                        for (int i = 1; i < nums.length; i++) {
                            long dist = Math.abs((long) nums[i] - target);
                            if (dist < bestDist) {
                                best = nums[i];
                                bestDist = dist;
                            }
                        }
                        return best;
                    }
                    """)
        ));

        specs.put("algo-factorial", List.of(
            new StepSpec("Вернуть 1 для n <= 1",
                "Если n меньше или равен 1, сразу верните 1 — так обрабатываются 0! и 1!. Для остальных n пока верните 0 как заглушку.",
                """
                    public static int factorial(int n) {
                        if (n <= 1) {
                            return 1;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Завести накопитель result",
                "После раннего возврата заведите int result = 1 — нейтральный элемент умножения. Пока верните result.",
                """
                    public static int factorial(int n) {
                        if (n <= 1) {
                            return 1;
                        }
                        int result = 1;
                        return result;
                    }
                    """),
            new StepSpec("Добавить цикл от 2 до n",
                "Добавьте цикл for (int i = 2; i <= n; i++), который пока ничего не делает с result. Верните result.",
                """
                    public static int factorial(int n) {
                        if (n <= 1) {
                            return 1;
                        }
                        int result = 1;
                        for (int i = 2; i <= n; i++) {
                        }
                        return result;
                    }
                    """),
            new StepSpec("Умножать result на i",
                "На каждом шаге цикла умножайте накопленное произведение: result *= i. После цикла пока верните 0 как заглушку.",
                """
                    public static int factorial(int n) {
                        if (n <= 1) {
                            return 1;
                        }
                        int result = 1;
                        for (int i = 2; i <= n; i++) {
                            result *= i;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть result",
                "После цикла верните result — для 5 получится 120.",
                """
                    public static int factorial(int n) {
                        if (n <= 1) {
                            return 1;
                        }
                        int result = 1;
                        for (int i = 2; i <= n; i++) {
                            result *= i;
                        }
                        return result;
                    }
                    """)
        ));

        specs.put("algo-is-power-of-two", List.of(
            new StepSpec("Отсечь неположительные n",
                "Если n <= 0, сразу верните false: ноль и отрицательные числа не являются степенями двойки. Для положительных пока верните false как заглушку.",
                """
                    public static boolean isPowerOfTwo(int n) {
                        if (n <= 0) {
                            return false;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Проверить один единичный бит",
                "Для положительного n верните (n & (n - 1)) == 0: у степени двойки ровно один единичный бит, и вычитание единицы его обнуляет.",
                """
                    public static boolean isPowerOfTwo(int n) {
                        if (n <= 0) {
                            return false;
                        }
                        return (n & (n - 1)) == 0;
                    }
                    """)
        ));

        specs.put("algo-palindrome-string", List.of(
            new StepSpec("Отсечь null и короткие строки",
                "Если s равен null или его длина меньше 2, верните true — пустая строка и строка из одного символа уже палиндромы. Для остальных строк пока верните false как заглушку.",
                """
                    public static boolean isPalindrome(String s) {
                        if (s == null || s.length() < 2) {
                            return true;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Завести указатели left и right",
                "Заведите указатели на концы строки: int left = 0 и int right = s.length() - 1. Пока верните false как заглушку.",
                """
                    public static boolean isPalindrome(String s) {
                        if (s == null || s.length() < 2) {
                            return true;
                        }
                        int left = 0;
                        int right = s.length() - 1;
                        return false;
                    }
                    """),
            new StepSpec("Сравнивать зеркальные символы",
                "В цикле while (left < right) обратитесь к зеркальным символам s.charAt(left) и s.charAt(right). Чтобы цикл не завис без сдвига указателей, временно выйдите из него через break; пока верните false как заглушку.",
                """
                    public static boolean isPalindrome(String s) {
                        if (s == null || s.length() < 2) {
                            return true;
                        }
                        int left = 0;
                        int right = s.length() - 1;
                        while (left < right) {
                            s.charAt(left);
                            s.charAt(right);
                            break;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Вернуть false при несовпадении",
                "Внутри while проверьте пару символов: если s.charAt(left) != s.charAt(right), сразу верните false. После успешной проверки временно выйдите из цикла через break, чтобы не зависнуть без сдвига указателей; после цикла пока верните false как заглушку.",
                """
                    public static boolean isPalindrome(String s) {
                        if (s == null || s.length() < 2) {
                            return true;
                        }
                        int left = 0;
                        int right = s.length() - 1;
                        while (left < right) {
                            if (s.charAt(left) != s.charAt(right)) {
                                return false;
                            }
                            break;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Двигать указатели к центру",
                "Когда символы совпали, сдвигайте оба указателя к центру: left++ и right--, вместо временного break — так проверятся все пары. Пока после цикла верните false как заглушку.",
                """
                    public static boolean isPalindrome(String s) {
                        if (s == null || s.length() < 2) {
                            return true;
                        }
                        int left = 0;
                        int right = s.length() - 1;
                        while (left < right) {
                            if (s.charAt(left) != s.charAt(right)) {
                                return false;
                            }
                            left++;
                            right--;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Вернуть true после цикла",
                "После выхода из цикла все пары совпали — верните true.",
                """
                    public static boolean isPalindrome(String s) {
                        if (s == null || s.length() < 2) {
                            return true;
                        }
                        int left = 0;
                        int right = s.length() - 1;
                        while (left < right) {
                            if (s.charAt(left) != s.charAt(right)) {
                                return false;
                            }
                            left++;
                            right--;
                        }
                        return true;
                    }
                    """)
        ));

        specs.put("lc-roman", List.of(
            new StepSpec("Отсечь null и пустую строку",
                "Если s равен null или пуст, верните 0. Заведите int total = 0 и пока верните его как заглушку.",
                """
                    public static int romanToInt(String s) {
                        if (s == null || s.isEmpty()) {
                            return 0;
                        }
                        int total = 0;
                        return total;
                    }
                    """),
            new StepSpec("Создать таблицу значений",
                "Создайте Map<Character, Integer> со значениями римских цифр: I=1, V=5, X=10, L=50, C=100, D=500, M=1000. Пока верните total (0) как заглушку.",
                """
                    public static int romanToInt(String s) {
                        if (s == null || s.isEmpty()) {
                            return 0;
                        }
                        Map<Character, Integer> values = new HashMap<>();
                        values.put('I', 1);
                        values.put('V', 5);
                        values.put('X', 10);
                        values.put('L', 50);
                        values.put('C', 100);
                        values.put('D', 500);
                        values.put('M', 1000);

                        int total = 0;
                        return total;
                    }
                    """),
            new StepSpec("Пройти по символам строки",
                "Пройдите циклом i от 0 до s.length() - 1 и найдите значение текущего символа в таблице: int value = values.get(s.charAt(i)). Пока верните total.",
                """
                    public static int romanToInt(String s) {
                        if (s == null || s.isEmpty()) {
                            return 0;
                        }
                        Map<Character, Integer> values = new HashMap<>();
                        values.put('I', 1);
                        values.put('V', 5);
                        values.put('X', 10);
                        values.put('L', 50);
                        values.put('C', 100);
                        values.put('D', 500);
                        values.put('M', 1000);

                        int total = 0;
                        for (int i = 0; i < s.length(); i++) {
                            int value = values.get(s.charAt(i));
                        }
                        return total;
                    }
                    """),
            new StepSpec("Вычитать при меньшем значении",
                "Если справа есть символ и текущее значение меньше следующего, вычитайте value из total. Иначе пока ничего не делайте и верните total.",
                """
                    public static int romanToInt(String s) {
                        if (s == null || s.isEmpty()) {
                            return 0;
                        }
                        Map<Character, Integer> values = new HashMap<>();
                        values.put('I', 1);
                        values.put('V', 5);
                        values.put('X', 10);
                        values.put('L', 50);
                        values.put('C', 100);
                        values.put('D', 500);
                        values.put('M', 1000);

                        int total = 0;
                        for (int i = 0; i < s.length(); i++) {
                            int value = values.get(s.charAt(i));
                            if (i + 1 < s.length() && value < values.get(s.charAt(i + 1))) {
                                total -= value;
                            }
                        }
                        return total;
                    }
                    """),
            new StepSpec("Прибавлять значение в остальных случаях",
                "В ветке else прибавляйте value к total: последний символ всегда попадёт в неё, потому что соседа справа уже нет. После цикла пока верните 0 как заглушку.",
                """
                    public static int romanToInt(String s) {
                        if (s == null || s.isEmpty()) {
                            return 0;
                        }
                        Map<Character, Integer> values = new HashMap<>();
                        values.put('I', 1);
                        values.put('V', 5);
                        values.put('X', 10);
                        values.put('L', 50);
                        values.put('C', 100);
                        values.put('D', 500);
                        values.put('M', 1000);

                        int total = 0;
                        for (int i = 0; i < s.length(); i++) {
                            int value = values.get(s.charAt(i));
                            if (i + 1 < s.length() && value < values.get(s.charAt(i + 1))) {
                                total -= value;
                            } else {
                                total += value;
                            }
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть итоговую сумму",
                "После цикла верните total — полученное целое число.",
                """
                    public static int romanToInt(String s) {
                        if (s == null || s.isEmpty()) {
                            return 0;
                        }
                        Map<Character, Integer> values = new HashMap<>();
                        values.put('I', 1);
                        values.put('V', 5);
                        values.put('X', 10);
                        values.put('L', 50);
                        values.put('C', 100);
                        values.put('D', 500);
                        values.put('M', 1000);

                        int total = 0;
                        for (int i = 0; i < s.length(); i++) {
                            int value = values.get(s.charAt(i));
                            if (i + 1 < s.length() && value < values.get(s.charAt(i + 1))) {
                                total -= value;
                            } else {
                                total += value;
                            }
                        }
                        return total;
                    }
                    """)
        ));

        specs.put("os-employee-names-by-department", List.of(
            new StepSpec("Отсортировать сотрудников по имени",
                "Откройте employees.stream() и отсортируйте сотрудников по имени через .sorted((first, second) -> first.name.compareTo(second.name)), чтобы имена внутри отделов шли по алфавиту. Пока верните пустую Map.of() как заглушку.",
                """
                    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
                        employees.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name));
                        return Map.of();
                    }
                    """),
            new StepSpec("Начать группировку по отделам",
                "Добавьте терминальную операцию .collect(Collectors.groupingBy(employee -> employee.department)) с классификатором по отделу. Пока верните пустую Map.of() как заглушку.",
                """
                    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
                        employees.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(employee -> employee.department));
                        return Map.of();
                    }
                    """),
            new StepSpec("Передать фабрику TreeMap",
                "Вторым аргументом groupingBy передайте фабрику TreeMap::new, чтобы ключи-отделы шли по алфавиту, а третьим пока — Collectors.toList(). Пока верните Map.of().",
                """
                    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
                        employees.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                employee -> employee.department,
                                TreeMap::new,
                                Collectors.toList()));
                        return Map.of();
                    }
                    """),
            new StepSpec("Собирать имена в группы",
                "Замените третий аргумент на Collectors.mapping(employee -> employee.name, Collectors.toList()), чтобы внутри отделов оказались имена. Пока верните Map.of().",
                """
                    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
                        employees.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                employee -> employee.department,
                                TreeMap::new,
                                Collectors.mapping(employee -> employee.name, Collectors.toList())));
                        return Map.of();
                    }
                    """),
            new StepSpec("Вернуть карту по отделам",
                "Верните результат группировки — Map с отделами-ключами по алфавиту и отсортированными именами внутри. Пустой вход даст пустую таблицу.",
                """
                    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
                        return employees.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                employee -> employee.department,
                                TreeMap::new,
                                Collectors.mapping(employee -> employee.name, Collectors.toList())));
                    }
                    """)
        ));

        specs.put("os-product-average-price", List.of(
            new StepSpec("Извлечь цены в поток",
                "Откройте products.stream() и преобразуйте товары в цены через .mapToDouble(product -> product.price). Пока верните 0.0 как заглушку.",
                """
                    public static double averagePrice(List<Product> products) {
                        products.stream()
                            .mapToDouble(product -> product.price);
                        return 0.0;
                    }
                    """),
            new StepSpec("Посчитать среднее значение",
                "Добавьте .average() — он вернёт OptionalDouble, пустой для пустого списка. Пока верните 0.0 как заглушку.",
                """
                    public static double averagePrice(List<Product> products) {
                        products.stream()
                            .mapToDouble(product -> product.price)
                            .average();
                        return 0.0;
                    }
                    """),
            new StepSpec("Закрыть пустой случай через orElse",
                "Добавьте .orElse(0.0), чтобы для пустого списка получался ноль. Пока верните 0.0 как заглушку.",
                """
                    public static double averagePrice(List<Product> products) {
                        products.stream()
                            .mapToDouble(product -> product.price)
                            .average()
                            .orElse(0.0);
                        return 0.0;
                    }
                    """),
            new StepSpec("Вернуть среднюю цену",
                "Верните результат цепочки — среднюю цену в double или 0.0 для пустого списка.",
                """
                    public static double averagePrice(List<Product> products) {
                        return products.stream()
                            .mapToDouble(product -> product.price)
                            .average()
                            .orElse(0.0);
                    }
                    """)
        ));

        specs.put("os-product-in-stock", List.of(
            new StepSpec("Отфильтровать товары в наличии",
                "Откройте products.stream() и оставьте товары со stock строго больше нуля через .filter(product -> product.stock > 0). Пока верните пустой List.of() как заглушку.",
                """
                    public static List<String> inStockNames(List<Product> products) {
                        products.stream()
                            .filter(product -> product.stock > 0);
                        return List.of();
                    }
                    """),
            new StepSpec("Извлечь названия товаров",
                "Добавьте .map(product -> product.name), чтобы из оставшихся товаров получить их названия. Пока верните пустой List.of() как заглушку.",
                """
                    public static List<String> inStockNames(List<Product> products) {
                        products.stream()
                            .filter(product -> product.stock > 0)
                            .map(product -> product.name);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать результат через toList",
                "Соберите поток через .toList() и верните список; пустой вход даст пустой результат.",
                """
                    public static List<String> inStockNames(List<Product> products) {
                        return products.stream()
                            .filter(product -> product.stock > 0)
                            .map(product -> product.name)
                            .toList();
                    }
                    """)
        ));

        specs.put("stream-containing", List.of(
            new StepSpec("Проверить аргументы на null",
                "Если words или part равен null, верните пустой список List.of(). Для корректных аргументов пока верните пустой список как заглушку.",
                """
                    public static List<String> containing(List<String> words, String part) {
                        if (words == null || part == null) {
                            return List.of();
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Открыть поток слов",
                "После проверки на null откройте поток words.stream(). Пока верните пустой список как заглушку.",
                """
                    public static List<String> containing(List<String> words, String part) {
                        if (words == null || part == null) {
                            return List.of();
                        }
                        words.stream();
                        return List.of();
                    }
                    """),
            new StepSpec("Отфильтровать по подстроке",
                "Примените .filter(word -> word.contains(part)) — поиск подстроки чувствителен к регистру, пустой part подходит любому слову. Пока верните пустой список как заглушку.",
                """
                    public static List<String> containing(List<String> words, String part) {
                        if (words == null || part == null) {
                            return List.of();
                        }
                        words.stream()
                            .filter(word -> word.contains(part));
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать слова в список",
                "Соберите поток через .toList() и верните результат; порядок слов сохраняется, пустой список даст пустой результат.",
                """
                    public static List<String> containing(List<String> words, String part) {
                        if (words == null || part == null) {
                            return List.of();
                        }
                        return words.stream()
                            .filter(word -> word.contains(part))
                            .toList();
                    }
                    """)
        ));

        specs.put("stream-join-numbers", List.of(
            new StepSpec("Вернуть пустую строку для null",
                "Если numbers равен null, верните пустую строку \"\". Для остальных входов пока верните \"\" как заглушку.",
                """
                    public static String joinNumbers(List<Integer> numbers) {
                        if (numbers == null) {
                            return "";
                        }
                        return "";
                    }
                    """),
            new StepSpec("Открыть поток чисел",
                "После проверки на null откройте поток numbers.stream(). Пока верните пустую строку как заглушку.",
                """
                    public static String joinNumbers(List<Integer> numbers) {
                        if (numbers == null) {
                            return "";
                        }
                        numbers.stream();
                        return "";
                    }
                    """),
            new StepSpec("Преобразовать числа в строки",
                "Добавьте .map(String::valueOf), чтобы каждое число стало строкой; знак минус у отрицательных сохранится. Пока верните пустую строку.",
                """
                    public static String joinNumbers(List<Integer> numbers) {
                        if (numbers == null) {
                            return "";
                        }
                        numbers.stream()
                            .map(String::valueOf);
                        return "";
                    }
                    """),
            new StepSpec("Склеить элементы через дефис",
                "Соберите поток через .collect(Collectors.joining(\"-\")) — дефис ставится только между соседними элементами. Пока верните пустую строку как заглушку.",
                """
                    public static String joinNumbers(List<Integer> numbers) {
                        if (numbers == null) {
                            return "";
                        }
                        numbers.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining("-"));
                        return "";
                    }
                    """),
            new StepSpec("Вернуть склеенную строку",
                "Верните результат склейки; пустой список даст \"\", а список из одного числа — его запись без дефисов.",
                """
                    public static String joinNumbers(List<Integer> numbers) {
                        if (numbers == null) {
                            return "";
                        }
                        return numbers.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining("-"));
                    }
                    """)
        ));

        specs.put("stream-parity", List.of(
            new StepSpec("Создать TreeMap и обработать null",
                "Создайте TreeMap<String, List<Integer>> result. Если numbers == null, положите в него пустые списки для \"even\" и \"odd\" и сразу верните; для остальных пока верните пустую таблицу.",
                """
                    public static Map<String, List<Integer>> partitionByParity(List<Integer> numbers) {
                        Map<String, List<Integer>> result = new TreeMap<>();
                        if (numbers == null) {
                            result.put("even", List.of());
                            result.put("odd", List.of());
                            return result;
                        }
                        return result;
                    }
                    """),
            new StepSpec("Положить чётные числа",
                "Положите под ключом \"even\" список чётных чисел: numbers.stream().filter(n -> n % 2 == 0).toList(). Ключ \"odd\" пока не добавляйте.",
                """
                    public static Map<String, List<Integer>> partitionByParity(List<Integer> numbers) {
                        Map<String, List<Integer>> result = new TreeMap<>();
                        if (numbers == null) {
                            result.put("even", List.of());
                            result.put("odd", List.of());
                            return result;
                        }
                        result.put("even", numbers.stream().filter(n -> n % 2 == 0).toList());
                        return result;
                    }
                    """),
            new StepSpec("Положить нечётные числа",
                "Положите под ключом \"odd\" список нечётных чисел: numbers.stream().filter(n -> n % 2 != 0).toList(). Пока верните пустую TreeMap как заглушку, не возвращая накопленный result.",
                """
                    public static Map<String, List<Integer>> partitionByParity(List<Integer> numbers) {
                        Map<String, List<Integer>> result = new TreeMap<>();
                        if (numbers == null) {
                            result.put("even", List.of());
                            result.put("odd", List.of());
                            return result;
                        }
                        result.put("even", numbers.stream().filter(n -> n % 2 == 0).toList());
                        result.put("odd", numbers.stream().filter(n -> n % 2 != 0).toList());
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Вернуть карту чётности",
                "Верните готовый result со списками \"even\" и \"odd\"; для пустого списка обе группы останутся пустыми списками.",
                """
                    public static Map<String, List<Integer>> partitionByParity(List<Integer> numbers) {
                        Map<String, List<Integer>> result = new TreeMap<>();
                        if (numbers == null) {
                            result.put("even", List.of());
                            result.put("odd", List.of());
                            return result;
                        }
                        result.put("even", numbers.stream().filter(n -> n % 2 == 0).toList());
                        result.put("odd", numbers.stream().filter(n -> n % 2 != 0).toList());
                        return result;
                    }
                    """)
        ));

        specs.put("stream-top-earners", List.of(
            new StepSpec("Проверить employees и n",
                "Если employees равен null или n <= 0, верните пустой список List.of(). Для остальных входов пока верните пустой список как заглушку.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Оставить строки с двоеточием",
                "Откройте employees.stream() и отфильтруйте строки, содержащие двоеточие: .filter(s -> s.contains(\":\")). Пока верните пустой список как заглушку.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        employees.stream()
                            .filter(s -> s.contains(":"));
                        return List.of();
                    }
                    """),
            new StepSpec("Разобрать имя и зарплату",
                "Преобразуйте строку в Map.entry(имя, зарплата): имя до двоеточия обрежьте trim() и приведите к нижнему регистру, зарплату после двоеточия разберите через Integer.parseInt. Пока верните пустой список.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        employees.stream()
                            .filter(s -> s.contains(":"))
                            .map(s -> Map.entry(
                                s.substring(0, s.indexOf(':')).trim().toLowerCase(),
                                Integer.parseInt(s.substring(s.indexOf(':') + 1).trim())));
                        return List.of();
                    }
                    """),
            new StepSpec("Отсортировать по зарплате и имени",
                "Отсортируйте пары: сначала зарплата по убыванию через comparingByValue().reversed(), при равенстве — имя по алфавиту через thenComparing(Map.Entry.comparingByKey()). Пока верните пустой список.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        employees.stream()
                            .filter(s -> s.contains(":"))
                            .map(s -> Map.entry(
                                s.substring(0, s.indexOf(':')).trim().toLowerCase(),
                                Integer.parseInt(s.substring(s.indexOf(':') + 1).trim())))
                            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()));
                        return List.of();
                    }
                    """),
            new StepSpec("Ограничить топ значением n",
                "Добавьте .limit(n), чтобы оставить только n самых высокооплачиваемых сотрудников. Пока верните пустой список.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        employees.stream()
                            .filter(s -> s.contains(":"))
                            .map(s -> Map.entry(
                                s.substring(0, s.indexOf(':')).trim().toLowerCase(),
                                Integer.parseInt(s.substring(s.indexOf(':') + 1).trim())))
                            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(n);
                        return List.of();
                    }
                    """),
            new StepSpec("Извлечь имена сотрудников",
                "Преобразуйте пары в имена через .map(Map.Entry::getKey). Пока верните пустой список.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        employees.stream()
                            .filter(s -> s.contains(":"))
                            .map(s -> Map.entry(
                                s.substring(0, s.indexOf(':')).trim().toLowerCase(),
                                Integer.parseInt(s.substring(s.indexOf(':') + 1).trim())))
                            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(n)
                            .map(Map.Entry::getKey);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать и вернуть имена",
                "Добавьте .toList() и верните результат — имена n самых высокооплачиваемых сотрудников в нижнем регистре.",
                """
                    public static List<String> topEarners(List<String> employees, int n) {
                        if (employees == null || n <= 0) {
                            return List.of();
                        }
                        return employees.stream()
                            .filter(s -> s.contains(":"))
                            .map(s -> Map.entry(
                                s.substring(0, s.indexOf(':')).trim().toLowerCase(),
                                Integer.parseInt(s.substring(s.indexOf(':') + 1).trim())))
                            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(n)
                            .map(Map.Entry::getKey)
                            .toList();
                    }
                    """)
        ));

        specs.put("stream-top-words", List.of(
            new StepSpec("Проверить words и n",
                "Если words равен null или n <= 0, верните пустой список List.of(). Для остальных входов пока верните пустой список как заглушку.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Нормализовать слова",
                "Откройте words.stream() и нормализуйте слова: .map(String::trim).map(String::toLowerCase). Пока верните пустой список.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase);
                        return List.of();
                    }
                    """),
            new StepSpec("Отбросить пустые строки",
                "Добавьте .filter(w -> !w.isEmpty()), чтобы пропустить строки, пустые после обрезки. Пока верните пустой список.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty());
                        return List.of();
                    }
                    """),
            new StepSpec("Посчитать частоты слов",
                "Соберите частоты через .collect(Collectors.groupingBy(w -> w, Collectors.counting())). Пока верните пустой список как заглушку.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty())
                            .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
                        return List.of();
                    }
                    """),
            new StepSpec("Перейти к потоку пар",
                "Добавьте .entrySet().stream(), чтобы работать с парами слово-частота. Пока верните пустой список.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty())
                            .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                            .entrySet().stream();
                        return List.of();
                    }
                    """),
            new StepSpec("Отсортировать по частоте и слову",
                "Отсортируйте пары: частота по убыванию через comparingByValue().reversed(), при равенстве слово по алфавиту через thenComparing(Map.Entry.comparingByKey()). Пока верните пустой список.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty())
                            .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                            .entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()));
                        return List.of();
                    }
                    """),
            new StepSpec("Ограничить результат n словами",
                "Добавьте .limit(n), чтобы взять только n самых частых слов. Пока верните пустой список.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty())
                            .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                            .entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(n);
                        return List.of();
                    }
                    """),
            new StepSpec("Извлечь слова из пар",
                "Преобразуйте пары в слова через .map(Map.Entry::getKey). Пока верните пустой список.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty())
                            .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                            .entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(n)
                            .map(Map.Entry::getKey);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать и вернуть слова",
                "Добавьте .toList() и верните результат — n самых частых слов в нижнем регистре.",
                """
                    public static List<String> topWords(List<String> words, int n) {
                        if (words == null || n <= 0) {
                            return List.of();
                        }
                        return words.stream()
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .filter(w -> !w.isEmpty())
                            .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                            .entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                            .limit(n)
                            .map(Map.Entry::getKey)
                            .toList();
                    }
                    """)
        ));

        specs.put("tree-count-negative", List.of(
            new StepSpec("Обработать пустой узел",
                "Если root равен null, верните 0 — пустое поддерево ничего не добавляет. Для непустого дерева пока верните 0 как заглушку.",
                """
                    public static int countNegative(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Посчитать вклад текущего узла",
                "Определите вклад текущего узла root: int contribution = root.val < 0 ? 1 : 0 (ноль не отрицательный). Пока верните contribution.",
                """
                    public static int countNegative(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val < 0 ? 1 : 0;
                        return contribution;
                    }
                    """),
            new StepSpec("Рекурсивно обойти детей",
                "Рекурсивно посчитайте отрицательные узлы в поддеревьях: int left = countNegative(root.left) и int right = countNegative(root.right). Пока верните contribution.",
                """
                    public static int countNegative(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val < 0 ? 1 : 0;
                        int left = countNegative(root.left);
                        int right = countNegative(root.right);
                        return contribution;
                    }
                    """),
            new StepSpec("Сложить вклад с результатами детей",
                "Верните contribution + left + right — общее число отрицательных узлов в дереве.",
                """
                    public static int countNegative(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int contribution = root.val < 0 ? 1 : 0;
                        int left = countNegative(root.left);
                        int right = countNegative(root.right);
                        return contribution + left + right;
                    }
                    """)
        ));

        specs.put("tree-right-side", List.of(
            new StepSpec("Создать result и обработать null",
                "Создайте List<Integer> result = new ArrayList<>(); если root == null, сразу верните result. Для непустого дерева пока верните пустой result как заглушку.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        return result;
                    }
                    """),
            new StepSpec("Создать очередь и добавить root",
                "Создайте Queue<TreeNode> queue = new LinkedList<>() и добавьте в неё root. Пока верните пустой result.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        return result;
                    }
                    """),
            new StepSpec("Запомнить размер уровня",
                "Пока !queue.isEmpty(), запоминайте int size = queue.size(). Чтобы цикл не завис на этом шаге, после первого прохода временно выйдите из него через break; верните result.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            break;
                        }
                        return result;
                    }
                    """),
            new StepSpec("Извлекать узлы уровня",
                "Уберите временный break: цикл while должен обрабатывать все уровни до опустошения очереди. В цикле for (int i = 0; i < size; i++) извлекайте узлы через TreeNode node = queue.poll(); пока верните пустой result.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                            }
                        }
                        return result;
                    }
                    """),
            new StepSpec("Добавлять самый правый узел уровня",
                "Если i == size - 1, это самый правый узел уровня — выполните result.add(node.val). Верните result.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                if (i == size - 1) {
                                    result.add(node.val);
                                }
                            }
                        }
                        return result;
                    }
                    """),
            new StepSpec("Добавлять левых детей в очередь",
                "Если node.left != null, добавьте его в очередь. После цикла верните result.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                if (i == size - 1) {
                                    result.add(node.val);
                                }
                                if (node.left != null) {
                                    queue.add(node.left);
                                }
                            }
                        }
                        return result;
                    }
                    """),
            new StepSpec("Добавлять правых детей в очередь",
                "Если node.right != null, добавьте его в очередь — вместе с левыми детьми это даст обход по уровням. Пока верните пустой список List.of() как заглушку, не возвращая result.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                if (i == size - 1) {
                                    result.add(node.val);
                                }
                                if (node.left != null) {
                                    queue.add(node.left);
                                }
                                if (node.right != null) {
                                    queue.add(node.right);
                                }
                            }
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Вернуть узлы справа",
                "После всех уровней верните result — значения самых правых узлов каждого уровня.",
                """
                    public static List<Integer> rightSideView(TreeNode root) {
                        List<Integer> result = new ArrayList<>();
                        if (root == null) {
                            return result;
                        }
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            int size = queue.size();
                            for (int i = 0; i < size; i++) {
                                TreeNode node = queue.poll();
                                if (i == size - 1) {
                                    result.add(node.val);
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
                    """)
        ));

        specs.put("tree-same", List.of(
            new StepSpec("Обработать оба пустых дерева",
                "Если first == null && second == null, верните true — оба дерева пусты. Для остальных случаев пока верните false как заглушку.",
                """
                    public static boolean isSameTree(TreeNode first, TreeNode second) {
                        if (first == null && second == null) {
                            return true;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Обработать одно пустое дерево",
                "Если first == null || second == null (ровно одно дерево пустое), верните false. Для двух непустых деревьев пока верните false как заглушку.",
                """
                    public static boolean isSameTree(TreeNode first, TreeNode second) {
                        if (first == null && second == null) {
                            return true;
                        }
                        if (first == null || second == null) {
                            return false;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Сравнить значения корней",
                "Если first.val != second.val, верните false. После совпадения значений пока верните false как заглушку до рекурсии.",
                """
                    public static boolean isSameTree(TreeNode first, TreeNode second) {
                        if (first == null && second == null) {
                            return true;
                        }
                        if (first == null || second == null) {
                            return false;
                        }
                        if (first.val != second.val) {
                            return false;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Сравнить левые и правые поддеревья",
                "Верните isSameTree(first.left, second.left) && isSameTree(first.right, second.right) — сравниваются обе пары детей.",
                """
                    public static boolean isSameTree(TreeNode first, TreeNode second) {
                        if (first == null && second == null) {
                            return true;
                        }
                        if (first == null || second == null) {
                            return false;
                        }
                        if (first.val != second.val) {
                            return false;
                        }
                        return isSameTree(first.left, second.left)
                            && isSameTree(first.right, second.right);
                    }
                    """)
        ));
    }
}
