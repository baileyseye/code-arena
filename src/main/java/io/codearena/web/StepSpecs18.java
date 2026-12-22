package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs18 {

    private StepSpecs18() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("obj-jackson-javatime", List.of(
            new StepSpec("Подключить JavaTimeModule",
                "Создайте Event с LocalDate и сериализуйте его с JavaTimeModule, пока без отключения "
                    + "WRITE_DATES_AS_TIMESTAMPS.", """
                public static String toJson(String date) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        mapper.registerModule(new JavaTimeModule());
                        Event event = new Event(LocalDate.parse(date));
                        return mapper.writeValueAsString(event);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Отключить запись дат массивами",
                "Отключите WRITE_DATES_AS_TIMESTAMPS и верните JSON с ISO-строкой даты.", """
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
                """)));

        specs.put("obj-jackson-ignore-rename", List.of(
            new StepSpec("Создать ObjectMapper и User",
                "Создайте ObjectMapper и User с переданными login и password; пока верните \"{}\" — "
                    + "аннотации уже в заголовке класса.", """
                public static String toJson(String login, String password) {
                    ObjectMapper mapper = new ObjectMapper();
                    User user = new User(login, password);
                    return "{}";
                }
                """),
            new StepSpec("Сериализовать User",
                "Сериализуйте User через writeValueAsString и верните получившийся JSON.", """
                public static String toJson(String login, String password) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = new User(login, password);
                        return mapper.writeValueAsString(user);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-include-non-null", List.of(
            new StepSpec("Создать ObjectMapper и User",
                "Создайте ObjectMapper и User с переданными name и city; пока верните \"{}\".", """
                public static String toJson(String name, String city) {
                    ObjectMapper mapper = new ObjectMapper();
                    User user = new User(name, city);
                    return "{}";
                }
                """),
            new StepSpec("Сериализовать без null-полей",
                "Сериализуйте User с @JsonInclude(NON_NULL) и верните JSON без null-полей.", """
                public static String toJson(String name, String city) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = new User(name, city);
                        return mapper.writeValueAsString(user);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-ignore-unknown", List.of(
            new StepSpec("Создать ObjectMapper",
                "Создайте ObjectMapper; пока верните пустую строку — чтение добавим на следующем шаге.", """
                public static String readName(String json) {
                    ObjectMapper mapper = new ObjectMapper();
                    return "";
                }
                """),
            new StepSpec("Прочитать User и вернуть name",
                "Прочитайте JSON в User через readValue и верните поле name.", """
                public static String readName(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return user.name;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-creator", List.of(
            new StepSpec("Подготовить ObjectMapper",
                "Создайте ObjectMapper; пока верните пустую строку — десериализация появится дальше.", """
                public static String readUser(String json) {
                    ObjectMapper mapper = new ObjectMapper();
                    return "";
                }
                """),
            new StepSpec("Прочитать неизменяемый User",
                "Прочитайте JSON в неизменяемый User через readValue и верните name:age.", """
                public static String readUser(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return user.getName() + ":" + user.getAge();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-convert-value", List.of(
            new StepSpec("Собрать Map",
                "Соберите LinkedHashMap с ключами name и age; пока верните строку name:age из аргументов.", """
                public static String fromMap(String name, int age) {
                    Map<String, Object> values = new LinkedHashMap<>();
                    values.put("name", name);
                    values.put("age", age);
                    return name + ":" + age;
                }
                """),
            new StepSpec("Преобразовать Map в User",
                "Преобразуйте Map в User через ObjectMapper.convertValue и верните name:age из объекта.", """
                public static String fromMap(String name, int age) {
                    Map<String, Object> values = new LinkedHashMap<>();
                    values.put("name", name);
                    values.put("age", age);
                    ObjectMapper mapper = new ObjectMapper();
                    User user = mapper.convertValue(values, User.class);
                    return user.name + ":" + user.age;
                }
                """)));

        specs.put("obj-jackson-object-node", List.of(
            new StepSpec("Создать ObjectNode с name",
                "Создайте ObjectMapper и ObjectNode, положите name и верните JSON с одним полем.", """
                public static String buildJson(String name, int[] scores) {
                    ObjectMapper mapper = new ObjectMapper();
                    ObjectNode root = mapper.createObjectNode();
                    root.put("name", name);
                    return root.toString();
                }
                """),
            new StepSpec("Добавить массив scores",
                "Добавьте ArrayNode scores и верните собранный JSON.", """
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
                """)));

        specs.put("obj-jackson-nested-node", List.of(
            new StepSpec("Разобрать JSON в дерево",
                "Разберите JSON в JsonNode через readTree; пока верните пустую строку.", """
                public static String readNested(String json, String first, String second) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        JsonNode root = mapper.readTree(json);
                        return "";
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Пройти по вложенным полям через path",
                "Достаньте вложенное поле через path(first).path(second) и верните его строкой или пустой строкой.", """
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
                """)));

        specs.put("obj-jackson-write-only", List.of(
            new StepSpec("Прочитать User",
                "Прочитайте JSON в User через readValue и верните login.", """
                public static String roundTrip(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return user.login;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Сериализовать User обратно",
                "Сериализуйте User обратно через writeValueAsString; пароль не должен попасть в JSON.", """
                public static String roundTrip(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return mapper.writeValueAsString(user);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-date-format", List.of(
            new StepSpec("Создать Event",
                "Создайте Event из LocalDateTime; пока верните \"{}\".", """
                public static String toJson(String dateTime) {
                    Event event = new Event(LocalDateTime.parse(dateTime));
                    return "{}";
                }
                """),
            new StepSpec("Сериализовать с @JsonFormat",
                "Сериализуйте Event с JavaTimeModule и @JsonFormat, верните JSON с датой по шаблону.", """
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
                """)));

        specs.put("obj-jackson-alias", List.of(
            new StepSpec("Создать ObjectMapper",
                "Создайте ObjectMapper; пока верните пустую строку.", """
                public static String readName(String json) {
                    ObjectMapper mapper = new ObjectMapper();
                    return "";
                }
                """),
            new StepSpec("Прочитать User и вернуть name",
                "Прочитайте JSON в User с @JsonAlias и верните поле name.", """
                public static String readName(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return user.name;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-json-mapper-builder", List.of(
            new StepSpec("Собрать JsonMapper",
                "Соберите ObjectMapper через JsonMapper.builder() с отключённым FAIL_ON_UNKNOWN_PROPERTIES; "
                    + "пока верните пустую строку.", """
                public static String readName(String json) {
                    ObjectMapper mapper = JsonMapper.builder()
                        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                        .build();
                    return "";
                }
                """),
            new StepSpec("Прочитать User и вернуть name",
                "Прочитайте JSON в User и верните name.", """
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
                """)));

        specs.put("obj-jackson-value-to-tree", List.of(
            new StepSpec("Преобразовать User в JsonNode",
                "Преобразуйте User в JsonNode через valueToTree и верните node.toString().", """
                public static String roundTrip(String name, int age) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = new User(name, age);
                        JsonNode node = mapper.valueToTree(user);
                        return node.toString();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Изменить age и вернуть User",
                "Увеличьте age в узле на 1, верните User через treeToValue и отдайте name:age.", """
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
                """)));

        specs.put("obj-jackson-update-value", List.of(
            new StepSpec("Прочитать исходный User",
                "Прочитайте User из json и верните исходные поля name:age:city без применения патча.", """
                public static String patchUser(String json, String patchJson) {
                    try {
                        ObjectMapper mapper = new ObjectMapper()
                            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                        User user = mapper.readValue(json, User.class);
                        return user.name + ":" + user.age + ":" + user.city;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Применить патч",
                "Примените патч через ObjectMapper.updateValue и верните обновлённые поля name:age:city.", """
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
                """)));

        specs.put("obj-jackson-any-setter", List.of(
            new StepSpec("Прочитать User с лишними полями",
                "Прочитайте JSON в User через readValue и верните поле name.", """
                public static String roundTrip(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return user.name;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """),
            new StepSpec("Сериализовать User с @JsonAnyGetter",
                "Сериализуйте User обратно через writeValueAsString с @JsonAnyGetter и верните JSON.", """
                public static String roundTrip(String json) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = mapper.readValue(json, User.class);
                        return mapper.writeValueAsString(user);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));

        specs.put("obj-jackson-optional", List.of(
            new StepSpec("Создать User с Optional",
                "Создайте User с Optional.ofNullable(city); пока верните \"{}\".", """
                public static String toJson(String name, String city) {
                    User user = new User(name, Optional.ofNullable(city));
                    return "{}";
                }
                """),
            new StepSpec("Зарегистрировать Jdk8Module",
                "Зарегистрируйте Jdk8Module и сериализуйте User в JSON.", """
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
                """)));

        specs.put("obj-jackson-json-view", List.of(
            new StepSpec("Создать ObjectMapper и User",
                "Создайте ObjectMapper и User; пока верните \"{}\".", """
                public static String publicJson(String name, String secret) {
                    ObjectMapper mapper = new ObjectMapper();
                    User user = new User(name, secret);
                    return "{}";
                }
                """),
            new StepSpec("Сериализовать с представлением Public",
                "Сериализуйте User через writerWithView(Views.Public.class) и верните JSON.", """
                public static String publicJson(String name, String secret) {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        User user = new User(name, secret);
                        return mapper.writerWithView(Views.Public.class).writeValueAsString(user);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                """)));
    }
}
