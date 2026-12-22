package io.codearena.web;

import static io.codearena.web.UsefulObjectTasks.task;
import static io.codearena.web.UsefulObjectTasks.test;

import java.util.List;
import io.codearena.web.dto.TaskDef;

/** Задачи про HashMap: основные операции, computeIfAbsent, merge, compute и getOrDefault. */
final class UsefulObjectHashMapTasks {

    private UsefulObjectHashMapTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(
            basicTask(),
            computeIfAbsentTask(),
            mergeTask(),
            computeTask(),
            getOrDefaultTask());
    }

    private static TaskDef basicTask() {
        return task("obj-hashmap-basic",
            "HashMap: put, get, containsKey и remove",
            "easy",
            "String mapDemo(String firstKey, String secondKey)",
            "mapDemo",
            List.of("String", "String"),
            "Положите firstKey -> 1 и secondKey -> 2 в HashMap. Верните строку "
                + "`get=<get(firstKey)>, hasSecond=<containsKey(secondKey)>, size=<size после remove(secondKey)>`. "
                + "Если ключи совпадают, второе put перезаписывает значение.",
            """
                import java.util.HashMap;
                import java.util.Map;

                public class Solution {
                    public static String mapDemo(String firstKey, String secondKey) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.HashMap;
                import java.util.Map;

                public class Solution {
                    public static String mapDemo(String firstKey, String secondKey) {
                        Map<String, Integer> map = new HashMap<>();
                        map.put(firstKey, 1);
                        map.put(secondKey, 2);
                        Integer found = map.get(firstKey);
                        boolean hasSecond = map.containsKey(secondKey);
                        map.remove(secondKey);
                        return "get=" + found + ", hasSecond=" + hasSecond + ", size=" + map.size();
                    }
                }
                """,
            List.of(
                test("разные ключи", "get=1, hasSecond=true, size=1", "\"a\"", "\"b\""),
                test("одинаковые ключи", "get=2, hasSecond=true, size=0", "\"x\"", "\"x\""),
                test("длинные ключи", "get=1, hasSecond=true, size=1", "\"key1\"", "\"key2\""),
                test("числовые ключи", "get=2, hasSecond=true, size=0", "\"7\"", "\"7\"")));
    }

    private static TaskDef computeIfAbsentTask() {
        return task("obj-hashmap-compute-if-absent",
            "HashMap: computeIfAbsent для группировки",
            "middle",
            "String groupByLetter(List<String> words)",
            "groupByLetter",
            List.of("List<String>"),
            "Сгруппируйте слова по первому символу в HashMap<String, List<String>> через computeIfAbsent. "
                + "Верните строки `буква=[слова]` для букв по алфавиту через запятую с пробелом; "
                + "для пустого списка верните пустую строку.",
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.HashMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String groupByLetter(List<String> words) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.HashMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String groupByLetter(List<String> words) {
                        Map<String, List<String>> groups = new HashMap<>();
                        for (String word : words) {
                            String letter = String.valueOf(word.charAt(0));
                            groups.computeIfAbsent(letter, key -> new ArrayList<>()).add(word);
                        }
                        List<String> keys = new ArrayList<>(groups.keySet());
                        Collections.sort(keys);
                        List<String> parts = new ArrayList<>();
                        for (String key : keys) {
                            parts.add(key + "=" + groups.get(key));
                        }
                        return String.join(", ", parts);
                    }
                }
                """,
            List.of(
                test("три слова", "a=[apple, avocado], b=[banana]",
                    "[\"apple\", \"avocado\", \"banana\"]"),
                test("две буквы", "c=[cat, car, cow], d=[dog]",
                    "[\"cat\", \"car\", \"cow\", \"dog\"]"),
                test("одно слово", "x=[x]", "[\"x\"]"),
                test("пустой список", "", "[]"),
                test("перемешанные буквы", "a=[ant, ape], b=[bee]",
                    "[\"ant\", \"bee\", \"ape\"]")));
    }

    private static TaskDef mergeTask() {
        return task("obj-hashmap-merge",
            "HashMap: merge для суммирования",
            "middle",
            "String mergeScores(String[] entries)",
            "mergeScores",
            List.of("String[]"),
            "Вход — массив строк вида `ключ:число`. Сложите значения с одинаковым ключом в HashMap "
                + "через merge и верните пары `ключ=сумма`, отсортированные по ключу через запятую "
                + "с пробелом.",
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.HashMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String mergeScores(String[] entries) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.HashMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String mergeScores(String[] entries) {
                        Map<String, Integer> totals = new HashMap<>();
                        for (String entry : entries) {
                            String[] parts = entry.split(":");
                            String key = parts[0];
                            int value = Integer.parseInt(parts[1]);
                            totals.merge(key, value, Integer::sum);
                        }
                        List<String> keys = new ArrayList<>(totals.keySet());
                        Collections.sort(keys);
                        List<String> result = new ArrayList<>();
                        for (String key : keys) {
                            result.add(key + "=" + totals.get(key));
                        }
                        return String.join(", ", result);
                    }
                }
                """,
            List.of(
                test("повтор ключа", "math=8, physics=4",
                    "[\"math:5\", \"physics:4\", \"math:3\"]"),
                test("уникальные ключи", "a=1, b=2, c=3",
                    "[\"a:1\", \"b:2\", \"c:3\"]"),
                test("отрицательное значение", "x=12",
                    "[\"x:10\", \"x:-3\", \"x:5\"]"),
                test("пустой массив", "", "[]"),
                test("сортировка ключей", "a=1, z=2",
                    "[\"z:2\", \"a:1\"]")));
    }

    private static TaskDef computeTask() {
        return task("obj-hashmap-compute",
            "HashMap: compute для изменения значения",
            "middle",
            "String restock(String[] products, int[] stocks, String product, int delta)",
            "restock",
            List.of("String[]", "int[]", "String", "int"),
            "Соберите HashMap из products и stocks. Через map.compute обновите остаток product: "
                + "если товар уже есть — прибавьте delta к текущему значению, если товара нет — "
                + "добавьте его со значением delta. Верните все пары `товар=остаток`, отсортированные "
                + "по названию через запятую с пробелом.",
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.HashMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String restock(String[] products, int[] stocks, String product, int delta) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.Collections;
                import java.util.HashMap;
                import java.util.List;
                import java.util.Map;

                public class Solution {
                    public static String restock(String[] products, int[] stocks, String product, int delta) {
                        Map<String, Integer> values = new HashMap<>();
                        for (int i = 0; i < products.length; i++) {
                            values.put(products[i], stocks[i]);
                        }
                        values.compute(product, (key, current) -> current == null ? delta : current + delta);
                        List<String> keys = new ArrayList<>(values.keySet());
                        Collections.sort(keys);
                        List<String> parts = new ArrayList<>();
                        for (String key : keys) {
                            parts.add(key + "=" + values.get(key));
                        }
                        return String.join(", ", parts);
                    }
                }
                """,
            List.of(
                test("увеличить остаток", "book=8, pen=10",
                    "[\"book\", \"pen\"]", "[5, 10]", "\"book\"", "3"),
                test("уменьшить до нуля", "book=5, pen=0",
                    "[\"book\", \"pen\"]", "[5, 10]", "\"pen\"", "-10"),
                test("добавить новый товар", "book=5, phone=7",
                    "[\"book\"]", "[5]", "\"phone\"", "7"),
                test("пустой склад", "x=4",
                    "[]", "[]", "\"x\"", "4"),
                test("нулевое изменение", "a=1, b=2",
                    "[\"a\", \"b\"]", "[1, 2]", "\"a\"", "0")));
    }

    private static TaskDef getOrDefaultTask() {
        return task("obj-hashmap-get-or-default",
            "HashMap: getOrDefault и putIfAbsent",
            "middle",
            "String configLookup(String[] keys, String[] values, String key)",
            "configLookup",
            List.of("String[]", "String[]", "String"),
            "Соберите HashMap из параллельных массивов keys и values. Получите значение через "
                + "getOrDefault(key, \"none\"), затем добавьте значение по умолчанию \"default\" через "
                + "putIfAbsent(key, \"default\"). Верните строку "
                + "`lookup=<результат getOrDefault>, stored=<итоговое значение по key>, size=<размер карты>`.",
            """
                import java.util.HashMap;
                import java.util.Map;

                public class Solution {
                    public static String configLookup(String[] keys, String[] values, String key) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.HashMap;
                import java.util.Map;

                public class Solution {
                    public static String configLookup(String[] keys, String[] values, String key) {
                        Map<String, String> settings = new HashMap<>();
                        for (int i = 0; i < keys.length; i++) {
                            settings.put(keys[i], values[i]);
                        }
                        String lookup = settings.getOrDefault(key, "none");
                        settings.putIfAbsent(key, "default");
                        return "lookup=" + lookup
                            + ", stored=" + settings.get(key)
                            + ", size=" + settings.size();
                    }
                }
                """,
            List.of(
                test("ключ есть", "lookup=1, stored=1, size=2",
                    "[\"a\", \"b\"]", "[\"1\", \"2\"]", "\"a\""),
                test("ключа нет", "lookup=none, stored=default, size=3",
                    "[\"a\", \"b\"]", "[\"1\", \"2\"]", "\"c\""),
                test("второй ключ", "lookup=2, stored=2, size=2",
                    "[\"a\", \"b\"]", "[\"1\", \"2\"]", "\"b\""),
                test("пустая карта", "lookup=none, stored=default, size=1",
                    "[]", "[]", "\"k\""),
                test("настройки сервиса", "lookup=8080, stored=8080, size=2",
                    "[\"host\", \"port\"]", "[\"localhost\", \"8080\"]", "\"port\"")));
    }
}
