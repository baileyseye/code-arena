package io.codearena.web;

import java.util.ArrayList;
import java.util.List;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TaskDef.TestCase;

/**
 * Stream-задачи по коллекциям объектов. В каждом решении объявлены вложенные
 * классы-сущности (User, Employee, Order, Product, Student), поэтому тренируется
 * работа с полями, фильтрами, группировками и агрегациями, как в реальном коде.
 */
final class ObjectStreamTasks {

    private ObjectStreamTasks() {
    }

    private static final String USER_HEADER = """
        public class Solution {

            public static class User {
                public String name;
                public int age;
                public String city;
                public boolean active;
            }
        """.stripIndent();

    private static final String EMPLOYEE_HEADER = """
        public class Solution {

            public static class Employee {
                public String name;
                public String department;
                public int salary;
                public int experience;
            }
        """.stripIndent();

    private static final String ORDER_HEADER = """
        public class Solution {

            public static class Order {
                public String id;
                public String customer;
                public int amount;
                public String status;
            }
        """.stripIndent();

    private static final String PRODUCT_HEADER = """
        public class Solution {

            public static class Product {
                public String name;
                public String category;
                public double price;
                public int stock;
            }
        """.stripIndent();

    private static final String STUDENT_HEADER = """
        public class Solution {

            public static class Student {
                public String name;
                public String subject;
                public int grade;
            }
        """.stripIndent();

    static List<TaskDef> tasks() {
        List<TaskDef> tasks = new ArrayList<>();
        tasks.addAll(users());
        tasks.addAll(employees());
        tasks.addAll(orders());
        tasks.addAll(products());
        tasks.addAll(students());
        return tasks;
    }

    private static TestCase test(String name, String expected, String... args) {
        return TestCase.builder()
            .name(name)
            .args(List.of(args))
            .expected(expected)
            .build();
    }

    private static TaskDef.TaskDefBuilder task(String id, String title, String difficulty,
                                               String signature, String methodName,
                                               List<String> paramTypes, String description) {
        return TaskDef.builder()
            .id(id)
            .title(title)
            .category("Стримы из объектов")
            .difficulty(difficulty)
            .description(description)
            .signature(signature)
            .methodName(methodName)
            .paramTypes(paramTypes);
    }

    private static String starter(String header, String imports, String signature, String returnValue) {
        String head = imports == null || imports.isBlank() ? "" : imports.stripIndent().stripTrailing() + "\n\n";
        return head + header + "\n    public static " + signature + " {\n"
            + "        // ваш код\n"
            + "        return " + returnValue + ";\n"
            + "    }\n}\n";
    }

    private static String solution(String header, String imports, String body) {
        String head = imports == null || imports.isBlank() ? "" : imports.stripIndent().stripTrailing() + "\n\n";
        return head + header + "\n" + body.stripIndent().stripTrailing().indent(4) + "}\n";
    }

    private static List<TaskDef> users() {
        return List.of(
            task("os-user-names", "Имена пользователей", "easy",
                "List<String> userNames(List<User> users)", "userNames", List.of("List<User>"),
                "Верните имена всех пользователей в исходном порядке.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "List<String> userNames(List<User> users)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static List<String> userNames(List<User> users) {
                        return users.stream().map(user -> user.name).toList();
                    }
                    """))
                .tests(List.of(
                    test("два", "[Anna, Ivan]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-user-adults", "Совершеннолетние", "easy",
                "List<String> adultNames(List<User> users)", "adultNames", List.of("List<User>"),
                "Верните имена пользователей, которым 18 лет или больше, в исходном порядке.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "List<String> adultNames(List<User> users)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static List<String> adultNames(List<User> users) {
                        return users.stream()
                            .filter(user -> user.age >= 18)
                            .map(user -> user.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("двое взрослых", "[Anna, Olga]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Olga', age: 22, city: 'Moscow', active: true}]"),
                    test("все дети", "[]", "[{name: 'Ivan', age: 10, city: 'Kazan', active: true}]")))
                .build(),

            task("os-user-active-names", "Имена активных", "easy",
                "List<String> activeNames(List<User> users)", "activeNames", List.of("List<User>"),
                "Верните имена только активных пользователей.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "List<String> activeNames(List<User> users)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static List<String> activeNames(List<User> users) {
                        return users.stream()
                            .filter(user -> user.active)
                            .map(user -> user.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("один активный", "[Anna]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}]"),
                    test("никто", "[]", "[{name: 'Ivan', age: 17, city: 'Kazan', active: false}]")))
                .build(),

            task("os-user-unique-cities", "Уникальные города", "easy",
                "List<String> uniqueCities(List<User> users)", "uniqueCities", List.of("List<User>"),
                "Верните уникальные города пользователей по алфавиту.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "List<String> uniqueCities(List<User> users)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static List<String> uniqueCities(List<User> users) {
                        return users.stream()
                            .map(user -> user.city)
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два города", "[Kazan, Moscow]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Olga', age: 22, city: 'Moscow', active: true}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-user-average-age", "Средний возраст", "easy",
                "double averageAge(List<User> users)", "averageAge", List.of("List<User>"),
                "Посчитайте средний возраст пользователей. Для пустого списка верните 0.0.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "double averageAge(List<User> users)", "0.0"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static double averageAge(List<User> users) {
                        return users.stream()
                            .mapToInt(user -> user.age)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("два возраста", "25.0", "[{name: 'Anna', age: 20, city: 'Moscow', active: true}, {name: 'Ivan', age: 30, city: 'Kazan', active: false}]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("os-user-oldest-name", "Самый старший", "easy",
                "String oldestName(List<User> users)", "oldestName", List.of("List<User>"),
                "Верните имя самого старшего пользователя. Для пустого списка верните пустую строку. "
                    + "При равном возрасте — имя первого в списке.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "String oldestName(List<User> users)", "\"\""))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static String oldestName(List<User> users) {
                        return users.stream()
                            .max((first, second) -> Integer.compare(first.age, second.age))
                            .map(user -> user.name)
                            .orElse("");
                    }
                    """))
                .tests(List.of(
                    test("Иван старше", "Ivan", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 40, city: 'Kazan', active: false}]"),
                    test("пусто", "", "[]")))
                .build(),

            task("os-user-count-by-city", "Количество по городам", "easy",
                "Map<String, Long> countByCity(List<User> users)", "countByCity", List.of("List<User>"),
                "Посчитайте количество пользователей в каждом городе. Ключи (города) должны идти по алфавиту.")
                .starterCode(starter(USER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Long> countByCity(List<User> users)", "Map.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countByCity(List<User> users) {
                        return users.stream()
                            .collect(Collectors.groupingBy(
                                user -> user.city,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("Москва и Казань", "{Kazan=1, Moscow=2}", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Olga', age: 22, city: 'Moscow', active: true}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-user-names-by-city", "Имена по городам", "middle",
                "Map<String, List<String>> namesByCity(List<User> users)", "namesByCity", List.of("List<User>"),
                "Сгруппируйте имена по городам. Ключи по алфавиту, имена внутри групп тоже по алфавиту.")
                .starterCode(starter(USER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, List<String>> namesByCity(List<User> users)", "Map.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, List<String>> namesByCity(List<User> users) {
                        return users.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                user -> user.city,
                                TreeMap::new,
                                Collectors.mapping(user -> user.name, Collectors.toList())));
                    }
                    """))
                .tests(List.of(
                    test("по городам", "{Kazan=[Ivan], Moscow=[Anna, Olga]}", "[{name: 'Olga', age: 22, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Anna', age: 30, city: 'Moscow', active: true}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-user-name-lengths", "Длины имён", "easy",
                "List<Integer> nameLengths(List<User> users)", "nameLengths", List.of("List<User>"),
                "Верните длины имён пользователей в исходном порядке.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "List<Integer> nameLengths(List<User> users)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static List<Integer> nameLengths(List<User> users) {
                        return users.stream()
                            .map(user -> user.name.length())
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("Anna и Ivan", "[4, 4]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}]"),
                    test("Al и Bob", "[2, 3]", "[{name: 'Al', age: 20, city: 'Moscow', active: true}, {name: 'Bob', age: 21, city: 'Kazan', active: false}]")))
                .build(),

            task("os-user-sort-names-by-age", "Имена по возрасту", "easy",
                "List<String> namesByAge(List<User> users)", "namesByAge", List.of("List<User>"),
                "Отсортируйте имена по возрасту по возрастанию. При равном возрасте — по имени.")
                .starterCode(starter(USER_HEADER, "import java.util.Comparator;\nimport java.util.List;", "List<String> namesByAge(List<User> users)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.Comparator;\nimport java.util.List;", """
                    public static List<String> namesByAge(List<User> users) {
                        return users.stream()
                            .sorted(Comparator.comparingInt((User user) -> user.age)
                                .thenComparing(user -> user.name))
                            .map(user -> user.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("по возрасту", "[Ivan, Olga, Anna]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Olga', age: 22, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-user-count-active", "Сколько активных", "easy",
                "long countActive(List<User> users)", "countActive", List.of("List<User>"),
                "Посчитайте количество активных пользователей.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "long countActive(List<User> users)", "0"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static long countActive(List<User> users) {
                        return users.stream()
                            .filter(user -> user.active)
                            .count();
                    }
                    """))
                .tests(List.of(
                    test("два активных", "2", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Olga', age: 22, city: 'Moscow', active: true}]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("os-user-names-starting-with", "Имена на букву", "easy",
                "List<String> namesStartingWith(List<User> users, String prefix)", "namesStartingWith", List.of("List<User>", "String"),
                "Верните имена, начинающиеся с prefix, в исходном порядке.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "List<String> namesStartingWith(List<User> users, String prefix)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static List<String> namesStartingWith(List<User> users, String prefix) {
                        return users.stream()
                            .map(user -> user.name)
                            .filter(name -> name.startsWith(prefix))
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("на A", "[Anna]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Olga', age: 22, city: 'Moscow', active: true}]", "'A'"),
                    test("нет", "[]", "[{name: 'Ivan', age: 17, city: 'Kazan', active: false}]", "'Z'")))
                .build(),

            task("os-user-any-adult", "Есть ли взрослый", "easy",
                "boolean anyAdult(List<User> users)", "anyAdult", List.of("List<User>"),
                "Верните true, если хотя бы один пользователь совершеннолетний.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "boolean anyAdult(List<User> users)", "false"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static boolean anyAdult(List<User> users) {
                        return users.stream().anyMatch(user -> user.age >= 18);
                    }
                    """))
                .tests(List.of(
                    test("есть", "true", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}]"),
                    test("нет", "false", "[{name: 'Ivan', age: 10, city: 'Kazan', active: false}]")))
                .build(),

            task("os-user-all-active", "Все активны", "easy",
                "boolean allActive(List<User> users)", "allActive", List.of("List<User>"),
                "Верните true, если все пользователи активны. Пустой список считается подходящим.")
                .starterCode(starter(USER_HEADER, "import java.util.List;", "boolean allActive(List<User> users)", "false"))
                .solution(solution(USER_HEADER, "import java.util.List;", """
                    public static boolean allActive(List<User> users) {
                        return users.stream().allMatch(user -> user.active);
                    }
                    """))
                .tests(List.of(
                    test("не все", "false", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}]"),
                    test("пусто", "true", "[]")))
                .build(),

            task("os-user-top-oldest", "Самые старшие", "middle",
                "List<String> topOldest(List<User> users, int n)", "topOldest", List.of("List<User>", "int"),
                "Верните имена n самых старших пользователей. При равном возрасте — по алфавиту.")
                .starterCode(starter(USER_HEADER, "import java.util.Comparator;\nimport java.util.List;", "List<String> topOldest(List<User> users, int n)", "List.of()"))
                .solution(solution(USER_HEADER, "import java.util.Comparator;\nimport java.util.List;", """
                    public static List<String> topOldest(List<User> users, int n) {
                        return users.stream()
                            .sorted(Comparator.comparingInt((User user) -> user.age).reversed()
                                .thenComparing(user -> user.name))
                            .limit(Math.max(n, 0))
                            .map(user -> user.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("топ-2", "[Anna, Olga]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}, {name: 'Ivan', age: 17, city: 'Kazan', active: false}, {name: 'Olga', age: 22, city: 'Moscow', active: true}]", "2"),
                    test("n = 0", "[]", "[{name: 'Anna', age: 30, city: 'Moscow', active: true}]", "0")))
                .build());
    }

    private static List<TaskDef> employees() {
        return List.of(
            task("os-employee-names", "Имена сотрудников", "easy",
                "List<String> employeeNames(List<Employee> employees)", "employeeNames", List.of("List<Employee>"),
                "Верните имена всех сотрудников в исходном порядке.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;", "List<String> employeeNames(List<Employee> employees)", "List.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;", """
                    public static List<String> employeeNames(List<Employee> employees) {
                        return employees.stream().map(employee -> employee.name).toList();
                    }
                    """))
                .tests(List.of(
                    test("два", "[Anna, Ivan]", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-employee-average-salary", "Средняя зарплата", "easy",
                "double averageSalary(List<Employee> employees)", "averageSalary", List.of("List<Employee>"),
                "Посчитайте среднюю зарплату. Для пустого списка верните 0.0.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;", "double averageSalary(List<Employee> employees)", "0.0"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;", """
                    public static double averageSalary(List<Employee> employees) {
                        return employees.stream()
                            .mapToInt(employee -> employee.salary)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("100 и 80", "90.0", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("os-employee-names-by-department", "Имена по отделам", "middle",
                "Map<String, List<String>> namesByDepartment(List<Employee> employees)", "namesByDepartment", List.of("List<Employee>"),
                "Сгруппируйте имена по отделам. Ключи и имена внутри групп по алфавиту.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, List<String>> namesByDepartment(List<Employee> employees)", "Map.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
                        return employees.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                employee -> employee.department,
                                TreeMap::new,
                                Collectors.mapping(employee -> employee.name, Collectors.toList())));
                    }
                    """))
                .tests(List.of(
                    test("IT и HR", "{HR=[Ivan], IT=[Anna, Olga]}", "[{name: 'Olga', department: 'IT', salary: 90, experience: 3}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Anna', department: 'IT', salary: 100, experience: 5}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-employee-salary-by-department", "Фонд по отделам", "middle",
                "Map<String, Integer> salaryByDepartment(List<Employee> employees)", "salaryByDepartment", List.of("List<Employee>"),
                "Просуммируйте зарплаты по отделам. Ключи (отделы) должны идти по алфавиту.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Integer> salaryByDepartment(List<Employee> employees)", "Map.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Integer> salaryByDepartment(List<Employee> employees) {
                        return employees.stream()
                            .collect(Collectors.groupingBy(
                                employee -> employee.department,
                                TreeMap::new,
                                Collectors.summingInt(employee -> employee.salary)));
                    }
                    """))
                .tests(List.of(
                    test("суммы", "{HR=80, IT=190}", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Olga', department: 'IT', salary: 90, experience: 3}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-employee-top-earners", "Топ зарплат", "middle",
                "List<String> topEarners(List<Employee> employees, int n)", "topEarners", List.of("List<Employee>", "int"),
                "Верните имена n сотрудников с самой высокой зарплатой. При равенстве — по алфавиту.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.Comparator;\nimport java.util.List;", "List<String> topEarners(List<Employee> employees, int n)", "List.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.Comparator;\nimport java.util.List;", """
                    public static List<String> topEarners(List<Employee> employees, int n) {
                        return employees.stream()
                            .sorted(Comparator.comparingInt((Employee employee) -> employee.salary).reversed()
                                .thenComparing(employee -> employee.name))
                            .limit(n)
                            .map(employee -> employee.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("топ-2", "[Anna, Olga]", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Olga', department: 'IT', salary: 90, experience: 3}]", "2"),
                    test("n = 0", "[]", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}]", "0")))
                .build(),

            task("os-employee-count-by-department", "Количество по отделам", "easy",
                "Map<String, Long> countByDepartment(List<Employee> employees)", "countByDepartment", List.of("List<Employee>"),
                "Посчитайте количество сотрудников в каждом отделе. Ключи (отделы) должны идти по алфавиту.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Long> countByDepartment(List<Employee> employees)", "Map.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countByDepartment(List<Employee> employees) {
                        return employees.stream()
                            .collect(Collectors.groupingBy(
                                employee -> employee.department,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("HR и IT", "{HR=1, IT=2}", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Olga', department: 'IT', salary: 90, experience: 3}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-employee-highest-paid-name", "Самый высокооплачиваемый", "easy",
                "String highestPaidName(List<Employee> employees)", "highestPaidName", List.of("List<Employee>"),
                "Верните имя сотрудника с максимальной зарплатой. Для пустого списка верните пустую "
                    + "строку. При равной зарплате — имя первого в списке.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;", "String highestPaidName(List<Employee> employees)", "\"\""))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;", """
                    public static String highestPaidName(List<Employee> employees) {
                        return employees.stream()
                            .max((first, second) -> Integer.compare(first.salary, second.salary))
                            .map(employee -> employee.name)
                            .orElse("");
                    }
                    """))
                .tests(List.of(
                    test("Anna", "Anna", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}]"),
                    test("пусто", "", "[]")))
                .build(),

            task("os-employee-names-by-salary-desc", "Имена по убыванию зарплаты", "easy",
                "List<String> namesBySalaryDesc(List<Employee> employees)", "namesBySalaryDesc", List.of("List<Employee>"),
                "Верните имена сотрудников от самой высокой зарплаты к самой низкой. "
                    + "При равной зарплате сохраняется исходный порядок.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.Comparator;\nimport java.util.List;", "List<String> namesBySalaryDesc(List<Employee> employees)", "List.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.Comparator;\nimport java.util.List;", """
                    public static List<String> namesBySalaryDesc(List<Employee> employees) {
                        return employees.stream()
                            .sorted(Comparator.comparingInt((Employee employee) -> employee.salary).reversed())
                            .map(employee -> employee.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("по зарплате", "[Anna, Olga, Ivan]", "[{name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Olga', department: 'IT', salary: 90, experience: 3}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-employee-experienced-names", "Опытные сотрудники", "easy",
                "List<String> experiencedNames(List<Employee> employees, int minExperience)", "experiencedNames", List.of("List<Employee>", "int"),
                "Верните имена сотрудников с опытом не меньше minExperience в исходном порядке.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;", "List<String> experiencedNames(List<Employee> employees, int minExperience)", "List.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;", """
                    public static List<String> experiencedNames(List<Employee> employees, int minExperience) {
                        return employees.stream()
                            .filter(employee -> employee.experience >= minExperience)
                            .map(employee -> employee.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("опыт 3+", "[Anna, Olga]", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Olga', department: 'IT', salary: 90, experience: 3}]", "3"),
                    test("никто", "[]", "[{name: 'Ivan', department: 'HR', salary: 80, experience: 2}]", "5")))
                .build(),

            task("os-employee-departments", "Уникальные отделы", "easy",
                "List<String> departments(List<Employee> employees)", "departments", List.of("List<Employee>"),
                "Верните уникальные названия отделов по алфавиту.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;", "List<String> departments(List<Employee> employees)", "List.of()"))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;", """
                    public static List<String> departments(List<Employee> employees) {
                        return employees.stream()
                            .map(employee -> employee.department)
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два отдела", "[HR, IT]", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}, {name: 'Olga', department: 'IT', salary: 90, experience: 3}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-employee-lowest-paid-name", "Самый низкооплачиваемый", "easy",
                "String lowestPaidName(List<Employee> employees)", "lowestPaidName", List.of("List<Employee>"),
                "Верните имя сотрудника с минимальной зарплатой. Для пустого списка верните пустую "
                    + "строку. При равной зарплате — имя первого в списке.")
                .starterCode(starter(EMPLOYEE_HEADER, "import java.util.List;", "String lowestPaidName(List<Employee> employees)", "\"\""))
                .solution(solution(EMPLOYEE_HEADER, "import java.util.List;", """
                    public static String lowestPaidName(List<Employee> employees) {
                        return employees.stream()
                            .min((first, second) -> Integer.compare(first.salary, second.salary))
                            .map(employee -> employee.name)
                            .orElse("");
                    }
                    """))
                .tests(List.of(
                    test("Ivan", "Ivan", "[{name: 'Anna', department: 'IT', salary: 100, experience: 5}, {name: 'Ivan', department: 'HR', salary: 80, experience: 2}]"),
                    test("пусто", "", "[]")))
                .build());
    }

    private static List<TaskDef> orders() {
        return List.of(
            task("os-order-total", "Сумма заказов", "easy",
                "int totalAmount(List<Order> orders)", "totalAmount", List.of("List<Order>"),
                "Просуммируйте стоимость всех заказов. Для пустого списка верните 0.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;", "int totalAmount(List<Order> orders)", "0"))
                .solution(solution(ORDER_HEADER, "import java.util.List;", """
                    public static int totalAmount(List<Order> orders) {
                        return orders.stream().mapToInt(order -> order.amount).sum();
                    }
                    """))
                .tests(List.of(
                    test("два заказа", "150", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("os-order-paid-ids", "Оплаченные заказы", "easy",
                "List<String> paidOrderIds(List<Order> orders)", "paidOrderIds", List.of("List<Order>"),
                "Верните id заказов со статусом PAID в исходном порядке.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;", "List<String> paidOrderIds(List<Order> orders)", "List.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;", """
                    public static List<String> paidOrderIds(List<Order> orders) {
                        return orders.stream()
                            .filter(order -> "PAID".equals(order.status))
                            .map(order -> order.id)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("один оплачен", "[o1]", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]"),
                    test("нет оплаченных", "[]", "[{id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]")))
                .build(),

            task("os-order-sum-by-status", "Сумма по статусам", "middle",
                "Map<String, Integer> sumByStatus(List<Order> orders)", "sumByStatus", List.of("List<Order>"),
                "Просуммируйте стоимость заказов по статусам. Ключи (статусы) должны идти по алфавиту.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Integer> sumByStatus(List<Order> orders)", "Map.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Integer> sumByStatus(List<Order> orders) {
                        return orders.stream()
                            .collect(Collectors.groupingBy(
                                order -> order.status,
                                TreeMap::new,
                                Collectors.summingInt(order -> order.amount)));
                    }
                    """))
                .tests(List.of(
                    test("PAID и NEW", "{NEW=50, PAID=100}", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-order-count-by-customer", "Заказы по клиентам", "easy",
                "Map<String, Long> countByCustomer(List<Order> orders)", "countByCustomer", List.of("List<Order>"),
                "Посчитайте количество заказов каждого клиента. Ключи (имена клиентов) должны идти по алфавиту.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Long> countByCustomer(List<Order> orders)", "Map.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countByCustomer(List<Order> orders) {
                        return orders.stream()
                            .collect(Collectors.groupingBy(
                                order -> order.customer,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("Anna дважды", "{Anna=2, Ivan=1}", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}, {id: 'o3', customer: 'Anna', amount: 70, status: 'PAID'}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-order-average", "Средний чек", "easy",
                "double averageAmount(List<Order> orders)", "averageAmount", List.of("List<Order>"),
                "Посчитайте среднюю стоимость заказа. Для пустого списка верните 0.0.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;", "double averageAmount(List<Order> orders)", "0.0"))
                .solution(solution(ORDER_HEADER, "import java.util.List;", """
                    public static double averageAmount(List<Order> orders) {
                        return orders.stream()
                            .mapToInt(order -> order.amount)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("100 и 50", "75.0", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("os-order-max-amount", "Максимальный заказ", "easy",
                "int maxAmount(List<Order> orders)", "maxAmount", List.of("List<Order>"),
                "Верните максимальную стоимость заказа. Для пустого списка верните 0.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;", "int maxAmount(List<Order> orders)", "0"))
                .solution(solution(ORDER_HEADER, "import java.util.List;", """
                    public static int maxAmount(List<Order> orders) {
                        return orders.stream()
                            .mapToInt(order -> order.amount)
                            .max()
                            .orElse(0);
                    }
                    """))
                .tests(List.of(
                    test("максимум", "100", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]"),
                    test("пусто", "0", "[]")))
                .build(),

            task("os-order-customers", "Уникальные клиенты", "easy",
                "List<String> customers(List<Order> orders)", "customers", List.of("List<Order>"),
                "Верните уникальные имена клиентов по алфавиту.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;", "List<String> customers(List<Order> orders)", "List.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;", """
                    public static List<String> customers(List<Order> orders) {
                        return orders.stream()
                            .map(order -> order.customer)
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два клиента", "[Anna, Ivan]", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}, {id: 'o3', customer: 'Anna', amount: 70, status: 'PAID'}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-order-large-ids", "Крупные заказы", "easy",
                "List<String> largeOrderIds(List<Order> orders, int minAmount)", "largeOrderIds", List.of("List<Order>", "int"),
                "Верните id заказов со стоимостью не меньше minAmount в исходном порядке.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;", "List<String> largeOrderIds(List<Order> orders, int minAmount)", "List.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;", """
                    public static List<String> largeOrderIds(List<Order> orders, int minAmount) {
                        return orders.stream()
                            .filter(order -> order.amount >= minAmount)
                            .map(order -> order.id)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("100+", "[o1]", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]", "100"),
                    test("никто", "[]", "[{id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}]", "100")))
                .build(),

            task("os-order-ids-by-status", "Id по статусам", "middle",
                "Map<String, List<String>> idsByStatus(List<Order> orders)", "idsByStatus", List.of("List<Order>"),
                "Сгруппируйте id заказов по статусам. Ключи и id внутри групп по алфавиту.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, List<String>> idsByStatus(List<Order> orders)", "Map.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, List<String>> idsByStatus(List<Order> orders) {
                        return orders.stream()
                            .sorted((first, second) -> first.id.compareTo(second.id))
                            .collect(Collectors.groupingBy(
                                order -> order.status,
                                TreeMap::new,
                                Collectors.mapping(order -> order.id, Collectors.toList())));
                    }
                    """))
                .tests(List.of(
                    test("NEW и PAID", "{NEW=[o2], PAID=[o1, o3]}", "[{id: 'o3', customer: 'Anna', amount: 70, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}, {id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-order-total-by-customer", "Сумма по клиентам", "middle",
                "Map<String, Integer> totalByCustomer(List<Order> orders)", "totalByCustomer", List.of("List<Order>"),
                "Просуммируйте стоимость заказов каждого клиента. Ключи (имена клиентов) должны идти по алфавиту.")
                .starterCode(starter(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Integer> totalByCustomer(List<Order> orders)", "Map.of()"))
                .solution(solution(ORDER_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Integer> totalByCustomer(List<Order> orders) {
                        return orders.stream()
                            .collect(Collectors.groupingBy(
                                order -> order.customer,
                                TreeMap::new,
                                Collectors.summingInt(order -> order.amount)));
                    }
                    """))
                .tests(List.of(
                    test("Anna 170", "{Anna=170, Ivan=50}", "[{id: 'o1', customer: 'Anna', amount: 100, status: 'PAID'}, {id: 'o2', customer: 'Ivan', amount: 50, status: 'NEW'}, {id: 'o3', customer: 'Anna', amount: 70, status: 'PAID'}]"),
                    test("пусто", "{}", "[]")))
                .build());
    }

    private static List<TaskDef> products() {
        return List.of(
            task("os-product-names", "Названия товаров", "easy",
                "List<String> productNames(List<Product> products)", "productNames", List.of("List<Product>"),
                "Верните названия всех товаров в исходном порядке.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "List<String> productNames(List<Product> products)", "List.of()"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static List<String> productNames(List<Product> products) {
                        return products.stream().map(product -> product.name).toList();
                    }
                    """))
                .tests(List.of(
                    test("два", "[Book, Pen]", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-product-in-stock", "Товары в наличии", "easy",
                "List<String> inStockNames(List<Product> products)", "inStockNames", List.of("List<Product>"),
                "Верните названия товаров, у которых stock больше нуля.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "List<String> inStockNames(List<Product> products)", "List.of()"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static List<String> inStockNames(List<Product> products) {
                        return products.stream()
                            .filter(product -> product.stock > 0)
                            .map(product -> product.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("только Book", "[Book]", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]"),
                    test("пусто", "[]", "[]")))
                .build(),

            task("os-product-names-by-category", "Товары по категориям", "middle",
                "Map<String, List<String>> namesByCategory(List<Product> products)", "namesByCategory", List.of("List<Product>"),
                "Сгруппируйте названия товаров по категориям. Ключи и названия по алфавиту.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, List<String>> namesByCategory(List<Product> products)", "Map.of()"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, List<String>> namesByCategory(List<Product> products) {
                        return products.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                product -> product.category,
                                TreeMap::new,
                                Collectors.mapping(product -> product.name, Collectors.toList())));
                    }
                    """))
                .tests(List.of(
                    test("edu и office", "{edu=[Book], office=[Pen]}", "[{name: 'Pen', category: 'office', price: 2.0, stock: 0}, {name: 'Book', category: 'edu', price: 10.5, stock: 3}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-product-inventory-value", "Стоимость склада", "easy",
                "double inventoryValue(List<Product> products)", "inventoryValue", List.of("List<Product>"),
                "Посчитайте суммарную стоимость склада: price * stock для каждого товара. "
                    + "Для пустого списка верните 0.0.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "double inventoryValue(List<Product> products)", "0.0"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static double inventoryValue(List<Product> products) {
                        return products.stream()
                            .mapToDouble(product -> product.price * product.stock)
                            .sum();
                    }
                    """))
                .tests(List.of(
                    test("склад", "31.5", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("os-product-average-price", "Средняя цена", "easy",
                "double averagePrice(List<Product> products)", "averagePrice", List.of("List<Product>"),
                "Посчитайте среднюю цену товаров. Для пустого списка верните 0.0.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "double averagePrice(List<Product> products)", "0.0"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static double averagePrice(List<Product> products) {
                        return products.stream()
                            .mapToDouble(product -> product.price)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("10.5 и 2.0", "6.25", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("os-product-most-expensive", "Самый дорогой товар", "easy",
                "String mostExpensiveName(List<Product> products)", "mostExpensiveName", List.of("List<Product>"),
                "Верните название самого дорогого товара. Для пустого списка верните пустую строку. "
                    + "При равной цене — название первого в списке.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "String mostExpensiveName(List<Product> products)", "\"\""))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static String mostExpensiveName(List<Product> products) {
                        return products.stream()
                            .max((first, second) -> Double.compare(first.price, second.price))
                            .map(product -> product.name)
                            .orElse("");
                    }
                    """))
                .tests(List.of(
                    test("Book", "Book", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]"),
                    test("пусто", "", "[]")))
                .build(),

            task("os-product-cheap-names", "Дешёвые товары", "easy",
                "List<String> cheapNames(List<Product> products, double maxPrice)", "cheapNames", List.of("List<Product>", "double"),
                "Верните названия товаров с ценой не больше maxPrice.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "List<String> cheapNames(List<Product> products, double maxPrice)", "List.of()"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static List<String> cheapNames(List<Product> products, double maxPrice) {
                        return products.stream()
                            .filter(product -> product.price <= maxPrice)
                            .map(product -> product.name)
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("до 5", "[Pen]", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]", "5.0"),
                    test("никто", "[]", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}]", "1.0")))
                .build(),

            task("os-product-categories", "Уникальные категории", "easy",
                "List<String> categories(List<Product> products)", "categories", List.of("List<Product>"),
                "Верните уникальные категории товаров по алфавиту.")
                .starterCode(starter(PRODUCT_HEADER, "import java.util.List;", "List<String> categories(List<Product> products)", "List.of()"))
                .solution(solution(PRODUCT_HEADER, "import java.util.List;", """
                    public static List<String> categories(List<Product> products) {
                        return products.stream()
                            .map(product -> product.category)
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("edu и office", "[edu, office]", "[{name: 'Book', category: 'edu', price: 10.5, stock: 3}, {name: 'Pen', category: 'office', price: 2.0, stock: 0}]"),
                    test("пусто", "[]", "[]")))
                .build());
    }

    private static List<TaskDef> students() {
        return List.of(
            task("os-student-average-grade", "Средняя оценка", "easy",
                "double averageGrade(List<Student> students)", "averageGrade", List.of("List<Student>"),
                "Посчитайте среднюю оценку студентов. Для пустого списка верните 0.0.")
                .starterCode(starter(STUDENT_HEADER, "import java.util.List;", "double averageGrade(List<Student> students)", "0.0"))
                .solution(solution(STUDENT_HEADER, "import java.util.List;", """
                    public static double averageGrade(List<Student> students) {
                        return students.stream()
                            .mapToInt(student -> student.grade)
                            .average()
                            .orElse(0.0);
                    }
                    """))
                .tests(List.of(
                    test("90 и 80", "85.0", "[{name: 'Anna', subject: 'Math', grade: 90}, {name: 'Ivan', subject: 'Math', grade: 80}]"),
                    test("пусто", "0.0", "[]")))
                .build(),

            task("os-student-average-by-subject", "Средняя по предметам", "middle",
                "Map<String, Double> averageBySubject(List<Student> students)", "averageBySubject", List.of("List<Student>"),
                "Посчитайте среднюю оценку по каждому предмету. Ключи (предметы) должны идти по алфавиту.")
                .starterCode(starter(STUDENT_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Double> averageBySubject(List<Student> students)", "Map.of()"))
                .solution(solution(STUDENT_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Double> averageBySubject(List<Student> students) {
                        return students.stream()
                            .collect(Collectors.groupingBy(
                                student -> student.subject,
                                TreeMap::new,
                                Collectors.averagingInt(student -> student.grade)));
                    }
                    """))
                .tests(List.of(
                    test("Math и Physics", "{Math=85.0, Physics=90.0}", "[{name: 'Anna', subject: 'Math', grade: 90}, {name: 'Ivan', subject: 'Math', grade: 80}, {name: 'Olga', subject: 'Physics', grade: 90}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-student-honors", "Отличники", "easy",
                "List<String> honors(List<Student> students)", "honors", List.of("List<Student>"),
                "Верните имена студентов с оценкой 90 и выше, по алфавиту.")
                .starterCode(starter(STUDENT_HEADER, "import java.util.List;", "List<String> honors(List<Student> students)", "List.of()"))
                .solution(solution(STUDENT_HEADER, "import java.util.List;", """
                    public static List<String> honors(List<Student> students) {
                        return students.stream()
                            .filter(student -> student.grade >= 90)
                            .map(student -> student.name)
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два отличника", "[Anna, Olga]", "[{name: 'Olga', subject: 'Physics', grade: 95}, {name: 'Anna', subject: 'Math', grade: 90}, {name: 'Ivan', subject: 'Math', grade: 80}]"),
                    test("никто", "[]", "[{name: 'Ivan', subject: 'Math', grade: 80}]")))
                .build(),

            task("os-student-count-by-subject", "Количество по предметам", "easy",
                "Map<String, Long> countBySubject(List<Student> students)", "countBySubject", List.of("List<Student>"),
                "Посчитайте количество студентов по предметам. Ключи (предметы) должны идти по алфавиту.")
                .starterCode(starter(STUDENT_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", "Map<String, Long> countBySubject(List<Student> students)", "Map.of()"))
                .solution(solution(STUDENT_HEADER, "import java.util.List;\nimport java.util.Map;\nimport java.util.TreeMap;\nimport java.util.stream.Collectors;", """
                    public static Map<String, Long> countBySubject(List<Student> students) {
                        return students.stream()
                            .collect(Collectors.groupingBy(
                                student -> student.subject,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """))
                .tests(List.of(
                    test("Math два", "{Math=2, Physics=1}", "[{name: 'Anna', subject: 'Math', grade: 90}, {name: 'Ivan', subject: 'Math', grade: 80}, {name: 'Olga', subject: 'Physics', grade: 95}]"),
                    test("пусто", "{}", "[]")))
                .build(),

            task("os-student-best", "Лучший студент", "easy",
                "String bestStudent(List<Student> students)", "bestStudent", List.of("List<Student>"),
                "Верните имя студента с максимальной оценкой. Для пустого списка верните пустую "
                    + "строку. При равной оценке — имя первого в списке.")
                .starterCode(starter(STUDENT_HEADER, "import java.util.List;", "String bestStudent(List<Student> students)", "\"\""))
                .solution(solution(STUDENT_HEADER, "import java.util.List;", """
                    public static String bestStudent(List<Student> students) {
                        return students.stream()
                            .max((first, second) -> Integer.compare(first.grade, second.grade))
                            .map(student -> student.name)
                            .orElse("");
                    }
                    """))
                .tests(List.of(
                    test("Olga", "Olga", "[{name: 'Anna', subject: 'Math', grade: 90}, {name: 'Olga', subject: 'Physics', grade: 95}]"),
                    test("пусто", "", "[]")))
                .build(),

            task("os-student-sorted-names", "Имена студентов по алфавиту", "easy",
                "List<String> sortedNames(List<Student> students)", "sortedNames", List.of("List<Student>"),
                "Верните имена студентов по алфавиту.")
                .starterCode(starter(STUDENT_HEADER, "import java.util.List;", "List<String> sortedNames(List<Student> students)", "List.of()"))
                .solution(solution(STUDENT_HEADER, "import java.util.List;", """
                    public static List<String> sortedNames(List<Student> students) {
                        return students.stream()
                            .map(student -> student.name)
                            .sorted()
                            .toList();
                    }
                    """))
                .tests(List.of(
                    test("два", "[Anna, Olga]", "[{name: 'Olga', subject: 'Physics', grade: 95}, {name: 'Anna', subject: 'Math', grade: 90}]"),
                    test("пусто", "[]", "[]")))
                .build());
    }
}
