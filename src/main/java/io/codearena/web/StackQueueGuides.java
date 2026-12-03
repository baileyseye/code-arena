package io.codearena.web;

/** Гайды для задач на стек, очередь и монотонный Deque. */
final class StackQueueGuides {

    private StackQueueGuides() {
    }

    static void register() {
        TaskGuides.add("stack-next-greater", "Монотонный стек справа налево",
            "O(n) времени · O(n) памяти",
            "Идём справа налево и держим в стеке только кандидатов, которые могут быть ответом. "
                + "Все меньшие или равные элементы бесполезны: текущий элемент их перекрывает.",
            "Создайте stack и result.",
            "Идите по массиву с конца, удаляя из stack элементы <= nums[i].",
            "Верхушка стека — следующий больший, затем положите текущий элемент в стек.");

        TaskGuides.add("stack-daily-temperatures", "Монотонный стек индексов",
            "O(n) времени · O(n) памяти",
            "Стек хранит индексы дней, для которых ещё не найден тёплый день. "
                + "Когда приходит температура выше, снимаем индексы и сразу считаем расстояние.",
            "Создайте stack индексов и result.",
            "Для каждого дня снимайте индексы, где температура меньше текущей.",
            "Записывайте result[index] = i - index и кладите текущий индекс в стек.");

        TaskGuides.add("stack-eval-rpn", "Стек как стек операндов",
            "O(n) времени · O(n) памяти",
            "В обратной польской записи оператор применяется к двум последним операндам. "
                + "Поэтому числа кладём в стек, а на операторе снимаем два значения.",
            "Создайте Deque<Integer>.",
            "Число — push, оператор — снимите right и left и положите результат.",
            "В конце в стеке остаётся одно число — ответ.");

        TaskGuides.add("stack-remove-adjacent-duplicates", "Стек для отмены пар",
            "O(n) времени · O(n) памяти",
            "Если текущий символ совпадает с верхушкой стека, они уничтожают друг друга. "
                + "Иначе символ кладётся в стек. В конце собираем стек в правильном порядке.",
            "Создайте Deque<Character>.",
            "При совпадении с верхушкой делайте pop, иначе push.",
            "Соберите символы через removeLast в StringBuilder.");

        TaskGuides.add("stack-baseball-game", "Стек результатов",
            "O(n) времени · O(n) памяти",
            "Операции C, D и + работают с последними результатами, поэтому стек — естественная структура. "
                + "Сумму удобно считать в конце обходом стека.",
            "Создайте Deque<Integer>.",
            "Обработайте C через pop, D через peek * 2, + через сумму двух верхних.",
            "Просуммируйте все значения стека.");

        TaskGuides.add("stack-backspace-compare", "Стек и отмена символа",
            "O(n) времени · O(n) памяти",
            "# — это операция отмены последнего символа, то есть pop. "
                + "Соберите итоговую строку для каждой входной строки и сравните результаты.",
            "Напишите helper build, который обрабатывает один символ за раз.",
            "На # делайте pop, если стек не пуст, иначе push символа.",
            "Сравните build(first) и build(second).");

        TaskGuides.add("stack-valid-extended", "Стек для парных символов",
            "O(n) времени · O(n) памяти",
            "Любая задача о вложенных парах решается стеком. Открывающие символы кладём, "
                + "закрывающие проверяем на соответствие верхушке.",
            "Создайте Deque<Character>.",
            "Открывающие скобки всех видов кладите в стек.",
            "На закрывающей проверяйте пустоту и пару; в конце стек должен быть пуст.");

        TaskGuides.add("queue-sliding-window-max", "Монотонный Deque",
            "O(n) времени · O(k) памяти",
            "Deque хранит индексы в порядке убывания значений. Лишние элементы слева выходят из окна, "
                + "а бесполезные меньшие элементы удаляются справа.",
            "Создайте Deque<Integer> для индексов.",
            "Удаляйте слева индексы за пределами окна, справа — значения <= nums[i].",
            "Добавляйте индекс и записывайте nums[deque.peekFirst()], когда окно набралось.");

        TaskGuides.add("stack-asteroid-collision", "Стек и симуляция столкновений",
            "O(n) времени · O(n) памяти",
            "Столкновение возможно только когда слева положительный, а справа отрицательный. "
                + "Стек хранит уже выжившие астероиды, новый обрабатывается против верхушки.",
            "Создайте Deque<Integer>.",
            "Пока новый отрицательный и верхушка положительная — сравнивайте размеры.",
            "Уничтожайте меньшего, при равенстве удаляйте обоих; выжившего кладите в стек.");

        TaskGuides.add("stack-simplify-path", "Стек компонентов пути",
            "O(n) времени · O(n) памяти",
            "Путь — это последовательность компонентов. Обычный компонент кладём в стек, "
                + ".. снимает последний компонент, а . и пустые части игнорируются.",
            "Разбейте path по /.",
            "Для .. делайте pop, для обычных частей — push.",
            "Соберите путь из стека в обратном порядке, начиная с /.");

        TaskGuides.practice("stack-next-greater",
            "p-stack-brackets", "p-stack-brackets", "p-stack-brackets");
        TaskGuides.practice("stack-daily-temperatures",
            "p-stack-brackets", "p-stack-brackets", "p-stack-brackets");
        TaskGuides.practice("stack-eval-rpn",
            "p-stack-brackets", "p-stack-brackets", "p-stack-brackets");
        TaskGuides.practice("stack-remove-adjacent-duplicates",
            "p-stack-brackets", "p-reverse", "p-stack-brackets");
        TaskGuides.practice("stack-baseball-game",
            "p-stack-brackets", "p-sum", "p-stack-brackets");
        TaskGuides.practice("stack-backspace-compare",
            "p-stack-brackets", "p-stack-brackets", "p-guard-string");
        TaskGuides.practice("stack-valid-extended",
            "p-stack-brackets", "p-stack-brackets", "p-stack-brackets");
        TaskGuides.practice("queue-sliding-window-max",
            "p-stack-brackets", "p-stack-brackets", "p-max");
        TaskGuides.practice("stack-asteroid-collision",
            "p-stack-brackets", "p-stack-brackets", "p-stack-brackets");
        TaskGuides.practice("stack-simplify-path",
            "p-stack-brackets", "p-stack-brackets", "p-stack-brackets");
    }
}
