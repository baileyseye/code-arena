package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs17 {

    private StepSpecs17() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("obj-objectmapper-to-json", List.of(
            new StepSpec("Создать ObjectMapper",
                "Создайте ObjectMapper. Пока верните строку-заглушку \"{}\" — сериализацию добавим дальше.", """
                public static String toJson(String name, int age) {
                    ObjectMapper mapper = new ObjectMapper();
                    return "{}";
                }
                """),
            new StepSpec("Создать объект User",
                "Создайте User с переданными name и age. Пока верните \"{}\" — сериализация будет на следующем шаге.", """
                public static String toJson(String name, int age) {
                    ObjectMapper mapper = new ObjectMapper();
                    User user = new User(name, age);
                    return "{}";
                }
                """),
            new StepSpec("Сериализовать пользователя",
                "Вызовите mapper.writeValueAsString(user) и обработайте проверяемое исключение. Верните полученную JSON-строку.", """
                public static String toJson(String name, int age) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = new User(name, age);
                        return mapper.writeValueAsString(user);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)
        ));

        specs.put("obj-objectmapper-read-field", List.of(
            new StepSpec("Разобрать JSON в дерево",
                "Разберите JSON через ObjectMapper.readTree и получите корневой JsonNode. Пока верните пустую строку.", """
                public static String readField(String json, String field) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        JsonNode root = mapper.readTree(json);
                        return "";
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Проверить наличие поля и null",
                "Проверьте, что поле есть в объекте и его значение не null; если нет — верните пустую строку. Пока верните пустую строку и для найденного поля.", """
                public static String readField(String json, String field) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        JsonNode root = mapper.readTree(json);
                        if (root == null || !root.has(field)) {
                            return "";
                        }
                        JsonNode value = root.get(field);
                        if (value == null || value.isNull()) {
                            return "";
                        }
                        return "";
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Вернуть значение строкой",
                "Верните значение найденного поля через asText(). Числа и boolean превратятся в строку, пустая строка останется пустой.", """
                public static String readField(String json, String field) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        JsonNode root = mapper.readTree(json);
                        if (root == null || !root.has(field)) {
                            return "";
                        }
                        JsonNode value = root.get(field);
                        if (value == null || value.isNull()) {
                            return "";
                        }
                        return value.asText();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)
        ));
    }
}
