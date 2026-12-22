package io.codearena.web;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * Строит пошаговые практики для Java-задач: у каждого шага гайда своя мини-задача
 * с тем же классом и сигнатурой, что у основной задачи, и стартовым кодом предыдущего шага.
 */
final class StepPracticeTasks {

    private static final String STEP_MARKER = "--step-";
    private static final Pattern SENTENCE_SPLIT = Pattern.compile("(?<=[.!?])\\s+");

    private StepPracticeTasks() {
    }

    static String idFor(String taskId, int stepIndex) {
        return taskId + STEP_MARKER + (stepIndex + 1);
    }

    static boolean isStepPracticeId(String taskId) {
        return taskId != null && taskId.contains(STEP_MARKER);
    }

    static boolean supports(TaskDef task) {
        return task != null
            && "java".equalsIgnoreCase(task.getLanguage())
            && task.getSteps() != null
            && !task.getSteps().isEmpty();
    }

    static List<String> practiceIdsFor(TaskDef task) {
        if (!supports(task)) {
            return List.of();
        }
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < task.getSteps().size(); i++) {
            ids.add(idFor(task.getId(), i));
        }
        return ids;
    }

    static List<TaskDef> build(Map<String, TaskDef> mainById) {
        List<TaskDef> result = new ArrayList<>();
        for (Map.Entry<String, List<StepSpec>> entry : StepSpecStore.all().entrySet()) {
            TaskDef parent = mainById.get(entry.getKey());
            if (parent == null || !supports(parent)) {
                continue;
            }
            List<String> steps = parent.getSteps();
            List<StepSpec> specs = entry.getValue();
            if (specs == null || specs.size() != steps.size()) {
                continue;
            }
            String previousSolution = null;
            for (int i = 0; i < specs.size(); i++) {
                StepSpec spec = specs.get(i);
                String solution = wrapSolution(parent, spec.body());
                String starter = i == 0 ? parent.getStarterCode() : previousSolution;
                String practiceId = idFor(parent.getId(), i);
                List<String> expected = StepPracticeExpected.forStep(parent.getId(), i);
                List<TestCase> tests = buildTests(parent, expected);
                result.add(TaskDef.builder()
                    .id(practiceId)
                    .title(spec.title())
                    .category("Практика")
                    .difficulty("easy")
                    .description(buildDescription(parent, steps.get(i), spec, i, steps.size(), tests))
                    .signature(parent.getSignature())
                    .methodName(parent.getMethodName())
                    .paramTypes(parent.getParamTypes())
                    .className(parent.getClassName())
                    .language("java")
                    .starterCode(starter)
                    .solution(solution)
                    .tests(tests)
                    .build());
                previousSolution = solution;
            }
        }
        return result;
    }

    static String wrapSolution(TaskDef parent, String body) {
        String parentSolution = parent.getSolution();
        String marker = "public static " + parent.getSignature();
        int index = parentSolution.indexOf(marker);
        if (index < 0) {
            throw new IllegalStateException("Не найден метод " + marker + " в решении " + parent.getId());
        }
        String header = parentSolution.substring(0, index).replaceFirst("\\s+$", "");
        String normalizedBody = body.stripIndent().stripTrailing().indent(4);
        return header + "\n" + normalizedBody + "\n}\n";
    }

    private static List<TestCase> buildTests(TaskDef parent, List<String> expected) {
        List<TestCase> tests = new ArrayList<>();
        List<TestCase> parentTests = parent.getTests();
        for (int i = 0; i < parentTests.size(); i++) {
            TestCase source = parentTests.get(i);
            String actual = i < expected.size() ? expected.get(i) : "";
            tests.add(TestCase.builder()
                .name(source.getName())
                .args(source.getArgs())
                .expected(actual)
                .build());
        }
        return tests;
    }

    private static String buildDescription(TaskDef parent, String stepText, StepSpec spec,
                                           int index, int total, List<TestCase> tests) {
        String step = stepText.strip();
        String details = uniqueSpecSentences(step, spec.description());
        StringBuilder sb = new StringBuilder();
        sb.append("Шаг ").append(index + 1).append(" из ").append(total)
            .append(" к задаче «").append(parent.getTitle()).append("».\n\n")
            .append(step);
        if (!details.isEmpty()) {
            sb.append("\n\n").append(details);
        }
        sb.append("\n\n")
            .append("Класс и сигнатура те же, что у большой задачи: `").append(parent.getSignature()).append("`. ")
            .append("В редактор уже подставлен код предыдущего шага");
        if (index > 0) {
            sb.append(" (ваш решённый вариант или эталон шага ").append(index).append(")");
        }
        sb.append(". На этом шаге метод должен проходить тесты именно текущего этапа.");
        if (parent.getSignature() != null && parent.getSignature().contains("Optional")
            && !spec.description().contains("отображается как")) {
            sb.append(" Пустой `Optional` в примерах отображается как `null`.");
        }
        if (!tests.isEmpty()) {
            sb.append("\n\nПримеры для этого шага:");
            int limit = Math.min(tests.size(), 4);
            for (int i = 0; i < limit; i++) {
                TestCase test = tests.get(i);
                sb.append("\n- ").append(TaskBriefs.formatArgs(parent, test.getArgs()))
                    .append(" → ").append(test.getExpected());
            }
        }
        return sb.toString();
    }

    /**
     * Убирает из описания шага предложения, которые повторяют текст шага из гайда.
     * Так в практике не остаётся двух абзацев об одном и том же, но сохраняются
     * детали этапа вроде требования вернуть заглушку.
     */
    private static String uniqueSpecSentences(String stepText, String specDescription) {
        if (specDescription == null || specDescription.isBlank()) {
            return "";
        }
        List<String> existing = new ArrayList<>(sentences(stepText));
        List<String> kept = new ArrayList<>();
        for (String sentence : sentences(specDescription)) {
            if (!isDuplicateSentence(sentence, existing)) {
                kept.add(sentence);
                existing.add(sentence);
            }
        }
        return String.join(" ", kept);
    }

    private static List<String> sentences(String text) {
        List<String> result = new ArrayList<>();
        if (text == null) {
            return result;
        }
        for (String part : SENTENCE_SPLIT.split(text.trim())) {
            String sentence = part.trim();
            if (!sentence.isEmpty()) {
                result.add(sentence);
            }
        }
        return result;
    }

    private static boolean isDuplicateSentence(String sentence, List<String> existing) {
        Set<String> tokens = tokens(sentence);
        for (String other : existing) {
            Set<String> otherTokens = tokens(other);
            Set<String> intersection = new HashSet<>(tokens);
            intersection.retainAll(otherTokens);
            if (intersection.size() < 2) {
                continue;
            }
            int minSize = Math.min(tokens.size(), otherTokens.size());
            int unionSize = tokens.size() + otherTokens.size() - intersection.size();
            double containment = (double) intersection.size() / minSize;
            double jaccard = (double) intersection.size() / unionSize;
            if (containment >= 0.45 || jaccard >= 0.25) {
                return true;
            }
        }
        return false;
    }

    private static Set<String> tokens(String text) {
        Set<String> result = new HashSet<>();
        String normalized = text.toLowerCase(Locale.ROOT).replace('ё', 'е');
        for (String word : normalized.split("[^a-zа-я0-9]+")) {
            if (!word.isEmpty()) {
                result.add(word.length() <= 4 ? word : word.substring(0, 4));
            }
        }
        return result;
    }
}
