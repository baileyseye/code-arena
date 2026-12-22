package io.codearena.web;

import static io.codearena.web.UsefulObjectTasks.task;
import static io.codearena.web.UsefulObjectTasks.test;

import java.util.List;
import io.codearena.web.dto.TaskDef;

/** Задачи про Jackson: настройки ObjectMapper, аннотации и работу с JsonNode. */
final class UsefulObjectJacksonTasks {

    private UsefulObjectJacksonTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(
            javaTimeTask(),
            ignoreRenameTask(),
            includeNonNullTask(),
            ignoreUnknownTask(),
            creatorTask(),
            convertValueTask(),
            objectNodeTask(),
            nestedNodeTask(),
            writeOnlyTask(),
            dateFormatTask(),
            aliasTask(),
            jsonMapperBuilderTask(),
            valueToTreeTask(),
            updateValueTask(),
            anySetterTask(),
            optionalTask(),
            jsonViewTask());
    }

    private static TaskDef javaTimeTask() {
        return task("obj-jackson-javatime",
            "ObjectMapper: JavaTimeModule и LocalDate",
            "middle",
            "String toJson(String date)",
            "toJson",
            List.of("String"),
            "Сериализуйте объект Event с полем date типа LocalDate в JSON. Подключите JavaTimeModule "
                + "и выключите запись дат массивами, чтобы дата выводилась ISO-строкой: "
                + "{\"date\":\"2024-01-15\"}. Входная дата — строка вида yyyy-MM-dd.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.time.LocalDate;

                public class Solution {
                    public static class Event {
                        public LocalDate date;

                        public Event(LocalDate date) {
                            this.date = date;
                        }
                    }

                    public static String toJson(String date) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.SerializationFeature;
                import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
                import java.time.LocalDate;

                public class Solution {
                    public static class Event {
                        public LocalDate date;

                        public Event(LocalDate date) {
                            this.date = date;
                        }
                    }

                    public static String toJson(String date) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            mapper.registerModule(new JavaTimeModule());
                            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
                            Event event = new Event(LocalDate.parse(date));
                            return mapper.writeValueAsString(event);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычная дата", "{\"date\":\"2024-01-15\"}", "\"2024-01-15\""),
                test("високосный день", "{\"date\":\"2024-02-29\"}", "\"2024-02-29\""),
                test("новый год", "{\"date\":\"2025-01-01\"}", "\"2025-01-01\""),
                test("конец года", "{\"date\":\"2023-12-31\"}", "\"2023-12-31\"")));
    }

    private static TaskDef ignoreRenameTask() {
        return task("obj-jackson-ignore-rename",
            "ObjectMapper: @JsonIgnore и @JsonProperty",
            "easy",
            "String toJson(String login, String password)",
            "toJson",
            List.of("String", "String"),
            "Сериализуйте User с полями login и password в JSON: password не должен попадать в вывод, "
                + "а login должен выводиться под ключом user_name. Пример: "
                + "{\"user_name\":\"anna\"}.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String login;
                        public String password;

                        public User(String login, String password) {
                            this.login = login;
                            this.password = password;
                        }
                    }

                    public static String toJson(String login, String password) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonIgnore;
                import com.fasterxml.jackson.annotation.JsonProperty;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        @JsonProperty("user_name")
                        public String login;
                        @JsonIgnore
                        public String password;

                        public User(String login, String password) {
                            this.login = login;
                            this.password = password;
                        }
                    }

                    public static String toJson(String login, String password) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = new User(login, password);
                            return mapper.writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычный логин", "{\"user_name\":\"anna\"}", "\"anna\"", "\"secret\""),
                test("другой логин", "{\"user_name\":\"ivan\"}", "\"ivan\"", "\"12345\""),
                test("пустой пароль", "{\"user_name\":\"olga\"}", "\"olga\"", "\"\""),
                test("пустой логин", "{\"user_name\":\"\"}", "\"\"", "\"secret\"")));
    }

    private static TaskDef includeNonNullTask() {
        return task("obj-jackson-include-non-null",
            "ObjectMapper: @JsonInclude(NON_NULL)",
            "easy",
            "String toJson(String name, String city)",
            "toJson",
            List.of("String", "String"),
            "Сериализуйте User с полями name и city, не выводя поля, значение которых null. "
                + "Аргумент city может прийти как null. Поля с непустым значением остаются в JSON.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public String city;

                        public User(String name, String city) {
                            this.name = name;
                            this.city = city;
                        }
                    }

                    public static String toJson(String name, String city) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonInclude;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    @JsonInclude(JsonInclude.Include.NON_NULL)
                    public static class User {
                        public String name;
                        public String city;

                        public User(String name, String city) {
                            this.name = name;
                            this.city = city;
                        }
                    }

                    public static String toJson(String name, String city) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = new User(name, city);
                            return mapper.writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("оба поля", "{\"name\":\"Anna\",\"city\":\"Moscow\"}",
                    "\"Anna\"", "\"Moscow\""),
                test("город null", "{\"name\":\"Ivan\"}", "\"Ivan\"", "null"),
                test("имя null", "{\"city\":\"Kazan\"}", "null", "\"Kazan\""),
                test("оба null", "{}", "null", "null")));
    }

    private static TaskDef ignoreUnknownTask() {
        return task("obj-jackson-ignore-unknown",
            "ObjectMapper: игнорировать лишние поля",
            "easy",
            "String readName(String json)",
            "readName",
            List.of("String"),
            "Прочитайте JSON в User с полями name и age и верните name. В JSON могут быть лишние поля, "
                + "которые не должны ронять чтение. Вход — корректный JSON-объект.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String readName(String json) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    @JsonIgnoreProperties(ignoreUnknown = true)
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String readName(String json) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = mapper.readValue(json, User.class);
                            return user.name;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("с лишним полем", "Anna", "{\"name\":\"Anna\",\"age\":30,\"city\":\"Moscow\"}"),
                test("с вложенным лишним полем", "Ivan", "{\"name\":\"Ivan\",\"age\":25,\"tags\":[\"a\"]}"),
                test("без лишних полей", "Olga", "{\"name\":\"Olga\",\"age\":18}"),
                test("много лишних полей", "Petya", "{\"role\":\"admin\",\"name\":\"Petya\",\"age\":40}")));
    }

    private static TaskDef creatorTask() {
        return task("obj-jackson-creator",
            "ObjectMapper: @JsonCreator и неизменяемый DTO",
            "middle",
            "String readUser(String json)",
            "readUser",
            List.of("String"),
            "Прочитайте JSON {\"name\":\"...\",\"age\":...} в неизменяемый User с final-полями "
                + "и конструктором с @JsonCreator/@JsonProperty. Верните строку name:age.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        private final String name;
                        private final int age;

                        public User(String name, int age) {
                            this.name = name;
                            this.age = age;
                        }

                        public String getName() {
                            return name;
                        }

                        public int getAge() {
                            return age;
                        }
                    }

                    public static String readUser(String json) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonCreator;
                import com.fasterxml.jackson.annotation.JsonProperty;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        private final String name;
                        private final int age;

                        @JsonCreator
                        public User(@JsonProperty("name") String name, @JsonProperty("age") int age) {
                            this.name = name;
                            this.age = age;
                        }

                        public String getName() {
                            return name;
                        }

                        public int getAge() {
                            return age;
                        }
                    }

                    public static String readUser(String json) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = mapper.readValue(json, User.class);
                            return user.getName() + ":" + user.getAge();
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычный пользователь", "Anna:30", "{\"name\":\"Anna\",\"age\":30}"),
                test("нулевой возраст", "Ivan:0", "{\"name\":\"Ivan\",\"age\":0}"),
                test("отрицательный возраст", "Oleg:-5", "{\"name\":\"Oleg\",\"age\":-5}"),
                test("пустое имя", ":18", "{\"name\":\"\",\"age\":18}")));
    }

    private static TaskDef convertValueTask() {
        return task("obj-jackson-convert-value",
            "ObjectMapper: convertValue Map → POJO",
            "middle",
            "String fromMap(String name, int age)",
            "fromMap",
            List.of("String", "int"),
            "Соберите Map с ключами name и age, преобразуйте её в User через ObjectMapper.convertValue "
                + "и верните строку name:age.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.LinkedHashMap;
                import java.util.Map;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String fromMap(String name, int age) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.LinkedHashMap;
                import java.util.Map;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String fromMap(String name, int age) {
                        Map<String, Object> values = new LinkedHashMap<>();
                        values.put("name", name);
                        values.put("age", age);
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.convertValue(values, User.class);
                        return user.name + ":" + user.age;
                    }
                }
                """,
            List.of(
                test("обычные значения", "Anna:30", "\"Anna\"", "30"),
                test("нулевой возраст", "Ivan:0", "\"Ivan\"", "0"),
                test("пустое имя", ":18", "\"\"", "18"),
                test("отрицательный возраст", "Oleg:-5", "\"Oleg\"", "-5")));
    }

    private static TaskDef objectNodeTask() {
        return task("obj-jackson-object-node",
            "ObjectMapper: сборка JSON через ObjectNode и ArrayNode",
            "middle",
            "String buildJson(String name, int[] scores)",
            "buildJson",
            List.of("String", "int[]"),
            "Соберите JSON вручную через ObjectMapper.createObjectNode(): поле name строкой и массив "
                + "scores из чисел. Верните полученный JSON без изменений порядка полей.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.node.ArrayNode;
                import com.fasterxml.jackson.databind.node.ObjectNode;

                public class Solution {
                    public static String buildJson(String name, int[] scores) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.node.ArrayNode;
                import com.fasterxml.jackson.databind.node.ObjectNode;

                public class Solution {
                    public static String buildJson(String name, int[] scores) {
                        ObjectMapper mapper = new ObjectMapper();
                        ObjectNode root = mapper.createObjectNode();
                        root.put("name", name);
                        ArrayNode array = root.putArray("scores");
                        for (int score : scores) {
                            array.add(score);
                        }
                        return root.toString();
                    }
                }
                """,
            List.of(
                test("два числа", "{\"name\":\"Anna\",\"scores\":[10,20]}", "\"Anna\"", "[10, 20]"),
                test("пустой массив", "{\"name\":\"Ivan\",\"scores\":[]}", "\"Ivan\"", "[]"),
                test("одно число", "{\"name\":\"Olga\",\"scores\":[7]}", "\"Olga\"", "[7]"),
                test("отрицательные числа", "{\"name\":\"Oleg\",\"scores\":[-1,0,5]}",
                    "\"Oleg\"", "[-1, 0, 5]")));
    }

    private static TaskDef nestedNodeTask() {
        return task("obj-jackson-nested-node",
            "ObjectMapper: вложенное поле через JsonNode.path",
            "easy",
            "String readNested(String json, String first, String second)",
            "readNested",
            List.of("String", "String", "String"),
            "Достаньте вложенное поле second внутри JSON-объекта first через JsonNode.path. "
                + "Отсутствующее поле или null дают пустую строку, числа и boolean приводятся к строке.",
            """
                import com.fasterxml.jackson.databind.JsonNode;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static String readNested(String json, String first, String second) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.JsonNode;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static String readNested(String json, String first, String second) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            JsonNode root = mapper.readTree(json);
                            JsonNode value = root.path(first).path(second);
                            if (value.isMissingNode() || value.isNull()) {
                                return "";
                            }
                            return value.asText();
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("строка во вложенном объекте", "Moscow",
                    "{\"user\":{\"city\":\"Moscow\",\"age\":30}}", "\"user\"", "\"city\""),
                test("число", "30", "{\"user\":{\"city\":\"Moscow\",\"age\":30}}", "\"user\"", "\"age\""),
                test("boolean", "true", "{\"account\":{\"active\":true}}", "\"account\"", "\"active\""),
                test("нет поля", "", "{\"user\":{\"city\":\"Moscow\"}}", "\"user\"", "\"phone\""),
                test("null", "", "{\"user\":{\"city\":null}}", "\"user\"", "\"city\"")));
    }

    private static TaskDef writeOnlyTask() {
        return task("obj-jackson-write-only",
            "ObjectMapper: @JsonProperty(access = WRITE_ONLY)",
            "middle",
            "String roundTrip(String json)",
            "roundTrip",
            List.of("String"),
            "Прочитайте JSON в User с полями login и password, а затем сериализуйте обратно. "
                + "Пароль должен приниматься при чтении, но не попадать в выходной JSON. "
                + "Верните полученную строку.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String login;
                        public String password;
                    }

                    public static String roundTrip(String json) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonProperty;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String login;
                        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
                        public String password;
                    }

                    public static String roundTrip(String json) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = mapper.readValue(json, User.class);
                            return mapper.writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычный пользователь", "{\"login\":\"anna\"}",
                    "{\"login\":\"anna\",\"password\":\"secret\"}"),
                test("другой логин", "{\"login\":\"ivan\"}",
                    "{\"login\":\"ivan\",\"password\":\"12345\"}"),
                test("без пароля во входе", "{\"login\":\"olga\"}", "{\"login\":\"olga\"}"),
                test("пустой пароль", "{\"login\":\"petya\"}",
                    "{\"login\":\"petya\",\"password\":\"\"}")));
    }

    private static TaskDef dateFormatTask() {
        return task("obj-jackson-date-format",
            "ObjectMapper: @JsonFormat для LocalDateTime",
            "middle",
            "String toJson(String dateTime)",
            "toJson",
            List.of("String"),
            "Сериализуйте Event с полем createdAt типа LocalDateTime так, чтобы дата выводилась "
                + "по шаблону dd.MM.yyyy HH:mm: {\"createdAt\":\"15.01.2024 10:30\"}. "
                + "Входная строка — ISO LocalDateTime.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.time.LocalDateTime;

                public class Solution {
                    public static class Event {
                        public LocalDateTime createdAt;

                        public Event(LocalDateTime createdAt) {
                            this.createdAt = createdAt;
                        }
                    }

                    public static String toJson(String dateTime) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonFormat;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.SerializationFeature;
                import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
                import java.time.LocalDateTime;

                public class Solution {
                    public static class Event {
                        @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
                        public LocalDateTime createdAt;

                        public Event(LocalDateTime createdAt) {
                            this.createdAt = createdAt;
                        }
                    }

                    public static String toJson(String dateTime) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            mapper.registerModule(new JavaTimeModule());
                            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
                            Event event = new Event(LocalDateTime.parse(dateTime));
                            return mapper.writeValueAsString(event);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычная дата", "{\"createdAt\":\"15.01.2024 10:30\"}", "\"2024-01-15T10:30:45\""),
                test("полночь", "{\"createdAt\":\"29.02.2024 00:00\"}", "\"2024-02-29T00:00:01\""),
                test("конец дня", "{\"createdAt\":\"31.12.2024 23:59\"}", "\"2024-12-31T23:59:59\""),
                test("летняя дата", "{\"createdAt\":\"04.07.2025 08:05\"}", "\"2025-07-04T08:05:00\"")));
    }

    private static TaskDef aliasTask() {
        return task("obj-jackson-alias",
            "ObjectMapper: @JsonAlias",
            "middle",
            "String readName(String json)",
            "readName",
            List.of("String"),
            "Прочитайте имя из JSON в поле name класса User. Во входном JSON поле может называться "
                + "name, username или user_name. Верните найденное имя.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String name;
                    }

                    public static String readName(String json) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonAlias;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        @JsonAlias({"username", "user_name"})
                        public String name;
                    }

                    public static String readName(String json) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = mapper.readValue(json, User.class);
                            return user.name;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("name", "Anna", "{\"name\":\"Anna\"}"),
                test("username", "Ivan", "{\"username\":\"Ivan\"}"),
                test("user_name", "Olga", "{\"user_name\":\"Olga\"}"),
                test("другое имя", "Petya", "{\"user_name\":\"Petya\"}")));
    }

    private static TaskDef jsonMapperBuilderTask() {
        return task("obj-jackson-json-mapper-builder",
            "ObjectMapper: JsonMapper.builder()",
            "easy",
            "String readName(String json)",
            "readName",
            List.of("String"),
            "Создайте ObjectMapper через JsonMapper.builder(), отключите падение на неизвестных полях "
                + "и верните name из JSON. Входной JSON может содержать лишние поля.",
            """
                import com.fasterxml.jackson.databind.DeserializationFeature;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.json.JsonMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String readName(String json) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.DeserializationFeature;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.json.JsonMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                    }

                    public static String readName(String json) {
                        try {
                            ObjectMapper mapper = JsonMapper.builder()
                                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                                .build();
                            User user = mapper.readValue(json, User.class);
                            return user.name;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("с лишним полем", "Anna", "{\"name\":\"Anna\",\"age\":30,\"city\":\"Moscow\"}"),
                test("только имя", "Ivan", "{\"name\":\"Ivan\"}"),
                test("много лишних полей", "Olga", "{\"role\":\"admin\",\"name\":\"Olga\",\"age\":18}"),
                test("все поля известны", "Petya", "{\"name\":\"Petya\",\"age\":40}")));
    }

    private static TaskDef valueToTreeTask() {
        return task("obj-jackson-value-to-tree",
            "ObjectMapper: valueToTree и treeToValue",
            "middle",
            "String roundTrip(String name, int age)",
            "roundTrip",
            List.of("String", "int"),
            "Преобразуйте User в JsonNode через valueToTree, увеличьте поле age в узле на 1, "
                + "затем верните User через treeToValue и отдайте строку name:age.",
            """
                import com.fasterxml.jackson.databind.JsonNode;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;

                        public User() {
                        }

                        public User(String name, int age) {
                            this.name = name;
                            this.age = age;
                        }
                    }

                    public static String roundTrip(String name, int age) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.JsonNode;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.databind.node.ObjectNode;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;

                        public User() {
                        }

                        public User(String name, int age) {
                            this.name = name;
                            this.age = age;
                        }
                    }

                    public static String roundTrip(String name, int age) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = new User(name, age);
                            ObjectNode node = (ObjectNode) mapper.valueToTree(user);
                            node.put("age", age + 1);
                            User copy = mapper.treeToValue(node, User.class);
                            return copy.name + ":" + copy.age;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычный возраст", "Anna:31", "\"Anna\"", "30"),
                test("нулевой возраст", "Ivan:1", "\"Ivan\"", "0"),
                test("отрицательный возраст", "Oleg:-4", "\"Oleg\"", "-5"),
                test("пустое имя", ":19", "\"\"", "18")));
    }

    private static TaskDef updateValueTask() {
        return task("obj-jackson-update-value",
            "ObjectMapper: updateValue (JSON-патч)",
            "middle",
            "String patchUser(String json, String patchJson)",
            "patchUser",
            List.of("String", "String"),
            "Прочитайте User из json, прочитайте патч patchJson в Map, примените его через "
                + "ObjectMapper.updateValue и верните строку name:age:city. Поля, которых нет в патче, "
                + "меняться не должны.",
            """
                import com.fasterxml.jackson.databind.DeserializationFeature;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.Map;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                        public String city;
                    }

                    public static String patchUser(String json, String patchJson) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.DeserializationFeature;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.Map;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;
                        public String city;
                    }

                    public static String patchUser(String json, String patchJson) {
                        try {
                            ObjectMapper mapper = new ObjectMapper()
                                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                            User user = mapper.readValue(json, User.class);
                            Map<?, ?> patch = mapper.readValue(patchJson, Map.class);
                            mapper.updateValue(user, patch);
                            return user.name + ":" + user.age + ":" + user.city;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("меняем город", "Anna:30:Kazan",
                    "{\"name\":\"Anna\",\"age\":30,\"city\":\"Moscow\"}", "{\"city\":\"Kazan\"}"),
                test("меняем имя и возраст", "Ivan:31:Moscow",
                    "{\"name\":\"Anna\",\"age\":30,\"city\":\"Moscow\"}", "{\"name\":\"Ivan\",\"age\":31}"),
                test("пустой патч", "Anna:30:Moscow",
                    "{\"name\":\"Anna\",\"age\":30,\"city\":\"Moscow\"}", "{}"),
                test("меняем все поля", "Olga:25:Sochi",
                    "{\"name\":\"Anna\",\"age\":30,\"city\":\"Moscow\"}",
                    "{\"name\":\"Olga\",\"age\":25,\"city\":\"Sochi\"}")));
    }

    private static TaskDef anySetterTask() {
        return task("obj-jackson-any-setter",
            "ObjectMapper: @JsonAnySetter и @JsonAnyGetter",
            "hard",
            "String roundTrip(String json)",
            "roundTrip",
            List.of("String"),
            "Прочитайте User с известным полем name и произвольными строковыми полями в Map через "
                + "@JsonAnySetter, а затем сериализуйте обратно через @JsonAnyGetter. Дополнительные "
                + "поля должны выводиться по алфавиту.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.Map;
                import java.util.TreeMap;

                public class Solution {
                    public static class User {
                        public String name;
                        public Map<String, String> extra = new TreeMap<>();
                    }

                    public static String roundTrip(String json) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonAnyGetter;
                import com.fasterxml.jackson.annotation.JsonAnySetter;
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.Map;
                import java.util.TreeMap;

                public class Solution {
                    public static class User {
                        public String name;
                        private final Map<String, String> extra = new TreeMap<>();

                        @JsonAnySetter
                        public void putExtra(String key, String value) {
                            extra.put(key, value);
                        }

                        @JsonAnyGetter
                        public Map<String, String> getExtra() {
                            return extra;
                        }
                    }

                    public static String roundTrip(String json) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = mapper.readValue(json, User.class);
                            return mapper.writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("два дополнительных поля", "{\"name\":\"Anna\",\"city\":\"Moscow\",\"role\":\"admin\"}",
                    "{\"name\":\"Anna\",\"role\":\"admin\",\"city\":\"Moscow\"}"),
                test("только имя", "{\"name\":\"Olga\"}", "{\"name\":\"Olga\"}"),
                test("порядок по алфавиту", "{\"name\":\"Ivan\",\"a\":\"2\",\"z\":\"1\"}",
                    "{\"name\":\"Ivan\",\"z\":\"1\",\"a\":\"2\"}"),
                test("одно дополнительное поле", "{\"name\":\"Petya\",\"note\":\"vip\"}",
                    "{\"name\":\"Petya\",\"note\":\"vip\"}")));
    }

    private static TaskDef optionalTask() {
        return task("obj-jackson-optional",
            "ObjectMapper: Optional-поля с Jdk8Module",
            "middle",
            "String toJson(String name, String city)",
            "toJson",
            List.of("String", "String"),
            "Сериализуйте User с полем name и Optional<String> city. Подключите Jdk8Module, чтобы "
                + "Optional записывался как значение или null: {\"name\":\"Anna\",\"city\":\"Moscow\"}. "
                + "Пустой город приходит как null.",
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import java.util.Optional;

                public class Solution {
                    public static class User {
                        public String name;
                        public Optional<String> city;

                        public User(String name, Optional<String> city) {
                            this.name = name;
                            this.city = city;
                        }
                    }

                    public static String toJson(String name, String city) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.databind.ObjectMapper;
                import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
                import java.util.Optional;

                public class Solution {
                    public static class User {
                        public String name;
                        public Optional<String> city;

                        public User(String name, Optional<String> city) {
                            this.name = name;
                            this.city = city;
                        }
                    }

                    public static String toJson(String name, String city) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            mapper.registerModule(new Jdk8Module());
                            User user = new User(name, Optional.ofNullable(city));
                            return mapper.writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("город есть", "{\"name\":\"Anna\",\"city\":\"Moscow\"}",
                    "\"Anna\"", "\"Moscow\""),
                test("город null", "{\"name\":\"Ivan\",\"city\":null}",
                    "\"Ivan\"", "null"),
                test("пустой город", "{\"name\":\"Olga\",\"city\":\"\"}",
                    "\"Olga\"", "\"\""),
                test("другой город", "{\"name\":\"Petya\",\"city\":\"Kazan\"}",
                    "\"Petya\"", "\"Kazan\"")));
    }

    private static TaskDef jsonViewTask() {
        return task("obj-jackson-json-view",
            "ObjectMapper: @JsonView",
            "hard",
            "String publicJson(String name, String secret)",
            "publicJson",
            List.of("String", "String"),
            "Сериализуйте User с полями name (view Public) и secret (view Internal) только для "
                + "представления Public: в JSON должен попасть только name.",
            """
                import com.fasterxml.jackson.annotation.JsonView;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class Views {
                        public interface Public {
                        }

                        public interface Internal extends Public {
                        }
                    }

                    public static class User {
                        public String name;
                        public String secret;

                        public User(String name, String secret) {
                            this.name = name;
                            this.secret = secret;
                        }
                    }

                    public static String publicJson(String name, String secret) {
                        // ваш код
                        return "{}";
                    }
                }
                """,
            """
                import com.fasterxml.jackson.annotation.JsonView;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class Views {
                        public interface Public {
                        }

                        public interface Internal extends Public {
                        }
                    }

                    public static class User {
                        @JsonView(Views.Public.class)
                        public String name;
                        @JsonView(Views.Internal.class)
                        public String secret;

                        public User(String name, String secret) {
                            this.name = name;
                            this.secret = secret;
                        }
                    }

                    public static String publicJson(String name, String secret) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = new User(name, secret);
                            return mapper.writerWithView(Views.Public.class).writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """,
            List.of(
                test("обычный пользователь", "{\"name\":\"Anna\"}", "\"Anna\"", "\"top-secret\""),
                test("другой секрет", "{\"name\":\"Ivan\"}", "\"Ivan\"", "\"12345\""),
                test("пустое имя", "{\"name\":\"\"}", "\"\"", "\"secret\""),
                test("пустой секрет", "{\"name\":\"Olga\"}", "\"Olga\"", "\"\"")));
    }
}
