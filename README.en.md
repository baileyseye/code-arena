# Code Arena

**[Русский](README.md)** · [English](README.en.md)

<p align="left">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.2-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot 3.2">
  <img src="https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white" alt="PostgreSQL 16">
</p>

A local trainer for preparing for Java interviews: algorithms, strings, data structures, streams, SQL and Spring in a single application. Code is compiled and executed for real, and tasks are verified by automated tests.

![Code Arena main screen](docs/screenshots/landing.jpg)

## What this is

Code Arena is a personal playground for live coding. Instead of reading solutions, you write code in the editor, run it and immediately see which tests passed and which did not.

- **Real Java compilation** — a solution is built and executed in an isolated temporary directory.
- **A real PostgreSQL** — SQL queries go to PostgreSQL 16 running in Docker.
- **Spring tasks** — controllers, services, DTOs, entities, repositories, transactions and DI are verified by compilation and behavioural tests.
- **Streams over objects** — tasks with nested `User`, `Employee`, `Order`, `Product` and `Student`.
- **Theory and walkthrough** — every task has a solution plan, complexity and an explanation.
- **Progress** — solved tasks and drafts are stored in the browser’s `localStorage`.
- **Catalog and search** — filters by category and difficulty, a random task and jumping to the next one.

## Categories

| Category | What’s inside |
| --- | --- |
| Algorithms | Arrays, two pointers, greedy tasks |
| Strings | Palindromes, anagrams, prefixes |
| Stack and queue | Brackets, RPN, monotonic stack |
| Streams | `map`, `filter`, `flatMap`, `groupingBy` |
| Streams over objects | Nested classes and collections |
| Trees | Traversals, depth, BST |
| SQL | SELECT, JOIN, aggregates, windows, CTE |
| Spring | Controllers, DI, JPA, transactions |
| LeetCode | Classic interview tasks |

## Screenshots

### Catalog and progress

![Catalog and progress](docs/screenshots/catalog.jpg)

### Java task

![Java task](docs/screenshots/task-java.jpg)

### SQL task

![SQL task](docs/screenshots/task-sql.jpg)

## Stack

- Java 21
- Spring Boot 3.2
- Maven
- PostgreSQL 16 in Docker
- Docker Compose
- Ace Editor
- Vanilla JavaScript, HTML and CSS

## Quick start

### Requirements

- JDK 21
- Maven 3.9+ or IntelliJ IDEA with Maven project import
- Docker Desktop

### 1. Start PostgreSQL

SQL tasks need a real database. Bring it up from the project root:

```bash
docker compose up -d
```

Check the status:

```bash
docker compose ps
```

The container must be `healthy`. Connection parameters:

- host: `127.0.0.1`
- port: `55432`
- database: `code_arena`
- user: `test`
- password: `test`

Stop the database:

```bash
docker compose down
```

### 2. Start the application

Build the project:

```bash
mvn package
```

Run the jar:

```bash
java -jar target/code-arena-1.0-SNAPSHOT.jar
```

Or open the project in IntelliJ IDEA and run `CodeArenaApplication`.

Open in your browser:

```text
http://localhost:8080
```

## How to use it

1. Pick a category in the left menu or press “Random task”.
2. Read the statement, the examples and the solution plan.
3. Write code in the editor.
4. Press “Run” or `Ctrl + Enter`.
5. Review the test results and work through the errors.

For SQL tasks the statement panel shows the schema and test data. The query runs in PostgreSQL rather than being simulated on the frontend.

## How checks work

Java solutions are compiled via `javax.tools.JavaCompiler` and run in a separate process with a timeout. Spring tasks are additionally verified via reflection and behavioural scenarios.

SQL checks work like this:

1. A connection to PostgreSQL is opened.
2. A transaction is started.
3. The task’s `setupSql` runs — tables and data are created.
4. Your query runs.
5. The result is compared with the expected one.
6. The transaction is rolled back.

That is why the database keeps no state between runs: every test starts from a clean schema. In `compose.yaml` PostgreSQL uses `tmpfs`, so data is not written to a Docker volume at all.

## Project structure

```text
src/main/java/io/codearena/
  web/                 # контроллер, реестр задач, запуск и проверка решений
  web/dto/             # запросы и ответы API
src/main/resources/
  static/              # интерфейс: HTML, CSS, JavaScript
  application.properties
src/test/java/io/codearena/web/
  *SelfCheckTest.java  # проверки каталога, подсказок и эталонных решений
compose.yaml           # PostgreSQL для SQL-задач
docs/screenshots/      # скриншоты для README
```

## Tests

```bash
mvn test
```

SQL tests require Docker to be running and the database to be up:

```bash
docker compose up -d
mvn test
```

If you only need the jar without tests:

```bash
mvn package -DskipTests
```

## Good to know

- The application does not use JPA for its own data: PostgreSQL is only needed as a sandbox for SQL tasks.
- Progress is stored in the browser, so clearing `localStorage` resets the solved-task marks.
- The application can lazily create the `code-arena-postgres` container on its own, but Docker Compose is more convenient: you can see the image download and the container status.
- If an old `code-arena-postgres` container created before Compose appeared is still around, remove it once:

```bash
docker rm -f code-arena-postgres
docker compose up -d
```
