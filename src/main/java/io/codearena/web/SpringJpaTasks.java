package io.codearena.web;

import java.util.List;

/** Блок Spring Data JPA: сущности, связи, производные методы и @Query. */
final class SpringJpaTasks {

    private SpringJpaTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        entity(specs);
        relations(specs);
        repository(specs);
        query(specs);
    }

    private static void entity(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-jpa-entity", SpringTasks.BLOCK_JPA,
            "JPA-сущность User", "easy",
            """
                Опишите отображение таблицы пользователей на JPA-сущность.

                **Что дано:** класс `User` с полями `id`, `email`, `name`, `role`, `version`, enum `Role` и готовыми геттерами/сеттерами.

                **Что нужно сделать:**
                1. Пометьте `User` как `@Entity` и `@Table(name = "users")`.
                2. Для `id` добавьте `@Id` и `@GeneratedValue(strategy = GenerationType.IDENTITY)`.
                3. Для `email` добавьте `@Column(name = "email", nullable = false, unique = true, length = 150)`.
                4. Для `name` добавьте `@Column(name = "full_name", nullable = false, length = 100)`.
                5. Для `role` добавьте `@Enumerated(EnumType.STRING)` и `@Column(nullable = false)`.
                6. Для `version` добавьте `@Version`.

                **Что проверит проверка:**
                1. Класс помечен `@Entity` и `@Table(name = "users")`.
                2. `id` — `@Id` с `GenerationType.IDENTITY`.
                3. Колонки `email` и `full_name` имеют нужные имена, длины, `nullable` и `unique`.
                4. `role` хранится строкой (`EnumType.STRING`) и обязателен.
                5. `version` помечен `@Version`.
                6. Геттеры и сеттеры работают на обычном объекте.

                **Пример:** `new User()` создаётся без аргументов; после `setRole(Role.ADMIN)` метод `getRole()` возвращает `Role.ADMIN`.
                """,
            """
                public class Solution {
                    public enum Role {
                        USER, ADMIN
                    }

                    public static class User {
                        private Long id;
                        private String email;
                        private String name;
                        private Role role;
                        private Long version;

                        public User() {
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public Role getRole() {
                            return role;
                        }

                        public void setRole(Role role) {
                            this.role = role;
                        }

                        public Long getVersion() {
                            return version;
                        }

                        public void setVersion(Long version) {
                            this.version = version;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public enum Role {
                        USER, ADMIN
                    }

                    @Entity
                    @Table(name = "users")
                    public static class User {
                        @Id
                        @GeneratedValue(strategy = GenerationType.IDENTITY)
                        private Long id;

                        @Column(name = "email", nullable = false, unique = true, length = 150)
                        private String email;

                        @Column(name = "full_name", nullable = false, length = 100)
                        private String name;

                        @Enumerated(EnumType.STRING)
                        @Column(nullable = false)
                        private Role role;

                        @Version
                        private Long version;

                        public User() {
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public Role getRole() {
                            return role;
                        }

                        public void setRole(Role role) {
                            this.role = role;
                        }

                        public Long getVersion() {
                            return version;
                        }

                        public void setVersion(Long version) {
                            this.version = version;
                        }
                    }
                }
                """,
            "@Entity + @Table + @Column",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("Класс помечен @Entity и @Table(name = \\"users\\")", () -> {
                    ok(Solution.User.class.isAnnotationPresent(Entity.class), "нужна аннотация @Entity");
                    Table table = Solution.User.class.getAnnotation(Table.class);
                    ok(table != null && "users".equals(table.name()), "нужна @Table(name = \\"users\\")");
                });

                s.check("id — @Id с GenerationType.IDENTITY", () -> {
                    Field id = Solution.User.class.getDeclaredField("id");
                    ok(id.isAnnotationPresent(Id.class), "id должен быть помечен @Id");
                    GeneratedValue generated = id.getAnnotation(GeneratedValue.class);
                    ok(generated != null && generated.strategy() == GenerationType.IDENTITY,
                        "нужна @GeneratedValue(strategy = GenerationType.IDENTITY)");
                });

                s.check("Колонки email и name настроены", () -> {
                    Column email = Solution.User.class.getDeclaredField("email").getAnnotation(Column.class);
                    ok(email != null, "email должен быть @Column");
                    eq("email", email.name(), "email.name");
                    eq(false, email.nullable(), "email.nullable");
                    eq(true, email.unique(), "email.unique");
                    eq(150, email.length(), "email.length");
                    Column name = Solution.User.class.getDeclaredField("name").getAnnotation(Column.class);
                    ok(name != null, "name должен быть @Column");
                    eq("full_name", name.name(), "name.name");
                    eq(false, name.nullable(), "name.nullable");
                    eq(100, name.length(), "name.length");
                });

                s.check("role хранится строкой и обязателен", () -> {
                    Field role = Solution.User.class.getDeclaredField("role");
                    Enumerated enumerated = role.getAnnotation(Enumerated.class);
                    ok(enumerated != null && enumerated.value() == EnumType.STRING,
                        "role должен быть @Enumerated(EnumType.STRING)");
                    Column column = role.getAnnotation(Column.class);
                    ok(column != null && !column.nullable(), "role должен быть @Column(nullable = false)");
                });

                s.check("version помечен @Version", () -> {
                    ok(Solution.User.class.getDeclaredField("version").isAnnotationPresent(Version.class),
                        "version должен быть @Version");
                });

                s.check("Геттеры и сеттеры сущности работают", () -> {
                    Object user = construct(Solution.User.class);
                    call(user, "setId", 5L);
                    call(user, "setEmail", "anna@example.com");
                    call(user, "setName", "Анна");
                    call(user, "setRole", Solution.Role.ADMIN);
                    call(user, "setVersion", 2L);
                    eq(5L, call(user, "getId"), "id");
                    eq("anna@example.com", call(user, "getEmail"), "email");
                    eq("Анна", call(user, "getName"), "name");
                    eq(Solution.Role.ADMIN, call(user, "getRole"), "role");
                    eq(2L, call(user, "getVersion"), "version");
                });

                return s.result();
                """,
            "Класс помечен @Entity и @Table(name = \"users\")",
            "id — @Id с GenerationType.IDENTITY",
            "Колонки email и name настроены",
            "role хранится строкой и обязателен",
            "version помечен @Version",
            "Геттеры и сеттеры сущности работают"));
    }

    private static void relations(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-jpa-relations", SpringTasks.BLOCK_JPA,
            "Связи User ↔ Order", "middle",
            """
                Настройте двустороннюю связь «один пользователь — много заказов» и синхронизацию сторон.

                **Что дано:** сущности `User` (с полем `orders`) и `Order` (с полем `user`), enum `OrderStatus` и заготовки методов `addOrder`/`removeOrder`.

                **Что нужно сделать:**
                1. Пометьте `User` как `@Entity`, `@Table(name = "users")`, а `Order` — `@Entity`, `@Table(name = "orders")`.
                2. На `User.orders` поставьте `@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)`.
                3. На `Order.user` поставьте `@ManyToOne(fetch = FetchType.LAZY)` и `@JoinColumn(name = "user_id", nullable = false)`.
                4. На `Order.status` поставьте `@Enumerated(EnumType.STRING)`, на `Order.total` — `@Column(nullable = false)`.
                5. Реализуйте `addOrder(Order order)`: установите `order.setUser(this)`, добавьте заказ в список без дубликатов.
                6. Реализуйте `removeOrder(Order order)`: уберите заказ из списка и обнулите `order.user`.

                **Что проверит проверка:**
                1. `@Entity`/`@Table` на `User` и `Order`.
                2. `orders` — `@OneToMany(mappedBy = "user")` с `CascadeType.ALL` и `orphanRemoval = true`.
                3. `user` — ленивый `@ManyToOne` с `@JoinColumn(name = "user_id", nullable = false)`.
                4. `status` — `EnumType.STRING`, `total` — `nullable = false`.
                5. `addOrder` заполняет обе стороны и не добавляет дубликат.
                6. `removeOrder` удаляет заказ из списка и очищает обратную ссылку.

                **Пример:** после `user.addOrder(order)` выполняются `order.getUser() == user` и `user.getOrders().contains(order)`; повторный вызов не увеличивает размер списка.
                """,
            """
                public class Solution {
                    public enum OrderStatus {
                        NEW, PAID, CANCELLED
                    }

                    public static class User {
                        private Long id;
                        private String email;
                        private List<Order> orders = new ArrayList<>();

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public List<Order> getOrders() {
                            return orders;
                        }

                        public void setOrders(List<Order> orders) {
                            this.orders = orders;
                        }

                        public void addOrder(Order order) {
                        }

                        public void removeOrder(Order order) {
                        }
                    }

                    public static class Order {
                        private Long id;
                        private User user;
                        private OrderStatus status = OrderStatus.NEW;
                        private long total;

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public User getUser() {
                            return user;
                        }

                        public void setUser(User user) {
                            this.user = user;
                        }

                        public OrderStatus getStatus() {
                            return status;
                        }

                        public void setStatus(OrderStatus status) {
                            this.status = status;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public enum OrderStatus {
                        NEW, PAID, CANCELLED
                    }

                    @Entity
                    @Table(name = "users")
                    public static class User {
                        @Id
                        @GeneratedValue(strategy = GenerationType.IDENTITY)
                        private Long id;

                        @Column(nullable = false, unique = true)
                        private String email;

                        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
                        private List<Order> orders = new ArrayList<>();

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public List<Order> getOrders() {
                            return orders;
                        }

                        public void setOrders(List<Order> orders) {
                            this.orders = orders;
                        }

                        public void addOrder(Order order) {
                            if (order == null) {
                                return;
                            }
                            order.setUser(this);
                            if (!orders.contains(order)) {
                                orders.add(order);
                            }
                        }

                        public void removeOrder(Order order) {
                            if (order == null) {
                                return;
                            }
                            orders.remove(order);
                            if (order.getUser() == this) {
                                order.setUser(null);
                            }
                        }
                    }

                    @Entity
                    @Table(name = "orders")
                    public static class Order {
                        @Id
                        @GeneratedValue(strategy = GenerationType.IDENTITY)
                        private Long id;

                        @ManyToOne(fetch = FetchType.LAZY)
                        @JoinColumn(name = "user_id", nullable = false)
                        private User user;

                        @Enumerated(EnumType.STRING)
                        @Column(nullable = false)
                        private OrderStatus status = OrderStatus.NEW;

                        @Column(nullable = false)
                        private long total;

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public User getUser() {
                            return user;
                        }

                        public void setUser(User user) {
                            this.user = user;
                        }

                        public OrderStatus getStatus() {
                            return status;
                        }

                        public void setStatus(OrderStatus status) {
                            this.status = status;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }
                }
                """,
            "@OneToMany + @ManyToOne + @JoinColumn",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("@Entity и @Table на User и Order", () -> {
                    ok(Solution.User.class.isAnnotationPresent(Entity.class), "User должен быть @Entity");
                    Table userTable = Solution.User.class.getAnnotation(Table.class);
                    ok(userTable != null && "users".equals(userTable.name()), "User: @Table(name = \\"users\\")");
                    ok(Solution.Order.class.isAnnotationPresent(Entity.class), "Order должен быть @Entity");
                    Table orderTable = Solution.Order.class.getAnnotation(Table.class);
                    ok(orderTable != null && "orders".equals(orderTable.name()), "Order: @Table(name = \\"orders\\")");
                });

                s.check("orders — @OneToMany(mappedBy = \\"user\\") с cascade и orphanRemoval", () -> {
                    OneToMany oneToMany = Solution.User.class.getDeclaredField("orders")
                        .getAnnotation(OneToMany.class);
                    ok(oneToMany != null, "orders должен быть @OneToMany");
                    eq("user", oneToMany.mappedBy(), "mappedBy");
                    ok(Arrays.asList(oneToMany.cascade()).contains(CascadeType.ALL), "нужен CascadeType.ALL");
                    ok(oneToMany.orphanRemoval(), "нужен orphanRemoval = true");
                });

                s.check("user — @ManyToOne(LAZY) с @JoinColumn(name = \\"user_id\\", nullable = false)", () -> {
                    Field user = Solution.Order.class.getDeclaredField("user");
                    ManyToOne manyToOne = user.getAnnotation(ManyToOne.class);
                    ok(manyToOne != null && manyToOne.fetch() == FetchType.LAZY,
                        "user должен быть @ManyToOne(fetch = FetchType.LAZY)");
                    JoinColumn joinColumn = user.getAnnotation(JoinColumn.class);
                    ok(joinColumn != null && "user_id".equals(joinColumn.name()) && !joinColumn.nullable(),
                        "нужен @JoinColumn(name = \\"user_id\\", nullable = false)");
                });

                s.check("status — EnumType.STRING, total — nullable = false", () -> {
                    Enumerated enumerated = Solution.Order.class.getDeclaredField("status")
                        .getAnnotation(Enumerated.class);
                    ok(enumerated != null && enumerated.value() == EnumType.STRING,
                        "status должен быть @Enumerated(EnumType.STRING)");
                    Column total = Solution.Order.class.getDeclaredField("total").getAnnotation(Column.class);
                    ok(total != null && !total.nullable(), "total должен быть @Column(nullable = false)");
                });

                s.check("addOrder устанавливает связь с обеих сторон и не дублирует заказ", () -> {
                    Object user = construct(Solution.User.class);
                    Object order = construct(Solution.Order.class);
                    call(user, "addOrder", order);
                    eq(user, call(order, "getUser"), "order.getUser() должен ссылаться на user");
                    List<?> orders = (List<?>) call(user, "getOrders");
                    eq(1, orders.size(), "заказ добавлен в список");
                    call(user, "addOrder", order);
                    eq(1, ((List<?>) call(user, "getOrders")).size(), "повторный addOrder не должен дублировать заказ");
                });

                s.check("removeOrder удаляет заказ и очищает обратную ссылку", () -> {
                    Object user = construct(Solution.User.class);
                    Object order = construct(Solution.Order.class);
                    call(user, "addOrder", order);
                    call(user, "removeOrder", order);
                    eq(0, ((List<?>) call(user, "getOrders")).size(), "список заказов должен стать пустым");
                    eq(null, call(order, "getUser"), "order.getUser() должен стать null");
                });

                return s.result();
                """,
            "@Entity и @Table на User и Order",
            "orders — @OneToMany(mappedBy = \"user\") с cascade и orphanRemoval",
            "user — @ManyToOne(LAZY) с @JoinColumn(name = \"user_id\", nullable = false)",
            "status — EnumType.STRING, total — nullable = false",
            "addOrder устанавливает связь с обеих сторон и не дублирует заказ",
            "removeOrder удаляет заказ и очищает обратную ссылку"));
    }

    private static void repository(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-jpa-repository", SpringTasks.BLOCK_JPA,
            "Spring Data репозиторий по имени метода", "middle",
            """
                Объявите производные методы репозитория и подключите их в сервисном слое.

                **Что дано:** класс `User` (`id`, `name`, `email`, `active`), пустой интерфейс `UserRepository extends JpaRepository<User, Long>` и заготовка `UserService` с внедрённым репозиторием.

                **Что нужно сделать:**
                1. В `UserRepository` объявите методы:
                   - `Optional<User> findByEmail(String email)`;
                   - `List<User> findByActiveTrue()`;
                   - `List<User> findByNameContainingIgnoreCase(String part)`;
                   - `boolean existsByEmail(String email)`;
                   - `Page<User> findByActiveTrue(Pageable pageable)`.
                2. Пометьте `UserService` как `@Service`.
                3. `getByEmail(String email)` — верните пользователя через `findByEmail`, а если `Optional` пуст, бросьте `IllegalArgumentException` с текстом `"Пользователь не найден: <email>"`.
                4. `listActive()` → `findByActiveTrue()`, `search(String part)` → `findByNameContainingIgnoreCase(part)`, `emailTaken(String email)` → `existsByEmail(email)`, `listActive(Pageable pageable)` → `findByActiveTrue(pageable)`.

                **Что проверит проверка:**
                1. В `UserRepository` есть все пять методов с нужными именами и типами возврата.
                2. `UserService` — `@Service` с `final`-полем репозитория и внедрением через конструктор.
                3. `getByEmail` возвращает пользователя и вызывает `findByEmail`.
                4. `getByEmail` для отсутствующего email бросает `IllegalArgumentException`.
                5. `listActive` и `search` делегируют вызовы в нужные производные методы.
                6. `emailTaken` возвращает результат `existsByEmail`.
                7. `listActive(Pageable)` передаёт `Pageable` в перегруженный метод репозитория и возвращает страницу.

                **Пример:** при наличии пользователя `anna@example.com` вызов `getByEmail("anna@example.com")` возвращает его, а `getByEmail("nobody@example.com")` бросает `IllegalArgumentException`.
                """,
            """
                public class Solution {
                    public static class User {
                        private Long id;
                        private String name;
                        private String email;
                        private boolean active;

                        public User() {
                        }

                        public User(Long id, String name, String email, boolean active) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                            this.active = active;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public boolean isActive() {
                            return active;
                        }

                        public void setActive(boolean active) {
                            this.active = active;
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                    }

                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public User getByEmail(String email) {
                            return null;
                        }

                        public List<User> listActive() {
                            return List.of();
                        }

                        public List<User> search(String part) {
                            return List.of();
                        }

                        public boolean emailTaken(String email) {
                            return false;
                        }

                        public Page<User> listActive(Pageable pageable) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class User {
                        private Long id;
                        private String name;
                        private String email;
                        private boolean active;

                        public User() {
                        }

                        public User(Long id, String name, String email, boolean active) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                            this.active = active;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public boolean isActive() {
                            return active;
                        }

                        public void setActive(boolean active) {
                            this.active = active;
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        Optional<User> findByEmail(String email);

                        List<User> findByActiveTrue();

                        List<User> findByNameContainingIgnoreCase(String part);

                        boolean existsByEmail(String email);

                        Page<User> findByActiveTrue(Pageable pageable);
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public User getByEmail(String email) {
                            return repository.findByEmail(email)
                                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден: " + email));
                        }

                        public List<User> listActive() {
                            return repository.findByActiveTrue();
                        }

                        public List<User> search(String part) {
                            return repository.findByNameContainingIgnoreCase(part);
                        }

                        public boolean emailTaken(String email) {
                            return repository.existsByEmail(email);
                        }

                        public Page<User> listActive(Pageable pageable) {
                            return repository.findByActiveTrue(pageable);
                        }
                    }
                }
                """,
            "derived queries + Pageable",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("UserRepository объявляет пять производных методов", () -> {
                    Method byEmail = method(Solution.UserRepository.class, "findByEmail", String.class);
                    eq("Optional", byEmail.getReturnType().getSimpleName(), "findByEmail: return");
                    Method active = method(Solution.UserRepository.class, "findByActiveTrue");
                    eq("List", active.getReturnType().getSimpleName(), "findByActiveTrue(): return");
                    Method search = method(Solution.UserRepository.class, "findByNameContainingIgnoreCase", String.class);
                    eq("List", search.getReturnType().getSimpleName(), "findByNameContainingIgnoreCase: return");
                    Method exists = method(Solution.UserRepository.class, "existsByEmail", String.class);
                    eq("boolean", exists.getReturnType().getSimpleName(), "existsByEmail: return");
                    Method page = method(Solution.UserRepository.class, "findByActiveTrue", Pageable.class);
                    eq("Page", page.getReturnType().getSimpleName(), "findByActiveTrue(Pageable): return");
                });

                s.check("UserService — @Service с внедрением репозитория через конструктор", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(isFinalField(Solution.UserService.class, Solution.UserRepository.class),
                        "нужно final-поле UserRepository");
                    Object repo = proxy(Solution.UserRepository.class, (p, m, a) -> null);
                    notNull(construct(Solution.UserService.class, repo),
                        "UserService должен принимать UserRepository в конструкторе");
                });

                s.check("getByEmail возвращает найденного пользователя", () -> {
                    Object anna = construct(Solution.User.class, 1L, "Анна", "anna@example.com", true);
                    List<String> calls = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        calls.add(called.getName() + ":" + args[0]);
                        if (called.getName().equals("findByEmail")) {
                            return Optional.of(anna);
                        }
                        return null;
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    Object result = call(service, "getByEmail", "anna@example.com");
                    eq(anna, result, "должен вернуться пользователь из репозитория");
                    eq(List.of("findByEmail:anna@example.com"), calls, "вызов репозитория");
                });

                s.check("getByEmail для отсутствующего email бросает IllegalArgumentException", () -> {
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        Optional.empty());
                    Object service = construct(Solution.UserService.class, repo);
                    IllegalArgumentException error = expectThrows(IllegalArgumentException.class,
                        () -> call(service, "getByEmail", "nobody@example.com"),
                        "ожидалось IllegalArgumentException");
                    ok(error.getMessage() != null && error.getMessage().contains("nobody@example.com"),
                        "сообщение должно содержать email: " + error.getMessage());
                });

                s.check("listActive и search делегируют в производные методы", () -> {
                    Object anna = construct(Solution.User.class, 1L, "Анна", "anna@example.com", true);
                    Object ivan = construct(Solution.User.class, 2L, "Иван", "ivan@example.com", true);
                    List<String> calls = new ArrayList<>();
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        String signature = called.getName() + (args == null || args.length == 0 ? "" : ":" + args[0]);
                        calls.add(signature);
                        if (called.getName().equals("findByActiveTrue")) {
                            return List.of(anna, ivan);
                        }
                        if (called.getName().equals("findByNameContainingIgnoreCase")) {
                            return List.of(ivan);
                        }
                        return null;
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    Object active = call(service, "listActive");
                    Object found = call(service, "search", "ив");
                    ok(active instanceof List<?> activeList && activeList.size() == 2, "listActive: 2 пользователя");
                    ok(found instanceof List<?> foundList && foundList.size() == 1, "search: 1 пользователь");
                    eq(List.of("findByActiveTrue", "findByNameContainingIgnoreCase:ив"), calls,
                        "делегирование в репозиторий");
                });

                s.check("emailTaken возвращает результат existsByEmail", () -> {
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        "anna@example.com".equals(args[0]));
                    Object service = construct(Solution.UserService.class, repo);
                    eq(true, call(service, "emailTaken", "anna@example.com"), "существующий email");
                    eq(false, call(service, "emailTaken", "nobody@example.com"), "несуществующий email");
                });

                s.check("listActive(Pageable) передаёт Pageable и возвращает страницу", () -> {
                    Object anna = construct(Solution.User.class, 1L, "Анна", "anna@example.com", true);
                    Object[] received = new Object[1];
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findByActiveTrue") && args != null && args.length == 1) {
                            received[0] = args[0];
                            return new PageImpl<>(List.of(anna));
                        }
                        return null;
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    Pageable pageable = PageRequest.of(0, 10);
                    Object result = call(service, "listActive", pageable);
                    eq(pageable, received[0], "Pageable должен дойти до репозитория");
                    ok(result instanceof Page<?> page && page.getTotalElements() == 1, "ожидалась страница с 1 элементом");
                });

                return s.result();
                """,
            "UserRepository объявляет пять производных методов",
            "UserService — @Service с внедрением репозитория через конструктор",
            "getByEmail возвращает найденного пользователя",
            "getByEmail для отсутствующего email бросает IllegalArgumentException",
            "listActive и search делегируют в производные методы",
            "emailTaken возвращает результат existsByEmail",
            "listActive(Pageable) передаёт Pageable и возвращает страницу"));
    }

    private static void query(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-jpa-query", SpringTasks.BLOCK_JPA,
            "Кастомные запросы @Query, @Param и @Modifying", "middle",
            """
                Напишите JPQL-запросы для поиска, подсчёта и массового обновления пользователей.

                **Что дано:** сущность `User` (`id`, `name`, `email`, `active`, `role`), enum `Role` и пустой `UserRepository`, а также сервис `UserService` с внедрённым репозиторием.

                **Что нужно сделать:**
                1. В `UserRepository` объявите:
                   - `@Query("SELECT u FROM User u WHERE u.active = true AND LOWER(u.name) LIKE LOWER(CONCAT('%', :part, '%'))") List<User> searchActive(@Param("part") String part);`
                   - `@Modifying @Transactional @Query("UPDATE User u SET u.active = false WHERE u.id = :id") int deactivate(@Param("id") Long id);`
                   - `@Query("SELECT COUNT(u) FROM User u WHERE u.role = :role") long countByRole(@Param("role") Role role);`
                2. Пометьте `UserService` как `@Service` (конструктор с репозиторием уже есть).
                3. `searchActive(String part)` → `repository.searchActive(part)`.
                4. `deactivate(Long id)` → `repository.deactivate(id) > 0`.
                5. `countAdmins()` → `repository.countByRole(Role.ADMIN)`.

                **Что проверит проверка:**
                1. `searchActive` помечен `@Query` с JPQL-поиском по `:part` и `@Param("part")`.
                2. `deactivate` помечен `@Modifying`, `@Transactional` и `@Query` с `UPDATE` и `@Param("id")`.
                3. `countByRole` помечен `@Query` с `COUNT` и `@Param("role")`.
                4. `UserService` — `@Service` с внедрением репозитория через конструктор.
                5. `searchActive` делегирует строку в репозиторий и возвращает результат.
                6. `deactivate` возвращает `true` при обновлении 1 строки и `false` при 0.
                7. `countAdmins` вызывает `countByRole(Role.ADMIN)` и возвращает число.

                **Пример:** при `deactivate(5)` → `1` сервис возвращает `true`, при `deactivate(99)` → `0` — `false`.
                """,
            """
                public class Solution {
                    public enum Role {
                        USER, ADMIN
                    }

                    public static class User {
                        private Long id;
                        private String name;
                        private String email;
                        private boolean active;
                        private Role role;

                        public User() {
                        }

                        public User(Long id, String name, String email, boolean active, Role role) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                            this.active = active;
                            this.role = role;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public boolean isActive() {
                            return active;
                        }

                        public void setActive(boolean active) {
                            this.active = active;
                        }

                        public Role getRole() {
                            return role;
                        }

                        public void setRole(Role role) {
                            this.role = role;
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                    }

                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public List<User> searchActive(String part) {
                            return List.of();
                        }

                        public boolean deactivate(Long id) {
                            return false;
                        }

                        public long countAdmins() {
                            return 0L;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public enum Role {
                        USER, ADMIN
                    }

                    public static class User {
                        private Long id;
                        private String name;
                        private String email;
                        private boolean active;
                        private Role role;

                        public User() {
                        }

                        public User(Long id, String name, String email, boolean active, Role role) {
                            this.id = id;
                            this.name = name;
                            this.email = email;
                            this.active = active;
                            this.role = role;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getName() {
                            return name;
                        }

                        public void setName(String name) {
                            this.name = name;
                        }

                        public String getEmail() {
                            return email;
                        }

                        public void setEmail(String email) {
                            this.email = email;
                        }

                        public boolean isActive() {
                            return active;
                        }

                        public void setActive(boolean active) {
                            this.active = active;
                        }

                        public Role getRole() {
                            return role;
                        }

                        public void setRole(Role role) {
                            this.role = role;
                        }
                    }

                    public interface UserRepository extends JpaRepository<User, Long> {
                        @Query("SELECT u FROM User u WHERE u.active = true "
                            + "AND LOWER(u.name) LIKE LOWER(CONCAT('%', :part, '%'))")
                        List<User> searchActive(@Param("part") String part);

                        @Modifying
                        @Transactional
                        @Query("UPDATE User u SET u.active = false WHERE u.id = :id")
                        int deactivate(@Param("id") Long id);

                        @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
                        long countByRole(@Param("role") Role role);
                    }

                    @Service
                    public static class UserService {
                        private final UserRepository repository;

                        public UserService(UserRepository repository) {
                            this.repository = repository;
                        }

                        public List<User> searchActive(String part) {
                            return repository.searchActive(part);
                        }

                        public boolean deactivate(Long id) {
                            return repository.deactivate(id) > 0;
                        }

                        public long countAdmins() {
                            return repository.countByRole(Role.ADMIN);
                        }
                    }
                }
                """,
            "@Query + @Param + @Modifying",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("searchActive помечен @Query с :part и @Param(\\"part\\")", () -> {
                    Method method = method(Solution.UserRepository.class, "searchActive", String.class);
                    Query query = method.getAnnotation(Query.class);
                    ok(query != null, "нужен @Query на searchActive");
                    String jpql = query.value().toLowerCase(Locale.ROOT);
                    ok(jpql.contains("select") && jpql.contains(":part") && jpql.contains("lower"),
                        "JPQL должен искать по :part без учёта регистра: " + query.value());
                    Param param = method.getParameters()[0].getAnnotation(Param.class);
                    ok(param != null && "part".equals(param.value()), "нужен @Param(\\"part\\")");
                    eq("List", method.getReturnType().getSimpleName(), "return type searchActive");
                });

                s.check("deactivate помечен @Modifying, @Transactional и @Query с UPDATE", () -> {
                    Method method = method(Solution.UserRepository.class, "deactivate", Long.class);
                    ok(method.isAnnotationPresent(Modifying.class), "нужен @Modifying");
                    ok(method.isAnnotationPresent(Transactional.class), "нужен @Transactional");
                    Query query = method.getAnnotation(Query.class);
                    ok(query != null && query.value().toLowerCase(Locale.ROOT).contains("update")
                            && query.value().contains(":id"),
                        "нужен UPDATE-запрос с :id: " + (query == null ? "null" : query.value()));
                    Param param = method.getParameters()[0].getAnnotation(Param.class);
                    ok(param != null && "id".equals(param.value()), "нужен @Param(\\"id\\")");
                    eq("int", method.getReturnType().getSimpleName(), "return type deactivate");
                });

                s.check("countByRole помечен @Query с COUNT и @Param(\\"role\\")", () -> {
                    Method method = method(Solution.UserRepository.class, "countByRole", Solution.Role.class);
                    Query query = method.getAnnotation(Query.class);
                    ok(query != null && query.value().toLowerCase(Locale.ROOT).contains("count")
                            && query.value().contains(":role"),
                        "нужен COUNT-запрос с :role: " + (query == null ? "null" : query.value()));
                    Param param = method.getParameters()[0].getAnnotation(Param.class);
                    ok(param != null && "role".equals(param.value()), "нужен @Param(\\"role\\")");
                    eq("long", method.getReturnType().getSimpleName(), "return type countByRole");
                });

                s.check("UserService — @Service с внедрением репозитория через конструктор", () -> {
                    ok(Solution.UserService.class.isAnnotationPresent(Service.class),
                        "UserService должен быть @Service");
                    ok(isFinalField(Solution.UserService.class, Solution.UserRepository.class),
                        "нужно final-поле UserRepository");
                    Object repo = proxy(Solution.UserRepository.class, (p, m, a) -> null);
                    notNull(construct(Solution.UserService.class, repo), "конструктор с UserRepository");
                });

                s.check("searchActive делегирует строку в репозиторий", () -> {
                    Object user = construct(Solution.User.class, 1L, "Иван", "ivan@example.com", true,
                        Solution.Role.USER);
                    Object[] received = new Object[1];
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("searchActive")) {
                            received[0] = args[0];
                            return List.of(user);
                        }
                        return null;
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    Object result = call(service, "searchActive", "иван");
                    eq("иван", received[0], "строка поиска передана в репозиторий");
                    ok(result instanceof List<?> list && list.size() == 1, "ожидался список из 1 пользователя");
                });

                s.check("deactivate возвращает true при 1 обновлении и false при 0", () -> {
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) ->
                        Long.valueOf(5L).equals(args[0]) ? 1 : 0);
                    Object service = construct(Solution.UserService.class, repo);
                    eq(true, call(service, "deactivate", 5L), "deactivate(5)");
                    eq(false, call(service, "deactivate", 99L), "deactivate(99)");
                });

                s.check("countAdmins передаёт Role.ADMIN и возвращает количество", () -> {
                    Object[] received = new Object[1];
                    Solution.UserRepository repo = proxy(Solution.UserRepository.class, (p, called, args) -> {
                        if (called.getName().equals("countByRole")) {
                            received[0] = args[0];
                            return 3L;
                        }
                        return null;
                    });
                    Object service = construct(Solution.UserService.class, repo);
                    eq(3L, call(service, "countAdmins"), "countAdmins()");
                    eq(Solution.Role.ADMIN, received[0], "роль, переданная в репозиторий");
                });

                return s.result();
                """,
            "searchActive помечен @Query с :part и @Param(\"part\")",
            "deactivate помечен @Modifying, @Transactional и @Query с UPDATE",
            "countByRole помечен @Query с COUNT и @Param(\"role\")",
            "UserService — @Service с внедрением репозитория через конструктор",
            "searchActive делегирует строку в репозиторий",
            "deactivate возвращает true при 1 обновлении и false при 0",
            "countAdmins передаёт Role.ADMIN и возвращает количество"));
    }
}
