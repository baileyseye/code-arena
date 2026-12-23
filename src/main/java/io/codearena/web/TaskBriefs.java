package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import io.codearena.web.dto.TaskDef;

/**
 * Собирает условие задачи в едином формате технического задания:
 * что дано, что вернуть, ограничения и как читать примеры.
 */
final class TaskBriefs {

    private static final Pattern TABLE_PATTERN = Pattern.compile(
        "CREATE\\s+TABLE\\s+(?:IF\\s+NOT\\s+EXISTS\\s+)?(\\w+)", Pattern.CASE_INSENSITIVE);

    private TaskBriefs() {
    }

    static void enrich(TaskDef task) {
        if (task == null) {
            return;
        }
        String language = task.getLanguage() == null ? "java" : task.getLanguage().toLowerCase(Locale.ROOT);
        switch (language) {
            case "sql" -> enrichSql(task);
            case "spring" -> enrichSpring(task);
            default -> enrichJava(task);
        }
    }

    static String formatArgs(TaskDef task, List<String> args) {
        if (args == null || args.isEmpty()) {
            return "";
        }
        List<String> names = paramNames(task.getSignature());
        if (names.size() != args.size()) {
            return String.join(" | ", args);
        }
        List<String> parts = new ArrayList<>();
        for (int i = 0; i < args.size(); i++) {
            parts.add(names.get(i) + " = " + args.get(i));
        }
        return String.join(", ", parts);
    }

    private static void enrichJava(TaskDef task) {
        String original = cleanDescription(task);
        if (original.contains("**Что дано:**")) {
            return;
        }

        StringBuilder sb = new StringBuilder(original);
        if (!original.isEmpty() && !original.endsWith(".") && !original.endsWith("!") && !original.endsWith("?")) {
            sb.append('.');
        }

        List<Param> params = parseParams(task.getSignature());
        sb.append("\n\n**Что дано:** ");
        if (params.isEmpty()) {
            sb.append("метод без параметров.");
        } else {
            List<String> parts = new ArrayList<>();
            for (Param param : params) {
                parts.add("`" + param.name() + "` — " + describeInput(param.type()));
            }
            sb.append(String.join("; ", parts)).append('.');
        }

        String returnType = returnType(task.getSignature(), task.getMethodName());
        sb.append("\n\n**Что вернуть:** ").append(describeOutput(returnType));
        sb.append("\n\n**Ограничения:** Java 21, один запуск — до 5 с и 256 МБ памяти. Отдельные числовые лимиты "
            + "не заданы; решение должно выдерживать пустой вход, один элемент и другие граничные случаи, "
            + "допустимые сигнатурой.");
        sb.append("\n\n**Примеры:** входы и ожидаемые результаты — в блоке «Примеры» ниже; параметры подписаны "
            + "по именам.");
        task.setDescription(sb.toString());
    }

    private static void enrichSql(TaskDef task) {
        String original = cleanDescription(task);
        if (original.contains("**Что дано:**")) {
            return;
        }

        StringBuilder sb = new StringBuilder(original);
        if (!original.isEmpty() && !original.endsWith(".") && !original.endsWith("!") && !original.endsWith("?")) {
            sb.append('.');
        }

        List<String> tables = tableNames(task.getSetupSql());
        sb.append("\n\n**Что дано:** схема и тестовые строки — в блоке «Схема и данные»; запрос выполняется "
            + "в PostgreSQL 16.");
        if (!tables.isEmpty()) {
            sb.append(" Таблицы: ");
            List<String> quoted = new ArrayList<>();
            for (String table : tables) {
                quoted.add("`" + table + "`");
            }
            sb.append(String.join(", ", quoted)).append('.');
        }

        sb.append("\n\n**Что вернуть:** результат одного запроса с колонками и значениями, которые требует "
            + "условие; лишние колонки и неверные имена недопустимы.");
        sb.append("\n\n**Порядок строк:** ")
            .append(task.isOrderMatters()
                ? "важен — сортировка должна соответствовать условию."
                : "не проверяется, если в условии не требуют конкретный порядок.");
        sb.append("\n\n**Ограничения:** один SELECT-запрос; проверка идёт на 4 разных наборах данных с той же "
            + "схемой, поэтому нельзя опираться на конкретные строки. Учитывайте `NULL` и пустой результат.");
        sb.append("\n\n**Примеры:** ожидаемый результат скрыт до запуска; при ошибке показываются ожидаемые "
            + "и полученные строки.");
        task.setDescription(sb.toString());
    }

    private static void enrichSpring(TaskDef task) {
        String original = cleanDescription(task);
        if (original.contains("**Что дано:**") || original.contains("**Что проверит проверка:**")) {
            return;
        }

        StringBuilder sb = new StringBuilder(original);
        if (!original.isEmpty() && !original.endsWith(".") && !original.endsWith("!") && !original.endsWith("?")) {
            sb.append('.');
        }

        List<String> checks = task.getSpringChecks();
        boolean hasBehaviourTest = task.getSpringTest() != null && !task.getSpringTest().isBlank();
        if (checks != null && !checks.isEmpty()) {
            sb.append("\n\n**Что проверит проверка:**");
            for (String check : checks) {
                if (check != null && (check.contains("|") || check.contains(":"))) {
                    sb.append("\n- ").append(humanizeCheck(check)).append(';');
                } else {
                    sb.append("\n- ").append(check).append(';');
                }
            }
        } else if (hasBehaviourTest) {
            sb.append("\n\n**Что проверит проверка:** поведенческий тест вызовет ваш код и проверит сценарий "
                + "из условия, а не только наличие классов и аннотаций.");
        }
        sb.append("\n\n**Что дано:** стартовый код в редакторе; решение компилируется как класс `Solution` "
            + "с вложенными классами.");
        if (hasBehaviourTest) {
            sb.append("\n\n**Ограничения:** решение компилируется и запускается в отдельной JVM; тест проверяет "
                + "поведение и цепочку вызовов из условия. Не подменяйте зависимости заглушками вручную — "
                + "связывайте слои так, как требует сценарий.");
        } else {
            sb.append("\n\n**Ограничения:** проверяется структура кода через reflection — имена классов, методов, "
                + "полей и аннотации должны совпадать с требованием. Отдельного ввода и примеров запуска нет.");
        }
        task.setDescription(sb.toString());
    }

    private static String cleanDescription(TaskDef task) {
        String description = task.getDescription();
        return description == null ? "" : description.strip();
    }

    private static List<String> tableNames(String setupSql) {
        List<String> result = new ArrayList<>();
        if (setupSql == null || setupSql.isBlank()) {
            return result;
        }
        Matcher matcher = TABLE_PATTERN.matcher(setupSql);
        while (matcher.find()) {
            String name = matcher.group(1);
            if (!result.contains(name)) {
                result.add(name);
            }
        }
        return result;
    }

    private static String humanizeCheck(String check) {
        if (check == null || check.isBlank()) {
            return "";
        }
        String[] parts = check.split("\\|");
        StringBuilder phrase = new StringBuilder();
        for (String part : parts) {
            String trimmed = part.trim();
            int colon = trimmed.indexOf(':');
            String key = colon >= 0 ? trimmed.substring(0, colon) : trimmed;
            String value = colon >= 0 ? trimmed.substring(colon + 1) : "";
            switch (key) {
                case "class" -> appendPart(phrase, "класс `" + value + "`");
                case "method" -> appendPart(phrase, "метод `" + value + "`");
                case "field" -> appendPart(phrase, "поле `" + value + "`");
                case "constructor" -> appendPart(phrase, "конструктор");
                case "annotation" -> phrase.append(" с аннотацией `@").append(value).append("`");
                case "paramAnnotation" -> phrase.append(" с аннотацией `@").append(value).append("` у параметра");
                case "return" -> phrase.append(", возвращает `").append(value).append("`");
                case "type" -> phrase.append(" типа `").append(value).append("`");
                case "paramType" -> phrase.append(", параметр типа `").append(value).append("`");
                case "paramCount" -> phrase.append(", параметров: ").append(value);
                case "implements" -> phrase.append(", реализует `").append(value).append("`");
                case "extends" -> phrase.append(", наследует `").append(value).append("`");
                case "hasMethod" -> appendPart(phrase, "есть метод `" + value + "`");
                default -> appendPart(phrase, trimmed);
            }
        }
        return phrase.toString();
    }

    private static void appendPart(StringBuilder phrase, String part) {
        if (phrase.length() > 0) {
            phrase.append(", ");
        }
        phrase.append(part);
    }

    private static List<Param> parseParams(String signature) {
        List<Param> result = new ArrayList<>();
        if (signature == null) {
            return result;
        }
        int open = signature.indexOf('(');
        int close = signature.lastIndexOf(')');
        if (open < 0 || close <= open) {
            return result;
        }
        String body = signature.substring(open + 1, close).trim();
        if (body.isEmpty()) {
            return result;
        }
        for (String raw : splitParams(body)) {
            String param = raw.trim();
            int space = param.lastIndexOf(' ');
            if (space <= 0) {
                continue;
            }
            String type = param.substring(0, space).trim();
            String name = param.substring(space + 1).trim();
            result.add(new Param(type, name));
        }
        return result;
    }

    private static List<String> paramNames(String signature) {
        List<String> names = new ArrayList<>();
        for (Param param : parseParams(signature)) {
            names.add(param.name());
        }
        return names;
    }

    private static List<String> splitParams(String body) {
        List<String> parts = new ArrayList<>();
        int depth = 0;
        int start = 0;
        for (int i = 0; i < body.length(); i++) {
            char c = body.charAt(i);
            if (c == '<') {
                depth++;
            } else if (c == '>') {
                depth = Math.max(0, depth - 1);
            } else if (c == ',' && depth == 0) {
                parts.add(body.substring(start, i));
                start = i + 1;
            }
        }
        parts.add(body.substring(start));
        return parts;
    }

    private static String returnType(String signature, String methodName) {
        if (signature == null) {
            return "";
        }
        int open = signature.indexOf('(');
        if (open < 0) {
            return signature.trim();
        }
        String before = signature.substring(0, open).trim();
        if (methodName != null && !methodName.isBlank() && before.endsWith(methodName)) {
            return before.substring(0, before.length() - methodName.length()).trim();
        }
        int space = before.lastIndexOf(' ');
        return space > 0 ? before.substring(0, space).trim() : before;
    }

    private static String describeInput(String type) {
        String normalized = type == null ? "" : type.replaceAll("\\s+", " ").trim();
        return switch (normalized) {
            case "int", "Integer" -> "целое число";
            case "long", "Long" -> "длинное целое число";
            case "double", "Double" -> "дробное число";
            case "float", "Float" -> "дробное число";
            case "boolean", "Boolean" -> "логическое значение `true` или `false`";
            case "char", "Character" -> "символ";
            case "String" -> "строка";
            case "int[]" -> "массив целых чисел";
            case "long[]" -> "массив длинных целых чисел";
            case "double[]" -> "массив дробных чисел";
            case "char[]" -> "массив символов";
            case "String[]" -> "массив строк";
            case "int[][]" -> "двумерный массив целых чисел";
            case "char[][]" -> "двумерный массив символов";
            case "TreeNode" -> "корень бинарного дерева; в примерах дерево записывается массивом по уровням, "
                + "где `null` означает отсутствующего ребёнка";
            case "List<Integer>" -> "список целых чисел";
            case "List<Long>" -> "список длинных целых чисел";
            case "List<Double>" -> "список дробных чисел";
            case "List<String>" -> "список строк";
            case "List<List<String>>" -> "список списков строк";
            case "List<List<Integer>>" -> "список списков целых чисел";
            default -> {
                if (normalized.startsWith("List<") && normalized.endsWith(">")) {
                    String inner = normalized.substring(5, normalized.length() - 1).trim();
                    if (!inner.contains("<") && Character.isUpperCase(inner.charAt(0))) {
                        yield "список объектов `" + inner + "` (поля и типы описаны во вложенном классе `"
                            + inner + "` в стартовом коде)";
                    }
                }
                if (normalized.startsWith("Optional<") && normalized.endsWith(">")) {
                    yield "Optional (пустой Optional в примерах показывается как `null`)";
                }
                yield "`" + normalized + "`";
            }
        };
    }

    private static String describeOutput(String type) {
        String normalized = type == null ? "" : type.replaceAll("\\s+", " ").trim();
        return switch (normalized) {
            case "int", "Integer" -> "целое число.";
            case "long", "Long" -> "длинное целое число.";
            case "double", "Double", "float", "Float" -> "дробное число.";
            case "boolean", "Boolean" -> "`true` или `false`.";
            case "String" -> "строка; пустая строка записывается как `\"\"`.";
            case "char" -> "один символ.";
            case "int[]" -> "массив целых чисел; пустой результат — `new int[0]`.";
            case "long[]" -> "массив длинных целых чисел; пустой результат — `new long[0]`.";
            case "double[]" -> "массив дробных чисел.";
            case "String[]" -> "массив строк; пустой результат — `new String[0]`.";
            case "List<Integer>" -> "список целых чисел; пустой результат — `[]`.";
            case "List<String>" -> "список строк; пустой результат — `[]`.";
            case "List<List<String>>" -> "список списков строк; пустой результат — `[]`.";
            case "List<List<Integer>>" -> "список списков целых чисел; пустой результат — `[]`.";
            case "Optional<Integer>" -> "Optional с целым числом; пустой Optional отображается как `null`.";
            case "Optional<String>" -> "Optional со строкой; пустой Optional отображается как `null`.";
            default -> {
                if (normalized.startsWith("List<")) {
                    yield "список; пустой результат — `[]`.";
                }
                if (normalized.startsWith("Optional<")) {
                    yield "Optional; пустой Optional отображается как `null`.";
                }
                yield "значение типа `" + normalized + "`.";
            }
        };
    }

    private record Param(String type, String name) {
    }
}
