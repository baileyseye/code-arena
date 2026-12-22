package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * 50 SQL-задач для PostgreSQL. Каждая задача содержит схему и данные,
 * а проверяется реальный результат запроса в контейнере PostgreSQL.
 */
final class SqlTasks {

    private SqlTasks() {
    }

    private static final String EMPLOYEES = """
        CREATE TABLE employees (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            department TEXT NOT NULL,
            salary INT NOT NULL,
            city TEXT,
            hired_at DATE NOT NULL
        );
        INSERT INTO employees (id, name, department, salary, city, hired_at) VALUES
            (1, 'Anna', 'IT', 100, 'Moscow', DATE '2021-03-01'),
            (2, 'Ivan', 'HR', 80, 'Kazan', DATE '2022-07-15'),
            (3, 'Olga', 'IT', 90, 'Moscow', DATE '2020-01-20'),
            (4, 'Petr', 'Sales', 70, NULL, DATE '2023-05-10'),
            (5, 'Maria', 'Sales', 120, 'Moscow', DATE '2019-11-05'),
            (6, 'Sergey', 'IT', 60, 'Omsk', DATE '2024-02-01');
        """.stripIndent();

    private static final String CUSTOMERS_AND_ORDERS = """
        CREATE TABLE customers (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            city TEXT
        );
        INSERT INTO customers (id, name, city) VALUES
            (1, 'Anna', 'Moscow'),
            (2, 'Ivan', 'Kazan'),
            (3, 'Olga', 'Moscow'),
            (4, 'Maria', 'Omsk');

        CREATE TABLE orders (
            id INT PRIMARY KEY,
            customer_id INT NOT NULL,
            amount INT NOT NULL,
            status TEXT NOT NULL,
            created_at DATE NOT NULL
        );
        INSERT INTO orders (id, customer_id, amount, status, created_at) VALUES
            (1, 1, 100, 'PAID', DATE '2024-01-01'),
            (2, 2, 50, 'NEW', DATE '2024-01-02'),
            (3, 1, 70, 'PAID', DATE '2024-02-01'),
            (4, 3, 200, 'CANCELLED', DATE '2024-02-10'),
            (5, 2, 30, 'PAID', DATE '2024-03-01'),
            (6, 3, 150, 'NEW', DATE '2024-03-05');
        """.stripIndent();

    private static final String PRODUCTS = """
        CREATE TABLE products (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            category TEXT NOT NULL,
            price NUMERIC(10, 2) NOT NULL,
            stock INT NOT NULL
        );
        INSERT INTO products (id, name, category, price, stock) VALUES
            (1, 'Book', 'edu', 10.50, 3),
            (2, 'Pen', 'office', 2.00, 0),
            (3, 'Notebook', 'office', 5.00, 10),
            (4, 'Laptop', 'electronics', 999.99, 2),
            (5, 'Mouse', 'electronics', 25.50, 5);
        """.stripIndent();

    private static final String STUDENTS = """
        CREATE TABLE students (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            subject TEXT NOT NULL,
            grade INT NOT NULL
        );
        INSERT INTO students (id, name, subject, grade) VALUES
            (1, 'Anna', 'Math', 90),
            (2, 'Ivan', 'Math', 80),
            (3, 'Olga', 'Physics', 95),
            (4, 'Petr', 'Physics', 70),
            (5, 'Maria', 'Math', 85),
            (6, 'Sergey', 'Chemistry', 60);
        """.stripIndent();

    private static final String EMPLOYEES_2 = """
        CREATE TABLE employees (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            department TEXT NOT NULL,
            salary INT NOT NULL,
            city TEXT,
            hired_at DATE NOT NULL
        );
        INSERT INTO employees (id, name, department, salary, city, hired_at) VALUES
            (1, 'Daria', 'IT', 110, 'Moscow', DATE '2023-04-12'),
            (2, 'Mark', 'HR', 85, 'Saint-Petersburg', DATE '2021-09-01'),
            (3, 'Elena', 'IT', 95, NULL, DATE '2022-02-10'),
            (4, 'Oleg', 'Sales', 110, 'Kazan', DATE '2020-06-15'),
            (5, 'Nina', 'Sales', 65, 'Omsk', DATE '2024-01-25'),
            (6, 'Pavel', 'IT', 95, 'Samara', DATE '2022-11-30'),
            (7, 'Sofia', 'HR', 80, 'Moscow', DATE '2019-03-03');
        """.stripIndent();

    private static final String EMPLOYEES_3 = """
        CREATE TABLE employees (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            department TEXT NOT NULL,
            salary INT NOT NULL,
            city TEXT,
            hired_at DATE NOT NULL
        );
        INSERT INTO employees (id, name, department, salary, city, hired_at) VALUES
            (1, 'Alex', 'IT', 120, 'Moscow', DATE '2018-01-10'),
            (2, 'Boris', 'HR', 75, NULL, DATE '2023-02-20'),
            (3, 'Vera', 'Sales', 120, 'Kazan', DATE '2021-05-05'),
            (4, 'Gleb', 'IT', 80, 'Moscow', DATE '2024-03-03'),
            (5, 'Dina', 'HR', 95, 'Omsk', DATE '2020-07-07'),
            (6, 'Marina', 'Sales', 70, NULL, DATE '2022-08-08');
        """.stripIndent();

    private static final String EMPLOYEES_4 = """
        CREATE TABLE employees (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            department TEXT NOT NULL,
            salary INT NOT NULL,
            city TEXT,
            hired_at DATE NOT NULL
        );
        INSERT INTO employees (id, name, department, salary, city, hired_at) VALUES
            (1, 'Artem', 'IT', 130, 'Moscow', DATE '2017-04-01'),
            (2, 'Karina', 'Sales', 130, 'Kazan', DATE '2023-06-06'),
            (3, 'Leonid', 'Support', 90, 'Omsk', DATE '2022-04-04'),
            (4, 'Marina', 'IT', 85, NULL, DATE '2021-01-01'),
            (5, 'Nikolay', 'HR', 85, 'Moscow', DATE '2020-10-10'),
            (6, 'Olga', 'Sales', 60, 'Moscow', DATE '2024-05-05');
        """.stripIndent();

    private static final String CUSTOMERS_AND_ORDERS_2 = """
        CREATE TABLE customers (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            city TEXT
        );
        INSERT INTO customers (id, name, city) VALUES
            (1, 'Boris', 'Moscow'),
            (2, 'Vera', 'Kazan'),
            (3, 'Gleb', NULL),
            (4, 'Dina', 'Omsk'),
            (5, 'Egor', 'Moscow');

        CREATE TABLE orders (
            id INT PRIMARY KEY,
            customer_id INT NOT NULL,
            amount INT NOT NULL,
            status TEXT NOT NULL,
            created_at DATE NOT NULL
        );
        INSERT INTO orders (id, customer_id, amount, status, created_at) VALUES
            (1, 1, 120, 'PAID', DATE '2024-01-10'),
            (2, 1, 80, 'NEW', DATE '2024-01-15'),
            (3, 2, 200, 'CANCELLED', DATE '2024-02-01'),
            (4, 2, 150, 'PAID', DATE '2024-02-20'),
            (5, 3, 50, 'PAID', DATE '2024-03-03'),
            (6, 3, 60, 'PAID', DATE '2024-03-04'),
            (7, 4, 95, 'PAID', DATE '2024-04-05'),
            (8, 4, 40, 'NEW', DATE '2024-04-06');
        """.stripIndent();

    private static final String CUSTOMERS_AND_ORDERS_3 = """
        CREATE TABLE customers (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            city TEXT
        );
        INSERT INTO customers (id, name, city) VALUES
            (1, 'Anton', 'Moscow'),
            (2, 'Bella', 'Kazan'),
            (3, 'Viktor', 'Samara'),
            (4, 'Galina', 'Omsk');

        CREATE TABLE orders (
            id INT PRIMARY KEY,
            customer_id INT NOT NULL,
            amount INT NOT NULL,
            status TEXT NOT NULL,
            created_at DATE NOT NULL
        );
        INSERT INTO orders (id, customer_id, amount, status, created_at) VALUES
            (1, 1, 300, 'PAID', DATE '2023-12-01'),
            (2, 1, 100, 'PAID', DATE '2023-12-15'),
            (3, 2, 250, 'NEW', DATE '2024-01-01'),
            (4, 2, 100, 'CANCELLED', DATE '2024-01-10'),
            (5, 3, 400, 'PAID', DATE '2024-02-01'),
            (6, 3, 150, 'NEW', DATE '2024-02-05');
        """.stripIndent();

    private static final String CUSTOMERS_AND_ORDERS_4 = """
        CREATE TABLE customers (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            city TEXT
        );
        INSERT INTO customers (id, name, city) VALUES
            (1, 'Irina', 'Moscow'),
            (2, 'Pavel', 'Kazan'),
            (3, 'Roman', 'Omsk'),
            (4, 'Sofia', 'Moscow'),
            (5, 'Timur', 'Kazan');

        CREATE TABLE orders (
            id INT PRIMARY KEY,
            customer_id INT NOT NULL,
            amount INT NOT NULL,
            status TEXT NOT NULL,
            created_at DATE NOT NULL
        );
        INSERT INTO orders (id, customer_id, amount, status, created_at) VALUES
            (1, 1, 50, 'PAID', DATE '2024-05-01'),
            (2, 1, 50, 'PAID', DATE '2024-05-10'),
            (3, 2, 90, 'NEW', DATE '2024-05-11'),
            (4, 2, 120, 'PAID', DATE '2024-06-01'),
            (5, 3, 180, 'CANCELLED', DATE '2024-06-02'),
            (6, 3, 70, 'PAID', DATE '2024-07-01'),
            (7, 4, 110, 'PAID', DATE '2024-07-02'),
            (8, 4, 40, 'NEW', DATE '2024-08-01');
        """.stripIndent();

    private static final String PRODUCTS_2 = """
        CREATE TABLE products (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            category TEXT NOT NULL,
            price NUMERIC(10, 2) NOT NULL,
            stock INT NOT NULL
        );
        INSERT INTO products (id, name, category, price, stock) VALUES
            (1, 'Pen', 'office', 1.50, 0),
            (2, 'Book', 'edu', 12.00, 4),
            (3, 'Tablet', 'electronics', 300.00, 3),
            (4, 'Mouse', 'electronics', 20.00, 6),
            (5, 'Notebook', 'office', 4.50, 8),
            (6, 'Pencil', 'edu', 0.99, 0);
        """.stripIndent();

    private static final String PRODUCTS_3 = """
        CREATE TABLE products (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            category TEXT NOT NULL,
            price NUMERIC(10, 2) NOT NULL,
            stock INT NOT NULL
        );
        INSERT INTO products (id, name, category, price, stock) VALUES
            (1, 'Lamp', 'home', 15.00, 2),
            (2, 'Desk', 'home', 120.50, 1),
            (3, 'Monitor', 'electronics', 180.00, 0),
            (4, 'Cable', 'electronics', 5.25, 12),
            (5, 'Chair', 'home', 45.00, 3);
        """.stripIndent();

    private static final String PRODUCTS_4 = """
        CREATE TABLE products (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            category TEXT NOT NULL,
            price NUMERIC(10, 2) NOT NULL,
            stock INT NOT NULL
        );
        INSERT INTO products (id, name, category, price, stock) VALUES
            (1, 'Kettle', 'home', 40.00, 0),
            (2, 'Phone', 'electronics', 500.00, 4),
            (3, 'Charger', 'electronics', 25.00, 10),
            (4, 'Book', 'edu', 8.00, 1),
            (5, 'Backpack', 'office', 30.00, 0),
            (6, 'Lamp', 'home', 15.00, 5);
        """.stripIndent();

    private static final String STUDENTS_2 = """
        CREATE TABLE students (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            subject TEXT NOT NULL,
            grade INT NOT NULL
        );
        INSERT INTO students (id, name, subject, grade) VALUES
            (1, 'Boris', 'Math', 92),
            (2, 'Vera', 'Math', 88),
            (3, 'Gleb', 'Physics', 91),
            (4, 'Dina', 'Physics', 91),
            (5, 'Egor', 'Chemistry', 75),
            (6, 'Liza', 'Math', 95),
            (7, 'Oleg', 'Physics', 60);
        """.stripIndent();

    private static final String STUDENTS_3 = """
        CREATE TABLE students (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            subject TEXT NOT NULL,
            grade INT NOT NULL
        );
        INSERT INTO students (id, name, subject, grade) VALUES
            (1, 'Anton', 'Math', 90),
            (2, 'Bella', 'Physics', 90),
            (3, 'Viktor', 'Chemistry', 90),
            (4, 'Galina', 'Math', 50),
            (5, 'Dmitry', 'Physics', 100);
        """.stripIndent();

    private static final String STUDENTS_4 = """
        CREATE TABLE students (
            id INT PRIMARY KEY,
            name TEXT NOT NULL,
            subject TEXT NOT NULL,
            grade INT NOT NULL
        );
        INSERT INTO students (id, name, subject, grade) VALUES
            (1, 'Irina', 'Math', 59),
            (2, 'Pavel', 'Math', 60),
            (3, 'Roman', 'Physics', 89),
            (4, 'Sofia', 'Physics', 90),
            (5, 'Timur', 'Chemistry', 74),
            (6, 'Clara', 'Math', 100);
        """.stripIndent();

    static List<TaskDef> tasks() {
        List<TaskDef> tasks = new ArrayList<>();
        tasks.addAll(employees());
        tasks.addAll(customersAndOrders());
        tasks.addAll(products());
        tasks.addAll(students());
        for (TaskDef task : tasks) {
            task.setOrderMatters(requiresOrder(task.getId(), task.getDescription()));
            task.setTests(expandDatasets(task));
        }
        return tasks;
    }

    private static List<TestCase> expandDatasets(TaskDef task) {
        List<TestCase> original = task.getTests();
        TestCase baseTest = original == null || original.isEmpty() ? null : original.get(0);
        List<String> datasets = datasetsFor(task.getSetupSql());
        List<TestCase> expanded = new ArrayList<>();
        for (int i = 0; i < datasets.size(); i++) {
            TestCase.TestCaseBuilder builder = TestCase.builder()
                .name("набор " + (i + 1))
                .args(List.of())
                .setupSql(datasets.get(i));
            if (i == 0 && baseTest != null) {
                builder.expected(baseTest.getExpected());
            }
            expanded.add(builder.build());
        }
        return expanded;
    }

    private static List<String> datasetsFor(String setupSql) {
        if (EMPLOYEES.equals(setupSql)) {
            return List.of(EMPLOYEES, EMPLOYEES_2, EMPLOYEES_3, EMPLOYEES_4);
        }
        if (CUSTOMERS_AND_ORDERS.equals(setupSql)) {
            return List.of(CUSTOMERS_AND_ORDERS, CUSTOMERS_AND_ORDERS_2,
                CUSTOMERS_AND_ORDERS_3, CUSTOMERS_AND_ORDERS_4);
        }
        if (PRODUCTS.equals(setupSql)) {
            return List.of(PRODUCTS, PRODUCTS_2, PRODUCTS_3, PRODUCTS_4);
        }
        if (STUDENTS.equals(setupSql)) {
            return List.of(STUDENTS, STUDENTS_2, STUDENTS_3, STUDENTS_4);
        }
        return setupSql == null ? List.of() : List.of(setupSql);
    }

    private static boolean requiresOrder(String id, String description) {
        if ("sql-string-agg".equals(id)) {
            return false;
        }
        String text = description == null ? "" : description.toLowerCase(Locale.ROOT);
        return text.contains("алфавит")
            || text.contains("сортир")
            || text.contains("по возрастанию")
            || text.contains("по убыванию")
            || text.contains("по имени")
            || text.contains("по цене")
            || text.contains("по категории")
            || text.contains("по предмету")
            || text.contains("по месяцу")
            || text.contains("по id")
            || text.contains("по department");
    }

    private static TaskDef.TaskDefBuilder task(String id, String title, String difficulty, String description) {
        return TaskDef.builder()
            .id(id)
            .title(title)
            .category("SQL")
            .difficulty(difficulty)
            .description(description)
            .language("sql")
            .signature("SQL · PostgreSQL 16")
            .methodName("")
            .paramTypes(List.of())
            .starterCode("-- Напишите SQL-запрос\nSELECT ");
    }

    private static TestCase test(String expected) {
        return TestCase.builder()
            .name("результат")
            .args(List.of())
            .expected(expected)
            .build();
    }

    private static List<TaskDef> employees() {
        return List.of(
            task("sql-select-names", "Все имена", "easy",
                "Верните имена всех сотрудников по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees ORDER BY name;")
                .tests(List.of(test("name=Anna; name=Ivan; name=Maria; name=Olga; name=Petr; name=Sergey")))
                .build(),

            task("sql-where-salary", "Зарплата от 90", "easy",
                "Верните имя и зарплату сотрудников с зарплатой не меньше 90. "
                    + "Сортируйте по зарплате по убыванию, затем по имени.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name, salary FROM employees WHERE salary >= 90 ORDER BY salary DESC, name;")
                .tests(List.of(test("name=Maria | salary=120; name=Anna | salary=100; name=Olga | salary=90")))
                .build(),

            task("sql-distinct-departments", "Уникальные отделы", "easy",
                "Верните список уникальных отделов по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT DISTINCT department FROM employees ORDER BY department;")
                .tests(List.of(test("department=HR; department=IT; department=Sales")))
                .build(),

            task("sql-between", "Зарплата между 70 и 100", "easy",
                "Верните имена сотрудников с зарплатой от 70 до 100 включительно, по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees WHERE salary BETWEEN 70 AND 100 ORDER BY name;")
                .tests(List.of(test("name=Anna; name=Ivan; name=Olga; name=Petr")))
                .build(),

            task("sql-in", "Отделы IT и HR", "easy",
                "Верните имена сотрудников из отделов IT и HR, по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees WHERE department IN ('IT', 'HR') ORDER BY name;")
                .tests(List.of(test("name=Anna; name=Ivan; name=Olga; name=Sergey")))
                .build(),

            task("sql-null", "Город не указан", "easy",
                "Верните имена сотрудников, у которых не указан город.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees WHERE city IS NULL ORDER BY name;")
                .tests(List.of(test("name=Petr")))
                .build(),

            task("sql-coalesce", "Город или unknown", "easy",
                "Верните имя и город. Если город NULL, выведите unknown. Колонку назовите city.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name, COALESCE(city, 'unknown') AS city FROM employees ORDER BY name;")
                .tests(List.of(test("name=Anna | city=Moscow; name=Ivan | city=Kazan; name=Maria | city=Moscow; "
                    + "name=Olga | city=Moscow; name=Petr | city=unknown; name=Sergey | city=Omsk")))
                .build(),

            task("sql-case", "Уровень зарплаты", "easy",
                "Верните имя и уровень: high при зарплате от 100, иначе normal. Колонку назовите level.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT name,
                           CASE WHEN salary >= 100 THEN 'high' ELSE 'normal' END AS level
                    FROM employees
                    ORDER BY name;
                    """)
                .tests(List.of(test("name=Anna | level=high; name=Ivan | level=normal; name=Maria | level=high; "
                    + "name=Olga | level=normal; name=Petr | level=normal; name=Sergey | level=normal")))
                .build(),

            task("sql-concat", "Подпись сотрудника", "easy",
                "Верните строку name (department) в колонке label, по алфавиту имён.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name || ' (' || department || ')' AS label FROM employees ORDER BY name;")
                .tests(List.of(test("label=Anna (IT); label=Ivan (HR); label=Maria (Sales); "
                    + "label=Olga (IT); label=Petr (Sales); label=Sergey (IT)")))
                .build(),

            task("sql-date-filter", "Наняты после 2022", "easy",
                "Верните имена сотрудников, нанятых 1 января 2022 года или позже, по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees WHERE hired_at >= DATE '2022-01-01' ORDER BY name;")
                .tests(List.of(test("name=Ivan; name=Petr; name=Sergey")))
                .build());
    }

    private static List<TaskDef> customersAndOrders() {
        return List.of(
            task("sql-count", "Количество сотрудников", "easy",
                "Верните количество сотрудников в колонке total.")
                .setupSql(EMPLOYEES)
                .solution("SELECT COUNT(*) AS total FROM employees;")
                .tests(List.of(test("total=6")))
                .build(),

            task("sql-sum", "Фонд зарплат", "easy",
                "Верните сумму всех зарплат в колонке total.")
                .setupSql(EMPLOYEES)
                .solution("SELECT SUM(salary) AS total FROM employees;")
                .tests(List.of(test("total=520")))
                .build(),

            task("sql-avg", "Средняя зарплата", "easy",
                "Верните среднюю зарплату, округлённую до двух знаков, в колонке avg_salary.")
                .setupSql(EMPLOYEES)
                .solution("SELECT ROUND(AVG(salary), 2) AS avg_salary FROM employees;")
                .tests(List.of(test("avg_salary=86.67")))
                .build(),

            task("sql-min-max", "Минимум и максимум", "easy",
                "Верните минимальную и максимальную зарплату в колонках min_salary и max_salary.")
                .setupSql(EMPLOYEES)
                .solution("SELECT MIN(salary) AS min_salary, MAX(salary) AS max_salary FROM employees;")
                .tests(List.of(test("min_salary=60 | max_salary=120")))
                .build(),

            task("sql-count-by-department", "Сотрудники по отделам", "easy",
                "Посчитайте количество сотрудников в каждом отделе: department и cnt, по алфавиту отделов.")
                .setupSql(EMPLOYEES)
                .solution("SELECT department, COUNT(*) AS cnt FROM employees GROUP BY department ORDER BY department;")
                .tests(List.of(test("department=HR | cnt=1; department=IT | cnt=3; department=Sales | cnt=2")))
                .build(),

            task("sql-sum-by-department", "Фонд по отделам", "easy",
                "Просуммируйте зарплаты по отделам: department и total, по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT department, SUM(salary) AS total FROM employees GROUP BY department ORDER BY department;")
                .tests(List.of(test("department=HR | total=80; department=IT | total=250; department=Sales | total=190")))
                .build(),

            task("sql-avg-by-department", "Средняя по отделам", "middle",
                "Посчитайте средний оклад по отделам, округлённый до двух знаков: department и "
                    + "avg_salary, по алфавиту отделов.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT department, ROUND(AVG(salary), 2) AS avg_salary
                    FROM employees
                    GROUP BY department
                    ORDER BY department;
                    """)
                .tests(List.of(test("department=HR | avg_salary=80.00; department=IT | avg_salary=83.33; "
                    + "department=Sales | avg_salary=95.00")))
                .build(),

            task("sql-having", "Отделы с несколькими сотрудниками", "middle",
                "Верните department и cnt только для отделов, где больше одного сотрудника, по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT department, COUNT(*) AS cnt
                    FROM employees
                    GROUP BY department
                    HAVING COUNT(*) > 1
                    ORDER BY department;
                    """)
                .tests(List.of(test("department=IT | cnt=3; department=Sales | cnt=2")))
                .build(),

            task("sql-group-coalesce", "Группы по городу", "middle",
                "Сгруппируйте сотрудников по городу, заменив NULL на Unknown. "
                    + "Верните city и cnt, по алфавиту города.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT COALESCE(city, 'Unknown') AS city, COUNT(*) AS cnt
                    FROM employees
                    GROUP BY COALESCE(city, 'Unknown')
                    ORDER BY city;
                    """)
                .tests(List.of(test("city=Kazan | cnt=1; city=Moscow | cnt=3; city=Omsk | cnt=1; city=Unknown | cnt=1")))
                .build(),

            task("sql-paid-total", "Сумма оплаченных заказов", "easy",
                "Просуммируйте amount заказов со статусом PAID в колонке total.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("SELECT SUM(amount) AS total FROM orders WHERE status = 'PAID';")
                .tests(List.of(test("total=200")))
                .build(),

            task("sql-count-by-status", "Заказы по статусам", "easy",
                "Посчитайте количество заказов по статусам: status и cnt, по алфавиту.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("SELECT status, COUNT(*) AS cnt FROM orders GROUP BY status ORDER BY status;")
                .tests(List.of(test("status=CANCELLED | cnt=1; status=NEW | cnt=2; status=PAID | cnt=3")))
                .build(),

            task("sql-order-avg", "Средний чек", "easy",
                "Верните среднюю сумму заказа, округлённую до двух знаков, в колонке avg_amount.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("SELECT ROUND(AVG(amount), 2) AS avg_amount FROM orders;")
                .tests(List.of(test("avg_amount=100.00")))
                .build(),

            task("sql-orders-per-customer", "Заказы по клиентам", "middle",
                "Верните имя клиента и количество его заказов (cnt), включая клиентов без заказов. "
                    + "Сортируйте по имени.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT c.name, COUNT(o.id) AS cnt
                    FROM customers c
                    LEFT JOIN orders o ON o.customer_id = c.id
                    GROUP BY c.name
                    ORDER BY c.name;
                    """)
                .tests(List.of(test("name=Anna | cnt=2; name=Ivan | cnt=2; name=Maria | cnt=0; name=Olga | cnt=2")))
                .build(),

            task("sql-total-by-customer", "Сумма по клиентам", "middle",
                "Верните имя клиента и сумму его заказов (total), заменив NULL на 0. Сортируйте по имени.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT c.name, COALESCE(SUM(o.amount), 0) AS total
                    FROM customers c
                    LEFT JOIN orders o ON o.customer_id = c.id
                    GROUP BY c.name
                    ORDER BY c.name;
                    """)
                .tests(List.of(test("name=Anna | total=170; name=Ivan | total=80; name=Maria | total=0; name=Olga | total=350")))
                .build(),

            task("sql-having-total", "Клиенты с суммой больше 100", "middle",
                "Верните имя клиента и сумму его заказов (total), оставив только суммы больше 100. "
                    + "Сортируйте по имени.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT c.name, SUM(o.amount) AS total
                    FROM customers c
                    JOIN orders o ON o.customer_id = c.id
                    GROUP BY c.name
                    HAVING SUM(o.amount) > 100
                    ORDER BY c.name;
                    """)
                .tests(List.of(test("name=Anna | total=170; name=Olga | total=350")))
                .build(),

            task("sql-paid-by-month", "Оплаты по месяцам", "middle",
                "Для оплаченных заказов верните номер месяца (month) и сумму (total), по возрастанию месяца.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT EXTRACT(MONTH FROM created_at) AS month, SUM(amount) AS total
                    FROM orders
                    WHERE status = 'PAID'
                    GROUP BY EXTRACT(MONTH FROM created_at)
                    ORDER BY month;
                    """)
                .tests(List.of(test("month=1 | total=100; month=2 | total=70; month=3 | total=30")))
                .build());
    }

    private static List<TaskDef> products() {
        return List.of(
            task("sql-join-details", "Заказы с клиентами", "middle",
                "Верните имя клиента и сумму заказа (name, amount) для всех заказов. "
                    + "Сортируйте по имени, затем по сумме.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT c.name, o.amount
                    FROM customers c
                    JOIN orders o ON o.customer_id = c.id
                    ORDER BY c.name, o.amount;
                    """)
                .tests(List.of(test("name=Anna | amount=70; name=Anna | amount=100; name=Ivan | amount=30; "
                    + "name=Ivan | amount=50; name=Olga | amount=150; name=Olga | amount=200")))
                .build(),

            task("sql-left-join-missing", "Клиенты без заказов", "middle",
                "Верните имя клиента, у которого нет ни одного заказа.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT c.name
                    FROM customers c
                    LEFT JOIN orders o ON o.customer_id = c.id
                    WHERE o.id IS NULL
                    ORDER BY c.name;
                    """)
                .tests(List.of(test("name=Maria")))
                .build(),

            task("sql-above-average-order", "Заказы выше среднего", "middle",
                "Верните id и amount заказов, сумма которых больше средней суммы по всем заказам. "
                    + "Сортируйте по id.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT id, amount
                    FROM orders
                    WHERE amount > (SELECT AVG(amount) FROM orders)
                    ORDER BY id;
                    """)
                .tests(List.of(test("id=4 | amount=200; id=6 | amount=150")))
                .build(),

            task("sql-above-department-average", "Выше средней по отделу", "middle",
                "Верните name, department, salary сотрудников с зарплатой выше средней по их отделу. "
                    + "Сортируйте по имени.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT e.name, e.department, e.salary
                    FROM employees e
                    WHERE e.salary > (
                        SELECT AVG(e2.salary)
                        FROM employees e2
                        WHERE e2.department = e.department
                    )
                    ORDER BY e.name;
                    """)
                .tests(List.of(test("name=Anna | department=IT | salary=100; "
                    + "name=Maria | department=Sales | salary=120; name=Olga | department=IT | salary=90")))
                .build(),

            task("sql-second-salary", "Вторая зарплата", "middle",
                "Верните вторую по величине различную зарплату в колонке second_salary. "
                    + "Если такой зарплаты нет, верните NULL.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT MAX(salary) AS second_salary
                    FROM employees
                    WHERE salary < (SELECT MAX(salary) FROM employees);
                    """)
                .tests(List.of(test("second_salary=100")))
                .build(),

            task("sql-max-order-customer", "Клиент с максимальным заказом", "middle",
                "Верните имя клиента, сделавшего заказ с максимальной суммой. Если максимальных заказов "
                    + "несколько, верните имена всех таких клиентов без повторов, по алфавиту.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT DISTINCT c.name
                    FROM customers c
                    JOIN orders o ON o.customer_id = c.id
                    WHERE o.amount = (SELECT MAX(amount) FROM orders)
                    ORDER BY c.name;
                    """)
                .tests(List.of(test("name=Olga")))
                .build(),

            task("sql-departments-many", "Отделы с несколькими сотрудниками", "middle",
                "Верните name и department сотрудников из отделов, где больше одного человека. "
                    + "Сортируйте по имени.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT name, department
                    FROM employees
                    WHERE department IN (
                        SELECT department
                        FROM employees
                        GROUP BY department
                        HAVING COUNT(*) > 1
                    )
                    ORDER BY name;
                    """)
                .tests(List.of(test("name=Anna | department=IT; name=Maria | department=Sales; "
                    + "name=Olga | department=IT; name=Petr | department=Sales; name=Sergey | department=IT")))
                .build(),

            task("sql-exists-paid", "Клиенты с оплаченными заказами", "middle",
                "Верните имена клиентов, у которых есть хотя бы один заказ со статусом PAID. "
                    + "Сортируйте по имени.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT c.name
                    FROM customers c
                    WHERE EXISTS (
                        SELECT 1 FROM orders o
                        WHERE o.customer_id = c.id AND o.status = 'PAID'
                    )
                    ORDER BY c.name;
                    """)
                .tests(List.of(test("name=Anna; name=Ivan")))
                .build(),

            task("sql-product-in-stock", "Товары в наличии", "easy",
                "Верните name и stock товаров с остатком больше нуля, по имени.")
                .setupSql(PRODUCTS)
                .solution("SELECT name, stock FROM products WHERE stock > 0 ORDER BY name;")
                .tests(List.of(test("name=Book | stock=3; name=Laptop | stock=2; name=Mouse | stock=5; "
                    + "name=Notebook | stock=10")))
                .build(),

            task("sql-product-category-count", "Товары по категориям", "easy",
                "Посчитайте количество товаров в каждой категории: category и cnt, по категории.")
                .setupSql(PRODUCTS)
                .solution("SELECT category, COUNT(*) AS cnt FROM products GROUP BY category ORDER BY category;")
                .tests(List.of(test("category=edu | cnt=1; category=electronics | cnt=2; category=office | cnt=2")))
                .build(),

            task("sql-product-inventory", "Стоимость склада", "middle",
                "Посчитайте суммарную стоимость склада price * stock в колонке total.")
                .setupSql(PRODUCTS)
                .solution("SELECT SUM(price * stock) AS total FROM products;")
                .tests(List.of(test("total=2208.98")))
                .build(),

            task("sql-product-average-price", "Средняя цена", "easy",
                "Верните среднюю цену, округлённую до двух знаков, в колонке avg_price.")
                .setupSql(PRODUCTS)
                .solution("SELECT ROUND(AVG(price), 2) AS avg_price FROM products;")
                .tests(List.of(test("avg_price=208.60")))
                .build(),

            task("sql-product-cheap", "Товары дешевле 20", "easy",
                "Верните name и price товаров с ценой меньше 20, по цене.")
                .setupSql(PRODUCTS)
                .solution("SELECT name, price FROM products WHERE price < 20 ORDER BY price;")
                .tests(List.of(test("name=Pen | price=2.00; name=Notebook | price=5.00; name=Book | price=10.50")))
                .build()
        );
    }

    private static List<TaskDef> students() {
        return List.of(
            task("sql-student-average", "Средняя оценка", "easy",
                "Верните среднюю оценку, округлённую до двух знаков, в колонке avg_grade.")
                .setupSql(STUDENTS)
                .solution("SELECT ROUND(AVG(grade), 2) AS avg_grade FROM students;")
                .tests(List.of(test("avg_grade=80.00")))
                .build(),

            task("sql-student-by-subject", "Средняя по предметам", "middle",
                "Верните subject и среднюю оценку avg_grade, округлённую до двух знаков, по предмету.")
                .setupSql(STUDENTS)
                .solution("SELECT subject, ROUND(AVG(grade), 2) AS avg_grade FROM students GROUP BY subject ORDER BY subject;")
                .tests(List.of(test("subject=Chemistry | avg_grade=60.00; subject=Math | avg_grade=85.00; "
                    + "subject=Physics | avg_grade=82.50")))
                .build(),

            task("sql-student-honors", "Отличники", "easy",
                "Верните имена студентов с оценкой 90 и выше, по алфавиту.")
                .setupSql(STUDENTS)
                .solution("SELECT name FROM students WHERE grade >= 90 ORDER BY name;")
                .tests(List.of(test("name=Anna; name=Olga")))
                .build(),

            task("sql-string-agg", "Имена через запятую", "middle",
                "Для каждого отдела верните department и names — имена сотрудников через запятую, "
                    + "отсортированные по имени.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT department, STRING_AGG(name, ', ' ORDER BY name) AS names
                    FROM employees
                    GROUP BY department
                    ORDER BY department;
                    """)
                .tests(List.of(test("department=HR | names=Ivan; department=IT | names=Anna, Olga, Sergey; "
                    + "department=Sales | names=Maria, Petr")))
                .build(),

            task("sql-ilike", "Поиск без учёта регистра", "easy",
                "Верните имена сотрудников, содержащие ar без учёта регистра, по алфавиту.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees WHERE name ILIKE '%ar%' ORDER BY name;")
                .tests(List.of(test("name=Maria")))
                .build(),

            task("sql-filter", "FILTER по статусам", "middle",
                "Верните paid — количество PAID-заказов и new_orders — количество NEW-заказов.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT COUNT(*) FILTER (WHERE status = 'PAID') AS paid,
                           COUNT(*) FILTER (WHERE status = 'NEW') AS new_orders
                    FROM orders;
                    """)
                .tests(List.of(test("paid=3 | new_orders=2")))
                .build(),

            task("sql-distinct-on", "Последний заказ клиента", "middle",
                "Для каждого клиента верните customer_id, id и created_at его последнего по created_at "
                    + "заказа. Сортируйте по customer_id; в тестовых данных даты заказов различны.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT DISTINCT ON (customer_id) customer_id, id, created_at
                    FROM orders
                    ORDER BY customer_id, created_at DESC;
                    """)
                .tests(List.of(test("customer_id=1 | id=3 | created_at=2024-02-01; "
                    + "customer_id=2 | id=5 | created_at=2024-03-01; "
                    + "customer_id=3 | id=6 | created_at=2024-03-05")))
                .build(),

            task("sql-to-char", "Заказы по месяцам", "middle",
                "Верните месяц в формате YYYY-MM (month) и количество заказов (cnt), по месяцу.")
                .setupSql(CUSTOMERS_AND_ORDERS)
                .solution("""
                    SELECT TO_CHAR(created_at, 'YYYY-MM') AS month, COUNT(*) AS cnt
                    FROM orders
                    GROUP BY TO_CHAR(created_at, 'YYYY-MM')
                    ORDER BY month;
                    """)
                .tests(List.of(test("month=2024-01 | cnt=2; month=2024-02 | cnt=2; month=2024-03 | cnt=2")))
                .build(),

            task("sql-is-distinct-from", "Города кроме Москвы", "easy",
                "Верните имена сотрудников, которые не живут в Moscow, включая сотрудников без указанного города. "
                    + "Сортируйте по имени.")
                .setupSql(EMPLOYEES)
                .solution("SELECT name FROM employees WHERE city IS DISTINCT FROM 'Moscow' ORDER BY name;")
                .tests(List.of(test("name=Ivan; name=Petr; name=Sergey")))
                .build(),

            task("sql-cte", "CTE: высокие зарплаты", "middle",
                "Верните name и salary сотрудников с зарплатой от 90. "
                    + "Сортируйте по зарплате по убыванию, затем по имени.")
                .setupSql(EMPLOYEES)
                .solution("""
                    WITH high AS (
                        SELECT name, salary
                        FROM employees
                        WHERE salary >= 90
                    )
                    SELECT name, salary
                    FROM high
                    ORDER BY salary DESC, name;
                    """)
                .tests(List.of(test("name=Maria | salary=120; name=Anna | salary=100; name=Olga | salary=90")))
                .build(),

            task("sql-window-row-number", "Окно: номер в отделе", "middle",
                "Верните name, department, salary и номер сотрудника внутри его отдела (rn). "
                    + "Номер 1 — самая высокая зарплата; при равной зарплате сортируйте по имени. "
                    + "Результат сортируйте по department, затем по rn.")
                .setupSql(EMPLOYEES)
                .solution("""
                    SELECT name, department, salary,
                           ROW_NUMBER() OVER (
                               PARTITION BY department
                               ORDER BY salary DESC, name
                           ) AS rn
                    FROM employees
                    ORDER BY department, rn;
                    """)
                .tests(List.of(test("name=Ivan | department=HR | salary=80 | rn=1; "
                    + "name=Anna | department=IT | salary=100 | rn=1; "
                    + "name=Olga | department=IT | salary=90 | rn=2; "
                    + "name=Sergey | department=IT | salary=60 | rn=3; "
                    + "name=Maria | department=Sales | salary=120 | rn=1; "
                    + "name=Petr | department=Sales | salary=70 | rn=2")))
                .build());
    }
}

