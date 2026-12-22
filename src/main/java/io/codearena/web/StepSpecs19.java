package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs19 {

    private StepSpecs19() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("obj-sort-order", List.of(
            new StepSpec("Собрать первый Order",
                "Соберите Sort с первым полем по возрастанию без учёта регистра и верните описание первого Order.", """
                public static String sortSpec(String firstField, String secondField) {
                    Sort sort = Sort.by(Sort.Order.asc(firstField).ignoreCase());
                    Sort.Order order = sort.iterator().next();
                    return order.getProperty() + ":" + order.getDirection() + ":" + order.getNullHandling();
                }
                """),
            new StepSpec("Добавить второй Order",
                "Добавьте второе поле по убыванию с nullsLast и верните описания всех Order через запятую.", """
                public static String sortSpec(String firstField, String secondField) {
                    Sort sort = Sort.by(
                        Sort.Order.asc(firstField).ignoreCase(),
                        Sort.Order.desc(secondField).nullsLast());
                    List<String> parts = new ArrayList<>();
                    for (Sort.Order order : sort) {
                        parts.add(order.getProperty() + ":" + order.getDirection() + ":"
                            + order.getNullHandling());
                    }
                    return String.join(",", parts);
                }
                """)));

        specs.put("obj-page-request", List.of(
            new StepSpec("Создать PageRequest",
                "Создайте PageRequest с сортировкой по name и верните page, size и offset.", """
                public static String pageInfo(int page, int size) {
                    Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
                    return "page=" + pageable.getPageNumber()
                        + ", size=" + pageable.getPageSize()
                        + ", offset=" + pageable.getOffset();
                }
                """),
            new StepSpec("Добавить соседние страницы",
                "Добавьте previous, next и previousOrFirst в строку результата.", """
                public static String pageInfo(int page, int size) {
                    Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
                    return "page=" + pageable.getPageNumber()
                        + ", size=" + pageable.getPageSize()
                        + ", offset=" + pageable.getOffset()
                        + ", previous=" + pageable.hasPrevious()
                        + ", next=" + pageable.next().getPageNumber()
                        + ", previousOrFirst=" + pageable.previousOrFirst().getPageNumber();
                }
                """)));

        specs.put("obj-page-impl", List.of(
            new StepSpec("Собрать PageImpl",
                "Создайте PageImpl и верните number, size и elements.", """
                public static String pageSummary(List<String> content, int page, int size, long total) {
                    Page<String> result = new PageImpl<>(content, PageRequest.of(page, size), total);
                    return "number=" + result.getNumber()
                        + ", size=" + result.getSize()
                        + ", elements=" + result.getNumberOfElements();
                }
                """),
            new StepSpec("Добавить total, pages и last",
                "Добавьте total, pages и last в строку результата.", """
                public static String pageSummary(List<String> content, int page, int size, long total) {
                    Page<String> result = new PageImpl<>(content, PageRequest.of(page, size), total);
                    return "number=" + result.getNumber()
                        + ", size=" + result.getSize()
                        + ", elements=" + result.getNumberOfElements()
                        + ", total=" + result.getTotalElements()
                        + ", pages=" + result.getTotalPages()
                        + ", last=" + result.isLast();
                }
                """)));

        specs.put("obj-collection-utils", List.of(
            new StepSpec("Проверить пустоту и края",
                "Верните empty, first и last через CollectionUtils, без common.", """
                public static String listSummary(List<String> first, List<String> second) {
                    return "empty=" + CollectionUtils.isEmpty(first)
                        + ", first=" + CollectionUtils.firstElement(first)
                        + ", last=" + CollectionUtils.lastElement(first);
                }
                """),
            new StepSpec("Добавить containsAny",
                "Добавьте common через CollectionUtils.containsAny и верните полную строку.", """
                public static String listSummary(List<String> first, List<String> second) {
                    return "empty=" + CollectionUtils.isEmpty(first)
                        + ", first=" + CollectionUtils.firstElement(first)
                        + ", last=" + CollectionUtils.lastElement(first)
                        + ", common=" + CollectionUtils.containsAny(first, second);
                }
                """)));

        specs.put("obj-time-local-date", List.of(
            new StepSpec("Разобрать дату",
                "Разберите дату по шаблону dd.MM.yyyy и верните её в ISO-формате без прибавления дня.", """
                public static String nextDay(String date) {
                    DateTimeFormatter input = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    LocalDate parsed = LocalDate.parse(date, input);
                    return parsed.format(DateTimeFormatter.ISO_LOCAL_DATE);
                }
                """),
            new StepSpec("Прибавить день",
                "Прибавьте один день через plusDays(1) и верните ISO-дату.", """
                public static String nextDay(String date) {
                    DateTimeFormatter input = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    LocalDate parsed = LocalDate.parse(date, input);
                    return parsed.plusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE);
                }
                """)));

        specs.put("obj-time-local-datetime", List.of(
            new StepSpec("Разобрать LocalDateTime",
                "Разберите ISO LocalDateTime и верните его toString() без форматирования.", """
                public static String formatMinute(String dateTime) {
                    LocalDateTime parsed = LocalDateTime.parse(dateTime);
                    return parsed.toString();
                }
                """),
            new StepSpec("Обрезать секунды и отформатировать",
                "Отбросьте секунды через truncatedTo(MINUTES) и отформатируйте как dd.MM.yyyy HH:mm.", """
                public static String formatMinute(String dateTime) {
                    LocalDateTime parsed = LocalDateTime.parse(dateTime);
                    return parsed.truncatedTo(ChronoUnit.MINUTES)
                        .format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
                }
                """)));

        specs.put("obj-time-zoned", List.of(
            new StepSpec("Привязать время к зоне",
                "Разберите LocalDateTime и привяжите к ZoneId, верните локальное время без перевода в UTC.", """
                public static String toUtc(String dateTime, String zone) {
                    LocalDateTime local = LocalDateTime.parse(dateTime);
                    ZonedDateTime zoned = local.atZone(ZoneId.of(zone));
                    return zoned.toLocalDateTime().toString();
                }
                """),
            new StepSpec("Перевести в UTC",
                "Переведите момент в UTC через withZoneSameInstant и отформатируйте yyyy-MM-dd HH:mm.", """
                public static String toUtc(String dateTime, String zone) {
                    LocalDateTime local = LocalDateTime.parse(dateTime);
                    ZonedDateTime zoned = local.atZone(ZoneId.of(zone));
                    ZonedDateTime utc = zoned.withZoneSameInstant(ZoneOffset.UTC);
                    return utc.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                }
                """)));

        specs.put("obj-time-offset", List.of(
            new StepSpec("Разобрать OffsetDateTime",
                "Разберите OffsetDateTime и верните локальное время через toLocalDateTime().toString() "
                    + "без перевода в UTC.", """
                public static String toUtcOffset(String dateTime) {
                    OffsetDateTime parsed = OffsetDateTime.parse(dateTime);
                    return parsed.toLocalDateTime().toString();
                }
                """),
            new StepSpec("Перевести в UTC",
                "Переведите в UTC через withOffsetSameInstant и отформатируйте yyyy-MM-dd HH:mm.", """
                public static String toUtcOffset(String dateTime) {
                    OffsetDateTime parsed = OffsetDateTime.parse(dateTime);
                    OffsetDateTime utc = parsed.withOffsetSameInstant(ZoneOffset.UTC);
                    return utc.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                }
                """)));

        specs.put("obj-time-instant", List.of(
            new StepSpec("Вернуть epoch-секунды",
                "Разберите Instant и верните epoch-секунды через getEpochSecond().", """
                public static long toEpochMillis(String instant) {
                    return Instant.parse(instant).getEpochSecond();
                }
                """),
            new StepSpec("Вернуть epoch-миллисекунды",
                "Верните epoch-миллисекунды через toEpochMilli().", """
                public static long toEpochMillis(String instant) {
                    return Instant.parse(instant).toEpochMilli();
                }
                """)));

        specs.put("obj-time-duration", List.of(
            new StepSpec("Разобрать время и длительность",
                "Разберите время и длительность, верните исходное время в формате HH:mm без прибавления.", """
                public static String addDuration(String time, String isoDuration) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                    LocalTime start = LocalTime.parse(time, formatter);
                    Duration duration = Duration.parse(isoDuration);
                    return start.format(formatter);
                }
                """),
            new StepSpec("Прибавить Duration",
                "Прибавьте Duration к времени через LocalTime.plus и верните результат HH:mm.", """
                public static String addDuration(String time, String isoDuration) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                    LocalTime start = LocalTime.parse(time, formatter);
                    Duration duration = Duration.parse(isoDuration);
                    return start.plus(duration).format(formatter);
                }
                """)));

        specs.put("obj-time-period", List.of(
            new StepSpec("Посчитать Period",
                "Разберите даты и посчитайте Period, верните только years через getYears().", """
                public static String periodBetween(String startDate, String endDate) {
                    Period period = Period.between(LocalDate.parse(startDate), LocalDate.parse(endDate));
                    return "years=" + period.getYears();
                }
                """),
            new StepSpec("Вернуть все части Period",
                "Верните строку years, months и days из Period.", """
                public static String periodBetween(String startDate, String endDate) {
                    Period period = Period.between(LocalDate.parse(startDate), LocalDate.parse(endDate));
                    return "years=" + period.getYears()
                        + ", months=" + period.getMonths()
                        + ", days=" + period.getDays();
                }
                """)));

        specs.put("obj-bigdecimal-round", List.of(
            new StepSpec("Разобрать сумму",
                "Разберите сумму в BigDecimal и верните её через toPlainString() без округления.", """
                public static String roundMoney(String amount) {
                    return new BigDecimal(amount).toPlainString();
                }
                """),
            new StepSpec("Округлить до копеек",
                "Округлите до двух знаков через setScale(2, HALF_UP) и верните toPlainString().", """
                public static String roundMoney(String amount) {
                    return new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP).toPlainString();
                }
                """)));

        specs.put("obj-bigdecimal-compare", List.of(
            new StepSpec("Сравнить через equals",
                "Разберите оба числа в BigDecimal и верните результат equals() — он учитывает масштаб.", """
                public static boolean equalAmounts(String first, String second) {
                    BigDecimal firstValue = new BigDecimal(first);
                    BigDecimal secondValue = new BigDecimal(second);
                    return firstValue.equals(secondValue);
                }
                """),
            new StepSpec("Сравнить через compareTo",
                "Замените equals на compareTo(...) == 0, чтобы 1.0 и 1.00 стали равными.", """
                public static boolean equalAmounts(String first, String second) {
                    BigDecimal firstValue = new BigDecimal(first);
                    BigDecimal secondValue = new BigDecimal(second);
                    return firstValue.compareTo(secondValue) == 0;
                }
                """)));

        specs.put("obj-bigdecimal-percent", List.of(
            new StepSpec("Умножить на процент",
                "Разберите сумму и процент в BigDecimal и верните произведение toPlainString() без деления на 100.", """
                public static String percentOf(String amount, String percent) {
                    BigDecimal base = new BigDecimal(amount);
                    BigDecimal rate = new BigDecimal(percent);
                    return base.multiply(rate).toPlainString();
                }
                """),
            new StepSpec("Разделить на 100 с округлением",
                "Разделите на 100 с масштабом 2 и HALF_UP, верните результат.", """
                public static String percentOf(String amount, String percent) {
                    BigDecimal base = new BigDecimal(amount);
                    BigDecimal rate = new BigDecimal(percent);
                    return base.multiply(rate)
                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)
                        .toPlainString();
                }
                """)));

        specs.put("obj-stringbuilder-placeholders", List.of(
            new StepSpec("Собрать плейсхолдеры без разделителей",
                "Обработайте count <= 0 и соберите count символов '?' без разделителей.", """
                public static String sqlPlaceholders(int count) {
                    if (count <= 0) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < count; i++) {
                        sb.append('?');
                    }
                    return sb.toString();
                }
                """),
            new StepSpec("Добавить разделитель",
                "Добавьте разделитель \", \" между плейсхолдерами и верните строку.", """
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
                """)));
    }
}
