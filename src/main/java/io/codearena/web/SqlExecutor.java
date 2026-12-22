package io.codearena.web;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import io.codearena.web.dto.TestCaseResultDto;
import org.springframework.stereotype.Service;

/**
 * Выполняет SQL-задачи в настоящем PostgreSQL, запущенном в Docker.
 * Контейнер поднимается лениво через docker CLI и переиспользуется,
 * а каждый тест-кейс выполняется в транзакции с откатом.
 */
@Service
public class SqlExecutor {

    private static final String CONTAINER_NAME = "code-arena-postgres";
    private static final int PORT = 55432;
    private static final String JDBC_URL =
        "jdbc:postgresql://localhost:" + PORT + "/code_arena?connectTimeout=3";
    private static final String USER = "test";
    private static final String PASSWORD = "test";

    private static boolean containerReady;

    public RunResultDto runTask(TaskDef task, String userSql) {
        long start = System.currentTimeMillis();
        if (userSql == null || userSql.isBlank()) {
            return error(task, start, "SQL-запрос пустой");
        }

        try {
            ensureContainer();
            List<TestCaseResultDto> results = new ArrayList<>();
            int passed = 0;

            for (TaskDef.TestCase testCase : task.getTests()) {
                TestCaseResultDto result = runSingleTest(task, testCase, userSql);
                results.add(result);
                if (result.isPassed()) {
                    passed++;
                }
            }

            return RunResultDto.builder()
                .compiled(true)
                .compileErrors(List.of())
                .results(results)
                .passed(passed)
                .total(results.size())
                .elapsedMs(System.currentTimeMillis() - start)
                .build();
        } catch (Exception e) {
            return error(task, start, String.valueOf(e.getMessage()));
        }
    }

    private TestCaseResultDto runSingleTest(TaskDef task, TaskDef.TestCase testCase, String userSql) {
        long start = System.currentTimeMillis();
        try (Connection connection = DriverManager.getConnection(JDBC_URL, USER, PASSWORD)) {
            connection.setAutoCommit(false);
            try (Statement statement = connection.createStatement()) {
                String setup = testCase.getSetupSql() != null && !testCase.getSetupSql().isBlank()
                    ? testCase.getSetupSql()
                    : task.getSetupSql();
                if (setup != null && !setup.isBlank()) {
                    statement.execute(setup);
                }
                List<String> expectedRows = expectedRows(task, testCase, statement);
                List<String> actualRows;
                try (ResultSet resultSet = statement.executeQuery(userSql)) {
                    actualRows = formatRows(resultSet);
                }
                boolean passed = matches(expectedRows, actualRows, task.isOrderMatters());
                return TestCaseResultDto.builder()
                    .name(testCase.getName())
                    .input("")
                    .expected(passed ? null : displayRows(expectedRows))
                    .actual(displayRows(actualRows))
                    .passed(passed)
                    .error(passed ? null : "Результат не совпал с ожидаемым")
                    .elapsedMs(System.currentTimeMillis() - start)
                    .build();
            } finally {
                connection.rollback();
            }
        } catch (SQLException e) {
            return TestCaseResultDto.builder()
                .name(testCase.getName())
                .input(userSql)
                .expected(null)
                .actual("Ошибка SQL")
                .passed(false)
                .error(e.getMessage())
                .elapsedMs(System.currentTimeMillis() - start)
                .build();
        }
    }

    private List<String> expectedRows(TaskDef task, TaskDef.TestCase testCase, Statement statement)
        throws SQLException {
        if (testCase.getExpected() != null && !testCase.getExpected().isBlank()) {
            return parseExpected(testCase.getExpected());
        }
        if (task.getSolution() == null || task.getSolution().isBlank()) {
            throw new SQLException("Не задан эталонный запрос для проверки");
        }
        try (ResultSet resultSet = statement.executeQuery(task.getSolution())) {
            return formatRows(resultSet);
        }
    }

    private List<String> parseExpected(String expected) {
        if ("[]".equals(normalize(expected)) || expected.isBlank()) {
            return List.of();
        }
        List<String> rows = new ArrayList<>();
        for (String row : expected.split(";")) {
            if (!row.isBlank()) {
                rows.add(row.trim());
            }
        }
        return rows;
    }

    private boolean matches(List<String> expectedRows, List<String> actualRows, boolean orderMatters) {
        List<String> expected = expectedRows.stream()
            .map(this::normalize)
            .collect(Collectors.toCollection(ArrayList::new));
        List<String> actual = actualRows.stream()
            .map(this::normalize)
            .collect(Collectors.toCollection(ArrayList::new));
        if (!orderMatters) {
            Collections.sort(expected);
            Collections.sort(actual);
        }
        return expected.equals(actual);
    }

    private List<String> formatRows(ResultSet resultSet) throws SQLException {
        ResultSetMetaData meta = resultSet.getMetaData();
        List<String> rows = new ArrayList<>();
        while (resultSet.next()) {
            List<String> columns = new ArrayList<>();
            for (int i = 1; i <= meta.getColumnCount(); i++) {
                String label = meta.getColumnLabel(i).toLowerCase(Locale.ROOT);
                Object value = resultSet.getObject(i);
                columns.add(label + "=" + (value == null ? "null" : value));
            }
            rows.add(String.join(" | ", columns));
        }
        return rows;
    }

    private String displayRows(List<String> rows) {
        return rows.isEmpty() ? "[]" : String.join("; ", rows);
    }

    private RunResultDto error(TaskDef task, long start, String message) {
        return RunResultDto.builder()
            .compiled(false)
            .compileErrors(List.of(message))
            .results(List.of())
            .passed(0)
            .total(task.getTests() == null ? 0 : task.getTests().size())
            .elapsedMs(System.currentTimeMillis() - start)
            .build();
    }

    private String normalize(String value) {
        return value == null ? "" : value.replaceAll("\\s+", "");
    }

    private static synchronized void ensureContainer() throws Exception {
        if (containerReady) {
            return;
        }

        String running = docker("ps", "--filter", "name=^" + CONTAINER_NAME + "$", "--format", "{{.Names}}");
        String existing = docker("ps", "-a", "--filter", "name=^" + CONTAINER_NAME + "$", "--format", "{{.Names}}");
        if (existing.contains(CONTAINER_NAME)) {
            if (!running.contains(CONTAINER_NAME)) {
                docker("start", CONTAINER_NAME);
            }
        } else {
            docker("run", "-d",
                "--name", CONTAINER_NAME,
                "-e", "POSTGRES_USER=" + USER,
                "-e", "POSTGRES_PASSWORD=" + PASSWORD,
                "-e", "POSTGRES_DB=code_arena",
                "-p", "127.0.0.1:" + PORT + ":5432",
                "postgres:16-alpine");
        }

        SQLException last = null;
        for (int attempt = 0; attempt < 60; attempt++) {
            try (Connection ignored = DriverManager.getConnection(JDBC_URL, USER, PASSWORD)) {
                containerReady = true;
                return;
            } catch (SQLException e) {
                last = e;
                Thread.sleep(1000);
            }
        }
        throw new IllegalStateException("PostgreSQL не поднялся: "
            + (last == null ? "timeout" : last.getMessage()));
    }

    private static String docker(String... args) throws Exception {
        List<String> command = new ArrayList<>();
        command.add("docker");
        command.addAll(List.of(args));
        Process process = new ProcessBuilder(command)
            .redirectErrorStream(true)
            .start();
        String output;
        try (BufferedReader reader = new BufferedReader(
            new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            output = reader.lines().collect(Collectors.joining("\n"));
        }
        if (!process.waitFor(120, TimeUnit.SECONDS)) {
            process.destroyForcibly();
            throw new IllegalStateException("docker " + String.join(" ", args) + " не завершился");
        }
        if (process.exitValue() != 0) {
            throw new IllegalStateException("docker " + String.join(" ", args) + ": " + output);
        }
        return output;
    }
}
