package io.codearena.web;

/** Гайды к задачам про Spring Data и CollectionUtils. */
final class UsefulObjectSpringGuides {

    private UsefulObjectSpringGuides() {
    }

    static void register() {
        TaskGuides.addDetailed("obj-sort-order",
            "Нужно описать сортировку по двум полям с разными направлениями и разным поведением null. "
                + "Подумайте, из каких объектов собирается Sort и как прочитать его настройки обратно.",
            "Spring Data: Sort и Sort.Order",
            "O(1) на сборку · O(число полей) на обход",
            "Sort.by принимает Sort.Order-объекты или имена полей. Order задаёт направление (asc/desc), "
                + "а цепочки ignoreCase и nullsLast уточняют поведение. Итерация по Sort отдаёт Order "
                + "в том же порядке, а getProperty/getDirection/getNullHandling возвращают его описание — "
                + "так удобно строить и проверять сортировки для репозиториев.",
            "Можно собрать Sort.by(\"name\").ascending().and(Sort.by(\"age\").descending()) — короче для "
                + "простых случаев, но ignoreCase и nullsLast применяются только к конкретному Order.",
            "Соберите Sort с первым полем по возрастанию без учёта регистра и верните описание первого Order.",
            "Добавьте второе поле по убыванию с nullsLast и верните описания всех Order через запятую.");

        TaskGuides.addDetailed("obj-page-request",
            "PageRequest задаёт номер страницы, размер и сортировку. Покажите, как получить смещение, "
                + "проверить наличие предыдущей страницы и посчитать соседние номера.",
            "Spring Data: PageRequest и Pageable",
            "O(1) на создание и чтение свойств",
            "PageRequest.of(page, size, sort) создаёт неизменяемый Pageable. getOffset считает "
                + "page * size, hasPrevious проверяет page > 0, next и previousOrFirst возвращают новые "
                + "Pageable. Эти методы используются при ручной пагинации и в тестах репозиториев.",
            "Можно считать offset и предыдущую страницу вручную через page * size и Math.max(0, page - 1) — "
                + "проще, но теряется единый объект Pageable для передачи в репозиторий.",
            "Создайте PageRequest с сортировкой по name и верните page, size и offset.",
            "Добавьте previous, next и previousOrFirst в строку результата.");

        TaskGuides.addDetailed("obj-page-impl",
            "Соберите страницу из готового списка элементов, номера страницы, размера и общего количества. "
                + "Проверьте, как PageImpl вычисляет число страниц и признак последней.",
            "Spring Data: PageImpl",
            "O(1) на создание обёртки · O(1) на свойства",
            "PageImpl хранит content, Pageable и total. На их основе он вычисляет totalPages, "
                + "numberOfElements, isLast и другие свойства Page. Такой объект возвращают сервисы, "
                + "когда данные уже получены списком или собраны вручную, без запроса в репозиторий.",
            "Можно вернуть Page.empty(pageable) для пустого случая или SliceImpl для бесконечной "
                + "прокрутки — PageImpl нужен, когда известен общий total.",
            "Создайте PageImpl и верните number, size и elements.",
            "Добавьте total, pages и last в строку результата.");

        TaskGuides.addDetailed("obj-collection-utils",
            "Spring CollectionUtils умеет безопасно работать с null и пустыми списками. Подумайте, "
                + "какие методы дают пустоту, первый/последний элемент и пересечение.",
            "Spring CollectionUtils",
            "O(1) для isEmpty/firstElement/lastElement · O(n) для containsAny",
            "CollectionUtils.isEmpty(null) возвращает true, не роняясь на null; firstElement и lastElement "
                + "дают null для пустого списка; containsAny проверяет, есть ли в первой коллекции хотя бы "
                + "один элемент из второй. Эти методы часто встречаются в сервисном коде вместо ручных "
                + "проверок list == null || list.isEmpty().",
            "Можно писать list != null && !list.isEmpty() и list.contains(...) вручную — без зависимости "
                + "от Spring, но легко забыть проверку на null в одном из мест.",
            "Верните empty, first и last через CollectionUtils, без common.",
            "Добавьте common через CollectionUtils.containsAny и верните полную строку.");
    }
}
