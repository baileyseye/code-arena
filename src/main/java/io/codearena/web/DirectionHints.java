package io.codearena.web;

import java.util.Locale;
import io.codearena.web.dto.TaskDef;

/**
 * Первый уровень подсказки: наводящие вопросы и краевые случаи без кода,
 * названий паттернов и готового алгоритма.
 */
final class DirectionHints {

    private DirectionHints() {
    }

    static String forTask(TaskDef task) {
        if (task == null) {
            return fallback();
        }
        if ("sql".equalsIgnoreCase(task.getLanguage())) {
            return "Разделите запрос на смысловые части: какие строки нужны, какие колонки и агрегаты вернуть, "
                + "нужно ли группировать или соединять таблицы и сортировать результат. Проверьте NULL, "
                + "пустой результат и точные имена колонок.";
        }
        String category = lower(task.getCategory());
        String technique = lower(task.getTechnique());
        String description = lower(task.getDescription());
        String id = lower(task.getId());
        String haystack = id + " " + technique + " " + description;

        if (category.contains("полезные объекты") || technique.contains("objectmapper")
            || technique.contains("jackson")) {
            return "Подумайте, какой метод библиотеки превращает объект в JSON или разбирает JSON в дерево "
                + "значений. Проверьте, какие поля обязательны, что вернуть при отсутствии поля или null "
                + "и как обработать проверяемое исключение.";
        }
        if (category.contains("дерев") || technique.contains("дерев") || technique.contains("bst")
            || haystack.contains("tree") || (description.contains("дерев") && description.contains("узел"))) {
            return "Что должна вернуть функция для одного поддерева и как из ответов для левого и правого "
                + "ребёнка получить ответ для всего дерева? Проверьте пустой узел, лист и узел с одним ребёнком.";
        }
        if (category.contains("стрим") || technique.contains("stream") || technique.contains("collectors")
            || technique.contains("groupingby") || technique.contains("flatmap") || technique.contains("maptoint")
            || technique.contains("maptodouble")) {
            return "Представьте решение как цепочку преобразований: что отфильтровать, во что превратить "
                + "каждый элемент и как собрать итог. Проверьте пустой вход, дубликаты и требуемый порядок.";
        }
        if (technique.contains("стек") || technique.contains("deque") || technique.contains("очеред")
            || technique.contains("монотонн") || technique.contains("скобк") || technique.contains("backspace")
            || technique.contains("lifo") || technique.contains("операнд") || technique.contains("rpn")) {
            return "Подумайте, какие уже обработанные элементы могут понадобиться позже и в каком порядке "
                + "к ним нужно возвращаться. Попробуйте на примере понять, что можно сразу отбросить.";
        }
        if (technique.contains("backtrack") || technique.contains("перебор") || technique.contains("генерац")
            || technique.contains("рекурсивный разбор") || technique.contains("комбинац")) {
            return "Постройте ответ по шагам и подумайте, какие ветки можно отсечь, не доходя до конца. "
                + "Проверьте, что не теряете и не дублируете варианты.";
        }
        if (technique.contains("hash") || technique.contains("map") || technique.contains("set")
            || technique.contains("частот") || technique.contains("канонизатор")) {
            return "Подумайте, что достаточно запомнить о уже просмотренных элементах, чтобы не перебирать "
                + "их заново. Оцените, сколько памяти потребует это состояние.";
        }
        if (technique.contains("указател") || technique.contains("окн") || technique.contains("слиян")
            || technique.contains("пересечен") || technique.contains("жадн")
            || (technique.contains("сдвиг") && !technique.contains("бит") && !technique.contains("маск"))) {
            return "Подумайте, можно ли после одного сравнения отбросить часть вариантов и не перебирать "
                + "все пары. Проверьте, как меняется рассматриваемая область при каждом шаге.";
        }
        if (technique.contains("бинарн") || technique.contains("binary") || technique.contains("поиск")
            || technique.contains("бит") || technique.contains("xor") || technique.contains("степен")
            || technique.contains("делител") || technique.contains("эратосфен") || technique.contains("евклид")) {
            return "Проверьте, есть ли свойство, которое после одной проверки позволяет отбросить половину "
                + "вариантов или свести задачу к меньшей. Подумайте, как не зациклить границы и проверьте "
                + "крайние значения.";
        }
        if (technique.contains("динамич") || technique.contains("дп") || technique.contains("кадане")
            || technique.contains("фибоначчи") || technique.contains("мемоизац")) {
            return "Определите, что именно является состоянием подзадачи и от каких уже посчитанных состояний "
                + "зависит ответ. Как получить ответ для текущего шага из предыдущих?";
        }
        if (category.contains("строк") || technique.contains("строк") || technique.contains("символ")) {
            return "Разберите пример по символам и подумайте, какие сведения о строке нужно помнить по ходу "
                + "прохода. Проверьте пустую строку, регистр и повторяющиеся символы.";
        }
        if (technique.contains("рекурс")) {
            return "Сформулируйте, что функция должна вернуть для меньшей подзадачи и как свести к ней "
                + "исходную задачу. Проверьте базовый случай и пустой вход.";
        }
        return onePass();
    }

    private static String onePass() {
        return "Пройдите пример по шагам и подумайте, какое одно-два значения нужно поддерживать во время "
            + "прохода. Проверьте пустой вход, один элемент и граничные значения.";
    }

    private static String fallback() {
        return "Разберите пример вручную: что меняется после каждого шага и какие данные нужно помнить? "
            + "Сформулируйте, что нужно вернуть на пустом входе и на граничном случае.";
    }

    private static String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
}
