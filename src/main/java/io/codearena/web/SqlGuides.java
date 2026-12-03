package io.codearena.web;

/** Гайды к SQL-задачам. Практик нет: это отдельный режим PostgreSQL. */
final class SqlGuides {

    private SqlGuides() {
    }

    static void register() {
        add("sql-select-names", "SELECT и ORDER BY",
            "Индекс по name, если нужна сортировка · без полного сканирования в реальной БД",
            "Для выборки колонок используйте SELECT, а порядок строк задавайте ORDER BY.",
            "Укажите нужные колонки в SELECT.", "Добавьте ORDER BY name.", "Выполните запрос.");

        add("sql-where-salary", "WHERE и составная сортировка",
            "Фильтр по salary · сортировка O(n log n)",
            "WHERE сужает строки до агрегации и сортировки. При равных значениях добавляйте второй ключ сортировки.",
            "Отфильтруйте salary >= 90.", "Отсортируйте по salary DESC.", "Добавьте name как второй ключ.");

        add("sql-distinct-departments", "DISTINCT",
            "O(n) с хешированием",
            "DISTINCT убирает повторы по выбранным колонкам.",
            "Выберите department.", "Добавьте DISTINCT.", "Отсортируйте результат.");

        add("sql-between", "BETWEEN",
            "O(n) по фильтру",
            "BETWEEN включает обе границы: от 70 до 100.",
            "Выберите name.", "Добавьте WHERE salary BETWEEN 70 AND 100.", "Отсортируйте по имени.");

        add("sql-in", "IN",
            "O(n) по фильтру",
            "IN — короткая запись для нескольких OR-условий по одному столбцу.",
            "Выберите name.", "Добавьте WHERE department IN ('IT', 'HR').", "Отсортируйте по имени.");

        add("sql-null", "IS NULL",
            "O(n) по фильтру",
            "NULL нельзя сравнивать через =. Для проверки используйте IS NULL и IS NOT NULL.",
            "Выберите name.", "Добавьте WHERE city IS NULL.", "Отсортируйте по имени.");

        add("sql-coalesce", "COALESCE",
            "O(n) · без индекса",
            "COALESCE возвращает первое не-NULL значение. Удобно для подписи города.",
            "Выберите name.", "Выведите COALESCE(city, 'unknown') AS city.", "Отсортируйте по name.");

        add("sql-case", "CASE WHEN",
            "O(n)",
            "CASE — условное выражение внутри SELECT. Оно не фильтрует строки, а вычисляет колонку.",
            "Выберите name.", "Добавьте CASE WHEN salary >= 100 THEN 'high' ELSE 'normal' END AS level.", "Отсортируйте по name.");

        add("sql-concat", "Конкатенация строк",
            "O(n)",
            "В PostgreSQL строка склеивается оператором ||. Алиас задаёт имя колонки в результате.",
            "Склейте name, пробел, department в скобках.", "Задайте алиас label.", "Отсортируйте по name.");

        add("sql-date-filter", "Сравнение дат",
            "O(n) · индекс по hired_at",
            "Дата задаётся литералом DATE 'YYYY-MM-DD'. Сравнение работает как обычное >=.",
            "Выберите name.", "Добавьте WHERE hired_at >= DATE '2022-01-01'.", "Отсортируйте по имени.");

        add("sql-count", "COUNT(*)",
            "O(n)",
            "COUNT(*) считает строки, включая строки с NULL в колонках.",
            "Выберите COUNT(*).", "Задайте алиас total.", "Выполните запрос.");

        add("sql-sum", "SUM",
            "O(n)",
            "SUM складывает числовую колонку и игнорирует NULL.",
            "Выберите SUM(salary).", "Задайте алиас total.", "Выполните запрос.");

        add("sql-avg", "AVG и ROUND",
            "O(n)",
            "AVG считает среднее, ROUND задаёт количество знаков после запятой.",
            "Выберите AVG(salary).", "Оберните в ROUND(..., 2).", "Задайте алиас avg_salary.");

        add("sql-min-max", "MIN и MAX",
            "O(n)",
            "MIN и MAX можно вычислять в одном запросе: это две агрегатные функции по одной таблице.",
            "Выберите MIN(salary) AS min_salary.", "Добавьте MAX(salary) AS max_salary.", "Выполните запрос.");

        add("sql-count-by-department", "GROUP BY + COUNT",
            "O(n log n) при сортировке групп",
            "GROUP BY схлопывает строки в группы, а агрегат считает строки внутри каждой группы.",
            "Сгруппируйте по department.", "Посчитайте COUNT(*) AS cnt.", "Отсортируйте по department.");

        add("sql-sum-by-department", "GROUP BY + SUM",
            "O(n log n)",
            "SUM после GROUP BY суммирует значения внутри каждой группы.",
            "Сгруппируйте по department.", "Просуммируйте salary AS total.", "Отсортируйте по department.");

        add("sql-avg-by-department", "GROUP BY + AVG",
            "O(n log n)",
            "Среднее по группе считается независимо для каждой группы.",
            "Сгруппируйте по department.", "Посчитайте ROUND(AVG(salary), 2) AS avg_salary.", "Отсортируйте по department.");

        add("sql-having", "HAVING",
            "O(n log n)",
            "HAVING фильтрует уже готовые группы, в отличие от WHERE, который фильтрует строки до группировки.",
            "Сгруппируйте по department.", "Посчитайте COUNT(*) AS cnt.", "Добавьте HAVING COUNT(*) > 1.");

        add("sql-group-coalesce", "GROUP BY по выражению",
            "O(n log n)",
            "Группировать можно не только по колонке, но и по выражению. Тогда и в SELECT, и в GROUP BY должно быть одно и то же выражение.",
            "Замените NULL через COALESCE(city, 'Unknown').", "Сгруппируйте по этому выражению.", "Посчитайте COUNT(*) AS cnt.");

        add("sql-paid-total", "WHERE + SUM",
            "O(n)",
            "Сначала WHERE оставляет только PAID-заказы, затем SUM считает их сумму.",
            "Отфильтруйте status = 'PAID'.", "Просуммируйте amount AS total.", "Выполните запрос.");

        add("sql-count-by-status", "GROUP BY по статусу",
            "O(n log n)",
            "Статус — удобный ключ группировки для подсчёта состояний заказов.",
            "Сгруппируйте по status.", "Посчитайте COUNT(*) AS cnt.", "Отсортируйте по status.");

        add("sql-order-avg", "AVG по заказам",
            "O(n)",
            "Средний чек — это AVG(amount), округлённый до двух знаков.",
            "Посчитайте AVG(amount).", "Оберните в ROUND(..., 2).", "Задайте алиас avg_amount.");

        add("sql-orders-per-customer", "LEFT JOIN + COUNT",
            "O(n log n)",
            "LEFT JOIN сохраняет клиентов без заказов. COUNT(o.id) не считает NULL, поэтому такие клиенты получают 0.",
            "Соедините customers с orders через LEFT JOIN.", "Сгруппируйте по c.name.", "Посчитайте COUNT(o.id) AS cnt.");

        add("sql-total-by-customer", "LEFT JOIN + COALESCE(SUM)",
            "O(n log n)",
            "У клиента без заказов SUM вернёт NULL. COALESCE превращает его в 0.",
            "Сделайте LEFT JOIN orders.", "Сгруппируйте по клиенту.", "Посчитайте COALESCE(SUM(o.amount), 0) AS total.");

        add("sql-having-total", "HAVING по SUM",
            "O(n log n)",
            "Сумма по группе проверяется в HAVING, а не в WHERE: WHERE ещё не знает о группах.",
            "Соедините клиентов и заказы.", "Сгруппируйте по имени.", "Добавьте HAVING SUM(o.amount) > 100.");

        add("sql-paid-by-month", "EXTRACT + GROUP BY",
            "O(n log n)",
            "EXTRACT(MONTH FROM date) даёт номер месяца. По нему можно группировать оплаты.",
            "Отфильтруйте PAID.", "Извлеките месяц через EXTRACT.", "Сгруппируйте и просуммируйте amount.");

        add("sql-join-details", "INNER JOIN",
            "O(n log n)",
            "INNER JOIN оставляет только пары, где есть совпадение в обеих таблицах.",
            "Соедините customers и orders по customer_id.", "Выберите имя и сумму.", "Отсортируйте по имени и сумме.");

        add("sql-left-join-missing", "LEFT JOIN + IS NULL",
            "O(n log n)",
            "Анти-join: LEFT JOIN и условие, что правая таблица не совпала.",
            "Сделайте LEFT JOIN orders.", "Добавьте WHERE o.id IS NULL.", "Верните имя клиента.");

        add("sql-above-average-order", "Подзапрос со средним",
            "O(n)",
            "Скалярный подзапрос возвращает одно число, с которым можно сравнивать каждую строку.",
            "Посчитайте среднее в подзапросе.", "Сравните amount > (SELECT AVG...).", "Верните id и amount.");

        add("sql-above-department-average", "Коррелированный подзапрос",
            "O(n²) в общем случае, но на практике часто приемлемо",
            "Подзапрос ссылается на внешнюю строку e.department и считает среднее только для её отдела.",
            "Добавьте алиасы e и e2.", "В подзапросе фильтруйте e2.department = e.department.", "Сравните salary с AVG.");

        add("sql-second-salary", "MAX с подзапросом",
            "O(n)",
            "Второй максимум — это максимум среди значений меньше глобального максимума.",
            "Найдите MAX(salary).", "Отфильтруйте salary < этот максимум.", "Возьмите MAX от остатка.");

        add("sql-max-order-customer", "JOIN + подзапрос MAX",
            "O(n log n)",
            "Сначала находим максимальную сумму, затем клиента, у которого есть заказ с такой суммой.",
            "Соедините клиентов и заказы.", "Добавьте WHERE amount = (SELECT MAX(amount) ...).", "Верните имя.");

        add("sql-departments-many", "IN + GROUP BY + HAVING",
            "O(n log n)",
            "Подзапрос возвращает список отделов, а внешний запрос фильтрует сотрудников по этому списку.",
            "В подзапросе сгруппируйте по department.", "Оставьте отделы с COUNT(*) > 1.", "Отфильтруйте сотрудников через IN.");

        add("sql-exists-paid", "EXISTS",
            "O(n) с индексом по orders.customer_id",
            "EXISTS проверяет наличие хотя бы одной подходящей строки и часто останавливается раньше.",
            "Соедините клиента с подзапросом по customer_id.", "Добавьте условие status = 'PAID'.", "Используйте EXISTS в WHERE.");

        add("sql-product-in-stock", "WHERE по остатку",
            "O(n)",
            "Простой фильтр по числовому полю stock.",
            "Выберите name и stock.", "Отфильтруйте stock > 0.", "Отсортируйте по name.");

        add("sql-product-category-count", "GROUP BY по категории",
            "O(n log n)",
            "Категория — ключ группировки, COUNT считает товары в каждой категории.",
            "Сгруппируйте по category.", "Посчитайте COUNT(*) AS cnt.", "Отсортируйте по category.");

        add("sql-product-inventory", "SUM(price * stock)",
            "O(n)",
            "Стоимость склада — это сумма произведений цены на остаток.",
            "Умножьте price на stock внутри SUM.", "Задайте алиас total.", "Выполните запрос.");

        add("sql-product-average-price", "AVG по NUMERIC",
            "O(n)",
            "AVG по NUMERIC возвращает точное среднее, ROUND задаёт масштаб.",
            "Посчитайте AVG(price).", "Округлите до двух знаков.", "Задайте алиас avg_price.");

        add("sql-product-cheap", "WHERE по цене",
            "O(n)",
            "Фильтр по дробному NUMERIC-полю работает как обычное сравнение.",
            "Выберите name и price.", "Отфильтруйте price < 20.", "Отсортируйте по price.");

        add("sql-student-average", "AVG по оценкам",
            "O(n)",
            "Средняя оценка — обычный AVG(grade) с округлением.",
            "Посчитайте AVG(grade).", "Округлите до двух знаков.", "Задайте алиас avg_grade.");

        add("sql-student-by-subject", "GROUP BY + AVG",
            "O(n log n)",
            "Средняя оценка считается внутри каждого предмета.",
            "Сгруппируйте по subject.", "Посчитайте AVG(grade).", "Округлите и отсортируйте по subject.");

        add("sql-student-honors", "WHERE по оценке",
            "O(n)",
            "Отличники — это grade >= 90. После фильтра остаётся отсортировать имена.",
            "Выберите name.", "Отфильтруйте grade >= 90.", "Отсортируйте по name.");

        add("sql-string-agg", "STRING_AGG",
            "O(n log n)",
            "STRING_AGG склеивает значения группы в строку. Внутри можно задать ORDER BY.",
            "Сгруппируйте по department.", "Используйте STRING_AGG(name, ', ' ORDER BY name).", "Задайте алиас names.");

        add("sql-ilike", "ILIKE",
            "O(n) без индекса",
            "ILIKE — регистронезависимый LIKE из PostgreSQL.",
            "Выберите name.", "Добавьте WHERE name ILIKE '%ar%'.", "Отсортируйте по имени.");

        add("sql-filter", "Агрегат FILTER",
            "O(n)",
            "FILTER позволяет считать разные агрегаты по разным условиям в одном проходе.",
            "Посчитайте COUNT(*) FILTER (WHERE status = 'PAID').", "Добавьте ещё один FILTER для NEW.", "Задайте алиасы.");

        add("sql-distinct-on", "DISTINCT ON",
            "O(n log n)",
            "DISTINCT ON оставляет первую строку для каждого значения в скобках. "
                + "Чтобы получить последнюю, сортируйте по дате DESC.",
            "Выберите DISTINCT ON (customer_id).", "Отсортируйте по customer_id и created_at DESC.", "Верните нужные колонки.");

        add("sql-to-char", "TO_CHAR",
            "O(n log n)",
            "TO_CHAR форматирует дату в строку. Формат YYYY-MM удобен для группировки по месяцам.",
            "Примените TO_CHAR(created_at, 'YYYY-MM').", "Сгруппируйте по этому выражению.", "Посчитайте COUNT(*) AS cnt.");

        add("sql-is-distinct-from", "IS DISTINCT FROM",
            "O(n)",
            "IS DISTINCT FROM — null-safe сравнение: NULL считается отличным от 'Moscow'.",
            "Выберите name.", "Добавьте WHERE city IS DISTINCT FROM 'Moscow'.", "Отсортируйте по имени.");

        add("sql-cte", "Простое CTE",
            "O(n log n)",
            "WITH создаёт именованный подзапрос. Сначала опишите выборку, затем используйте её как таблицу.",
            "Создайте CTE high с salary >= 90.", "Выберите из high name и salary.", "Отсортируйте по salary DESC, name.");

        add("sql-window-row-number", "ROW_NUMBER OVER",
            "O(n log n)",
            "Оконная функция считает номер строки внутри раздела, не схлопывая строки. "
                + "PARTITION BY задаёт группу, ORDER BY — порядок внутри неё.",
            "Разбейте окно через PARTITION BY department.", "Задайте ORDER BY salary DESC, name.", "Выведите ROW_NUMBER() AS rn.");
    }

    private static void add(String id, String technique, String complexity, String explanation, String... steps) {
        TaskGuides.add(id, technique, complexity, explanation, steps);
    }
}
