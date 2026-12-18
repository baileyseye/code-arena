package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs09 {

    private StepSpecs09() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-first-unique-char", List.of(
            new StepSpec("Обработать пустую строку", "Если строка null или пустая, верните -1. Для остальных строк пока верните заглушку -1.", """
                public static int firstUniqChar(String s) {
                    if (s == null || s.isEmpty()) {
                        return -1;
                    }
                    return -1;
                }
                """),
            new StepSpec("Создать массив частот", "Создайте массив counts из 26 счётчиков для строчных латинских букв. Метод пока возвращает заглушку -1.", """
                public static int firstUniqChar(String s) {
                    if (s == null || s.isEmpty()) {
                        return -1;
                    }
                    int[] counts = new int[26];
                    return -1;
                }
                """),
            new StepSpec("Посчитать частоты символов", "В первом проходе увеличьте счётчик каждой буквы по индексу ch - 'a'. После подсчёта всё ещё верните заглушку -1.", """
                public static int firstUniqChar(String s) {
                    if (s == null || s.isEmpty()) {
                        return -1;
                    }
                    int[] counts = new int[26];
                    for (int i = 0; i < s.length(); i++) {
                        counts[s.charAt(i) - 'a']++;
                    }
                    return -1;
                }
                """),
            new StepSpec("Проверить частоты вторым проходом", "Во втором проходе проверяйте частоту символа по массиву counts. Пока метод возвращает заглушку -1.", """
                public static int firstUniqChar(String s) {
                    if (s == null || s.isEmpty()) {
                        return -1;
                    }
                    int[] counts = new int[26];
                    for (int i = 0; i < s.length(); i++) {
                        counts[s.charAt(i) - 'a']++;
                    }
                    for (int i = 0; i < s.length(); i++) {
                        int frequency = counts[s.charAt(i) - 'a'];
                    }
                    return -1;
                }
                """),
            new StepSpec("Вернуть индекс уникального", "Если частота текущего символа равна 1, верните его индекс i. Если уникального символа не нашлось, пока верните заглушку 0.", """
                public static int firstUniqChar(String s) {
                    if (s == null || s.isEmpty()) {
                        return -1;
                    }
                    int[] counts = new int[26];
                    for (int i = 0; i < s.length(); i++) {
                        counts[s.charAt(i) - 'a']++;
                    }
                    for (int i = 0; i < s.length(); i++) {
                        if (counts[s.charAt(i) - 'a'] == 1) {
                            return i;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть -1 при отсутствии", "После второго прохода верните -1, если уникального символа нет. Итоговое поведение совпадает с эталоном.", """
                public static int firstUniqChar(String s) {
                    if (s == null || s.isEmpty()) {
                        return -1;
                    }
                    int[] counts = new int[26];
                    for (int i = 0; i < s.length(); i++) {
                        counts[s.charAt(i) - 'a']++;
                    }
                    for (int i = 0; i < s.length(); i++) {
                        if (counts[s.charAt(i) - 'a'] == 1) {
                            return i;
                        }
                    }
                    return -1;
                }
                """)
        ));

        specs.put("algo-stock", List.of(
            new StepSpec("Проверить граничные случаи", "Если массив null или содержит меньше двух цен, верните 0. Для остальных входов пока верните заглушку 0.", """
                public static int maxProfit(int[] prices) {
                    if (prices == null || prices.length < 2) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести минимум и прибыль", "Заведите minPrice = Integer.MAX_VALUE и best = 0. Метод пока возвращает заглушку 0.", """
                public static int maxProfit(int[] prices) {
                    if (prices == null || prices.length < 2) {
                        return 0;
                    }
                    int minPrice = Integer.MAX_VALUE;
                    int best = 0;
                    return 0;
                }
                """),
            new StepSpec("Обновлять минимум цены", "Пройдите по ценам слева направо и обновляйте minPrice, если цена меньше текущего минимума. Пока верните заглушку 0.", """
                public static int maxProfit(int[] prices) {
                    if (prices == null || prices.length < 2) {
                        return 0;
                    }
                    int minPrice = Integer.MAX_VALUE;
                    int best = 0;
                    for (int price : prices) {
                        if (price < minPrice) {
                            minPrice = price;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Считать и обновлять прибыль", "Если цена не обновила минимум, посчитайте прибыль price - minPrice и обновите best при большем значении. Пока верните заглушку 0.", """
                public static int maxProfit(int[] prices) {
                    if (prices == null || prices.length < 2) {
                        return 0;
                    }
                    int minPrice = Integer.MAX_VALUE;
                    int best = 0;
                    for (int price : prices) {
                        if (price < minPrice) {
                            minPrice = price;
                        } else if (price - minPrice > best) {
                            best = price - minPrice;
                        }
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть максимальную прибыль", "Верните best — максимальную прибыль, либо 0, если заработать нельзя.", """
                public static int maxProfit(int[] prices) {
                    if (prices == null || prices.length < 2) {
                        return 0;
                    }
                    int minPrice = Integer.MAX_VALUE;
                    int best = 0;
                    for (int price : prices) {
                        if (price < minPrice) {
                            minPrice = price;
                        } else if (price - minPrice > best) {
                            best = price - minPrice;
                        }
                    }
                    return best;
                }
                """)
        ));

        specs.put("lc-climb-stairs", List.of(
            new StepSpec("Обработать малые n", "Если n <= 2, верните n. Для больших n пока верните заглушку 0.", """
                public static int climbStairs(int n) {
                    if (n <= 2) {
                        return n;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести начальные значения", "Заведите previous = 1 и current = 2 для базовых случаев. Метод пока возвращает заглушку 0.", """
                public static int climbStairs(int n) {
                    if (n <= 2) {
                        return n;
                    }
                    int previous = 1;
                    int current = 2;
                    return 0;
                }
                """),
            new StepSpec("Запустить цикл по ступеням", "Запустите цикл for по i от 3 до n. Внутри пока ничего не делайте и верните заглушку 0.", """
                public static int climbStairs(int n) {
                    if (n <= 2) {
                        return n;
                    }
                    int previous = 1;
                    int current = 2;
                    for (int i = 3; i <= n; i++) {
                    }
                    return 0;
                }
                """),
            new StepSpec("Вычислять следующее значение", "Внутри цикла вычислите next = previous + current. Пока возвращайте заглушку 0.", """
                public static int climbStairs(int n) {
                    if (n <= 2) {
                        return n;
                    }
                    int previous = 1;
                    int current = 2;
                    for (int i = 3; i <= n; i++) {
                        int next = previous + current;
                    }
                    return 0;
                }
                """),
            new StepSpec("Сдвигать пару значений", "Сдвиньте значения: previous = current и current = next. Пока возвращайте заглушку 0.", """
                public static int climbStairs(int n) {
                    if (n <= 2) {
                        return n;
                    }
                    int previous = 1;
                    int current = 2;
                    for (int i = 3; i <= n; i++) {
                        int next = previous + current;
                        previous = current;
                        current = next;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть ответ для n", "После цикла верните current — число способов подняться на n ступеней.", """
                public static int climbStairs(int n) {
                    if (n <= 2) {
                        return n;
                    }
                    int previous = 1;
                    int current = 2;
                    for (int i = 3; i <= n; i++) {
                        int next = previous + current;
                        previous = current;
                        current = next;
                    }
                    return current;
                }
                """)
        ));

        specs.put("lc-missing-number", List.of(
            new StepSpec("Посчитать сумму диапазона", "Определите n = nums.length и посчитайте ожидаемую сумму диапазона 0..n в long: long expected = (long) n * (n + 1) / 2. Метод пока возвращает заглушку 0.", """
                public static int missingNumber(int[] nums) {
                    int n = nums.length;
                    long expected = (long) n * (n + 1) / 2;
                    return 0;
                }
                """),
            new StepSpec("Суммировать элементы массива", "Заведите long actual = 0 и в цикле for (int num : nums) накапливайте actual += num. Пока верните заглушку 0.", """
                public static int missingNumber(int[] nums) {
                    int n = nums.length;
                    long expected = (long) n * (n + 1) / 2;
                    long actual = 0;
                    for (int num : nums) {
                        actual += num;
                    }
                    return 0;
                }
                """),
            new StepSpec("Найти разницу сумм", "Вычислите long missing = expected - actual. Пока верните заглушку 0.", """
                public static int missingNumber(int[] nums) {
                    int n = nums.length;
                    long expected = (long) n * (n + 1) / 2;
                    long actual = 0;
                    for (int num : nums) {
                        actual += num;
                    }
                    long missing = expected - actual;
                    return 0;
                }
                """),
            new StepSpec("Вернуть пропущенное число", "Верните (int) missing — пропущенное число диапазона; long защищает вычисления от переполнения.", """
                public static int missingNumber(int[] nums) {
                    int n = nums.length;
                    long expected = (long) n * (n + 1) / 2;
                    long actual = 0;
                    for (int num : nums) {
                        actual += num;
                    }
                    long missing = expected - actual;
                    return (int) missing;
                }
                """)
        ));

        specs.put("os-employee-names-by-salary-desc", List.of(
            new StepSpec("Создать компаратор по зарплате", "Создайте компаратор по убыванию зарплаты через Comparator.comparingInt(...).reversed() и откройте поток сотрудников. Пока верните пустой список.", """
                public static List<String> namesBySalaryDesc(List<Employee> employees) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary).reversed();
                    var stream = employees.stream();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать сотрудников", "Примените к потоку .sorted(comparator), чтобы отсортировать сотрудников; поток пока не собирайте. Верните пустой список-заглушку.", """
                public static List<String> namesBySalaryDesc(List<Employee> employees) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary).reversed();
                    var sorted = employees.stream()
                        .sorted(comparator);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь имена сотрудников", "Добавьте .map(employee -> employee.name), чтобы взять имена уже после сортировки; поток пока не собирайте. Верните пустой список-заглушку.", """
                public static List<String> namesBySalaryDesc(List<Employee> employees) {
                    Comparator<Employee> comparator = Comparator.comparingInt((Employee employee) -> employee.salary).reversed();
                    var names = employees.stream()
                        .sorted(comparator)
                        .map(employee -> employee.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать список имён", "Соберите имена в список через .toList(); пустой вход даст пустой список.", """
                public static List<String> namesBySalaryDesc(List<Employee> employees) {
                    return employees.stream()
                        .sorted(Comparator.comparingInt((Employee employee) -> employee.salary).reversed())
                        .map(employee -> employee.name)
                        .toList();
                }
                """)
        ));

        specs.put("os-order-large-ids", List.of(
            new StepSpec("Отфильтровать крупные заказы", "Отфильтруйте заказы с amount >= minAmount через stream().filter(...); поток пока не собирайте. Верните пустой список-заглушку.", """
                public static List<String> largeOrderIds(List<Order> orders, int minAmount) {
                    var filtered = orders.stream()
                        .filter(order -> order.amount >= minAmount);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь идентификаторы заказов", "Преобразуйте отфильтрованные заказы в их id через .map(order -> order.id); поток пока не собирайте. Верните пустой список-заглушку.", """
                public static List<String> largeOrderIds(List<Order> orders, int minAmount) {
                    var ids = orders.stream()
                        .filter(order -> order.amount >= minAmount)
                        .map(order -> order.id);
                    return List.of();
                }
                """),
            new StepSpec("Собрать список id", "Соберите идентификаторы через .toList(); пустой вход даст пустой список.", """
                public static List<String> largeOrderIds(List<Order> orders, int minAmount) {
                    return orders.stream()
                        .filter(order -> order.amount >= minAmount)
                        .map(order -> order.id)
                        .toList();
                }
                """)
        ));

        specs.put("os-user-top-oldest", List.of(
            new StepSpec("Создать компаратор по возрасту", "Создайте компаратор: возраст по убыванию, при равенстве — имя по алфавиту. Пока верните пустой список.", """
                public static List<String> topOldest(List<User> users, int n) {
                    Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age).reversed()
                        .thenComparing(user -> user.name);
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать пользователей", "Отсортируйте users.stream() через .sorted(comparator); поток пока не собирайте. Верните пустой список-заглушку.", """
                public static List<String> topOldest(List<User> users, int n) {
                    Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age).reversed()
                        .thenComparing(user -> user.name);
                    var sorted = users.stream()
                        .sorted(comparator);
                    return List.of();
                }
                """),
            new StepSpec("Ограничить выборку до n", "Ограничьте поток через .limit(Math.max(n, 0)) — при n <= 0 получится пустой поток; пока не собирайте его. Верните пустой список-заглушку.", """
                public static List<String> topOldest(List<User> users, int n) {
                    Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age).reversed()
                        .thenComparing(user -> user.name);
                    var limited = users.stream()
                        .sorted(comparator)
                        .limit(Math.max(n, 0));
                    return List.of();
                }
                """),
            new StepSpec("Извлечь имена пользователей", "Извлеките имена отсортированных пользователей через .map(user -> user.name); поток пока не собирайте. Верните пустой список-заглушку.", """
                public static List<String> topOldest(List<User> users, int n) {
                    Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age).reversed()
                        .thenComparing(user -> user.name);
                    var names = users.stream()
                        .sorted(comparator)
                        .limit(Math.max(n, 0))
                        .map(user -> user.name);
                    return List.of();
                }
                """),
            new StepSpec("Собрать список имён", "Соберите результат через .toList(); при равном возрасте сохранится алфавитный порядок, а при n <= 0 список будет пустым.", """
                public static List<String> topOldest(List<User> users, int n) {
                    return users.stream()
                        .sorted(Comparator.comparingInt((User user) -> user.age).reversed()
                            .thenComparing(user -> user.name))
                        .limit(Math.max(n, 0))
                        .map(user -> user.name)
                        .toList();
                }
                """)
        ));

        specs.put("stack-asteroid-collision", List.of(
            new StepSpec("Создать стек выживших", "Создайте Deque<Integer> stack = new ArrayDeque<>() для выживших астероидов. Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    return new int[0];
                }
                """),
            new StepSpec("Завести флаг alive для астероида", "Пройдите по массиву asteroids и для каждого заводите boolean alive = true. Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Открыть цикл столкновений", "Откройте while с условием столкновения: alive, asteroid < 0, непустой стек и положительная вершина. Пока тело цикла пустое, верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Удалить меньший верхний астероид", "Если верхний астероид меньше по модулю (stack.peek() < -asteroid), снимите его через pop() и продолжайте цикл. Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                            if (stack.peek() < -asteroid) {
                                stack.pop();
                                continue;
                            }
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Уничтожить равные астероиды", "Если модули равны, снимите верхний астероид и пометьте текущий как уничтоженный (alive = false). Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                            if (stack.peek() < -asteroid) {
                                stack.pop();
                                continue;
                            } else if (stack.peek() == -asteroid) {
                                stack.pop();
                                alive = false;
                            }
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Уничтожить текущий астероид", "Если верхний астероид больше по модулю, пометьте текущий как уничтоженный (alive = false), оставив верхний в стеке. Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                            if (stack.peek() < -asteroid) {
                                stack.pop();
                                continue;
                            } else if (stack.peek() == -asteroid) {
                                stack.pop();
                                alive = false;
                            } else {
                                alive = false;
                            }
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Положить выживший в стек", "После цикла столкновений кладите выживший астероид в стек при alive. Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                            if (stack.peek() < -asteroid) {
                                stack.pop();
                                continue;
                            } else if (stack.peek() == -asteroid) {
                                stack.pop();
                                alive = false;
                            } else {
                                alive = false;
                            }
                        }
                        if (alive) {
                            stack.push(asteroid);
                        }
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Собрать ответ из стека", "Создайте result длины stack.size() и заполните его с конца, забирая элементы через stack.pop(). Пока верните пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                            if (stack.peek() < -asteroid) {
                                stack.pop();
                                continue;
                            } else if (stack.peek() == -asteroid) {
                                stack.pop();
                                alive = false;
                            } else {
                                alive = false;
                            }
                        }
                        if (alive) {
                            stack.push(asteroid);
                        }
                    }
                    int[] result = new int[stack.size()];
                    for (int i = result.length - 1; i >= 0; i--) {
                        result[i] = stack.pop();
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Вернуть итоговый массив", "Верните заполненный result; пустой вход даст пустой массив.", """
                public static int[] asteroidCollision(int[] asteroids) {
                    Deque<Integer> stack = new ArrayDeque<>();
                    for (int asteroid : asteroids) {
                        boolean alive = true;
                        while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                            if (stack.peek() < -asteroid) {
                                stack.pop();
                                continue;
                            } else if (stack.peek() == -asteroid) {
                                stack.pop();
                                alive = false;
                            } else {
                                alive = false;
                            }
                        }
                        if (alive) {
                            stack.push(asteroid);
                        }
                    }
                    int[] result = new int[stack.size()];
                    for (int i = result.length - 1; i >= 0; i--) {
                        result[i] = stack.pop();
                    }
                    return result;
                }
                """)
        ));

        specs.put("stack-remove-adjacent-duplicates", List.of(
            new StepSpec("Обработать пустую строку", "Если строка null или пустая, верните пустую строку. Для остальных строк пока верните заглушку.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    return "";
                }
                """),
            new StepSpec("Создать стек символов", "Создайте Deque<Character> stack = new ArrayDeque<>() для обработанного префикса. Пока верните пустую строку.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    Deque<Character> stack = new ArrayDeque<>();
                    return "";
                }
                """),
            new StepSpec("Пройти по символам строки", "Пройдите по символам строки через for (char c : s.toCharArray()). Пока верните пустую строку.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                    }
                    return "";
                }
                """),
            new StepSpec("Удалять совпадающую пару", "Если стек не пуст и его вершина равна текущему символу, снимите пару через stack.pop(). Пока верните пустую строку.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (!stack.isEmpty() && stack.peek() == c) {
                            stack.pop();
                        }
                    }
                    return "";
                }
                """),
            new StepSpec("Класть символ в стек", "В ином случае кладите символ в стек через stack.push(c). Пока верните пустую строку.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (!stack.isEmpty() && stack.peek() == c) {
                            stack.pop();
                        } else {
                            stack.push(c);
                        }
                    }
                    return "";
                }
                """),
            new StepSpec("Собрать строку из стека", "Соберите StringBuilder, извлекая символы через stack.removeLast(), чтобы сохранить исходный порядок. Пока верните пустую строку.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (!stack.isEmpty() && stack.peek() == c) {
                            stack.pop();
                        } else {
                            stack.push(c);
                        }
                    }
                    StringBuilder result = new StringBuilder();
                    while (!stack.isEmpty()) {
                        result.append(stack.removeLast());
                    }
                    return "";
                }
                """),
            new StepSpec("Вернуть итоговую строку", "Верните result.toString(): пустая строка даст пустую строку, а abbaca — ca.", """
                public static String removeAdjacentDuplicates(String s) {
                    if (s == null || s.isEmpty()) {
                        return "";
                    }
                    Deque<Character> stack = new ArrayDeque<>();
                    for (char c : s.toCharArray()) {
                        if (!stack.isEmpty() && stack.peek() == c) {
                            stack.pop();
                        } else {
                            stack.push(c);
                        }
                    }
                    StringBuilder result = new StringBuilder();
                    while (!stack.isEmpty()) {
                        result.append(stack.removeLast());
                    }
                    return result.toString();
                }
                """)
        ));

        specs.put("stream-all-positive", List.of(
            new StepSpec("Проверить null-список", "Если numbers == null, верните false. Для остальных списков пока верните заглушку false.", """
                public static boolean allPositiveStream(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    return false;
                }
                """),
            new StepSpec("Открыть поток чисел", "Откройте поток numbers.stream(). Пока верните заглушку false.", """
                public static boolean allPositiveStream(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    var stream = numbers.stream();
                    return false;
                }
                """),
            new StepSpec("Проверить все элементы через allMatch", "Вызовите allMatch(n -> n > 0) — проверка остановится на первом неположительном числе. Пока верните заглушку false.", """
                public static boolean allPositiveStream(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    var stream = numbers.stream();
                    boolean result = stream.allMatch(n -> n > 0);
                    return false;
                }
                """),
            new StepSpec("Вернуть результат проверки", "Верните результат allMatch; для пустого списка получится true.", """
                public static boolean allPositiveStream(List<Integer> numbers) {
                    if (numbers == null) {
                        return false;
                    }
                    return numbers.stream()
                        .allMatch(n -> n > 0);
                }
                """)
        ));

        specs.put("stream-longest-word", List.of(
            new StepSpec("Проверить null-список", "Если words == null, верните Optional.empty(). Для остальных списков пока верните Optional.empty().", """
                public static Optional<String> longestWord(List<String> words) {
                    if (words == null) {
                        return Optional.empty();
                    }
                    return Optional.empty();
                }
                """),
            new StepSpec("Открыть поток слов", "Откройте поток words.stream(). Пока верните Optional.empty().", """
                public static Optional<String> longestWord(List<String> words) {
                    if (words == null) {
                        return Optional.empty();
                    }
                    var stream = words.stream();
                    return Optional.empty();
                }
                """),
            new StepSpec("Найти слово максимальной длины", "Вызовите max(Comparator.comparingInt(String::length)) — сравнение идёт по длине, а не по алфавиту. Пока верните Optional.empty().", """
                public static Optional<String> longestWord(List<String> words) {
                    if (words == null) {
                        return Optional.empty();
                    }
                    Optional<String> result = words.stream()
                        .max(Comparator.comparingInt(String::length));
                    return Optional.empty();
                }
                """),
            new StepSpec("Вернуть Optional с результатом", "Верните найденный Optional как есть; для пустого списка он будет пустым.", """
                public static Optional<String> longestWord(List<String> words) {
                    if (words == null) {
                        return Optional.empty();
                    }
                    return words.stream()
                        .max(Comparator.comparingInt(String::length));
                }
                """)
        ));

        specs.put("tree-all-positive", List.of(
            new StepSpec("Обработать пустое дерево", "Если node == null, верните true — пустое дерево подходит. Для непустого дерева пока верните заглушку true.", """
                public static boolean allPositive(TreeNode node) {
                    if (node == null) {
                        return true;
                    }
                    return true;
                }
                """),
            new StepSpec("Проверить значение узла", "Если node.val <= 0, сразу верните false — ноль не считается положительным. Для положительного корня пока верните заглушку true.", """
                public static boolean allPositive(TreeNode node) {
                    if (node == null) {
                        return true;
                    }
                    if (node.val <= 0) {
                        return false;
                    }
                    return true;
                }
                """),
            new StepSpec("Обойти оба поддерева", "Верните allPositive(node.left) && allPositive(node.right), проверив оба поддерева с коротким замыканием.", """
                public static boolean allPositive(TreeNode node) {
                    if (node == null) {
                        return true;
                    }
                    if (node.val <= 0) {
                        return false;
                    }
                    return allPositive(node.left) && allPositive(node.right);
                }
                """)
        ));

        specs.put("tree-balanced", List.of(
            new StepSpec("Описать базовый случай checkHeight", "Опишите helper checkHeight(TreeNode node): для node == null верните 0. Для непустого узла пока верните заглушку 0, а isBalanced пока возвращает false.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Получить высоту левого поддерева", "В checkHeight получите высоту левого поддерева через checkHeight(node.left). Для непустого узла пока верните заглушку 0, isBalanced — false.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    return 0;
                }
                """),
            new StepSpec("Прервать при дисбалансе слева", "Если left == -1, сразу верните -1 — в левом поддереве найден дисбаланс. Пока isBalanced возвращает false.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    if (left == -1) {
                        return -1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Получить высоту правого поддерева", "Получите высоту правого поддерева через checkHeight(node.right). Для непустого узла пока верните заглушку 0.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    if (left == -1) {
                        return -1;
                    }
                    int right = checkHeight(node.right);
                    return 0;
                }
                """),
            new StepSpec("Прервать при дисбалансе справа", "Если right == -1, верните -1 — дисбаланс найден в правом поддереве. Пока isBalanced возвращает false.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    if (left == -1) {
                        return -1;
                    }
                    int right = checkHeight(node.right);
                    if (right == -1) {
                        return -1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Проверить разницу высот", "Если Math.abs(left - right) > 1, верните -1 — текущий узел нарушает баланс. Пока isBalanced возвращает false.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    if (left == -1) {
                        return -1;
                    }
                    int right = checkHeight(node.right);
                    if (right == -1) {
                        return -1;
                    }
                    if (Math.abs(left - right) > 1) {
                        return -1;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть высоту поддерева", "Верните высоту поддерева 1 + Math.max(left, right). Пока isBalanced возвращает заглушку false.", """
                public static boolean isBalanced(TreeNode root) {
                    return false;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    if (left == -1) {
                        return -1;
                    }
                    int right = checkHeight(node.right);
                    if (right == -1) {
                        return -1;
                    }
                    if (Math.abs(left - right) > 1) {
                        return -1;
                    }
                    return 1 + Math.max(left, right);
                }
                """),
            new StepSpec("Вернуть признак сбалансированности", "В isBalanced верните checkHeight(root) != -1 — дерево сбалансировано, если helper не вернул -1.", """
                public static boolean isBalanced(TreeNode root) {
                    return checkHeight(root) != -1;
                }

                private static int checkHeight(TreeNode node) {
                    if (node == null) {
                        return 0;
                    }
                    int left = checkHeight(node.left);
                    if (left == -1) {
                        return -1;
                    }
                    int right = checkHeight(node.right);
                    if (right == -1) {
                        return -1;
                    }
                    if (Math.abs(left - right) > 1) {
                        return -1;
                    }
                    return 1 + Math.max(left, right);
                }
                """)
        ));

        specs.put("tree-count-full", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните 0 — пустое дерево полных узлов не содержит. Для непустого дерева пока верните заглушку 0.", """
                public static int countFullNodes(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Определить вклад узла", "Определите contribution = 1, если у узла есть и левый, и правый ребёнок, иначе 0. Пока верните заглушку 0.", """
                public static int countFullNodes(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = (root.left != null && root.right != null) ? 1 : 0;
                    return 0;
                }
                """),
            new StepSpec("Посчитать узлы в поддеревьях", "Рекурсивно посчитайте left = countFullNodes(root.left) и right = countFullNodes(root.right). Пока верните заглушку 0.", """
                public static int countFullNodes(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = (root.left != null && root.right != null) ? 1 : 0;
                    int left = countFullNodes(root.left);
                    int right = countFullNodes(root.right);
                    return 0;
                }
                """),
            new StepSpec("Суммировать вклад и поддеревья", "Верните contribution + left + right — общее число узлов с двумя детьми.", """
                public static int countFullNodes(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = (root.left != null && root.right != null) ? 1 : 0;
                    int left = countFullNodes(root.left);
                    int right = countFullNodes(root.right);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-min-bst", List.of(
            new StepSpec("Обработать пустое дерево", "Если root == null, верните 0 — пустое дерево отдельный случай. Для непустого дерева пока верните заглушку 0.", """
                public static int minBst(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести указатель на узел", "Заведите указатель TreeNode node = root. Пока верните заглушку 0.", """
                public static int minBst(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    TreeNode node = root;
                    return 0;
                }
                """),
            new StepSpec("Спуститься до левого листа", "Пока node.left != null, спускайтесь влево через node = node.left. Пока верните заглушку 0.", """
                public static int minBst(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    TreeNode node = root;
                    while (node.left != null) {
                        node = node.left;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть значение минимума", "Верните node.val — значение самого левого узла BST.", """
                public static int minBst(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    TreeNode node = root;
                    while (node.left != null) {
                        node = node.left;
                    }
                    return node.val;
                }
                """)
        ));

        specs.put("tree-preorder", List.of(
            new StepSpec("Создать список результата", "Создайте List<Integer> result = new ArrayList<>(); если root == null, сразу верните пустой список. Для непустого дерева пока верните пустой список-заглушку.", """
                public static List<Integer> preorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Описать базовый случай helper", "Опишите helper collect(TreeNode node, List<Integer> result): если node == null, просто return. Вызовите helper для корня; пока верните пустой список-заглушку.", """
                public static List<Integer> preorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return List.of();
                    }
                    collect(root, result);
                    return List.of();
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                }
                """),
            new StepSpec("Добавить значение текущего узла", "В helper добавьте значение узла result.add(node.val). Метод всё ещё возвращает пустой список.", """
                public static List<Integer> preorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return List.of();
                    }
                    collect(root, result);
                    return List.of();
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    result.add(node.val);
                }
                """),
            new StepSpec("Обойти левое поддерево", "После добавления значения рекурсивно вызовите collect(node.left, result). Метод пока возвращает пустой список.", """
                public static List<Integer> preorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return List.of();
                    }
                    collect(root, result);
                    return List.of();
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    result.add(node.val);
                    collect(node.left, result);
                }
                """),
            new StepSpec("Обойти правое поддерево", "Затем рекурсивно вызовите collect(node.right, result). Метод всё ещё возвращает пустой список.", """
                public static List<Integer> preorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return List.of();
                    }
                    collect(root, result);
                    return List.of();
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    result.add(node.val);
                    collect(node.left, result);
                    collect(node.right, result);
                }
                """),
            new StepSpec("Вернуть список pre-order", "Верните накопленный result — порядок получится корень, лево, право.", """
                public static List<Integer> preorder(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return List.of();
                    }
                    collect(root, result);
                    return result;
                }

                private static void collect(TreeNode node, List<Integer> result) {
                    if (node == null) {
                        return;
                    }
                    result.add(node.val);
                    collect(node.left, result);
                    collect(node.right, result);
                }
                """)
        ));
    }
}
