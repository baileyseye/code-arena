package io.codearena.web;

import static io.codearena.web.UsefulObjectTasks.task;
import static io.codearena.web.UsefulObjectTasks.test;

import java.util.List;
import io.codearena.web.dto.TaskDef;

/** Задачи про коллекции, мапы, компараторы, Optional и утилиты Collections/Arrays/Objects. */
final class UsefulObjectCollectionTasks {

    private UsefulObjectCollectionTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(
            comparatorTask(),
            linkedHashMapLruTask(),
            treeMapTask(),
            enumMapTask(),
            enumSetTask(),
            optionalTask(),
            immutableCopyTask(),
            collectionsTask(),
            arraysTask(),
            objectsTask());
    }

    private static TaskDef comparatorTask() {
        return task("obj-comparator-chain",
            "Comparator: сортировка объектов по двум полям",
            "middle",
            "String sortUsers(List<User> users)",
            "sortUsers",
            List.of("List<User>"),
            "Отсортируйте пользователей по возрасту по убыванию, а при равном возрасте — по имени "
                + "по возрастанию. Верните имена через запятую с пробелом.",
            """
                import java.util.ArrayList;
                import java.util.Comparator;
                import java.util.List;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String sortUsers(List<User> users) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.Comparator;
                import java.util.List;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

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
                }
                """,
            List.of(
                test("возраст и имя", "Anna, Olga, Boris",
                    "[{name: 'Anna', age: 30}, {name: 'Olga', age: 30}, {name: 'Boris', age: 25}]"),
                test("одинаковый возраст", "Anna, Ivan",
                    "[{name: 'Ivan', age: 20}, {name: 'Anna', age: 20}]"),
                test("пустой список", "", "[]"),
                test("один пользователь", "Olga", "[{name: 'Olga', age: 18}]"),
                test("три возраста", "Olga, Anna, Ivan",
                    "[{name: 'Ivan', age: 17}, {name: 'Anna', age: 25}, {name: 'Olga', age: 40}]")));
    }

    private static TaskDef linkedHashMapLruTask() {
        return task("obj-linkedhashmap-lru",
            "LinkedHashMap: LRU-кэш",
            "hard",
            "String lruKeys(int capacity, String operations)",
            "lruKeys",
            List.of("int", "String"),
            "Смоделируйте LRU-кэш на LinkedHashMap с accessOrder=true и removeEldestEntry при "
                + "size > capacity. operations — команды через запятую: put:ключ и get:ключ; значения "
                + "равны ключам. Верните ключи кэша от самого старого к самому новому через запятую "
                + "(или пустую строку).",
            """
                import java.util.LinkedHashMap;
                import java.util.Map;

                public class Solution {
                    public static String lruKeys(int capacity, String operations) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.LinkedHashMap;
                import java.util.Map;

                public class Solution {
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
                }
                """,
            List.of(
                test("вытеснение по обращению", "a,c", "2", "put:a,put:b,get:a,put:c"),
                test("вытеснение самого старого", "b,c,d", "3", "put:a,put:b,put:c,put:d"),
                test("только get", "", "2", "get:x"),
                test("повторное добавление", "a", "1", "put:a,put:b,get:a,put:a"),
                test("порядок обращений", "a,b", "3", "put:a,put:b,get:a,get:b")));
    }

    private static TaskDef treeMapTask() {
        return task("obj-treemap-navigable",
            "TreeMap: ближайшие цены",
            "middle",
            "String priceInfo(int[] prices, int target)",
            "priceInfo",
            List.of("int[]", "int"),
            "Положите цены в TreeMap и верните строку "
                + "`first=<первая>, last=<последняя>, floor=<наибольшая <= target или null>, "
                + "ceiling=<наименьшая >= target или null>`. Массив не пустой.",
            """
                import java.util.TreeMap;

                public class Solution {
                    public static String priceInfo(int[] prices, int target) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.TreeMap;

                public class Solution {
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
                }
                """,
            List.of(
                test("между ценами", "first=100, last=700, floor=250, ceiling=400",
                    "[100, 250, 400, 700]", "300"),
                test("точное совпадение", "first=100, last=700, floor=250, ceiling=250",
                    "[100, 250, 400, 700]", "250"),
                test("меньше всех", "first=100, last=700, floor=null, ceiling=100",
                    "[100, 250, 400, 700]", "50"),
                test("больше всех", "first=100, last=700, floor=700, ceiling=null",
                    "[100, 250, 400, 700]", "1000"),
                test("две цены", "first=100, last=700, floor=100, ceiling=700",
                    "[100, 700]", "500")));
    }

    private static TaskDef enumMapTask() {
        return task("obj-enummap-count",
            "EnumMap: подсчёт по дням недели",
            "middle",
            "String countByDay(String[] days)",
            "countByDay",
            List.of("String[]"),
            "Посчитайте, сколько раз встречается каждый день недели (MONDAY, TUESDAY, ...), "
                + "в EnumMap<DayOfWeek, Integer>. Верните пары `ДЕНЬ=количество` только для "
                + "встретившихся дней в порядке enum через запятую с пробелом.",
            """
                import java.time.DayOfWeek;
                import java.util.ArrayList;
                import java.util.EnumMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String countByDay(String[] days) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.DayOfWeek;
                import java.util.ArrayList;
                import java.util.EnumMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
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
                }
                """,
            List.of(
                test("два дня", "MONDAY=2, TUESDAY=1",
                    "[\"MONDAY\", \"TUESDAY\", \"MONDAY\"]"),
                test("порядок enum", "MONDAY=1, FRIDAY=1",
                    "[\"FRIDAY\", \"MONDAY\"]"),
                test("пустой массив", "", "[]"),
                test("воскресенье и среда", "WEDNESDAY=1, SUNDAY=2",
                    "[\"SUNDAY\", \"WEDNESDAY\", \"SUNDAY\"]")));
    }

    private static TaskDef enumSetTask() {
        return task("obj-enumset-permissions",
            "EnumSet: объединение прав",
            "middle",
            "String mergePermissions(String first, String second)",
            "mergePermissions",
            List.of("String", "String"),
            "Даны два списка прав через запятую из набора READ, WRITE, DELETE, ADMIN (строка может быть "
                + "пустой). Соберите два EnumSet<Permission>, объедините их через addAll и верните строку "
                + "`merged=<права через запятую>, hasAdmin=<contains ADMIN>, "
                + "all=<containsAll всех прав>`.",
            """
                import java.util.ArrayList;
                import java.util.EnumSet;
                import java.util.List;

                public class Solution {
                    public enum Permission {
                        READ, WRITE, DELETE, ADMIN
                    }

                    public static String mergePermissions(String first, String second) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.EnumSet;
                import java.util.List;

                public class Solution {
                    public enum Permission {
                        READ, WRITE, DELETE, ADMIN
                    }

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
                }
                """,
            List.of(
                test("объединение", "merged=READ,WRITE,DELETE, hasAdmin=false, all=false",
                    "READ,WRITE", "WRITE,DELETE"),
                test("только админ", "merged=ADMIN, hasAdmin=true, all=false", "ADMIN", ""),
                test("все права", "merged=READ,WRITE,DELETE,ADMIN, hasAdmin=true, all=true",
                    "READ,WRITE,DELETE,ADMIN", "READ"),
                test("пусто", "merged=, hasAdmin=false, all=false", "", ""),
                test("все права по частям", "merged=READ,WRITE,DELETE,ADMIN, hasAdmin=true, all=true",
                    "READ,WRITE", "DELETE,ADMIN")));
    }

    private static TaskDef optionalTask() {
        return task("obj-optional-chain",
            "Optional: цепочка преобразований",
            "easy",
            "String normalizeCity(String city)",
            "normalizeCity",
            List.of("String"),
            "Оберните возможно пустой город (null или пробельная строка) в Optional, обрежьте пробелы, "
                + "переведите в верхний регистр и верните значение; если города нет — верните UNKNOWN.",
            """
                import java.util.Optional;

                public class Solution {
                    public static String normalizeCity(String city) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.Optional;

                public class Solution {
                    public static String normalizeCity(String city) {
                        return Optional.ofNullable(city)
                            .map(String::trim)
                            .filter(value -> !value.isEmpty())
                            .map(String::toUpperCase)
                            .orElse("UNKNOWN");
                    }
                }
                """,
            List.of(
                test("обычный город", "MOSCOW", "\"Moscow\""),
                test("пробелы вокруг", "KAZAN", "\"  kazan  \""),
                test("null", "UNKNOWN", "null"),
                test("только пробелы", "UNKNOWN", "\"   \""),
                test("пустая строка", "UNKNOWN", "\"\"")));
    }

    private static TaskDef immutableCopyTask() {
        return task("obj-immutable-copy",
            "Неизменяемые копии: List.copyOf, Set.copyOf, Map.copyOf",
            "middle",
            "String immutableCopies(List<String> values, String key)",
            "immutableCopies",
            List.of("List<String>", "String"),
            "Создайте неизменяемые копии: List.copyOf(values), Set.copyOf(values) и "
                + "Map.copyOf(Map.of(key, values.size())). Верните строку "
                + "`list=<список>, setSize=<размер множества>, map=<карта>, immutable=<true/false>`, "
                + "где immutable=true, если попытка add в список бросила UnsupportedOperationException.",
            """
                import java.util.List;
                import java.util.Map;
                import java.util.Set;

                public class Solution {
                    public static String immutableCopies(List<String> values, String key) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.List;
                import java.util.Map;
                import java.util.Set;

                public class Solution {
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
                }
                """,
            List.of(
                test("с повтором", "list=[a, b, a], setSize=2, map={size=3}, immutable=true",
                    "[\"a\", \"b\", \"a\"]", "\"size\""),
                test("один элемент", "list=[x], setSize=1, map={n=1}, immutable=true",
                    "[\"x\"]", "\"n\""),
                test("пустой список", "list=[], setSize=0, map={n=0}, immutable=true",
                    "[]", "\"n\""),
                test("два элемента", "list=[one, two], setSize=2, map={count=2}, immutable=true",
                    "[\"one\", \"two\"]", "\"count\"")));
    }

    private static TaskDef collectionsTask() {
        return task("obj-collections-utils",
            "Collections: частота, поиск и разворот",
            "middle",
            "String listInfo(List<Integer> numbers, int searchTarget, int countTarget)",
            "listInfo",
            List.of("List<Integer>", "int", "int"),
            "Для списка numbers верните строку: `sorted=<отсортированная копия>, "
                + "index=<binarySearch(searchTarget) в отсортированной копии>, "
                + "count=<frequency(countTarget) в исходном списке>, "
                + "reversed=<развёрнутая отсортированная копия>`. Исходный список не меняйте.",
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.List;

                public class Solution {
                    public static String listInfo(List<Integer> numbers, int searchTarget, int countTarget) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.List;

                public class Solution {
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
                }
                """,
            List.of(
                test("повторы и поиск", "sorted=[1, 1, 2, 3], index=3, count=2, reversed=[3, 2, 1, 1]",
                    "[3, 1, 2, 1]", "3", "1"),
                test("отсутствует", "sorted=[1, 2, 3], index=-4, count=0, reversed=[3, 2, 1]",
                    "[1, 2, 3]", "4", "4"),
                test("повтор цели подсчёта", "sorted=[2, 5, 5], index=0, count=2, reversed=[5, 5, 2]",
                    "[5, 2, 5]", "2", "5"),
                test("пустой список", "sorted=[], index=-1, count=0, reversed=[]",
                    "[]", "1", "1")));
    }

    private static TaskDef arraysTask() {
        return task("obj-arrays-utils",
            "Arrays: сортировка, сравнение и срез",
            "middle",
            "String arrayReport(int[] numbers, int[] other)",
            "arrayReport",
            List.of("int[]", "int[]"),
            "Верните строку `sorted=<отсортированная копия numbers>, "
                + "equal=<Arrays.equals(numbers, other)>, tail=<копия numbers без первого элемента>`, "
                + "используя Arrays.sort, Arrays.equals и Arrays.copyOfRange. Исходный массив не меняйте.",
            """
                import java.util.Arrays;

                public class Solution {
                    public static String arrayReport(int[] numbers, int[] other) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.Arrays;

                public class Solution {
                    public static String arrayReport(int[] numbers, int[] other) {
                        int[] sorted = Arrays.copyOf(numbers, numbers.length);
                        Arrays.sort(sorted);
                        int[] tail = Arrays.copyOfRange(numbers, Math.min(1, numbers.length), numbers.length);
                        return "sorted=" + Arrays.toString(sorted)
                            + ", equal=" + Arrays.equals(numbers, other)
                            + ", tail=" + Arrays.toString(tail);
                    }
                }
                """,
            List.of(
                test("одинаковые массивы", "sorted=[1, 2, 3], equal=true, tail=[1, 2]",
                    "[3, 1, 2]", "[3, 1, 2]"),
                test("другой порядок", "sorted=[1, 3], equal=false, tail=[1]",
                    "[3, 1]", "[1, 3]"),
                test("один элемент", "sorted=[7], equal=true, tail=[]",
                    "[7]", "[7]"),
                test("пустые массивы", "sorted=[], equal=true, tail=[]",
                    "[]", "[]")));
    }

    private static TaskDef objectsTask() {
        return task("obj-objects-utils",
            "Objects: null-safe сравнение и значения по умолчанию",
            "easy",
            "String describe(String first, String second)",
            "describe",
            List.of("String", "String"),
            "Верните строку `equal=<Objects.equals(first, second)>, "
                + "first=<Objects.toString(first, \"none\")>, "
                + "second=<Objects.requireNonNullElse(second, \"fallback\")>`.",
            """
                import java.util.Objects;

                public class Solution {
                    public static String describe(String first, String second) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.Objects;

                public class Solution {
                    public static String describe(String first, String second) {
                        return "equal=" + Objects.equals(first, second)
                            + ", first=" + Objects.toString(first, "none")
                            + ", second=" + Objects.requireNonNullElse(second, "fallback");
                    }
                }
                """,
            List.of(
                test("одинаковые строки", "equal=true, first=Anna, second=Anna",
                    "\"Anna\"", "\"Anna\""),
                test("первый null", "equal=false, first=none, second=Ivan",
                    "null", "\"Ivan\""),
                test("второй null", "equal=false, first=Olga, second=fallback",
                    "\"Olga\"", "null"),
                test("оба null", "equal=true, first=none, second=fallback",
                    "null", "null")));
    }
}
