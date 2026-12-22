package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs22 {

    private StepSpecs22() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("obj-hashmap-basic", List.of(
            new StepSpec("Положить значения и прочитать",
                "Создайте HashMap, положите оба ключа и верните только get(firstKey).", """
                public static String mapDemo(String firstKey, String secondKey) {
                    Map<String, Integer> map = new HashMap<>();
                    map.put(firstKey, 1);
                    map.put(secondKey, 2);
                    return "get=" + map.get(firstKey);
                }
                """),
            new StepSpec("Проверить наличие и удалить",
                "Добавьте containsKey(secondKey), remove(secondKey) и size в итоговую строку.", """
                public static String mapDemo(String firstKey, String secondKey) {
                    Map<String, Integer> map = new HashMap<>();
                    map.put(firstKey, 1);
                    map.put(secondKey, 2);
                    Integer found = map.get(firstKey);
                    boolean hasSecond = map.containsKey(secondKey);
                    map.remove(secondKey);
                    return "get=" + found + ", hasSecond=" + hasSecond + ", size=" + map.size();
                }
                """)));

        specs.put("obj-hashmap-compute-if-absent", List.of(
            new StepSpec("Сгруппировать через computeIfAbsent",
                "Создайте HashMap и заполните группы через computeIfAbsent; верните количество групп.", """
                public static String groupByLetter(List<String> words) {
                    Map<String, List<String>> groups = new HashMap<>();
                    for (String word : words) {
                        String letter = String.valueOf(word.charAt(0));
                        groups.computeIfAbsent(letter, key -> new ArrayList<>()).add(word);
                    }
                    return String.valueOf(groups.size());
                }
                """),
            new StepSpec("Отсортировать буквы и вывести группы",
                "Отсортируйте ключи и верните строки буква=[слова] через запятую с пробелом.", """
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
                """)));

        specs.put("obj-hashmap-merge", List.of(
            new StepSpec("Сложить значения через merge",
                "Посчитайте суммы через merge и верните отсортированные ключи через запятую.", """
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
                    return String.join(", ", keys);
                }
                """),
            new StepSpec("Вывести ключи с суммами",
                "Добавьте к ключам значения `=сумма` и верните пары.", """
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
                """)));

        specs.put("obj-hashmap-compute", List.of(
            new StepSpec("Собрать остатки в HashMap",
                "Соберите HashMap из products и stocks и верните исходные пары, отсортированные по названию.", """
                public static String restock(String[] products, int[] stocks, String product, int delta) {
                    Map<String, Integer> values = new HashMap<>();
                    for (int i = 0; i < products.length; i++) {
                        values.put(products[i], stocks[i]);
                    }
                    List<String> keys = new ArrayList<>(values.keySet());
                    Collections.sort(keys);
                    List<String> parts = new ArrayList<>();
                    for (String key : keys) {
                        parts.add(key + "=" + values.get(key));
                    }
                    return String.join(", ", parts);
                }
                """),
            new StepSpec("Обновить значение через compute",
                "Обновите product через compute и верните отсортированные пары с новым остатком.", """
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
                """)));

        specs.put("obj-hashmap-get-or-default", List.of(
            new StepSpec("Прочитать через getOrDefault",
                "Соберите HashMap из keys и values и верните lookup=<getOrDefault(key, \"none\")>.", """
                public static String configLookup(String[] keys, String[] values, String key) {
                    Map<String, String> settings = new HashMap<>();
                    for (int i = 0; i < keys.length; i++) {
                        settings.put(keys[i], values[i]);
                    }
                    return "lookup=" + settings.getOrDefault(key, "none");
                }
                """),
            new StepSpec("Добавить значение через putIfAbsent",
                "Добавьте putIfAbsent(key, \"default\") и верните lookup, stored и size.", """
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
                """)));
    }
}
