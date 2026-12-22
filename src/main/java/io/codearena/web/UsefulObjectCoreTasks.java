package io.codearena.web;

import static io.codearena.web.UsefulObjectTasks.task;
import static io.codearena.web.UsefulObjectTasks.test;

import java.util.List;
import io.codearena.web.dto.TaskDef;

/** Задачи про java.time, BigDecimal и StringBuilder — объекты, которые часто нужны в бизнес-коде. */
final class UsefulObjectCoreTasks {

    private UsefulObjectCoreTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(
            localDateTask(),
            localDateTimeTask(),
            zonedTask(),
            offsetTask(),
            instantTask(),
            durationTask(),
            periodTask(),
            bigDecimalRoundTask(),
            bigDecimalCompareTask(),
            bigDecimalPercentTask(),
            stringBuilderTask());
    }

    private static TaskDef localDateTask() {
        return task("obj-time-local-date",
            "LocalDate и DateTimeFormatter",
            "easy",
            "String nextDay(String date)",
            "nextDay",
            List.of("String"),
            "Разберите дату в формате dd.MM.yyyy, прибавьте один день и верните дату "
                + "в ISO-формате yyyy-MM-dd.",
            """
                import java.time.LocalDate;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String nextDay(String date) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.LocalDate;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String nextDay(String date) {
                        DateTimeFormatter input = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                        LocalDate parsed = LocalDate.parse(date, input);
                        return parsed.plusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE);
                    }
                }
                """,
            List.of(
                test("обычная дата", "2024-01-16", "15.01.2024"),
                test("високосный февраль", "2024-02-29", "28.02.2024"),
                test("после високосного дня", "2024-03-01", "29.02.2024"),
                test("новый год", "2024-01-01", "31.12.2023"),
                test("невисокосный февраль", "2023-03-01", "28.02.2023")));
    }

    private static TaskDef localDateTimeTask() {
        return task("obj-time-local-datetime",
            "LocalDateTime и DateTimeFormatter",
            "middle",
            "String formatMinute(String dateTime)",
            "formatMinute",
            List.of("String"),
            "Разберите дату-время в ISO-формате (например, 2024-01-15T10:30:45), отбросьте секунды "
                + "и верните строку в формате dd.MM.yyyy HH:mm.",
            """
                import java.time.LocalDateTime;
                import java.time.format.DateTimeFormatter;
                import java.time.temporal.ChronoUnit;

                public class Solution {
                    public static String formatMinute(String dateTime) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.LocalDateTime;
                import java.time.format.DateTimeFormatter;
                import java.time.temporal.ChronoUnit;

                public class Solution {
                    public static String formatMinute(String dateTime) {
                        LocalDateTime parsed = LocalDateTime.parse(dateTime);
                        return parsed.truncatedTo(ChronoUnit.MINUTES)
                            .format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
                    }
                }
                """,
            List.of(
                test("обычная дата", "15.01.2024 10:30", "2024-01-15T10:30:45"),
                test("конец дня", "31.12.2024 23:59", "2024-12-31T23:59:59"),
                test("високосный день", "29.02.2024 00:00", "2024-02-29T00:00:01"),
                test("однозначные месяц и день", "04.07.2025 08:05", "2025-07-04T08:05:00")));
    }

    private static TaskDef zonedTask() {
        return task("obj-time-zoned",
            "ZonedDateTime: перевод часового пояса",
            "middle",
            "String toUtc(String dateTime, String zone)",
            "toUtc",
            List.of("String", "String"),
            "К локальному времени dateTime (ISO LocalDateTime) в часовом поясе zone примените перевод "
                + "в UTC и верните время в формате yyyy-MM-dd HH:mm.",
            """
                import java.time.LocalDateTime;
                import java.time.ZoneId;
                import java.time.ZoneOffset;
                import java.time.ZonedDateTime;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String toUtc(String dateTime, String zone) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.LocalDateTime;
                import java.time.ZoneId;
                import java.time.ZoneOffset;
                import java.time.ZonedDateTime;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String toUtc(String dateTime, String zone) {
                        LocalDateTime local = LocalDateTime.parse(dateTime);
                        ZonedDateTime zoned = local.atZone(ZoneId.of(zone));
                        ZonedDateTime utc = zoned.withZoneSameInstant(ZoneOffset.UTC);
                        return utc.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                    }
                }
                """,
            List.of(
                test("Москва", "2024-01-15 07:30", "2024-01-15T10:30:00", "\"Europe/Moscow\""),
                test("UTC", "2024-01-15 07:30", "2024-01-15T07:30:00", "\"UTC\""),
                test("Нью-Йорк летом", "2024-07-05 00:00", "2024-07-04T20:00:00", "\"America/New_York\""),
                test("Индия", "2024-01-15 18:00", "2024-01-15T23:30:00", "\"Asia/Kolkata\""),
                test("переход через полночь", "2024-01-14 21:00", "2024-01-15T00:00:00", "\"Europe/Moscow\"")));
    }

    private static TaskDef offsetTask() {
        return task("obj-time-offset",
            "OffsetDateTime: приведение к UTC",
            "middle",
            "String toUtcOffset(String dateTime)",
            "toUtcOffset",
            List.of("String"),
            "Разберите OffsetDateTime из строки ISO с offset (например, 2024-01-15T12:30:00+03:00), "
                + "переведите в UTC и верните в формате yyyy-MM-dd HH:mm.",
            """
                import java.time.OffsetDateTime;
                import java.time.ZoneOffset;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String toUtcOffset(String dateTime) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.OffsetDateTime;
                import java.time.ZoneOffset;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String toUtcOffset(String dateTime) {
                        OffsetDateTime parsed = OffsetDateTime.parse(dateTime);
                        OffsetDateTime utc = parsed.withOffsetSameInstant(ZoneOffset.UTC);
                        return utc.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                    }
                }
                """,
            List.of(
                test("плюс три", "2024-01-15 09:30", "2024-01-15T12:30:00+03:00"),
                test("минус пять", "2024-01-15 12:30", "2024-01-15T07:30:00-05:00"),
                test("полчаса", "2024-01-15 12:30", "2024-01-15T18:00:00+05:30"),
                test("через полночь", "2024-01-14 22:30", "2024-01-15T00:30:00+02:00"),
                test("Z", "2024-01-15 10:00", "2024-01-15T10:00:00Z")));
    }

    private static TaskDef instantTask() {
        return task("obj-time-instant",
            "Instant: epoch millis",
            "middle",
            "long toEpochMillis(String instant)",
            "toEpochMillis",
            List.of("String"),
            "Разберите Instant из ISO-строки и верните количество миллисекунд с 1 января 1970 UTC.",
            """
                import java.time.Instant;

                public class Solution {
                    public static long toEpochMillis(String instant) {
                        // ваш код
                        return 0L;
                    }
                }
                """,
            """
                import java.time.Instant;

                public class Solution {
                    public static long toEpochMillis(String instant) {
                        return Instant.parse(instant).toEpochMilli();
                    }
                }
                """,
            List.of(
                test("эпоха", "0", "1970-01-01T00:00:00Z"),
                test("обычная дата", "1705314600000", "2024-01-15T10:30:00Z"),
                test("миллисекунды", "1705314600250", "2024-01-15T10:30:00.250Z"),
                test("канун нового года", "1704067199000", "2023-12-31T23:59:59Z"),
                test("до эпохи", "-1000", "1969-12-31T23:59:59Z")));
    }

    private static TaskDef durationTask() {
        return task("obj-time-duration",
            "Duration: прибавить длительность ко времени",
            "middle",
            "String addDuration(String time, String isoDuration)",
            "addDuration",
            List.of("String", "String"),
            "К времени time в формате HH:mm прибавьте длительность из ISO-8601 (например, PT1H30M) "
                + "и верните результат в формате HH:mm. Время может перейти через полночь.",
            """
                import java.time.Duration;
                import java.time.LocalTime;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String addDuration(String time, String isoDuration) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.Duration;
                import java.time.LocalTime;
                import java.time.format.DateTimeFormatter;

                public class Solution {
                    public static String addDuration(String time, String isoDuration) {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                        LocalTime start = LocalTime.parse(time, formatter);
                        Duration duration = Duration.parse(isoDuration);
                        return start.plus(duration).format(formatter);
                    }
                }
                """,
            List.of(
                test("час тридцать", "11:30", "10:00", "PT1H30M"),
                test("через полночь", "00:15", "23:30", "PT45M"),
                test("ровно час", "10:00", "09:45", "PT15M"),
                test("полночь снова", "00:10", "23:50", "PT20M"),
                test("ноль", "12:00", "12:00", "PT0S")));
    }

    private static TaskDef periodTask() {
        return task("obj-time-period",
            "Period: стаж между датами",
            "middle",
            "String periodBetween(String startDate, String endDate)",
            "periodBetween",
            List.of("String", "String"),
            "Посчитайте Period между датами ISO yyyy-MM-dd и верните строку "
                + "`years=<getYears()>, months=<getMonths()>, days=<getDays()>`.",
            """
                import java.time.LocalDate;
                import java.time.Period;

                public class Solution {
                    public static String periodBetween(String startDate, String endDate) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.time.LocalDate;
                import java.time.Period;

                public class Solution {
                    public static String periodBetween(String startDate, String endDate) {
                        Period period = Period.between(LocalDate.parse(startDate), LocalDate.parse(endDate));
                        return "years=" + period.getYears()
                            + ", months=" + period.getMonths()
                            + ", days=" + period.getDays();
                    }
                }
                """,
            List.of(
                test("четыре года", "years=4, months=2, days=5", "2020-01-15", "2024-03-20"),
                test("один день", "years=0, months=0, days=0", "2024-01-01", "2024-01-01"),
                test("ровно месяц", "years=0, months=1, days=0", "2023-12-15", "2024-01-15"),
                test("конец месяца", "years=0, months=1, days=1", "2024-01-31", "2024-03-01"),
                test("четыре года с 29 февраля", "years=4, months=0, days=0", "2020-02-29", "2024-02-29")));
    }

    private static TaskDef bigDecimalRoundTask() {
        return task("obj-bigdecimal-round",
            "BigDecimal: округление до копеек",
            "easy",
            "String roundMoney(String amount)",
            "roundMoney",
            List.of("String"),
            "Округлите сумму из строки до двух знаков после запятой по правилу HALF_UP "
                + "и верните результат без экспоненциальной записи (toPlainString).",
            """
                import java.math.BigDecimal;
                import java.math.RoundingMode;

                public class Solution {
                    public static String roundMoney(String amount) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.math.BigDecimal;
                import java.math.RoundingMode;

                public class Solution {
                    public static String roundMoney(String amount) {
                        return new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP).toPlainString();
                    }
                }
                """,
            List.of(
                test("округляется вверх", "10.01", "10.005"),
                test("округляется вниз", "10.00", "10.004"),
                test("целое число", "10.00", "10"),
                test("отрицательное", "-1.01", "-1.005"),
                test("большая сумма", "1234.57", "1234.567")));
    }

    private static TaskDef bigDecimalCompareTask() {
        return task("obj-bigdecimal-compare",
            "BigDecimal: compareTo вместо equals",
            "middle",
            "boolean equalAmounts(String first, String second)",
            "equalAmounts",
            List.of("String", "String"),
            "Сравните два числа из строк по значению: 1.0 и 1.00 должны считаться равными. "
                + "Верните true или false, используя compareTo.",
            """
                import java.math.BigDecimal;

                public class Solution {
                    public static boolean equalAmounts(String first, String second) {
                        // ваш код
                        return false;
                    }
                }
                """,
            """
                import java.math.BigDecimal;

                public class Solution {
                    public static boolean equalAmounts(String first, String second) {
                        return new BigDecimal(first).compareTo(new BigDecimal(second)) == 0;
                    }
                }
                """,
            List.of(
                test("разный масштаб", "true", "1.0", "1.00"),
                test("целое и дробное", "true", "10", "10.0"),
                test("разные числа", "false", "1.0", "1.01"),
                test("отрицательные", "true", "-2.50", "-2.5"),
                test("нули", "true", "0.0", "0.00")));
    }

    private static TaskDef bigDecimalPercentTask() {
        return task("obj-bigdecimal-percent",
            "BigDecimal: процент от суммы",
            "middle",
            "String percentOf(String amount, String percent)",
            "percentOf",
            List.of("String", "String"),
            "Посчитайте percent процентов от amount и верните результат с двумя знаками после запятой "
                + "(HALF_UP, toPlainString).",
            """
                import java.math.BigDecimal;
                import java.math.RoundingMode;

                public class Solution {
                    public static String percentOf(String amount, String percent) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.math.BigDecimal;
                import java.math.RoundingMode;

                public class Solution {
                    public static String percentOf(String amount, String percent) {
                        BigDecimal base = new BigDecimal(amount);
                        BigDecimal rate = new BigDecimal(percent);
                        return base.multiply(rate)
                            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)
                            .toPlainString();
                    }
                }
                """,
            List.of(
                test("двадцать процентов", "200.00", "1000", "20"),
                test("дробный процент", "112.50", "1500", "7.5"),
                test("округление", "15.00", "99.99", "15"),
                test("половина копейки", "0.03", "0.05", "50"),
                test("десять процентов", "25.05", "250.50", "10")));
    }

    private static TaskDef stringBuilderTask() {
        return task("obj-stringbuilder-placeholders",
            "StringBuilder: плейсхолдеры для IN (...)",
            "easy",
            "String sqlPlaceholders(int count)",
            "sqlPlaceholders",
            List.of("int"),
            "Соберите через StringBuilder строку из count плейсхолдеров `?`, разделённых запятыми "
                + "и пробелами. Для count <= 0 верните пустую строку.",
            """
                public class Solution {
                    public static String sqlPlaceholders(int count) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                public class Solution {
                    public static String sqlPlaceholders(int count) {
                        if (count <= 0) {
                            return "";
                        }
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < count; i++) {
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append('?');
                        }
                        return sb.toString();
                    }
                }
                """,
            List.of(
                test("три плейсхолдера", "?, ?, ?", "3"),
                test("один", "?", "1"),
                test("ноль", "", "0"),
                test("отрицательное", "", "-2"),
                test("пять", "?, ?, ?, ?, ?", "5")));
    }
}
