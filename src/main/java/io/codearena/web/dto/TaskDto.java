package io.codearena.web.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {
    private String id;
    private String title;
    private String category;
    /** Тематический блок внутри категории. */
    private String block;
    private String difficulty;
    private String description;
    private String signature;
    private int testsCount;
    private String starterCode;
    private String className;
    private String language;
    private String setupSql;
    private String theory;

    /** Узнаваемый шаблон решения для блока «Как решать». */
    private String technique;

    /** Оценка сложности решения. */
    private String complexity;

    /** Общий принцип решения, применимый к похожим задачам. */
    private String explanation;

    /** Первый уровень подсказки: направление без раскрытия паттерна. */
    private String direction;

    /** Пошаговый план решения из 1–10 микро-задач. */
    private List<String> steps;

    /** Ссылки на практические задачи для шагов плана. */
    private List<PracticeLink> practices;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PracticeLink {
        private int step;
        private String taskId;
        private String title;
        private String difficulty;
    }

    /** Первые тест-кейсы для отображения примеров в интерфейсе. */
    private List<TestSample> samples;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TestSample {
        private String input;
        private String expected;
    }
}