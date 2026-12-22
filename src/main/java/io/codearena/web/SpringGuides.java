package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Гайды к Spring-задачам: подсказки строятся по описанию и проверкам конкретной задачи. */
final class SpringGuides {

    private SpringGuides() {
    }

    static void register() {
        for (SpringTasks.SpringSpec spec : SpringTasks.specs()) {
            TaskGuides.addDetailed(spec.id(),
                direction(spec),
                spec.technique(),
                "компиляция + reflection",
                explanation(spec),
                alternative(spec),
                steps(spec));
        }
    }

    private static String direction(SpringTasks.SpringSpec spec) {
        String technique = lower(spec.technique());
        String description = lower(spec.description());
        String all = technique + " " + description;
        if (spec.test() != null && !spec.test().isBlank()) {
            if (description.contains("сервис") && description.contains("репозитор")) {
                return "Подумайте, как сервис должен получить зависимость от репозитория и какой именно вызов "
                    + "он обязан делегировать. Проверьте, что не создаёте репозиторий вручную через new и "
                    + "возвращаете результат вызова, а не заглушку.";
            }
            return "Проследите путь запроса: Controller → Service → Repository. Подумайте, где внедрить "
                + "зависимость и какой метод должен вызвать каждый слой, чтобы запрос дошёл до репозитория.";
        }
        if (all.contains("транзакц") || all.contains("@transactional")) {
            return "Подумайте, на каком уровне должна открываться транзакция и какие методы должны быть "
                + "публичными, чтобы Spring смог применить к ним транзакционное поведение. Проверьте, "
                + "что откат охватывает всю бизнес-операцию.";
        }
        if (all.contains("repository") || all.contains("jparepository") || all.contains("crudrepository")
            || all.contains("spring data") || all.contains("@query")) {
            return "Вспомните, какие методы уже даёт базовый репозиторий и какую сигнатуру должен иметь "
                + "метод, чтобы Spring Data смог его реализовать. Проверьте типы сущности и ключа, "
                + "а также имена параметров.";
        }
        if (all.contains("валид") || all.contains("valid") || all.contains("constraint") || all.contains("dto")) {
            return "Подумайте, какие ограничения на данные должен выражать этот класс и что должно "
                + "произойти при нарушении. Проверьте, какие поля обязательны, какие границы допустимы "
                + "и где должна срабатывать валидация.";
        }
        if (all.contains("controller") || all.contains("mapping") || all.contains("responseentity")
            || all.contains("pathvariable") || all.contains("requestparam") || all.contains("requestbody")) {
            return "Подумайте, какое HTTP-действие описывает задача и какой ответ ждёт клиент. Посмотрите "
                + "на стартовый код: какой класс и метод уже есть, что нужно добавить и на каком элементе "
                + "должна стоять аннотация.";
        }
        if (all.contains("service") || all.contains("autowired") || all.contains("qualifier")
            || all.contains("primary") || all.contains("bean") || all.contains("lazy")
            || all.contains("configuration") || all.contains("component")) {
            return "Подумайте, кто создаёт объект в контейнере и кто его получает. Вспомните, какой способ "
                + "внедрения зависимости требует Spring и что произойдёт, если подходящих кандидатов "
                + "несколько.";
        }
        if (all.contains("entity") || all.contains("table") || all.contains("column")
            || all.contains("jpa") || all.contains("id") || all.contains("generatedvalue")) {
            return "Подумайте, как таблица и её колонки отображаются на поля класса, где находится "
                + "первичный ключ и какие ограничения JPA нужно указать. Проверьте имена колонок и "
                + "направление связи.";
        }
        if (all.contains("exception") || all.contains("advice")) {
            return "Подумайте, где удобнее перехватить исключение и какой HTTP-ответ должен получить "
                + "клиент. Проверьте, что обработчик видит нужный тип исключения и возвращает понятный "
                + "статус и тело.";
        }
        return "Посмотрите на стартовый код: какие классы уже объявлены и какого минимального изменения "
            + "не хватает, чтобы выполнились требования из блока «Что проверит проверка»?";
    }

    private static String explanation(SpringTasks.SpringSpec spec) {
        if (spec.test() != null && !spec.test().isBlank()) {
            String description = lower(spec.description());
            if (description.contains("сервис") && description.contains("репозитор")) {
                return "Поведенческий тест подменяет репозиторий и проверяет, что сервис действительно вызывает "
                    + "его метод, а не возвращает заглушку. Внедрите зависимость через поле или конструктор и "
                    + "делегируйте вызов в репозиторий — так слой сервиса остаётся независимым от реализации.";
            }
            return "Поведенческий тест вызывает контроллер и проверяет, что запрос реально проходит через сервис "
                + "до репозитория. Свяжите классы через внедрение зависимостей и делегируйте каждый шаг вызову "
                + "следующего слоя — тогда подмена репозитория в тесте увидит обращение.";
        }
        return SpringTasks.theoryFor(spec);
    }

    private static String alternative(SpringTasks.SpringSpec spec) {
        String technique = lower(spec.technique());
        String description = lower(spec.description());
        String all = technique + " " + description;
        if (all.contains("@autowired") && !all.contains("constructor")) {
            return "Вместо внедрения через поле с @Autowired попробуйте внедрение через конструктор: "
                + "зависимости становятся final, а класс проще тестировать без Spring-контекста.";
        }
        if (all.contains("@qualifier")) {
            return "Вместо @Qualifier можно пометить один из бинов @Primary и выбрать его по умолчанию, "
                + "а @Qualifier оставить для точечного выбора в отдельных местах.";
        }
        if (all.contains("@primary")) {
            return "Если кандидатов несколько, нужный можно выбирать через @Qualifier у точки внедрения "
                + "или через @Bean-метод с явным возвращаемым типом.";
        }
        if (all.contains("@bean")) {
            return "Тот же бин можно объявить как @Component или @Service в собственном классе, если у вас "
                + "есть доступ к его исходнику; @Bean оставляют для сторонних классов и сложной настройки.";
        }
        if (all.contains("@responsestatus")) {
            return "Статус можно вернуть явно через ResponseEntity с нужным HttpStatus, если метод должен "
                + "выбирать статус динамически.";
        }
        if (all.contains("@restcontrolleradvice") || all.contains("@controlleradvice")) {
            return "Без глобального advice ошибку можно обрабатывать локально в контроллере через "
                + "@ExceptionHandler, но тогда правило не будет общим для всех контроллеров.";
        }
        if (all.contains("@transactional") || all.contains("транзакц")) {
            return "Транзакцию можно задать на уровне сервиса или только на конкретном методе репозитория: "
                + "выберите границу так, чтобы откатывалась вся бизнес-операция, а не её половина.";
        }
        if (all.contains("pathvariable") || all.contains("requestparam") || all.contains("requestbody")
            || all.contains("requestheader")) {
            return "Сравните, нельзя ли передать те же данные другим способом: query-параметром, частью "
                + "пути или DTO в теле запроса — если это допускает контракт API.";
        }
        return "В эталоне показан минимальный рабочий вариант. Сравните его со своим решением: проверьте, "
            + "что аннотация стоит на нужном элементе, зависимость приходит из контейнера, а все импорты "
            + "подключены.";
    }

    private static String[] steps(SpringTasks.SpringSpec spec) {
        List<String> result = new ArrayList<>();
        result.add("Откройте стартовый код и блок «Что проверит проверка»: найдите требуемые классы, методы, "
            + "поля и аннотации.");
        String description = spec.description() == null ? "Выполните требование задачи." : spec.description().strip();
        if (!description.isEmpty()) {
            result.add("Внесите изменения по условию: " + lowerFirst(description));
        }
        boolean behavioural = spec.test() != null && !spec.test().isBlank();
        result.add(behavioural
            ? "Запустите проверку. Если сценарий не прошёл, проверьте, что зависимости внедрены, а вызовы "
                + "делегируются по цепочке до нужного слоя."
            : "Запустите проверку. Если reflection-проверка не прошла, сверьте имена классов, методов, "
                + "полей и аннотации с блоком «Что проверит проверка».");
        return result.toArray(String[]::new);
    }

    private static String lowerFirst(String value) {
        if (value == null || value.isEmpty()) {
            return value;
        }
        return value.substring(0, 1).toLowerCase(Locale.ROOT) + value.substring(1);
    }

    private static String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
}
