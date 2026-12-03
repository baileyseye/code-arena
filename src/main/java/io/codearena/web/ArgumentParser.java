package io.codearena.web;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Разбирает строковые аргументы тест-кейсов в Java-объекты по декларированным типам.
 *
 * <p>Поддерживаемые типы: примитивы и их обёртки, String, int[]/long[]/double[]/String[],
 * List&lt;Integer&gt;/List&lt;String&gt;/List&lt;Double&gt;/List&lt;List&lt;...&gt;&gt;,
 * а также TreeNode (level-order список вида {@code [10, 8, 4, null, 6]})
 * и вложенные классы-сущности пользователя в JSON-подобной записи
 * ({@code [{name: 'Anna', age: 30}]}).
 */
final class ArgumentParser {

    private static final ObjectMapper JSON = new ObjectMapper()
        .configure(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES, true)
        .configure(JsonParser.Feature.ALLOW_SINGLE_QUOTES, true)
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private ArgumentParser() {
    }

    static Object parse(String arg, String type, Class<?> userClass) throws Exception {
        String value = arg == null ? "" : arg.trim();

        return switch (type) {
            case "int", "Integer", "java.lang.Integer" -> "null".equals(value) ? 0 : Integer.parseInt(value);
            case "long", "Long", "java.lang.Long" -> "null".equals(value) ? 0L : Long.parseLong(value);
            case "double", "Double", "java.lang.Double" -> "null".equals(value) ? 0d : Double.parseDouble(value);
            case "float", "Float", "java.lang.Float" -> "null".equals(value) ? 0f : Float.parseFloat(value);
            case "boolean", "Boolean", "java.lang.Boolean" -> Boolean.parseBoolean(value);
            case "String", "java.lang.String" -> "null".equals(value) ? null : unquote(value);
            case "int[]" -> toIntArray(parseListTokens(value));
            case "long[]" -> toLongArray(parseListTokens(value));
            case "double[]" -> toDoubleArray(parseListTokens(value));
            case "String[]" -> toStringArray(parseListTokens(value));
            default -> {
                if ("TreeNode".equals(type) || type.endsWith(".TreeNode")) {
                    yield buildTree(value, userClass);
                }
                if (type.startsWith("List<")) {
                    String inner = type.substring(5, type.length() - 1).trim();
                    yield parseTypedList(value, inner, userClass);
                }
                if ("null".equals(value)) {
                    yield null;
                }
                Class<?> entityClass = findNestedClass(type, userClass);
                if (entityClass != null) {
                    yield JSON.readValue(value, entityClass);
                }
                throw new IllegalArgumentException("Неподдерживаемый тип параметра: " + type);
            }
        };
    }

    private static List<Object> parseTypedList(String value, String innerType, Class<?> userClass) throws Exception {
        List<String> tokens = parseListTokens(value);
        List<Object> result = new ArrayList<>(tokens.size());
        for (String token : tokens) {
            result.add(parse(token, innerType, userClass));
        }
        return result;
    }

    /**
     * Разбирает {@code [a, b, [c, d]]} на токены верхнего уровня с учётом вложенности и кавычек.
     */
    static List<String> parseListTokens(String value) {
        String trimmed = value.trim();
        if (trimmed.isEmpty() || "null".equals(trimmed)) {
            return List.of();
        }
        if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
            trimmed = trimmed.substring(1, trimmed.length() - 1).trim();
        }
        if (trimmed.isEmpty()) {
            return List.of();
        }
        return splitTopLevel(trimmed);
    }

    private static List<String> splitTopLevel(String content) {
        List<String> parts = new ArrayList<>();
        int depth = 0;
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);
            if ((c == '"' || c == '\'') && (i == 0 || content.charAt(i - 1) != '\\')) {
                inQuotes = !inQuotes;
            }
            if (!inQuotes) {
                if (c == '[' || c == '{') {
                    depth++;
                } else if (c == ']' || c == '}') {
                    depth--;
                } else if (c == ',' && depth == 0) {
                    parts.add(current.toString().trim());
                    current.setLength(0);
                    continue;
                }
            }
            current.append(c);
        }
        if (!current.isEmpty()) {
            parts.add(current.toString().trim());
        }
        return parts;
    }

    private static int[] toIntArray(List<String> tokens) {
        int[] array = new int[tokens.size()];
        for (int i = 0; i < tokens.size(); i++) {
            array[i] = Integer.parseInt(tokens.get(i));
        }
        return array;
    }

    private static long[] toLongArray(List<String> tokens) {
        long[] array = new long[tokens.size()];
        for (int i = 0; i < tokens.size(); i++) {
            array[i] = Long.parseLong(tokens.get(i));
        }
        return array;
    }

    private static double[] toDoubleArray(List<String> tokens) {
        double[] array = new double[tokens.size()];
        for (int i = 0; i < tokens.size(); i++) {
            array[i] = Double.parseDouble(tokens.get(i));
        }
        return array;
    }

    private static String[] toStringArray(List<String> tokens) {
        String[] array = new String[tokens.size()];
        for (int i = 0; i < tokens.size(); i++) {
            array[i] = unquote(tokens.get(i));
        }
        return array;
    }

    /**
     * Собирает бинарное дерево из level-order представления. Класс узла ищется как
     * вложенный {@code TreeNode} пользовательского класса; поддерживаются поля val/value/data
     * и left/right.
     */
    private static Object buildTree(String value, Class<?> userClass) throws Exception {
        String trimmed = value.trim();
        if (trimmed.isEmpty() || "null".equals(trimmed)) {
            return null;
        }

        Class<?> nodeClass = findNestedNodeClass(userClass);
        if (nodeClass == null) {
            throw new IllegalArgumentException(
                "В классе " + userClass.getSimpleName() + " не найден вложенный класс TreeNode");
        }

        Constructor<?> constructor = nodeClass.getDeclaredConstructor(int.class);
        constructor.setAccessible(true);
        Field valField = findField(nodeClass, "val", "value", "data");
        Field leftField = findField(nodeClass, "left", "lChild", "leftChild");
        Field rightField = findField(nodeClass, "right", "rChild", "rightChild");
        valField.setAccessible(true);
        leftField.setAccessible(true);
        rightField.setAccessible(true);

        List<String> tokens = parseListTokens(trimmed);
        if (tokens.isEmpty() || "null".equals(tokens.get(0))) {
            return null;
        }

        Object root = constructor.newInstance(Integer.parseInt(tokens.get(0)));
        Deque<Object> queue = new ArrayDeque<>();
        queue.add(root);
        int index = 1;

        while (!queue.isEmpty() && index < tokens.size()) {
            Object parent = queue.poll();

            if (index < tokens.size()) {
                String token = tokens.get(index++);
                if (!"null".equals(token)) {
                    Object child = constructor.newInstance(Integer.parseInt(token));
                    leftField.set(parent, child);
                    queue.add(child);
                }
            }
            if (index < tokens.size()) {
                String token = tokens.get(index++);
                if (!"null".equals(token)) {
                    Object child = constructor.newInstance(Integer.parseInt(token));
                    rightField.set(parent, child);
                    queue.add(child);
                }
            }
        }
        return root;
    }

    private static Class<?> findNestedNodeClass(Class<?> userClass) {
        for (Class<?> nested : userClass.getDeclaredClasses()) {
            String name = nested.getSimpleName();
            if (name.equals("TreeNode") || name.equals("Node")) {
                return nested;
            }
        }
        return null;
    }

    private static Class<?> findNestedClass(String type, Class<?> userClass) {
        String simpleName = type;
        int dot = simpleName.lastIndexOf('.');
        if (dot >= 0) {
            simpleName = simpleName.substring(dot + 1);
        }
        for (Class<?> nested : userClass.getDeclaredClasses()) {
            if (nested.getSimpleName().equals(simpleName)) {
                return nested;
            }
        }
        return null;
    }

    private static Field findField(Class<?> clazz, String... candidates) {
        for (String candidate : candidates) {
            try {
                return clazz.getDeclaredField(candidate);
            } catch (NoSuchFieldException ignored) {
                // пробуем следующее имя
            }
        }
        throw new IllegalArgumentException("Не найдено поле среди: " + String.join(", ", candidates));
    }

    private static String unquote(String value) {
        String trimmed = value.trim();
        if (trimmed.length() >= 2
            && ((trimmed.startsWith("\"") && trimmed.endsWith("\""))
                || (trimmed.startsWith("'") && trimmed.endsWith("'")))) {
            return trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }
}