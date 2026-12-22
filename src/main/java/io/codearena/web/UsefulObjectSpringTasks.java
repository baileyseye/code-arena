package io.codearena.web;

import static io.codearena.web.UsefulObjectTasks.task;
import static io.codearena.web.UsefulObjectTasks.test;

import java.util.List;
import io.codearena.web.dto.TaskDef;

/** Задачи про объекты Spring Data и Spring Core, которые используются в обычном коде. */
final class UsefulObjectSpringTasks {

    private UsefulObjectSpringTasks() {
    }

    static List<TaskDef> tasks() {
        return List.of(sortTask(), pageRequestTask(), pageImplTask(), collectionUtilsTask());
    }

    private static TaskDef sortTask() {
        return task("obj-sort-order",
            "Spring Data: Sort и Sort.Order",
            "middle",
            "String sortSpec(String firstField, String secondField)",
            "sortSpec",
            List.of("String", "String"),
            "Соберите Sort: первое поле по возрастанию без учёта регистра, второе — по убыванию, "
                + "с null в конце. Верните строку `поле:НАПРАВЛЕНИЕ:NULL_HANDLING` через запятую "
                + "для каждого Order.",
            """
                import java.util.ArrayList;
                import java.util.List;
                import org.springframework.data.domain.Sort;

                public class Solution {
                    public static String sortSpec(String firstField, String secondField) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.ArrayList;
                import java.util.List;
                import org.springframework.data.domain.Sort;

                public class Solution {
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
                }
                """,
            List.of(
                test("имя и возраст", "name:ASC:NATIVE,age:DESC:NULLS_LAST", "\"name\"", "\"age\""),
                test("логин и дата", "login:ASC:NATIVE,createdAt:DESC:NULLS_LAST",
                    "\"login\"", "\"createdAt\""),
                test("город и рейтинг", "city:ASC:NATIVE,rating:DESC:NULLS_LAST",
                    "\"city\"", "\"rating\""),
                test("цена и количество", "price:ASC:NATIVE,quantity:DESC:NULLS_LAST",
                    "\"price\"", "\"quantity\"")));
    }

    private static TaskDef pageRequestTask() {
        return task("obj-page-request",
            "Spring Data: PageRequest",
            "middle",
            "String pageInfo(int page, int size)",
            "pageInfo",
            List.of("int", "int"),
            "Создайте PageRequest.of(page, size, Sort.by(\"name\").ascending()) и верните строку "
                + "`page=<номер>, size=<размер>, offset=<смещение>, previous=<hasPrevious>, "
                + "next=<номер следующей страницы>, previousOrFirst=<номер предыдущей или первой>`. "
                + "Нумерация страниц начинается с 0.",
            """
                import org.springframework.data.domain.PageRequest;
                import org.springframework.data.domain.Pageable;
                import org.springframework.data.domain.Sort;

                public class Solution {
                    public static String pageInfo(int page, int size) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import org.springframework.data.domain.PageRequest;
                import org.springframework.data.domain.Pageable;
                import org.springframework.data.domain.Sort;

                public class Solution {
                    public static String pageInfo(int page, int size) {
                        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
                        return "page=" + pageable.getPageNumber()
                            + ", size=" + pageable.getPageSize()
                            + ", offset=" + pageable.getOffset()
                            + ", previous=" + pageable.hasPrevious()
                            + ", next=" + pageable.next().getPageNumber()
                            + ", previousOrFirst=" + pageable.previousOrFirst().getPageNumber();
                    }
                }
                """,
            List.of(
                test("первая страница", "page=0, size=10, offset=0, previous=false, next=1, previousOrFirst=0",
                    "0", "10"),
                test("третья страница", "page=2, size=5, offset=10, previous=true, next=3, previousOrFirst=1",
                    "2", "5"),
                test("вторая страница", "page=1, size=20, offset=20, previous=true, next=2, previousOrFirst=0",
                    "1", "20"),
                test("маленький размер", "page=0, size=1, offset=0, previous=false, next=1, previousOrFirst=0",
                    "0", "1")));
    }

    private static TaskDef pageImplTask() {
        return task("obj-page-impl",
            "Spring Data: PageImpl и Page",
            "middle",
            "String pageSummary(List<String> content, int page, int size, long total)",
            "pageSummary",
            List.of("List<String>", "int", "int", "long"),
            "Соберите PageImpl из content, PageRequest.of(page, size) и общего количества total. "
                + "Верните строку `number=<номер>, size=<размер>, elements=<число элементов на странице>, "
                + "total=<всего>, pages=<всего страниц>, last=<последняя ли страница>`.",
            """
                import java.util.List;
                import org.springframework.data.domain.Page;
                import org.springframework.data.domain.PageImpl;
                import org.springframework.data.domain.PageRequest;

                public class Solution {
                    public static String pageSummary(List<String> content, int page, int size, long total) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.List;
                import org.springframework.data.domain.Page;
                import org.springframework.data.domain.PageImpl;
                import org.springframework.data.domain.PageRequest;

                public class Solution {
                    public static String pageSummary(List<String> content, int page, int size, long total) {
                        Page<String> result = new PageImpl<>(content, PageRequest.of(page, size), total);
                        return "number=" + result.getNumber()
                            + ", size=" + result.getSize()
                            + ", elements=" + result.getNumberOfElements()
                            + ", total=" + result.getTotalElements()
                            + ", pages=" + result.getTotalPages()
                            + ", last=" + result.isLast();
                    }
                }
                """,
            List.of(
                test("первая из трёх", "number=0, size=2, elements=2, total=5, pages=3, last=false",
                    "[\"Anna\", \"Ivan\"]", "0", "2", "5"),
                test("последняя страница", "number=2, size=2, elements=1, total=5, pages=3, last=true",
                    "[\"Olga\"]", "2", "2", "5"),
                test("пустой результат", "number=0, size=10, elements=0, total=0, pages=0, last=true",
                    "[]", "0", "10", "0"),
                test("последняя неполная", "number=1, size=3, elements=1, total=4, pages=2, last=true",
                    "[\"D\"]", "1", "3", "4")));
    }

    private static TaskDef collectionUtilsTask() {
        return task("obj-collection-utils",
            "Spring CollectionUtils: проверки коллекций",
            "middle",
            "String listSummary(List<String> first, List<String> second)",
            "listSummary",
            List.of("List<String>", "List<String>"),
            "Используя CollectionUtils из Spring, верните строку "
                + "`empty=<isEmpty(first)>, first=<firstElement(first)>, last=<lastElement(first)>, "
                + "common=<containsAny(first, second)>`. Для пустого списка firstElement и lastElement "
                + "дают null.",
            """
                import java.util.List;
                import org.springframework.util.CollectionUtils;

                public class Solution {
                    public static String listSummary(List<String> first, List<String> second) {
                        // ваш код
                        return "";
                    }
                }
                """,
            """
                import java.util.List;
                import org.springframework.util.CollectionUtils;

                public class Solution {
                    public static String listSummary(List<String> first, List<String> second) {
                        return "empty=" + CollectionUtils.isEmpty(first)
                            + ", first=" + CollectionUtils.firstElement(first)
                            + ", last=" + CollectionUtils.lastElement(first)
                            + ", common=" + CollectionUtils.containsAny(first, second);
                    }
                }
                """,
            List.of(
                test("есть общий элемент", "empty=false, first=Anna, last=Ivan, common=true",
                    "[\"Anna\", \"Ivan\"]", "[\"Ivan\", \"Olga\"]"),
                test("пустой первый", "empty=true, first=null, last=null, common=false",
                    "[]", "[\"Anna\"]"),
                test("нет общих", "empty=false, first=Anna, last=Olga, common=false",
                    "[\"Anna\", \"Olga\"]", "[\"Ivan\", \"Petya\"]"),
                test("один элемент", "empty=false, first=Anna, last=Anna, common=true",
                    "[\"Anna\"]", "[\"Anna\", \"Ivan\"]")));
    }
}
