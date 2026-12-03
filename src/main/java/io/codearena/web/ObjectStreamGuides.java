package io.codearena.web;

/** Гайды для stream-задач по коллекциям вложенных классов-сущностей. */
final class ObjectStreamGuides {

    private ObjectStreamGuides() {
    }

    static void register() {
        TaskGuides.add("os-user-names", "map по полю объекта",
            "O(n) времени · O(n) памяти",
            "Когда нужен один атрибут сущности, используйте map(user -> user.name). "
                + "Это заменяет цикл и явно показывает, что вы извлекаете.",
            "Откройте users.stream().", "Примените map(user -> user.name).", "Соберите через toList().");

        TaskGuides.add("os-user-adults", "filter по полю и map",
            "O(n) времени · O(n) памяти",
            "Фильтрация по полю сущности — это обычный предикат. После filter сразу извлекайте нужное поле.",
            "Откройте поток users.", "Отфильтруйте user.age >= 18.", "Соберите имена через map и toList.");

        TaskGuides.add("os-user-active-names", "filter по boolean-полю",
            "O(n) времени · O(n) памяти",
            "boolean-поле используется как готовый предикат: filter(user -> user.active).",
            "Откройте поток users.", "Оставьте только active.", "Извлеките имена через map.");

        TaskGuides.add("os-user-unique-cities", "map + distinct + sorted",
            "O(n log n) времени · O(n) памяти",
            "Сначала извлеките поле, затем уберите повторы и отсортируйте. Порядок операций важен: "
                + "distinct работает уже по строкам городов.",
            "Извлеките city через map.", "Вызовите distinct и sorted.", "Соберите результат.");

        TaskGuides.add("os-user-average-age", "mapToInt + average",
            "O(n) времени · O(1) памяти",
            "Для числового поля переходите на IntStream. average возвращает OptionalDouble, "
                + "поэтому пустой список обрабатывается через orElse.",
            "Извлеките age через mapToInt.", "Вызовите average().", "Добавьте orElse(0.0).");

        TaskGuides.add("os-user-oldest-name", "max по компаратору",
            "O(n) времени · O(1) памяти",
            "max возвращает Optional с целой сущностью. После него извлеките имя через map.",
            "Откройте поток users.", "Вызовите max по возрасту.", "Преобразуйте Optional в имя или пустую строку.");

        TaskGuides.add("os-user-count-by-city", "groupingBy + counting",
            "O(n log n) времени · O(n) памяти",
            "Классификатор — поле city. TreeMap сортирует ключи, counting считает элементы в группе.",
            "Откройте поток users.", "Вызовите groupingBy по city с TreeMap::new и counting().", "Верните Map.");

        TaskGuides.add("os-user-names-by-city", "groupingBy + mapping",
            "O(n log n) времени · O(n) памяти",
            "Чтобы в группе были имена, а не пользователи, используйте downstream mapping. "
                + "Предварительная сортировка по имени упорядочит значения в группах.",
            "Отсортируйте поток по имени.", "Сгруппируйте по city с TreeMap.", "В downstream используйте mapping(user -> name, toList()).");

        TaskGuides.add("os-user-name-lengths", "map в длину строки",
            "O(n) времени · O(n) памяти",
            "Длина имени — это вычисляемое значение. map возвращает int, который упакуется в Integer.",
            "Откройте поток users.", "Примените map(user -> user.name.length()).", "Соберите список.");

        TaskGuides.add("os-user-sort-names-by-age", "Компаратор по двум полям",
            "O(n log n) времени · O(n) памяти",
            "Сначала сравниваем возраст, при равенстве — имя. thenComparing делает порядок стабильным.",
            "Создайте компаратор по age.", "Добавьте thenComparing по name.", "Отсортируйте и извлеките имена.");

        TaskGuides.add("os-user-count-active", "filter + count",
            "O(n) времени · O(1) памяти",
            "count возвращает long. Перед ним оставьте только активных пользователей.",
            "Откройте поток users.", "Отфильтруйте active.", "Вызовите count().");

        TaskGuides.add("os-user-names-starting-with", "filter по startsWith",
            "O(n) времени · O(n) памяти",
            "prefix — внешний параметр, который захватывается лямбдой. Сравнение идёт по строковому полю.",
            "Извлеките имена через map.", "Отфильтруйте name.startsWith(prefix).", "Соберите результат.");

        TaskGuides.add("os-user-any-adult", "anyMatch",
            "O(n) времени · O(1) памяти",
            "anyMatch останавливается на первом подходящем пользователе и отвечает на вопрос «есть ли».",
            "Откройте поток users.", "Вызовите anyMatch по age >= 18.", "Верните boolean.");

        TaskGuides.add("os-user-all-active", "allMatch",
            "O(n) времени · O(1) памяти",
            "allMatch проверяет всех. Пустой поток по определению даёт true.",
            "Откройте поток users.", "Вызовите allMatch(user -> user.active).", "Верните результат.");

        TaskGuides.add("os-user-top-oldest", "Сортировка + limit",
            "O(n log n) времени · O(n) памяти",
            "Для top-k сортируем по убыванию нужного поля и обрезаем limit(n). "
                + "Дополнительный ключ по имени делает результат предсказуемым.",
            "Отсортируйте по age по убыванию, затем по name.", "Вызовите limit(n).", "Извлеките имена.");

        TaskGuides.add("os-employee-names", "map по имени",
            "O(n) времени · O(n) памяти",
            "Извлечение поля из Employee — тот же шаблон map, что и для User.",
            "Откройте employees.stream().", "Примените map(employee -> employee.name).", "Соберите через toList().");

        TaskGuides.add("os-employee-average-salary", "mapToInt + average",
            "O(n) времени · O(1) памяти",
            "Зарплата — числовое поле, поэтому IntStream и average подходят лучше boxing-потока.",
            "Извлеките salary через mapToInt.", "Вызовите average().", "Добавьте orElse(0.0).");

        TaskGuides.add("os-employee-names-by-department", "groupingBy по строковому полю",
            "O(n log n) времени · O(n) памяти",
            "Группировка по department и mapping имени в список. Сортировка до группировки "
                + "упорядочивает значения внутри групп.",
            "Отсортируйте сотрудников по имени.", "Сгруппируйте по department с TreeMap.", "Соберите имена через mapping.");

        TaskGuides.add("os-employee-salary-by-department", "groupingBy + summingInt",
            "O(n log n) времени · O(n) памяти",
            "summingInt складывает числовое поле внутри каждой группы. TreeMap сортирует отделы.",
            "Откройте поток employees.", "Сгруппируйте по department с TreeMap::new.", "Используйте summingInt по salary.");

        TaskGuides.add("os-employee-top-earners", "Сортировка по зарплате",
            "O(n log n) времени · O(n) памяти",
            "Сортируем по salary по убыванию, при равенстве — по имени, затем берём limit(n).",
            "Создайте компаратор по salary reversed.", "Добавьте thenComparing по name.", "Отсортируйте, limit, извлеките имена.");

        TaskGuides.add("os-employee-count-by-department", "groupingBy + counting",
            "O(n log n) времени · O(n) памяти",
            "Считаем количество сотрудников в каждой группе. Классификатор — department.",
            "Откройте поток employees.", "Сгруппируйте по department.", "Посчитайте элементы через counting().");

        TaskGuides.add("os-employee-highest-paid-name", "max по числовому полю",
            "O(n) времени · O(1) памяти",
            "max по salary возвращает Optional<Employee>. Извлеките имя и обработайте пустой результат.",
            "Откройте поток employees.", "Вызовите max по salary.", "Преобразуйте в имя или пустую строку.");

        TaskGuides.add("os-employee-names-by-salary-desc", "Сортировка по убыванию",
            "O(n log n) времени · O(n) памяти",
            "Comparator.comparingInt(...).reversed() даёт порядок от большей зарплаты к меньшей.",
            "Создайте компаратор по salary reversed.", "Отсортируйте поток.", "Извлеките имена.");

        TaskGuides.add("os-employee-experienced-names", "filter по числовому порогу",
            "O(n) времени · O(n) памяти",
            "minExperience — внешний параметр. Сравнение идёт по полю experience.",
            "Откройте поток employees.", "Оставьте experience >= minExperience.", "Извлеките имена.");

        TaskGuides.add("os-employee-departments", "map + distinct + sorted",
            "O(n log n) времени · O(n) памяти",
            "Извлекаем строковое поле, убираем повторы и сортируем. Это стандартный шаблон уникальных значений.",
            "Извлеките department.", "Вызовите distinct и sorted.", "Соберите список.");

        TaskGuides.add("os-employee-lowest-paid-name", "min по числовому полю",
            "O(n) времени · O(1) памяти",
            "min симметричен max. Optional снова помогает не падать на пустом списке.",
            "Откройте поток employees.", "Вызовите min по salary.", "Преобразуйте в имя или пустую строку.");

        TaskGuides.add("os-order-total", "mapToInt + sum",
            "O(n) времени · O(1) памяти",
            "Сумма числового поля — это mapToInt(...).sum(). Пустой поток даёт 0 автоматически.",
            "Откройте поток orders.", "Извлеките amount через mapToInt.", "Вызовите sum().");

        TaskGuides.add("os-order-paid-ids", "filter по строковому полю",
            "O(n) времени · O(n) памяти",
            "Статус сравнивается через equals. После фильтра извлекаем id.",
            "Откройте поток orders.", "Оставьте status.equals(\"PAID\").", "Соберите id через map.");

        TaskGuides.add("os-order-sum-by-status", "groupingBy + summingInt",
            "O(n log n) времени · O(n) памяти",
            "Группируем по статусу и суммируем amount. TreeMap делает порядок ключей предсказуемым.",
            "Откройте поток orders.", "Сгруппируйте по status с TreeMap.", "Просуммируйте amount.");

        TaskGuides.add("os-order-count-by-customer", "groupingBy + counting",
            "O(n log n) времени · O(n) памяти",
            "Клиент — ключ группировки, counting считает заказы.",
            "Откройте поток orders.", "Сгруппируйте по customer.", "Посчитайте элементы через counting().");

        TaskGuides.add("os-order-average", "mapToInt + average",
            "O(n) времени · O(1) памяти",
            "Средний чек — это average по amount. Пустой список обрабатывается через orElse.",
            "Извлеките amount через mapToInt.", "Вызовите average().", "Добавьте orElse(0.0).");

        TaskGuides.add("os-order-max-amount", "max по числовому полю",
            "O(n) времени · O(1) памяти",
            "max на IntStream возвращает OptionalInt. Для пустого списка задайте 0 через orElse.",
            "Извлеките amount через mapToInt.", "Вызовите max().", "Добавьте orElse(0).");

        TaskGuides.add("os-order-customers", "map + distinct + sorted",
            "O(n log n) времени · O(n) памяти",
            "Уникальные клиенты — это map по customer, затем distinct и sorted.",
            "Извлеките customer.", "Вызовите distinct и sorted.", "Соберите список.");

        TaskGuides.add("os-order-large-ids", "filter по порогу суммы",
            "O(n) времени · O(n) памяти",
            "Сравниваем amount с minAmount и оставляем только крупные заказы.",
            "Откройте поток orders.", "Оставьте amount >= minAmount.", "Извлеките id.");

        TaskGuides.add("os-order-ids-by-status", "groupingBy + mapping",
            "O(n log n) времени · O(n) памяти",
            "В группе нужны id, а не заказы, поэтому используем mapping. Сортировка по id упорядочит значения.",
            "Отсортируйте заказы по id.", "Сгруппируйте по status с TreeMap.", "Соберите id через mapping.");

        TaskGuides.add("os-order-total-by-customer", "groupingBy + summingInt",
            "O(n log n) времени · O(n) памяти",
            "Группируем по customer и суммируем amount. Это аналог отчёта по клиентам.",
            "Откройте поток orders.", "Сгруппируйте по customer с TreeMap.", "Просуммируйте amount.");

        TaskGuides.add("os-product-names", "map по названию",
            "O(n) времени · O(n) памяти",
            "Извлечение названия товара — базовый map по полю.",
            "Откройте products.stream().", "Примените map(product -> product.name).", "Соберите через toList().");

        TaskGuides.add("os-product-in-stock", "filter по stock",
            "O(n) времени · O(n) памяти",
            "Оставляем товары с положительным остатком и извлекаем названия.",
            "Откройте поток products.", "Оставьте stock > 0.", "Извлеките названия.");

        TaskGuides.add("os-product-names-by-category", "groupingBy + mapping",
            "O(n log n) времени · O(n) памяти",
            "Группируем по category, а в значения кладём названия через mapping. "
                + "Сортировка до группировки упорядочивает названия.",
            "Отсортируйте товары по имени.", "Сгруппируйте по category с TreeMap.", "Соберите названия через mapping.");

        TaskGuides.add("os-product-inventory-value", "mapToDouble + sum",
            "O(n) времени · O(1) памяти",
            "Стоимость склада — сумма price * stock. Для дробных значений используйте mapToDouble.",
            "Откройте поток products.", "Преобразуйте в price * stock через mapToDouble.", "Вызовите sum().");

        TaskGuides.add("os-product-average-price", "mapToDouble + average",
            "O(n) времени · O(1) памяти",
            "Средняя цена — average по price. OptionalDouble обрабатывает пустой список.",
            "Извлеките price через mapToDouble.", "Вызовите average().", "Добавьте orElse(0.0).");

        TaskGuides.add("os-product-most-expensive", "max по double-полю",
            "O(n) времени · O(1) памяти",
            "Для double используйте Double.compare, а не вычитание. Затем извлеките имя.",
            "Откройте поток products.", "Вызовите max с Double.compare по price.", "Преобразуйте в имя.");

        TaskGuides.add("os-product-cheap-names", "filter по цене",
            "O(n) времени · O(n) памяти",
            "maxPrice — внешний параметр. Оставляем товары с price <= maxPrice.",
            "Откройте поток products.", "Отфильтруйте по price <= maxPrice.", "Извлеките названия.");

        TaskGuides.add("os-product-categories", "map + distinct + sorted",
            "O(n log n) времени · O(n) памяти",
            "Уникальные категории — это map по category, distinct и sorted.",
            "Извлеките category.", "Вызовите distinct и sorted.", "Соберите список.");

        TaskGuides.add("os-student-average-grade", "mapToInt + average",
            "O(n) времени · O(1) памяти",
            "Оценка — числовое поле. average считает среднее, orElse закрывает пустой случай.",
            "Извлеките grade через mapToInt.", "Вызовите average().", "Добавьте orElse(0.0).");

        TaskGuides.add("os-student-average-by-subject", "groupingBy + averagingInt",
            "O(n log n) времени · O(n) памяти",
            "Группируем по subject и считаем среднюю оценку внутри каждой группы.",
            "Откройте поток students.", "Сгруппируйте по subject с TreeMap.", "Используйте averagingInt по grade.");

        TaskGuides.add("os-student-honors", "filter + map + sorted",
            "O(n log n) времени · O(n) памяти",
            "Отличники — это grade >= 90. После фильтра извлекаем имена и сортируем.",
            "Откройте поток students.", "Оставьте grade >= 90.", "Извлеките имена и отсортируйте.");

        TaskGuides.add("os-student-count-by-subject", "groupingBy + counting",
            "O(n log n) времени · O(n) памяти",
            "Считаем студентов по предметам через groupingBy и counting.",
            "Откройте поток students.", "Сгруппируйте по subject с TreeMap.", "Посчитайте элементы через counting().");

        TaskGuides.add("os-student-best", "max по оценке",
            "O(n) времени · O(1) памяти",
            "max по grade даёт лучшего студента. Пустой список превращаем в пустую строку.",
            "Откройте поток students.", "Вызовите max по grade.", "Преобразуйте в имя или пустую строку.");

        TaskGuides.add("os-student-sorted-names", "map + sorted",
            "O(n log n) времени · O(n) памяти",
            "Извлекаем имена и сортируем по алфавиту.",
            "Откройте поток students.", "Примените map(student -> student.name).", "Вызовите sorted и toList.");

        TaskGuides.practice("os-user-names", "p-stream-filter", "p-normalize-words", "p-stream-distinct-sort");
        TaskGuides.practice("os-user-adults", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-user-active-names", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-user-unique-cities", "p-stream-filter", "p-stream-distinct-sort", "p-stream-distinct-sort");
        TaskGuides.practice("os-user-average-age", "p-stream-squares", "p-sum", "p-stream-squares");
        TaskGuides.practice("os-user-oldest-name", "p-max", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-user-count-by-city", "p-stream-group", "p-frequency", "p-stream-group");
        TaskGuides.practice("os-user-names-by-city", "p-stream-group", "p-normalize-words", "p-stream-group");
        TaskGuides.practice("os-user-name-lengths", "p-stream-squares", "p-normalize-words", "p-stream-filter");
        TaskGuides.practice("os-user-sort-names-by-age", "p-sort", "p-stream-distinct-sort", "p-normalize-words");
        TaskGuides.practice("os-user-count-active", "p-stream-filter", "p-stream-filter", "p-frequency");
        TaskGuides.practice("os-user-names-starting-with", "p-prefix", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-user-any-adult", "p-stream-filter", "p-count-even", "p-guard-list");
        TaskGuides.practice("os-user-all-active", "p-stream-filter", "p-guard-list", "p-count-even");
        TaskGuides.practice("os-user-top-oldest", "p-sort", "p-stream-page", "p-normalize-words");
        TaskGuides.practice("os-employee-names", "p-stream-filter", "p-normalize-words", "p-stream-distinct-sort");
        TaskGuides.practice("os-employee-average-salary", "p-stream-squares", "p-sum", "p-stream-squares");
        TaskGuides.practice("os-employee-names-by-department", "p-stream-group", "p-normalize-words", "p-stream-group");
        TaskGuides.practice("os-employee-salary-by-department", "p-stream-group", "p-sum", "p-stream-group");
        TaskGuides.practice("os-employee-top-earners", "p-sort", "p-stream-page", "p-normalize-words");
        TaskGuides.practice("os-employee-count-by-department", "p-stream-group", "p-frequency", "p-stream-group");
        TaskGuides.practice("os-employee-highest-paid-name", "p-max", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-employee-names-by-salary-desc", "p-sort", "p-stream-distinct-sort", "p-normalize-words");
        TaskGuides.practice("os-employee-experienced-names", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-employee-departments", "p-stream-filter", "p-stream-distinct-sort", "p-stream-distinct-sort");
        TaskGuides.practice("os-employee-lowest-paid-name", "p-max", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-order-total", "p-stream-squares", "p-sum", "p-stream-filter");
        TaskGuides.practice("os-order-paid-ids", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-order-sum-by-status", "p-stream-group", "p-sum", "p-stream-group");
        TaskGuides.practice("os-order-count-by-customer", "p-stream-group", "p-frequency", "p-stream-group");
        TaskGuides.practice("os-order-average", "p-stream-squares", "p-sum", "p-stream-squares");
        TaskGuides.practice("os-order-max-amount", "p-max", "p-stream-filter", "p-stream-squares");
        TaskGuides.practice("os-order-customers", "p-stream-filter", "p-stream-distinct-sort", "p-stream-distinct-sort");
        TaskGuides.practice("os-order-large-ids", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-order-ids-by-status", "p-stream-group", "p-normalize-words", "p-stream-group");
        TaskGuides.practice("os-order-total-by-customer", "p-stream-group", "p-sum", "p-stream-group");
        TaskGuides.practice("os-product-names", "p-stream-filter", "p-normalize-words", "p-stream-distinct-sort");
        TaskGuides.practice("os-product-in-stock", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-product-names-by-category", "p-stream-group", "p-normalize-words", "p-stream-group");
        TaskGuides.practice("os-product-inventory-value", "p-stream-squares", "p-sum", "p-stream-squares");
        TaskGuides.practice("os-product-average-price", "p-stream-squares", "p-sum", "p-stream-squares");
        TaskGuides.practice("os-product-most-expensive", "p-max", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-product-cheap-names", "p-stream-filter", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-product-categories", "p-stream-filter", "p-stream-distinct-sort", "p-stream-distinct-sort");
        TaskGuides.practice("os-student-average-grade", "p-stream-squares", "p-sum", "p-stream-squares");
        TaskGuides.practice("os-student-average-by-subject", "p-stream-group", "p-sum", "p-stream-group");
        TaskGuides.practice("os-student-honors", "p-stream-filter", "p-normalize-words", "p-stream-distinct-sort");
        TaskGuides.practice("os-student-count-by-subject", "p-stream-group", "p-frequency", "p-stream-group");
        TaskGuides.practice("os-student-best", "p-max", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("os-student-sorted-names", "p-stream-filter", "p-normalize-words", "p-stream-distinct-sort");
    }
}
