package io.codearena.web;

import java.util.List;

/** Блок «Транзакции»: границы транзакций, readOnly и сервисный сценарий. */
final class SpringTxTasks {

    private SpringTxTasks() {
    }

    static void add(List<SpringTasks.SpringSpec> specs) {
        transfer(specs);
        readOnly(specs);
        orderService(specs);
        proxySelfInvocation(specs);
        proxyReadOnly(specs);
        proxyAtomicOperation(specs);
    }

    private static void transfer(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-tx-transfer", SpringTasks.BLOCK_TX,
            "Транзакционный перевод с проверками", "middle",
            """
                Реализуйте перевод денег между счетами так, чтобы проверки выполнялись до изменения балансов.

                **Что дано:** сущность `Account` (`id`, `owner`, `balance`), репозиторий `AccountRepository extends JpaRepository<Account, Long>`, исключения `AccountNotFoundException` и `InsufficientFundsException`, заготовка `TransferService` с внедрённым репозиторием.

                **Что нужно сделать:**
                1. Пометьте `TransferService` как `@Service`.
                2. Реализуйте `transfer(Long fromId, Long toId, long amount)` с `@Transactional`:
                   - если `amount <= 0`, бросьте `IllegalArgumentException`;
                   - загрузите оба счёта через `findById`, при отсутствии любого бросьте `AccountNotFoundException`;
                   - если на счёте списания недостаточно денег, бросьте `InsufficientFundsException`;
                   - измените балансы и сохраните оба счёта через `save`.
                3. Ничего не сохраняйте и не меняйте до прохождения всех проверок — тогда при исключении откатывать нечего.

                **Что проверит проверка:**
                1. `@Service` на классе, `@Transactional` на `transfer`, репозиторий внедрён через конструктор.
                2. Успешный перевод 5000 → 2000 суммы 1000: балансы 4000 и 3000, сохранены оба счёта.
                3. Недостаток средств: `InsufficientFundsException`, балансы не изменены, `save` не вызван.
                4. Неизвестный счёт: `AccountNotFoundException`, `save` не вызван.
                5. Неположительная сумма: `IllegalArgumentException`, `save` не вызван.
                6. Исключение при `save` не проглатывается и пробрасывается вызывающему.

                **Пример:** `transfer(1, 2, 1000)` при балансах 5000 и 2000 → 4000 и 3000; `transfer(1, 2, 9000)` → `InsufficientFundsException`.
                """,
            """
                public class Solution {
                    public static class Account {
                        private Long id;
                        private String owner;
                        private long balance;

                        public Account() {
                        }

                        public Account(Long id, String owner, long balance) {
                            this.id = id;
                            this.owner = owner;
                            this.balance = balance;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getOwner() {
                            return owner;
                        }

                        public void setOwner(String owner) {
                            this.owner = owner;
                        }

                        public long getBalance() {
                            return balance;
                        }

                        public void setBalance(long balance) {
                            this.balance = balance;
                        }
                    }

                    public interface AccountRepository extends JpaRepository<Account, Long> {
                    }

                    public static class AccountNotFoundException extends RuntimeException {
                        public AccountNotFoundException(Long id) {
                            super("Счёт не найден: " + id);
                        }
                    }

                    public static class InsufficientFundsException extends RuntimeException {
                        public InsufficientFundsException(String message) {
                            super(message);
                        }
                    }

                    public static class TransferService {
                        private final AccountRepository repository;

                        public TransferService(AccountRepository repository) {
                            this.repository = repository;
                        }

                        public void transfer(Long fromId, Long toId, long amount) {
                            // TODO: проверки, изменение балансов и сохранение
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class Account {
                        private Long id;
                        private String owner;
                        private long balance;

                        public Account() {
                        }

                        public Account(Long id, String owner, long balance) {
                            this.id = id;
                            this.owner = owner;
                            this.balance = balance;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getOwner() {
                            return owner;
                        }

                        public void setOwner(String owner) {
                            this.owner = owner;
                        }

                        public long getBalance() {
                            return balance;
                        }

                        public void setBalance(long balance) {
                            this.balance = balance;
                        }
                    }

                    public interface AccountRepository extends JpaRepository<Account, Long> {
                    }

                    public static class AccountNotFoundException extends RuntimeException {
                        public AccountNotFoundException(Long id) {
                            super("Счёт не найден: " + id);
                        }
                    }

                    public static class InsufficientFundsException extends RuntimeException {
                        public InsufficientFundsException(String message) {
                            super(message);
                        }
                    }

                    @Service
                    public static class TransferService {
                        private final AccountRepository repository;

                        public TransferService(AccountRepository repository) {
                            this.repository = repository;
                        }

                        @Transactional
                        public void transfer(Long fromId, Long toId, long amount) {
                            if (amount <= 0) {
                                throw new IllegalArgumentException("Сумма перевода должна быть положительной");
                            }
                            Account from = repository.findById(fromId)
                                .orElseThrow(() -> new AccountNotFoundException(fromId));
                            Account to = repository.findById(toId)
                                .orElseThrow(() -> new AccountNotFoundException(toId));
                            if (from.getBalance() < amount) {
                                throw new InsufficientFundsException(
                                    "Недостаточно средств на счёте: " + fromId);
                            }
                            from.setBalance(from.getBalance() - amount);
                            to.setBalance(to.getBalance() + amount);
                            repository.save(from);
                            repository.save(to);
                        }
                    }
                }
                """,
            "@Transactional + проверки до изменений",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("TransferService — @Service, transfer — @Transactional, зависимость через конструктор", () -> {
                    ok(Solution.TransferService.class.isAnnotationPresent(Service.class),
                        "TransferService должен быть @Service");
                    Method method = method(Solution.TransferService.class, "transfer",
                        Long.class, Long.class, long.class);
                    ok(method.isAnnotationPresent(Transactional.class),
                        "метод transfer должен быть помечен @Transactional");
                    ok(isFinalField(Solution.TransferService.class, Solution.AccountRepository.class),
                        "нужно final-поле AccountRepository");
                });

                s.check("Успешный перевод меняет балансы и сохраняет оба счёта", () -> {
                    Map<Long, Object> db = new HashMap<>();
                    db.put(1L, construct(Solution.Account.class, 1L, "Анна", 5000L));
                    db.put(2L, construct(Solution.Account.class, 2L, "Иван", 2000L));
                    List<String> saved = new ArrayList<>();
                    Solution.AccountRepository repo = proxy(Solution.AccountRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.ofNullable(db.get(args[0]));
                        }
                        if (called.getName().equals("save")) {
                            Object account = args[0];
                            saved.add(call(account, "getId") + ":" + call(account, "getBalance"));
                            return account;
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.TransferService.class, repo);
                    call(service, "transfer", 1L, 2L, 1000L);
                    eq(4000L, call(db.get(1L), "getBalance"), "баланс отправителя");
                    eq(3000L, call(db.get(2L), "getBalance"), "баланс получателя");
                    eq(List.of("1:4000", "2:3000"), saved, "сохранённые счета");
                });

                s.check("При недостатке средств исключение и никаких изменений", () -> {
                    Map<Long, Object> db = new HashMap<>();
                    db.put(1L, construct(Solution.Account.class, 1L, "Анна", 5000L));
                    db.put(2L, construct(Solution.Account.class, 2L, "Иван", 2000L));
                    List<Object> saved = new ArrayList<>();
                    Solution.AccountRepository repo = proxy(Solution.AccountRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.ofNullable(db.get(args[0]));
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.TransferService.class, repo);
                    expectThrows(Solution.InsufficientFundsException.class,
                        () -> call(service, "transfer", 1L, 2L, 9000L),
                        "ожидалось InsufficientFundsException");
                    eq(5000L, call(db.get(1L), "getBalance"), "баланс отправителя не изменился");
                    eq(2000L, call(db.get(2L), "getBalance"), "баланс получателя не изменился");
                    ok(saved.isEmpty(), "save не должен вызываться при ошибке");
                });

                s.check("Неизвестный счёт даёт AccountNotFoundException", () -> {
                    Map<Long, Object> db = new HashMap<>();
                    db.put(1L, construct(Solution.Account.class, 1L, "Анна", 5000L));
                    List<Object> saved = new ArrayList<>();
                    Solution.AccountRepository repo = proxy(Solution.AccountRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.ofNullable(db.get(args[0]));
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.TransferService.class, repo);
                    expectThrows(Solution.AccountNotFoundException.class,
                        () -> call(service, "transfer", 1L, 99L, 100L),
                        "ожидалось AccountNotFoundException для получателя");
                    expectThrows(Solution.AccountNotFoundException.class,
                        () -> call(service, "transfer", 99L, 1L, 100L),
                        "ожидалось AccountNotFoundException для отправителя");
                    ok(saved.isEmpty(), "save не должен вызываться при ошибке");
                });

                s.check("Неположительная сумма отклоняется до обращения к репозиторию", () -> {
                    List<String> calls = new ArrayList<>();
                    Solution.AccountRepository repo = proxy(Solution.AccountRepository.class, (p, called, args) -> {
                        calls.add(called.getName());
                        return Optional.empty();
                    });
                    Object service = construct(Solution.TransferService.class, repo);
                    expectThrows(IllegalArgumentException.class,
                        () -> call(service, "transfer", 1L, 2L, 0L), "сумма 0");
                    expectThrows(IllegalArgumentException.class,
                        () -> call(service, "transfer", 1L, 2L, -100L), "отрицательная сумма");
                    ok(calls.isEmpty(), "при неположительной сумме репозиторий не должен вызываться");
                });

                s.check("Ошибка сохранения пробрасывается вызывающему", () -> {
                    Map<Long, Object> db = new HashMap<>();
                    db.put(1L, construct(Solution.Account.class, 1L, "Анна", 5000L));
                    db.put(2L, construct(Solution.Account.class, 2L, "Иван", 2000L));
                    int[] saves = {0};
                    Solution.AccountRepository repo = proxy(Solution.AccountRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.ofNullable(db.get(args[0]));
                        }
                        if (called.getName().equals("save")) {
                            saves[0]++;
                            if (saves[0] == 2) {
                                throw new IllegalStateException("db down");
                            }
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.TransferService.class, repo);
                    IllegalStateException error = expectThrows(IllegalStateException.class,
                        () -> call(service, "transfer", 1L, 2L, 1000L),
                        "ошибка save должна проброситься");
                    ok(error.getMessage() != null && error.getMessage().contains("db down"),
                        "ожидалось исходное сообщение ошибки");
                });

                return s.result();
                """,
            "TransferService — @Service, transfer — @Transactional, зависимость через конструктор",
            "Успешный перевод меняет балансы и сохраняет оба счёта",
            "При недостатке средств исключение и никаких изменений",
            "Неизвестный счёт даёт AccountNotFoundException",
            "Неположительная сумма отклоняется до обращения к репозиторию",
            "Ошибка сохранения пробрасывается вызывающему"));
    }

    private static void readOnly(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-tx-readonly", SpringTasks.BLOCK_TX,
            "Транзакции только на чтение и запись", "middle",
            """
                Разделите операции чтения и пересчёта отчёта на разные транзакционные режимы.

                **Что дано:** сущность `Report` (`id`, `title`, `rows`, `total`), `ReportRepository`, исключение `ReportNotFoundException` и заготовка `ReportService`.

                **Что нужно сделать:**
                1. Пометьте `ReportService` как `@Service` и `@Transactional(readOnly = true)` на уровне класса.
                2. `getReport(Long id)` — верните отчёт из `findById` или бросьте `ReportNotFoundException(id)`.
                3. `listReports()` — верните `repository.findAll()`.
                4. `recalculate(Long id)` — пометьте `@Transactional` (запись), найдите отчёт (или бросьте `ReportNotFoundException`), установите `total = rows * 100L` и сохраните через `save`, вернув результат.

                **Что проверит проверка:**
                1. `@Service` на классе, `@Transactional(readOnly = true)` на классе и `@Transactional` на `recalculate`; репозиторий внедрён через конструктор.
                2. `getReport` возвращает найденный отчёт.
                3. `getReport` для отсутствующего id бросает `ReportNotFoundException` с id в сообщении.
                4. `listReports` возвращает данные из `findAll`.
                5. `recalculate` считает `total = rows * 100`, сохраняет отчёт и возвращает сохранённое значение.
                6. `recalculate` для отсутствующего id бросает `ReportNotFoundException` и не вызывает `save`.

                **Пример:** отчёт с `rows = 4` после `recalculate` имеет `total = 400`.
                """,
            """
                public class Solution {
                    public static class Report {
                        private Long id;
                        private String title;
                        private int rows;
                        private long total;

                        public Report() {
                        }

                        public Report(Long id, String title, int rows, long total) {
                            this.id = id;
                            this.title = title;
                            this.rows = rows;
                            this.total = total;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getTitle() {
                            return title;
                        }

                        public void setTitle(String title) {
                            this.title = title;
                        }

                        public int getRows() {
                            return rows;
                        }

                        public void setRows(int rows) {
                            this.rows = rows;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }

                    public interface ReportRepository extends JpaRepository<Report, Long> {
                    }

                    public static class ReportNotFoundException extends RuntimeException {
                        public ReportNotFoundException(Long id) {
                            super("Отчёт не найден: " + id);
                        }
                    }

                    public static class ReportService {
                        private final ReportRepository repository;

                        public ReportService(ReportRepository repository) {
                            this.repository = repository;
                        }

                        public Report getReport(Long id) {
                            return null;
                        }

                        public List<Report> listReports() {
                            return List.of();
                        }

                        public Report recalculate(Long id) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class Report {
                        private Long id;
                        private String title;
                        private int rows;
                        private long total;

                        public Report() {
                        }

                        public Report(Long id, String title, int rows, long total) {
                            this.id = id;
                            this.title = title;
                            this.rows = rows;
                            this.total = total;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getTitle() {
                            return title;
                        }

                        public void setTitle(String title) {
                            this.title = title;
                        }

                        public int getRows() {
                            return rows;
                        }

                        public void setRows(int rows) {
                            this.rows = rows;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }

                    public interface ReportRepository extends JpaRepository<Report, Long> {
                    }

                    public static class ReportNotFoundException extends RuntimeException {
                        public ReportNotFoundException(Long id) {
                            super("Отчёт не найден: " + id);
                        }
                    }

                    @Service
                    @Transactional(readOnly = true)
                    public static class ReportService {
                        private final ReportRepository repository;

                        public ReportService(ReportRepository repository) {
                            this.repository = repository;
                        }

                        public Report getReport(Long id) {
                            return repository.findById(id)
                                .orElseThrow(() -> new ReportNotFoundException(id));
                        }

                        public List<Report> listReports() {
                            return repository.findAll();
                        }

                        @Transactional
                        public Report recalculate(Long id) {
                            Report report = repository.findById(id)
                                .orElseThrow(() -> new ReportNotFoundException(id));
                            report.setTotal(report.getRows() * 100L);
                            return repository.save(report);
                        }
                    }
                }
                """,
            "@Transactional(readOnly = true) и переопределение на запись",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("@Service, readOnly на классе и @Transactional на recalculate", () -> {
                    ok(Solution.ReportService.class.isAnnotationPresent(Service.class),
                        "ReportService должен быть @Service");
                    Transactional classTx = Solution.ReportService.class.getAnnotation(Transactional.class);
                    ok(classTx != null && classTx.readOnly(),
                        "класс должен быть помечен @Transactional(readOnly = true)");
                    Method recalculate = method(Solution.ReportService.class, "recalculate", Long.class);
                    Transactional methodTx = recalculate.getAnnotation(Transactional.class);
                    ok(methodTx != null && !methodTx.readOnly(),
                        "recalculate должен быть помечен @Transactional (запись)");
                    ok(isFinalField(Solution.ReportService.class, Solution.ReportRepository.class),
                        "нужно final-поле ReportRepository");
                });

                s.check("getReport возвращает найденный отчёт", () -> {
                    Object report = construct(Solution.Report.class, 1L, "Продажи", 4, 0L);
                    Solution.ReportRepository repo = proxy(Solution.ReportRepository.class, (p, called, args) ->
                        called.getName().equals("findById") ? Optional.of(report) : null);
                    Object service = construct(Solution.ReportService.class, repo);
                    eq(report, call(service, "getReport", 1L), "getReport(1)");
                });

                s.check("getReport для отсутствующего отчёта бросает ReportNotFoundException", () -> {
                    Solution.ReportRepository repo = proxy(Solution.ReportRepository.class, (p, called, args) ->
                        Optional.empty());
                    Object service = construct(Solution.ReportService.class, repo);
                    Solution.ReportNotFoundException error = expectThrows(Solution.ReportNotFoundException.class,
                        () -> call(service, "getReport", 7L),
                        "ожидалось ReportNotFoundException");
                    ok(error.getMessage() != null && error.getMessage().contains("7"),
                        "сообщение должно содержать id: " + error.getMessage());
                });

                s.check("listReports возвращает данные из findAll", () -> {
                    Object first = construct(Solution.Report.class, 1L, "Продажи", 4, 400L);
                    Object second = construct(Solution.Report.class, 2L, "Склад", 2, 200L);
                    Solution.ReportRepository repo = proxy(Solution.ReportRepository.class, (p, called, args) ->
                        called.getName().equals("findAll") ? List.of(first, second) : null);
                    Object service = construct(Solution.ReportService.class, repo);
                    Object result = call(service, "listReports");
                    ok(result instanceof List<?> list && list.size() == 2, "ожидался список из 2 отчётов");
                });

                s.check("recalculate считает total = rows * 100 и сохраняет отчёт", () -> {
                    Object report = construct(Solution.Report.class, 1L, "Продажи", 4, 0L);
                    List<Object> saved = new ArrayList<>();
                    Solution.ReportRepository repo = proxy(Solution.ReportRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.of(report);
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            return args[0];
                        }
                        return null;
                    });
                    Object service = construct(Solution.ReportService.class, repo);
                    Object result = call(service, "recalculate", 1L);
                    eq(400L, call(report, "getTotal"), "total после пересчёта");
                    eq(1, saved.size(), "save должен быть вызван один раз");
                    eq(report, result, "recalculate возвращает сохранённый отчёт");
                });

                s.check("recalculate для отсутствующего отчёта не вызывает save", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.ReportRepository repo = proxy(Solution.ReportRepository.class, (p, called, args) -> {
                        if (called.getName().equals("findById")) {
                            return Optional.empty();
                        }
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                        }
                        return null;
                    });
                    Object service = construct(Solution.ReportService.class, repo);
                    expectThrows(Solution.ReportNotFoundException.class,
                        () -> call(service, "recalculate", 9L),
                        "ожидалось ReportNotFoundException");
                    ok(saved.isEmpty(), "save не должен вызываться");
                });

                return s.result();
                """,
            "@Service, readOnly на классе и @Transactional на recalculate",
            "getReport возвращает найденный отчёт",
            "getReport для отсутствующего отчёта бросает ReportNotFoundException",
            "listReports возвращает данные из findAll",
            "recalculate считает total = rows * 100 и сохраняет отчёт",
            "recalculate для отсутствующего отчёта не вызывает save"));
    }

    private static void orderService(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-tx-order", SpringTasks.BLOCK_TX,
            "Сервис оформления заказа", "middle",
            """
                Реализуйте транзакционный сервис создания заказа с проверкой входных данных и расчётом суммы.

                **Что дано:** `OrderRequest` (`customerEmail`, `items`), сущность `Order` (`id`, `customerEmail`, `items`, `total`), `PriceCalculator` с методом `total(List<String>)` (10 за каждую букву названия товара), `OrderRepository` и заготовка `OrderService` с внедрёнными зависимостями.

                **Что нужно сделать:**
                1. Пометьте `OrderService` как `@Service`, а `createOrder(OrderRequest)` — `@Transactional`.
                2. Проверьте, что `request` не `null`, `customerEmail` не пустой, а `items` не пустой; иначе бросьте `IllegalArgumentException` до обращения к репозиторию.
                3. Создайте `Order`: скопируйте email и список товаров (новый `ArrayList`), посчитайте `total` через `priceCalculator.total(items)`.
                4. Верните результат `repository.save(order)`.

                **Что проверит проверка:**
                1. `@Service` на классе, `@Transactional` на `createOrder`, обе зависимости внедрены через конструктор.
                2. Валидный заказ сохраняется: email и товары скопированы, `total = 70` для `["book", "pen"]`, `save` вызван один раз.
                3. Пустой список товаров: `IllegalArgumentException`, `save` не вызван.
                4. Пустой email: `IllegalArgumentException`, `save` не вызван.
                5. Исключение репозитория при `save` не проглатывается.

                **Пример:** `createOrder(OrderRequest("anna@example.com", ["book", "pen"]))` → заказ с `total = 70`.
                """,
            """
                public class Solution {
                    public static class OrderRequest {
                        private String customerEmail;
                        private List<String> items = new ArrayList<>();

                        public OrderRequest() {
                        }

                        public OrderRequest(String customerEmail, List<String> items) {
                            this.customerEmail = customerEmail;
                            this.items = items;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<String> getItems() {
                            return items;
                        }

                        public void setItems(List<String> items) {
                            this.items = items;
                        }
                    }

                    public static class Order {
                        private Long id;
                        private String customerEmail;
                        private List<String> items = new ArrayList<>();
                        private long total;

                        public Order() {
                        }

                        public Order(Long id, String customerEmail, List<String> items, long total) {
                            this.id = id;
                            this.customerEmail = customerEmail;
                            this.items = items;
                            this.total = total;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<String> getItems() {
                            return items;
                        }

                        public void setItems(List<String> items) {
                            this.items = items;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }

                    public static class PriceCalculator {
                        public long total(List<String> items) {
                            if (items == null) {
                                return 0L;
                            }
                            return items.stream().mapToLong(item -> (long) item.length() * 10L).sum();
                        }
                    }

                    public interface OrderRepository extends JpaRepository<Order, Long> {
                    }

                    public static class OrderService {
                        private final OrderRepository repository;
                        private final PriceCalculator priceCalculator;

                        public OrderService(OrderRepository repository, PriceCalculator priceCalculator) {
                            this.repository = repository;
                            this.priceCalculator = priceCalculator;
                        }

                        public Order createOrder(OrderRequest request) {
                            return null;
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class OrderRequest {
                        private String customerEmail;
                        private List<String> items = new ArrayList<>();

                        public OrderRequest() {
                        }

                        public OrderRequest(String customerEmail, List<String> items) {
                            this.customerEmail = customerEmail;
                            this.items = items;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<String> getItems() {
                            return items;
                        }

                        public void setItems(List<String> items) {
                            this.items = items;
                        }
                    }

                    public static class Order {
                        private Long id;
                        private String customerEmail;
                        private List<String> items = new ArrayList<>();
                        private long total;

                        public Order() {
                        }

                        public Order(Long id, String customerEmail, List<String> items, long total) {
                            this.id = id;
                            this.customerEmail = customerEmail;
                            this.items = items;
                            this.total = total;
                        }

                        public Long getId() {
                            return id;
                        }

                        public void setId(Long id) {
                            this.id = id;
                        }

                        public String getCustomerEmail() {
                            return customerEmail;
                        }

                        public void setCustomerEmail(String customerEmail) {
                            this.customerEmail = customerEmail;
                        }

                        public List<String> getItems() {
                            return items;
                        }

                        public void setItems(List<String> items) {
                            this.items = items;
                        }

                        public long getTotal() {
                            return total;
                        }

                        public void setTotal(long total) {
                            this.total = total;
                        }
                    }

                    public static class PriceCalculator {
                        public long total(List<String> items) {
                            if (items == null) {
                                return 0L;
                            }
                            return items.stream().mapToLong(item -> (long) item.length() * 10L).sum();
                        }
                    }

                    public interface OrderRepository extends JpaRepository<Order, Long> {
                    }

                    @Service
                    public static class OrderService {
                        private final OrderRepository repository;
                        private final PriceCalculator priceCalculator;

                        public OrderService(OrderRepository repository, PriceCalculator priceCalculator) {
                            this.repository = repository;
                            this.priceCalculator = priceCalculator;
                        }

                        @Transactional
                        public Order createOrder(OrderRequest request) {
                            if (request == null || request.getCustomerEmail() == null
                                || request.getCustomerEmail().isBlank()) {
                                throw new IllegalArgumentException("Не указан email покупателя");
                            }
                            if (request.getItems() == null || request.getItems().isEmpty()) {
                                throw new IllegalArgumentException("Заказ не содержит товаров");
                            }
                            Order order = new Order();
                            order.setCustomerEmail(request.getCustomerEmail());
                            order.setItems(new ArrayList<>(request.getItems()));
                            order.setTotal(priceCalculator.total(request.getItems()));
                            return repository.save(order);
                        }
                    }
                }
                """,
            "Сервисный сценарий с @Transactional",
            """
                SpringTaskSupport s = new SpringTaskSupport();

                s.check("@Service, @Transactional на createOrder и внедрение зависимостей", () -> {
                    ok(Solution.OrderService.class.isAnnotationPresent(Service.class),
                        "OrderService должен быть @Service");
                    ok(Solution.OrderService.class.getAnnotation(Transactional.class) != null
                            || method(Solution.OrderService.class, "createOrder", Solution.OrderRequest.class)
                                .isAnnotationPresent(Transactional.class),
                        "createOrder должен быть @Transactional");
                    ok(isFinalField(Solution.OrderService.class, Solution.OrderRepository.class),
                        "нужно final-поле OrderRepository");
                    ok(isFinalField(Solution.OrderService.class, Solution.PriceCalculator.class),
                        "нужно final-поле PriceCalculator");
                });

                s.check("Валидный заказ сохраняется с рассчитанной суммой", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        if (called.getName().equals("save")) {
                            saved.add(args[0]);
                            call(args[0], "setId", 1L);
                            return args[0];
                        }
                        throw new UnsupportedOperationException(called.getName());
                    });
                    Object service = construct(Solution.OrderService.class, repo, new Solution.PriceCalculator());
                    List<String> items = new ArrayList<>(List.of("book", "pen"));
                    Object request = construct(Solution.OrderRequest.class, "anna@example.com", items);
                    Object order = call(service, "createOrder", request);
                    eq(1, saved.size(), "save должен быть вызван один раз");
                    eq(order, saved.get(0), "createOrder возвращает сохранённый заказ");
                    eq(1L, call(order, "getId"), "id");
                    eq("anna@example.com", call(order, "getCustomerEmail"), "email");
                    eq(70L, call(order, "getTotal"), "total = 4*10 + 3*10");
                    List<?> orderItems = (List<?>) call(order, "getItems");
                    eq(List.of("book", "pen"), orderItems, "товары заказа");
                    items.add("extra");
                    eq(2, ((List<?>) call(order, "getItems")).size(),
                        "список товаров должен быть скопирован, а не разделён с запросом");
                });

                s.check("Пустой список товаров отклоняется без save", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        saved.add(args[0]);
                        return args[0];
                    });
                    Object service = construct(Solution.OrderService.class, repo, new Solution.PriceCalculator());
                    Object request = construct(Solution.OrderRequest.class, "anna@example.com", new ArrayList<>());
                    expectThrows(IllegalArgumentException.class,
                        () -> call(service, "createOrder", request),
                        "ожидалось IllegalArgumentException для пустого списка товаров");
                    ok(saved.isEmpty(), "save не должен вызываться");
                });

                s.check("Пустой email отклоняется без save", () -> {
                    List<Object> saved = new ArrayList<>();
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        saved.add(args[0]);
                        return args[0];
                    });
                    Object service = construct(Solution.OrderService.class, repo, new Solution.PriceCalculator());
                    Object request = construct(Solution.OrderRequest.class, "  ",
                        new ArrayList<>(List.of("book")));
                    expectThrows(IllegalArgumentException.class,
                        () -> call(service, "createOrder", request),
                        "ожидалось IllegalArgumentException для пустого email");
                    ok(saved.isEmpty(), "save не должен вызываться");
                });

                s.check("Ошибка репозитория при save пробрасывается", () -> {
                    Solution.OrderRepository repo = proxy(Solution.OrderRepository.class, (p, called, args) -> {
                        throw new IllegalStateException("db down");
                    });
                    Object service = construct(Solution.OrderService.class, repo, new Solution.PriceCalculator());
                    Object request = construct(Solution.OrderRequest.class, "anna@example.com",
                        new ArrayList<>(List.of("book")));
                    IllegalStateException error = expectThrows(IllegalStateException.class,
                        () -> call(service, "createOrder", request),
                        "ошибка save должна проброситься");
                    ok(error.getMessage() != null && error.getMessage().contains("db down"),
                        "ожидалось исходное сообщение ошибки");
                });

                return s.result();
                """,
            "@Service, @Transactional на createOrder и внедрение зависимостей",
            "Валидный заказ сохраняется с рассчитанной суммой",
            "Пустой список товаров отклоняется без save",
            "Пустой email отклоняется без save",
            "Ошибка репозитория при save пробрасывается"));
    }

    private static void proxySelfInvocation(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-tx-proxy-self-invocation", SpringTasks.BLOCK_TX,
            "Прокси Spring: self-invocation и REQUIRES_NEW", "middle",
            """
                Разберитесь, почему вызов `this.writeAudit(orderId)` внутри `checkout` игнорирует `@Transactional(propagation = REQUIRES_NEW)`.

                **Что дано:** `AuditLog` — in-memory журнал аудита, `OrderService.checkout(orderId)` помечен `@Transactional` и после записи аудита имитирует ошибку оплаты `throw new IllegalStateException("Оплата не прошла")`. Метод `writeAudit` помечен `@Transactional(propagation = Propagation.REQUIRES_NEW)`, но вызывается из `checkout` через `this`.

                **Почему это неправильно:** Spring оборачивает бин в прокси и открывает транзакцию только при вызове метода **через прокси**. Вызов `this.writeAudit(...)` идёт напрямую в целевой объект мимо прокси, поэтому `REQUIRES_NEW` не срабатывает: аудит попадает во внешнюю транзакцию и откатывается вместе с `checkout`.

                **Что нужно сделать:**
                1. Сделайте так, чтобы запись аудита действительно выполнялась в отдельной `REQUIRES_NEW`-транзакции: вынесите `writeAudit` в отдельный бин `AuditService` (предпочтительно) или вызовите собственный прокси через self-injection (`@Lazy`).
                2. `OrderService.checkout` должен по-прежнему быть `@Transactional`, записывать аудит и пробрасывать `IllegalStateException` — ошибка оплаты должна откатывать внешнюю транзакцию.
                3. Не удаляйте `AuditLog`: результат аудита должен содержать `audit:<orderId>`.

                **Что проверит проверка:** тест подменяет `PlatformTransactionManager` и записывает границы транзакций.
                1. `OrderService` — `@Service`, `checkout` — `@Transactional`, контекст поднимается.
                2. `checkout` пишет `audit:42` и пробрасывает `IllegalStateException`.
                3. Открываются две транзакции: внешняя `REQUIRED` (запись) и внутренняя `REQUIRES_NEW` (запись).
                4. Внутренняя транзакция коммитится, а внешняя откатывается: события `begin:REQUIRED:write`, `begin:REQUIRES_NEW:write`, `commit`, `rollback`.

                **Пример:** после `checkout("42")` журнал содержит `audit:42`, а менеджер транзакций фиксирует две транзакции: commit для аудита и rollback для заказа.
                """,
            """
                public class Solution {
                    @Component
                    public static class AuditLog {
                        private final List<String> entries = new CopyOnWriteArrayList<>();

                        public void add(String entry) {
                            entries.add(entry);
                        }

                        public List<String> entries() {
                            return List.copyOf(entries);
                        }
                    }

                    @Service
                    public static class OrderService {
                        private final AuditLog auditLog;

                        public OrderService(AuditLog auditLog) {
                            this.auditLog = auditLog;
                        }

                        @Transactional
                        public void checkout(String orderId) {
                            writeAudit(orderId);
                            throw new IllegalStateException("Оплата не прошла");
                        }

                        @Transactional(propagation = Propagation.REQUIRES_NEW)
                        public void writeAudit(String orderId) {
                            auditLog.add("audit:" + orderId);
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @Component
                    public static class AuditLog {
                        private final List<String> entries = new CopyOnWriteArrayList<>();

                        public void add(String entry) {
                            entries.add(entry);
                        }

                        public List<String> entries() {
                            return List.copyOf(entries);
                        }
                    }

                    @Service
                    public static class AuditService {
                        private final AuditLog auditLog;

                        public AuditService(AuditLog auditLog) {
                            this.auditLog = auditLog;
                        }

                        @Transactional(propagation = Propagation.REQUIRES_NEW)
                        public void writeAudit(String orderId) {
                            auditLog.add("audit:" + orderId);
                        }
                    }

                    @Service
                    public static class OrderService {
                        private final AuditService auditService;

                        public OrderService(AuditService auditService) {
                            this.auditService = auditService;
                        }

                        @Transactional
                        public void checkout(String orderId) {
                            auditService.writeAudit(orderId);
                            throw new IllegalStateException("Оплата не прошла");
                        }
                    }
                }
                """,
            "self-invocation обходит прокси · вынос в отдельный бин",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Supplier<AnnotationConfigApplicationContext> contextFactory = () -> {
                    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
                    ctx.register(SpringTaskSupport.TxTestConfig.class);
                    registerUserBeans(ctx, Solution.class);
                    ctx.refresh();
                    return ctx;
                };

                s.check("OrderService — @Service, checkout — @Transactional", () -> {
                    ok(Solution.OrderService.class.isAnnotationPresent(Service.class),
                        "OrderService должен быть @Service");
                    Method checkout = method(Solution.OrderService.class, "checkout", String.class);
                    ok(checkout.isAnnotationPresent(Transactional.class), "checkout должен быть @Transactional");
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        notNull(ctx.getBean(Solution.OrderService.class), "OrderService должен быть бином");
                        notNull(ctx.getBean(Solution.AuditLog.class), "AuditLog должен быть бином");
                    }
                });

                s.check("checkout пишет аудит и пробрасывает ошибку оплаты", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.OrderService.class);
                        Object auditLog = ctx.getBean(Solution.AuditLog.class);
                        expectThrows(IllegalStateException.class, () -> call(service, "checkout", "42"),
                            "checkout должен пробросить IllegalStateException");
                        List<?> entries = (List<?>) call(auditLog, "entries");
                        ok(entries.contains("audit:42"), "аудит должен содержать audit:42: " + entries);
                    }
                });

                s.check("Открываются две транзакции: REQUIRED и REQUIRES_NEW", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.OrderService.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        tx.clear();
                        expectThrows(IllegalStateException.class, () -> call(service, "checkout", "42"),
                            "ошибка оплаты");
                        List<String> begins = tx.events().stream()
                            .filter(event -> event.startsWith("begin:"))
                            .toList();
                        eq(List.of("begin:REQUIRED:write", "begin:REQUIRES_NEW:write"), begins,
                            "внешняя и внутренняя транзакции");
                    }
                });

                s.check("Внутренняя транзакция коммитится, внешняя откатывается", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.OrderService.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        tx.clear();
                        expectThrows(IllegalStateException.class, () -> call(service, "checkout", "42"),
                            "ошибка оплаты");
                        eq(List.of("begin:REQUIRED:write", "begin:REQUIRES_NEW:write", "commit", "rollback"),
                            tx.events(), "commit внутренней и rollback внешней транзакции");
                    }
                });

                return s.result();
                """,
            "OrderService — @Service, checkout — @Transactional",
            "checkout пишет аудит и пробрасывает ошибку оплаты",
            "Открываются две транзакции: REQUIRED и REQUIRES_NEW",
            "Внутренняя транзакция коммитится, внешняя откатывается"));
    }

    private static void proxyReadOnly(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-tx-proxy-readonly", SpringTasks.BLOCK_TX,
            "Прокси Spring: readOnly и запись через self-invocation", "middle",
            """
                Исправьте сервис отчётов: чтение должно идти в `readOnly`-транзакции, а отметка о последнем доступе — в отдельной пишущей транзакции.

                **Что дано:** `Report` (`id`, `title`), `ReportRepository` с методами `findById`, `touch` и счётчиком `touches`, `ReportService.getReport(id)` помечен `@Transactional(readOnly = true)`, а `updateLastAccess(id)` — `@Transactional(propagation = Propagation.REQUIRES_NEW)`.

                **Почему это неправильно:** `getReport` вызывает `updateLastAccess(id)` через `this`. Spring-прокси не участвует во внутреннем вызове, поэтому `REQUIRES_NEW` игнорируется, и запись `repository.touch(id)` выполняется внутри `readOnly`-транзакции чтения. В реальной БД это либо ошибка драйвера, либо неожиданное поведение flush.

                **Что нужно сделать:**
                1. Оставьте `getReport` с `@Transactional(readOnly = true)` — это операция чтения.
                2. Добейтесь, чтобы `touch` выполнялся в отдельной пишущей `REQUIRES_NEW`-транзакции: вынесите `updateLastAccess` в отдельный бин (например, `ReportAccessTracker` с `@Component` и `@Transactional(propagation = REQUIRES_NEW)`, внедрённый в сервис) или используйте self-injection через `@Lazy`.
                3. `getReport` должен возвращать отчёт, для отсутствующего id бросать `IllegalArgumentException` и не вызывать `touch`.

                **Что проверит проверка:**
                1. `ReportService` — `@Service`, `getReport` — `@Transactional(readOnly = true)`.
                2. `getReport(1)` возвращает отчёт `"Продажи"` и увеличивает `touches()` до 1.
                3. Для отсутствующего id — `IllegalArgumentException`, `touches()` остаётся 0.
                4. Открываются две транзакции: `begin:REQUIRED:readOnly` и `begin:REQUIRES_NEW:write`.
                5. Обе транзакции коммитятся: `begin:REQUIRED:readOnly`, `begin:REQUIRES_NEW:write`, `commit`, `commit`.

                **Пример:** вызов `getReport(1)` возвращает отчёт и фиксирует две транзакции в менеджере: readOnly-чтение и отдельную запись отметки доступа.
                """,
            """
                public class Solution {
                    public static class Report {
                        private final Long id;
                        private final String title;

                        public Report(Long id, String title) {
                            this.id = id;
                            this.title = title;
                        }

                        public Long getId() {
                            return id;
                        }

                        public String getTitle() {
                            return title;
                        }
                    }

                    @Component
                    public static class ReportRepository {
                        private final Map<Long, Report> reports = new HashMap<>();
                        private final AtomicInteger touches = new AtomicInteger();

                        public ReportRepository() {
                            reports.put(1L, new Report(1L, "Продажи"));
                        }

                        public Optional<Report> findById(Long id) {
                            return Optional.ofNullable(reports.get(id));
                        }

                        public void touch(Long id) {
                            touches.incrementAndGet();
                        }

                        public int touches() {
                            return touches.get();
                        }
                    }

                    @Service
                    public static class ReportService {
                        private final ReportRepository repository;

                        public ReportService(ReportRepository repository) {
                            this.repository = repository;
                        }

                        @Transactional(readOnly = true)
                        public Report getReport(Long id) {
                            Report report = repository.findById(id)
                                .orElseThrow(() -> new IllegalArgumentException("Отчёт не найден: " + id));
                            updateLastAccess(id);
                            return report;
                        }

                        @Transactional(propagation = Propagation.REQUIRES_NEW)
                        public void updateLastAccess(Long id) {
                            repository.touch(id);
                        }
                    }
                }
                """,
            """
                public class Solution {
                    public static class Report {
                        private final Long id;
                        private final String title;

                        public Report(Long id, String title) {
                            this.id = id;
                            this.title = title;
                        }

                        public Long getId() {
                            return id;
                        }

                        public String getTitle() {
                            return title;
                        }
                    }

                    @Component
                    public static class ReportRepository {
                        private final Map<Long, Report> reports = new HashMap<>();
                        private final AtomicInteger touches = new AtomicInteger();

                        public ReportRepository() {
                            reports.put(1L, new Report(1L, "Продажи"));
                        }

                        public Optional<Report> findById(Long id) {
                            return Optional.ofNullable(reports.get(id));
                        }

                        public void touch(Long id) {
                            touches.incrementAndGet();
                        }

                        public int touches() {
                            return touches.get();
                        }
                    }

                    @Service
                    public static class ReportAccessTracker {
                        private final ReportRepository repository;

                        public ReportAccessTracker(ReportRepository repository) {
                            this.repository = repository;
                        }

                        @Transactional(propagation = Propagation.REQUIRES_NEW)
                        public void touch(Long id) {
                            repository.touch(id);
                        }
                    }

                    @Service
                    public static class ReportService {
                        private final ReportRepository repository;
                        private final ReportAccessTracker accessTracker;

                        public ReportService(ReportRepository repository, ReportAccessTracker accessTracker) {
                            this.repository = repository;
                            this.accessTracker = accessTracker;
                        }

                        @Transactional(readOnly = true)
                        public Report getReport(Long id) {
                            Report report = repository.findById(id)
                                .orElseThrow(() -> new IllegalArgumentException("Отчёт не найден: " + id));
                            accessTracker.touch(id);
                            return report;
                        }
                    }
                }
                """,
            "readOnly-прокси · вынос записи в отдельный бин",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Supplier<AnnotationConfigApplicationContext> contextFactory = () -> {
                    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
                    ctx.register(SpringTaskSupport.TxTestConfig.class);
                    registerUserBeans(ctx, Solution.class);
                    ctx.refresh();
                    return ctx;
                };

                s.check("ReportService и getReport размечены @Service и @Transactional(readOnly = true)", () -> {
                    ok(Solution.ReportService.class.isAnnotationPresent(Service.class),
                        "ReportService должен быть @Service");
                    Method getReport = method(Solution.ReportService.class, "getReport", Long.class);
                    Transactional transactional = getReport.getAnnotation(Transactional.class);
                    ok(transactional != null && transactional.readOnly(),
                        "getReport должен быть @Transactional(readOnly = true)");
                });

                s.check("getReport возвращает отчёт и обновляет доступ", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.ReportService.class);
                        Object repository = ctx.getBean(Solution.ReportRepository.class);
                        Object report = call(service, "getReport", 1L);
                        eq("Продажи", call(report, "getTitle"), "название отчёта");
                        eq(1, call(repository, "touches"), "количество отметок доступа");
                    }
                });

                s.check("Отсутствующий отчёт даёт IllegalArgumentException без touch", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.ReportService.class);
                        Object repository = ctx.getBean(Solution.ReportRepository.class);
                        expectThrows(IllegalArgumentException.class, () -> call(service, "getReport", 99L),
                            "ожидалось IllegalArgumentException");
                        eq(0, call(repository, "touches"), "touch не должен вызываться");
                    }
                });

                s.check("Запись о доступе идёт в отдельной REQUIRES_NEW-транзакции", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.ReportService.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        tx.clear();
                        call(service, "getReport", 1L);
                        List<String> begins = tx.events().stream()
                            .filter(event -> event.startsWith("begin:"))
                            .toList();
                        eq(List.of("begin:REQUIRED:readOnly", "begin:REQUIRES_NEW:write"), begins,
                            "чтение и отдельная запись отметки доступа");
                    }
                });

                s.check("Обе транзакции завершаются commit", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.ReportService.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        tx.clear();
                        call(service, "getReport", 1L);
                        eq(List.of("begin:REQUIRED:readOnly", "begin:REQUIRES_NEW:write", "commit", "commit"),
                            tx.events(), "порядок завершения транзакций");
                    }
                });

                return s.result();
                """,
            "ReportService и getReport размечены @Service и @Transactional(readOnly = true)",
            "getReport возвращает отчёт и обновляет доступ",
            "Отсутствующий отчёт даёт IllegalArgumentException без touch",
            "Запись о доступе идёт в отдельной REQUIRES_NEW-транзакции",
            "Обе транзакции завершаются commit"));
    }

    private static void proxyAtomicOperation(List<SpringTasks.SpringSpec> specs) {
        specs.add(SpringTasks.spec(
            "spring-tx-proxy-atomic-operation", SpringTasks.BLOCK_TX,
            "Прокси Spring: атомарная операция и приватные шаги", "middle",
            """
                Исправьте сервис заказов: резервирование товара и списание оплаты должны выполняться в одной транзакции.

                **Что дано:** `InventoryRepository.reserve(sku)` резервирует товар, `PaymentGateway.charge(sku)` списывает оплату (и бросает `IllegalStateException`, если включён флаг `failNext`), `OrderService.placeOrder(sku)` вызывает `reserveStock(sku)` и `chargePayment(sku)`.

                **Почему это неправильно:** `placeOrder` не помечен `@Transactional`, а `reserveStock` и `chargePayment` помечены `@Transactional`, но вызываются через `this`. Spring-прокси не участвует во внутренних вызовах, поэтому не открывается **ни одной** транзакции. Если `chargePayment` упадёт, `reserveStock` уже выполнился без транзакции и не откатится.

                **Что нужно сделать:**
                1. Пометьте `placeOrder` как `@Transactional`, чтобы весь сценарий шёл в одной транзакции.
                2. Уберите `@Transactional` с внутренних шагов и сделайте `reserveStock`/`chargePayment` приватными helper-методами (или оставьте их без транзакционных аннотаций): транзакционная граница должна быть одна — на публичном методе-сценарии. Вызов через self-injection с `@Transactional` на внутренних методах с propagation `REQUIRED` тоже сольётся в одну транзакцию, но приватные методы проще и честнее показывают границу.
                3. При ошибке оплаты исключение должно пробрасываться, а транзакция — откатываться.

                **Что проверит проверка:** тест подменяет `PlatformTransactionManager` и записывает границы транзакций.
                1. `OrderService` — `@Service` с внедрением `InventoryRepository` и `PaymentGateway` через конструктор.
                2. Успешный заказ вызывает `reserve` и `charge` и открывает ровно одну транзакцию: `begin:REQUIRED:write`, `commit`.
                3. При ошибке оплаты исключение пробрасывается, `charge` не проходит, транзакция откатывается: `begin:REQUIRED:write`, `rollback`.
                4. После отклонённой оплаты следующий успешный заказ снова проходит в одной транзакции.

                **Пример:** при `failNext = true` вызов `placeOrder("BOOK-2")` бросает `IllegalStateException`, а менеджер транзакций показывает одну `REQUIRED`-транзакцию с `rollback` вместо двух независимых или отсутствующих транзакций.
                """,
            """
                public class Solution {
                    @Component
                    public static class InventoryRepository {
                        private final List<String> reserved = new CopyOnWriteArrayList<>();

                        public void reserve(String sku) {
                            reserved.add(sku);
                        }

                        public List<String> reserved() {
                            return List.copyOf(reserved);
                        }
                    }

                    @Component
                    public static class PaymentGateway {
                        private final List<String> charges = new CopyOnWriteArrayList<>();
                        private boolean failNext;

                        public void charge(String sku) {
                            if (failNext) {
                                throw new IllegalStateException("Оплата отклонена");
                            }
                            charges.add(sku);
                        }

                        public void failNext(boolean fail) {
                            this.failNext = fail;
                        }

                        public List<String> charges() {
                            return List.copyOf(charges);
                        }
                    }

                    @Service
                    public static class OrderService {
                        private final InventoryRepository inventory;
                        private final PaymentGateway payment;

                        public OrderService(InventoryRepository inventory, PaymentGateway payment) {
                            this.inventory = inventory;
                            this.payment = payment;
                        }

                        public void placeOrder(String sku) {
                            reserveStock(sku);
                            chargePayment(sku);
                        }

                        @Transactional
                        public void reserveStock(String sku) {
                            inventory.reserve(sku);
                        }

                        @Transactional
                        public void chargePayment(String sku) {
                            payment.charge(sku);
                        }
                    }
                }
                """,
            """
                public class Solution {
                    @Component
                    public static class InventoryRepository {
                        private final List<String> reserved = new CopyOnWriteArrayList<>();

                        public void reserve(String sku) {
                            reserved.add(sku);
                        }

                        public List<String> reserved() {
                            return List.copyOf(reserved);
                        }
                    }

                    @Component
                    public static class PaymentGateway {
                        private final List<String> charges = new CopyOnWriteArrayList<>();
                        private boolean failNext;

                        public void charge(String sku) {
                            if (failNext) {
                                throw new IllegalStateException("Оплата отклонена");
                            }
                            charges.add(sku);
                        }

                        public void failNext(boolean fail) {
                            this.failNext = fail;
                        }

                        public List<String> charges() {
                            return List.copyOf(charges);
                        }
                    }

                    @Service
                    public static class OrderService {
                        private final InventoryRepository inventory;
                        private final PaymentGateway payment;

                        public OrderService(InventoryRepository inventory, PaymentGateway payment) {
                            this.inventory = inventory;
                            this.payment = payment;
                        }

                        @Transactional
                        public void placeOrder(String sku) {
                            reserveStock(sku);
                            chargePayment(sku);
                        }

                        private void reserveStock(String sku) {
                            inventory.reserve(sku);
                        }

                        private void chargePayment(String sku) {
                            payment.charge(sku);
                        }
                    }
                }
                """,
            "одна транзакционная граница на публичном методе",
            """
                SpringTaskSupport s = new SpringTaskSupport();
                Supplier<AnnotationConfigApplicationContext> contextFactory = () -> {
                    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
                    ctx.register(SpringTaskSupport.TxTestConfig.class);
                    registerUserBeans(ctx, Solution.class);
                    ctx.refresh();
                    return ctx;
                };

                s.check("OrderService — @Service с внедрением репозитория и оплаты", () -> {
                    ok(Solution.OrderService.class.isAnnotationPresent(Service.class),
                        "OrderService должен быть @Service");
                    ok(isFinalField(Solution.OrderService.class, Solution.InventoryRepository.class),
                        "нужно final-поле InventoryRepository");
                    ok(isFinalField(Solution.OrderService.class, Solution.PaymentGateway.class),
                        "нужно final-поле PaymentGateway");
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        notNull(ctx.getBean(Solution.OrderService.class), "OrderService должен быть бином");
                    }
                });

                s.check("Успешный заказ резервирует товар, списывает оплату и коммитит одну транзакцию", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.OrderService.class);
                        Object inventory = ctx.getBean(Solution.InventoryRepository.class);
                        Object payment = ctx.getBean(Solution.PaymentGateway.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        tx.clear();
                        call(service, "placeOrder", "BOOK-1");
                        eq(List.of("BOOK-1"), call(inventory, "reserved"), "резервирование товара");
                        eq(List.of("BOOK-1"), call(payment, "charges"), "списание оплаты");
                        eq(List.of("begin:REQUIRED:write", "commit"), tx.events(),
                            "ровно одна транзакция с commit");
                    }
                });

                s.check("При ошибке оплаты исключение пробрасывается, а транзакция откатывается", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.OrderService.class);
                        Object payment = ctx.getBean(Solution.PaymentGateway.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        call(payment, "failNext", true);
                        tx.clear();
                        expectThrows(IllegalStateException.class, () -> call(service, "placeOrder", "BOOK-2"),
                            "ошибка оплаты должна проброситься");
                        ok(((List<?>) call(payment, "charges")).isEmpty(), "оплата не должна пройти");
                        eq(List.of("begin:REQUIRED:write", "rollback"), tx.events(),
                            "одна транзакция с rollback");
                    }
                });

                s.check("После отклонённой оплаты следующий заказ проходит в одной транзакции", () -> {
                    try (AnnotationConfigApplicationContext ctx = contextFactory.get()) {
                        Object service = ctx.getBean(Solution.OrderService.class);
                        Object payment = ctx.getBean(Solution.PaymentGateway.class);
                        SpringTaskSupport.RecordingTransactionManager tx =
                            ctx.getBean(SpringTaskSupport.RecordingTransactionManager.class);
                        call(payment, "failNext", true);
                        expectThrows(IllegalStateException.class, () -> call(service, "placeOrder", "BOOK-2"),
                            "первая оплата должна упасть");
                        call(payment, "failNext", false);
                        tx.clear();
                        call(service, "placeOrder", "BOOK-3");
                        eq(List.of("BOOK-3"), call(payment, "charges"), "вторая оплата должна пройти");
                        eq(List.of("begin:REQUIRED:write", "commit"), tx.events(),
                            "следующий заказ снова в одной транзакции");
                    }
                });

                return s.result();
                """,
            "OrderService — @Service с внедрением репозитория и оплаты",
            "Успешный заказ резервирует товар, списывает оплату и коммитит одну транзакцию",
            "При ошибке оплаты исключение пробрасывается, а транзакция откатывается",
            "После отклонённой оплаты следующий заказ проходит в одной транзакции"));
    }
}
