package io.codearena.web;

/**
 * Описание одного шага-практики: короткое название для кнопки, условие мини-задачи
 * и эталонный код этапа. Тесты для шага строятся автоматически по тестам основной задачи.
 */
record StepSpec(String title, String description, String body) {
}
