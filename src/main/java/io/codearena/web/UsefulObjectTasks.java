package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * Задачи про полезные объекты стандартной библиотеки и популярных библиотек:
 * на старте — две задачи про Jackson ObjectMapper.
 */
final class UsefulObjectTasks {

    static final String CATEGORY = "Полезные объекты";

    private UsefulObjectTasks() {
    }

    static List<TaskDef> tasks() {
        List<TaskDef> tasks = new ArrayList<>();
        tasks.add(toJsonTask());
        tasks.add(readFieldTask());
        tasks.addAll(UsefulObjectJacksonTasks.tasks());
        tasks.addAll(UsefulObjectSpringTasks.tasks());
        tasks.addAll(UsefulObjectCoreTasks.tasks());
        tasks.addAll(UsefulObjectCollectionTasks.tasks());
        tasks.addAll(UsefulObjectHashMapTasks.tasks());
        tasks.addAll(UsefulObjectConcurrencyTasks.tasks());
        return tasks;
    }

    static TaskDef task(String id, String title, String difficulty, String signature, String methodName,
                        List<String> paramTypes, String description, String starterCode, String solution,
                        List<TestCase> tests) {
        return TaskDef.builder()
            .id(id)
            .title(title)
            .category(CATEGORY)
            .difficulty(difficulty)
            .signature(signature)
            .methodName(methodName)
            .paramTypes(paramTypes)
            .description(description)
            .starterCode(starterCode)
            .solution(solution)
            .tests(tests)
            .build();
    }

    private static TaskDef toJsonTask() {
        return TaskDef.builder()
            .id("obj-objectmapper-to-json")
            .title("ObjectMapper: сериализация в JSON")
            .category(CATEGORY)
            .difficulty("easy")
            .signature("String toJson(String name, int age)")
            .methodName("toJson")
            .paramTypes(List.of("String", "int"))
            .description("Сериализуйте объект User с полями name и age в JSON-строку через ObjectMapper. "
                + "Ключи должны идти в порядке name, age. Входные значения корректны.")
            .starterCode("""
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;

                        public User(String name, int age) {
                            this.name = name;
                            this.age = age;
                        }
                    }

                    public static String toJson(String name, int age) {
                        // ваш код
                        return "{}";
                    }
                }
                """)
            .solution("""
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static class User {
                        public String name;
                        public int age;

                        public User(String name, int age) {
                            this.name = name;
                            this.age = age;
                        }
                    }

                    public static String toJson(String name, int age) {
                        try {
                            ObjectMapper mapper = new ObjectMapper();
                            User user = new User(name, age);
                            return mapper.writeValueAsString(user);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                """)
            .tests(List.of(
                test("обычный объект", "{\"name\":\"Anna\",\"age\":30}", "\"Anna\"", "30"),
                test("нулевой возраст", "{\"name\":\"Ivan\",\"age\":0}", "\"Ivan\"", "0"),
                test("пустое имя", "{\"name\":\"\",\"age\":18}", "\"\"", "18"),
                test("отрицательный возраст", "{\"name\":\"Oleg\",\"age\":-5}", "\"Oleg\"", "-5")))
            .build();
    }

    private static TaskDef readFieldTask() {
        return TaskDef.builder()
            .id("obj-objectmapper-read-field")
            .title("ObjectMapper: чтение поля JSON")
            .category(CATEGORY)
            .difficulty("easy")
            .signature("String readField(String json, String field)")
            .methodName("readField")
            .paramTypes(List.of("String", "String"))
            .description("Достаньте значение поля из JSON-объекта через ObjectMapper. Верните значение строкой: "
                + "числа и boolean приводятся к строке, отсутствующее поле или null дают пустую строку. "
                + "Вход — корректный JSON-объект.")
            .starterCode("""
                import com.fasterxml.jackson.databind.JsonNode;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
                    public static String readField(String json, String field) {
                        // ваш код
                        return "";
                    }
                }
                """)
            .solution("""
                import com.fasterxml.jackson.databind.JsonNode;
                import com.fasterxml.jackson.databind.ObjectMapper;

                public class Solution {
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
                }
                """)
            .tests(List.of(
                test("строковое поле", "Anna", "{\"name\":\"Anna\",\"age\":30}", "\"name\""),
                test("числовое поле", "30", "{\"name\":\"Anna\",\"age\":30}", "\"age\""),
                test("boolean-поле", "true", "{\"active\":true,\"name\":\"Ivan\"}", "\"active\""),
                test("отсутствующее поле", "", "{\"name\":\"Anna\"}", "\"city\""),
                test("поле со значением null", "", "{\"name\":\"Anna\",\"city\":null}", "\"city\"")))
            .build();
    }

    static TestCase test(String name, String expected, String... args) {
        return TestCase.builder()
            .name(name)
            .args(List.of(args))
            .expected(expected)
            .build();
    }
}
