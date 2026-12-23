package io.codearena.web.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Внутреннее описание задачи: условие, шаблон кода, эталонное решение и тест-кейсы.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDef {

    private String id;
    private String title;
    private String category;
    /** Тематический блок внутри категории (например, Spring Core, Spring Web). */
    private String block;
    private String difficulty;
    private String description;

    /** Узнаваемый шаблон решения: «два указателя», «BFS», «hash map» и т.п. */
    private String technique;

    /** Оценка сложности решения по времени и памяти для обучения. */
    private String complexity;

    /** Объяснение общего принципа, который переносится на похожие задачи. */
    private String explanation;

    /** Направление для первого уровня подсказки: куда смотреть, не раскрывая паттерн. */
    private String direction;

    /** Альтернативный подход, который показывается вместе с эталонным решением. */
    private String alternative;

    /** План решения из 1–10 последовательных микро-задач. */
    private List<String> steps;

    /**
     * ID практических задач из реестра практик — по одному на каждый шаг плана.
     * Одна и та же практика может переиспользоваться разными задачами.
     */
    private List<String> practiceIds;

    /** Имя статического метода, который нужно реализовать пользователю. */
    private String methodName;

    /** Типы параметров метода в том же порядке, что и аргументы в {@link TestCase#getArgs()}. */
    private List<String> paramTypes;

    /** Сигнатура для отображения в UI. */
    private String signature;

    /** Класс, который компилируется и из которого вызываются методы. */
    @Builder.Default
    private String className = "Solution";

    /** Язык задачи: java или sql. */
    @Builder.Default
    private String language = "java";

    /** SQL-скрипт создания схемы и тестовых данных для SQL-задач. */
    private String setupSql;

    /** Нужно ли для SQL-задачи сравнивать строки результата с учётом порядка. */
    private boolean orderMatters;

    /** Проверки структуры для Spring-задач: аннотации, поля, методы. */
    private List<String> springChecks;

    /** Теория «зачем это нужно» для Spring-задач. */
    private String theory;

    /** Java-исходник поведенческого теста для Spring-задач. */
    private String springTest;

    /** Стартовый код в редакторе. */
    private String starterCode;

    /** Эталонное решение — используется сервисом самопроверки реестра. */
    private String solution;

    private List<TestCase> tests;

    /**
     * Один тест-кейс. Аргументы хранятся как строки в компактном формате и приводятся
     * к типам параметров методом {@code ArgumentParser}.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TestCase {
        private String name;
        private List<String> args;
        private String expected;

        /** Отдельный набор данных для SQL-теста; null — использовать setupSql задачи. */
        private String setupSql;
    }
}