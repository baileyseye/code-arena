package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs20 {

    private StepSpecs20() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("obj-comparator-chain", List.of(
            new StepSpec("Отсортировать по возрасту",
                "Отсортируйте копию списка по возрасту по убыванию и верните имена.", """
                public static String sortUsers(List<User> users) {
                    List<User> sorted = new ArrayList<>(users);
                    sorted.sort(Comparator.comparingInt((User user) -> user.age).reversed());
                    List<String> names = new ArrayList<>();
                    for (User user : sorted) {
                        names.add(user.name);
                    }
                    return String.join(", ", names);
                }
                """),
            new StepSpec("Добавить сортировку по имени",
                "Добавьте thenComparing по имени и верните итоговый список имён.", """
                public static String sortUsers(List<User> users) {
                    List<User> sorted = new ArrayList<>(users);
                    sorted.sort(Comparator.comparingInt((User user) -> user.age).reversed()
                        .thenComparing(user -> user.name));
                    List<String> names = new ArrayList<>();
                    for (User user : sorted) {
                        names.add(user.name);
                    }
                    return String.join(", ", names);
                }
                """)));

        specs.put("obj-linkedhashmap-lru", List.of(
            new StepSpec("Создать LRU-кэш и обработать put",
                "Создайте LinkedHashMap с accessOrder=true и вытеснением, обработайте только put и верните ключи.", """
                public static String lruKeys(int capacity, String operations) {
                    LinkedHashMap<String, String> cache = new LinkedHashMap<>(16, 0.75f, true) {
                        @Override
                        protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                            return size() > capacity;
                        }
                    };
                    if (!operations.isBlank()) {
                        for (String operation : operations.split(",")) {
                            String[] parts = operation.split(":");
                            if ("put".equals(parts[0])) {
                                cache.put(parts[1], parts[1]);
                            }
                        }
                    }
                    return String.join(",", cache.keySet());
                }
                """),
            new StepSpec("Обработать команды get",
                "Обработайте также команды get и верните итоговые ключи через запятую.", """
                public static String lruKeys(int capacity, String operations) {
                    LinkedHashMap<String, String> cache = new LinkedHashMap<>(16, 0.75f, true) {
                        @Override
                        protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                            return size() > capacity;
                        }
                    };
                    if (!operations.isBlank()) {
                        for (String operation : operations.split(",")) {
                            String[] parts = operation.split(":");
                            String command = parts[0];
                            String key = parts[1];
                            if ("put".equals(command)) {
                                cache.put(key, key);
                            } else if ("get".equals(command)) {
                                cache.get(key);
                            }
                        }
                    }
                    return String.join(",", cache.keySet());
                }
                """)));

        specs.put("obj-treemap-navigable", List.of(
            new StepSpec("Заполнить TreeMap",
                "Заполните TreeMap ценами и верните first и last.", """
                public static String priceInfo(int[] prices, int target) {
                    TreeMap<Integer, Integer> map = new TreeMap<>();
                    for (int price : prices) {
                        map.put(price, price);
                    }
                    return "first=" + map.firstKey() + ", last=" + map.lastKey();
                }
                """),
            new StepSpec("Добавить floor и ceiling",
                "Добавьте floor и ceiling для target.", """
                public static String priceInfo(int[] prices, int target) {
                    TreeMap<Integer, Integer> map = new TreeMap<>();
                    for (int price : prices) {
                        map.put(price, price);
                    }
                    Integer floor = map.floorKey(target);
                    Integer ceiling = map.ceilingKey(target);
                    return "first=" + map.firstKey()
                        + ", last=" + map.lastKey()
                        + ", floor=" + floor
                        + ", ceiling=" + ceiling;
                }
                """)));

        specs.put("obj-enummap-count", List.of(
            new StepSpec("Посчитать дни в EnumMap",
                "Посчитайте дни в EnumMap и верните counts.toString().", """
                public static String countByDay(String[] days) {
                    EnumMap<DayOfWeek, Integer> counts = new EnumMap<>(DayOfWeek.class);
                    for (String day : days) {
                        counts.merge(DayOfWeek.valueOf(day), 1, Integer::sum);
                    }
                    return counts.toString();
                }
                """),
            new StepSpec("Отформатировать пары",
                "Отформатируйте пары ДЕНЬ=количество через запятую с пробелом.", """
                public static String countByDay(String[] days) {
                    EnumMap<DayOfWeek, Integer> counts = new EnumMap<>(DayOfWeek.class);
                    for (String day : days) {
                        counts.merge(DayOfWeek.valueOf(day), 1, Integer::sum);
                    }
                    List<String> parts = new ArrayList<>();
                    for (Map.Entry<DayOfWeek, Integer> entry : counts.entrySet()) {
                        parts.add(entry.getKey() + "=" + entry.getValue());
                    }
                    return String.join(", ", parts);
                }
                """)));

        specs.put("obj-enumset-permissions", List.of(
            new StepSpec("Собрать EnumSet прав",
                "Разберите обе строки в EnumSet и верните set.toString().", """
                public static String mergePermissions(String first, String second) {
                    EnumSet<Permission> set = EnumSet.noneOf(Permission.class);
                    for (String value : first.split(",")) {
                        if (!value.isBlank()) {
                            set.add(Permission.valueOf(value.trim()));
                        }
                    }
                    for (String value : second.split(",")) {
                        if (!value.isBlank()) {
                            set.add(Permission.valueOf(value.trim()));
                        }
                    }
                    return set.toString();
                }
                """),
            new StepSpec("Вернуть объединение и проверки",
                "Верните строку merged, hasAdmin и all.", """
                public static String mergePermissions(String first, String second) {
                    EnumSet<Permission> set = EnumSet.noneOf(Permission.class);
                    for (String value : first.split(",")) {
                        if (!value.isBlank()) {
                            set.add(Permission.valueOf(value.trim()));
                        }
                    }
                    for (String value : second.split(",")) {
                        if (!value.isBlank()) {
                            set.add(Permission.valueOf(value.trim()));
                        }
                    }
                    List<String> names = new ArrayList<>();
                    for (Permission permission : set) {
                        names.add(permission.name());
                    }
                    return "merged=" + String.join(",", names)
                        + ", hasAdmin=" + set.contains(Permission.ADMIN)
                        + ", all=" + set.containsAll(EnumSet.allOf(Permission.class));
                }
                """)));

        specs.put("obj-optional-chain", List.of(
            new StepSpec("Обработать отсутствие города",
                "Оберните city в Optional, обрежьте пробелы и верните значение или UNKNOWN без верхнего регистра.", """
                public static String normalizeCity(String city) {
                    return Optional.ofNullable(city)
                        .map(String::trim)
                        .filter(value -> !value.isEmpty())
                        .orElse("UNKNOWN");
                }
                """),
            new StepSpec("Привести к верхнему регистру",
                "Добавьте перевод в верхний регистр через map(String::toUpperCase).", """
                public static String normalizeCity(String city) {
                    return Optional.ofNullable(city)
                        .map(String::trim)
                        .filter(value -> !value.isEmpty())
                        .map(String::toUpperCase)
                        .orElse("UNKNOWN");
                }
                """)));

        specs.put("obj-immutable-copy", List.of(
            new StepSpec("Создать List.copyOf и Set.copyOf",
                "Создайте List.copyOf и Set.copyOf и верните список и размер множества.", """
                public static String immutableCopies(List<String> values, String key) {
                    List<String> list = List.copyOf(values);
                    Set<String> set = Set.copyOf(values);
                    return "list=" + list + ", setSize=" + set.size();
                }
                """),
            new StepSpec("Добавить Map.copyOf и проверку неизменяемости",
                "Добавьте Map.copyOf и проверку неизменяемости через try/catch UnsupportedOperationException.", """
                public static String immutableCopies(List<String> values, String key) {
                    List<String> list = List.copyOf(values);
                    Set<String> set = Set.copyOf(values);
                    Map<String, Integer> map = Map.copyOf(Map.of(key, values.size()));
                    boolean immutable;
                    try {
                        list.add("x");
                        immutable = false;
                    } catch (UnsupportedOperationException e) {
                        immutable = true;
                    }
                    return "list=" + list
                        + ", setSize=" + set.size()
                        + ", map=" + map
                        + ", immutable=" + immutable;
                }
                """)));

        specs.put("obj-collections-utils", List.of(
            new StepSpec("Отсортировать и найти индекс",
                "Отсортируйте копию списка и верните sorted и index через binarySearch.", """
                public static String listInfo(List<Integer> numbers, int searchTarget, int countTarget) {
                    List<Integer> sorted = new ArrayList<>(numbers);
                    Collections.sort(sorted);
                    int index = Collections.binarySearch(sorted, searchTarget);
                    return "sorted=" + sorted + ", index=" + index;
                }
                """),
            new StepSpec("Добавить frequency и reverse",
                "Добавьте frequency и reversed через Collections.reverse.", """
                public static String listInfo(List<Integer> numbers, int searchTarget, int countTarget) {
                    List<Integer> sorted = new ArrayList<>(numbers);
                    Collections.sort(sorted);
                    int index = Collections.binarySearch(sorted, searchTarget);
                    int count = Collections.frequency(numbers, countTarget);
                    List<Integer> reversed = new ArrayList<>(sorted);
                    Collections.reverse(reversed);
                    return "sorted=" + sorted
                        + ", index=" + index
                        + ", count=" + count
                        + ", reversed=" + reversed;
                }
                """)));

        specs.put("obj-arrays-utils", List.of(
            new StepSpec("Отсортировать копию",
                "Отсортируйте копию массива и верните sorted строкой.", """
                public static String arrayReport(int[] numbers, int[] other) {
                    int[] sorted = Arrays.copyOf(numbers, numbers.length);
                    Arrays.sort(sorted);
                    return "sorted=" + Arrays.toString(sorted);
                }
                """),
            new StepSpec("Добавить equals и срез",
                "Добавьте equal через Arrays.equals и tail через Arrays.copyOfRange.", """
                public static String arrayReport(int[] numbers, int[] other) {
                    int[] sorted = Arrays.copyOf(numbers, numbers.length);
                    Arrays.sort(sorted);
                    int[] tail = Arrays.copyOfRange(numbers, Math.min(1, numbers.length), numbers.length);
                    return "sorted=" + Arrays.toString(sorted)
                        + ", equal=" + Arrays.equals(numbers, other)
                        + ", tail=" + Arrays.toString(tail);
                }
                """)));

        specs.put("obj-objects-utils", List.of(
            new StepSpec("Сравнить и подставить значение",
                "Верните equal и first через Objects.equals и Objects.toString.", """
                public static String describe(String first, String second) {
                    return "equal=" + Objects.equals(first, second)
                        + ", first=" + Objects.toString(first, "none");
                }
                """),
            new StepSpec("Добавить requireNonNullElse",
                "Добавьте second через Objects.requireNonNullElse.", """
                public static String describe(String first, String second) {
                    return "equal=" + Objects.equals(first, second)
                        + ", first=" + Objects.toString(first, "none")
                        + ", second=" + Objects.requireNonNullElse(second, "fallback");
                }
                """)));
    }
}
