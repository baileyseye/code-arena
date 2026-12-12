# Code Arena

**[Русский](README.md)** · [English](README.en.md)

<p align="left">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.2-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot 3.2">
  <img src="https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white" alt="PostgreSQL 16">
</p>

Локальный тренажёр для подготовки к Java-собеседованиям: алгоритмы, строки, структуры данных, стримы, SQL и Spring в одном приложении. Код компилируется и запускается по-настоящему, а задачи проверяются автоматическими тестами.

![Главный экран Code Arena](docs/screenshots/landing.jpg)

## Что это

Code Arena — персональный полигон для live-coding. Вместо чтения решений вы пишете код в редакторе, запускаете его и сразу видите, какие тесты прошли, а какие нет.

- **Настоящая компиляция Java** — решение собирается и выполняется в изолированной временной директории.
- **Реальный PostgreSQL** — SQL-запросы идут в PostgreSQL 16, запущенный в Docker.
- **Spring-задачи** — контроллеры, сервисы, DTO, сущности, репозитории, транзакции и DI проверяются компиляцией и поведенческими тестами.
- **Стримы из объектов** — задачи с вложенными `User`, `Employee`, `Order`, `Product` и `Student`.
- **Теория и разбор** — у каждой задачи есть план решения, сложность и объяснение.
- **Прогресс** — решённые задачи и черновики сохраняются в `localStorage` браузера.
- **Каталог и поиск** — фильтры по категориям и сложности, случайная задача и переход к следующей.

## Категории

| Категория | Что внутри |
| --- | --- |
| Алгоритмы | Массивы, два указателя, жадные задачи |
| Строки | Палиндромы, анаграммы, префиксы |
| Стек и очередь | Скобки, RPN, монотонный стек |
| Стримы | `map`, `filter`, `flatMap`, `groupingBy` |
| Стримы из объектов | Вложенные классы и коллекции |
| Деревья | Обходы, глубина, BST |
| SQL | SELECT, JOIN, агрегаты, окна, CTE |
| Spring | Контроллеры, DI, JPA, транзакции |
| LeetCode | Классические задачи с собеседований |

## Скриншоты

### Каталог и прогресс

![Каталог и прогресс](docs/screenshots/catalog.jpg)

### Задача по Java

![Задача по Java](docs/screenshots/task-java.jpg)

### Задача по SQL

![Задача по SQL](docs/screenshots/task-sql.jpg)

## Стек

- Java 21
- Spring Boot 3.2
- Maven
- PostgreSQL 16 в Docker
- Docker Compose
- Ace Editor
- Vanilla JavaScript, HTML и CSS

## Быстрый старт

### Требования

- JDK 21
- Maven 3.9+ или IntelliJ IDEA с импортом Maven-проекта
- Docker Desktop

### 1. Запустить PostgreSQL

SQL-задачам нужна настоящая база. Поднимите её из корня проекта:

```bash
docker compose up -d
```

Проверить состояние:

```bash
docker compose ps
```

Контейнер должен быть `healthy`. Параметры подключения:

- хост: `127.0.0.1`
- порт: `55432`
- база: `code_arena`
- пользователь: `test`
- пароль: `test`

Остановить базу:

```bash
docker compose down
```

### 2. Запустить приложение

Соберите проект:

```bash
mvn package
```

Запустите jar:

```bash
java -jar target/code-arena-1.0-SNAPSHOT.jar
```

Либо откройте проект в IntelliJ IDEA и запустите `CodeArenaApplication`.

Откройте в браузере:

```text
http://localhost:8080
```

## Как пользоваться

1. Выберите категорию в левом меню или нажмите «Случайная задача».
2. Прочитайте условие, примеры и план решения.
3. Напишите код в редакторе.
4. Нажмите «Запустить» или `Ctrl + Enter`.
5. Посмотрите результаты тестов и разберите ошибки.

Для SQL-задач в панели условия показывается схема и тестовые данные. Запрос выполняется в PostgreSQL, а не имитируется на фронтенде.

## Как работают проверки

Java-решения компилируются через `javax.tools.JavaCompiler` и запускаются в отдельном процессе с таймаутом. Spring-задачи дополнительно проверяются через reflection и поведенческие сценарии.

SQL-проверки устроены так:

1. Открывается соединение с PostgreSQL.
2. Включается транзакция.
3. Выполняется `setupSql` задачи — создаются таблицы и данные.
4. Выполняется ваш запрос.
5. Результат сравнивается с ожидаемым.
6. Транзакция откатывается.

Поэтому база не хранит состояние между запусками: каждый тест начинается с чистой схемы. В `compose.yaml` PostgreSQL использует `tmpfs`, то есть данные вообще не пишутся в Docker volume.

## Структура проекта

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

## Тесты

```bash
mvn test
```

SQL-тесты требуют запущенного Docker и поднятой базы:

```bash
docker compose up -d
mvn test
```

Если нужен только jar без тестов:

```bash
mvn package -DskipTests
```

## Полезно знать

- Приложение не использует JPA для собственных данных: PostgreSQL нужен только как песочница для SQL-задач.
- Прогресс хранится в браузере, поэтому очистка `localStorage` сбросит отметки о решённых задачах.
- Приложение умеет лениво создать контейнер `code-arena-postgres` само, но Docker Compose удобнее: видно загрузку образа и состояние контейнера.
- Если остался старый контейнер `code-arena-postgres`, созданный до появления Compose, удалите его один раз:

```bash
docker rm -f code-arena-postgres
docker compose up -d
```
