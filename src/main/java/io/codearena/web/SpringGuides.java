package io.codearena.web;

/** Гайды к Spring-задачам. Проверка структурная, практик нет. */
final class SpringGuides {

    private SpringGuides() {
    }

    static void register() {
        for (SpringTasks.SpringSpec spec : SpringTasks.specs()) {
            TaskGuides.add(spec.id(), spec.technique(), "компиляция + reflection",
                spec.description(),
                "Создайте вложенный класс с нужным именем.",
                "Добавьте " + spec.technique() + " и необходимые поля или методы.",
                "Скомпилируйте решение — структура проверится через reflection.");
        }
    }
}
