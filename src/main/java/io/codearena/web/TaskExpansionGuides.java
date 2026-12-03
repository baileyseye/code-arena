package io.codearena.web;

/**
 * Гайды и привязка практик для дополнительного пула простых задач.
 * Каждый гайд состоит из трёх микро-шагов, чтобы блок «Как решать»
 * оставался коротким и пригодным для live-coding на собеседовании.
 */
final class TaskExpansionGuides {

    private TaskExpansionGuides() {
    }

    static void register() {
        algorithms();
        streams();
        trees();
    }

    private static void algorithms() {
        TaskGuides.add("algo-two-sum-sorted", "Два указателя на отсортированном массиве",
            "O(n) времени · O(1) памяти",
            "Если массив отсортирован, сумма пары управляется положением указателей: слишком маленькая — "
                + "двигаем левый вправо, слишком большая — правый влево. Это тот же шаблон, что и в "
                + "контейнере с водой, но условие проверяется по сумме.",
            "Поставьте left = 0 и right = nums.length - 1.",
            "Считайте сумму nums[left] + nums[right] и сравнивайте с target.",
            "Двигайте указатель, который может улучшить сумму, и верните пару индексов.");

        TaskGuides.add("algo-palindrome-string", "Два указателя с концов строки",
            "O(n) времени · O(1) памяти",
            "Палиндром проверяется сравнением симметричных символов. Не создавайте reversed-строку: "
                + "два указателя сразу отсекают несовпадение и работают без дополнительной памяти.",
            "Поставьте left = 0 и right = s.length() - 1.",
            "Сравнивайте s.charAt(left) и s.charAt(right).",
            "При равенстве сдвигайте указатели внутрь; при различии сразу возвращайте false.");

        TaskGuides.add("algo-fizzbuzz", "Локальный цикл с порядком условий",
            "O(n) времени · O(n) памяти",
            "FizzBuzz тренирует аккуратность с порядком проверок. Сначала проверяется самое сильное "
                + "условие (делится на 15), иначе ветка на 3 или 5 перехватит его раньше.",
            "Создайте список результата и цикл от 1 до n включительно.",
            "Проверяйте кратность 15, затем 3, затем 5, иначе добавляйте число строкой.",
            "Верните список целиком.");

        TaskGuides.add("algo-sum-digits", "Извлечение цифр через % 10 и / 10",
            "O(log n) времени · O(1) памяти",
            "Последняя цифра числа — это n % 10, а число без неё — n / 10. Цикл повторяется, пока "
                + "число не станет нулём; знак убирается через Math.abs.",
            "Возьмите value = Math.abs(n) и sum = 0.",
            "На каждой итерации прибавляйте value % 10 и делите value на 10.",
            "Верните sum после выхода из цикла.");

        TaskGuides.add("algo-gcd", "Алгоритм Евклида",
            "O(log min(a, b)) времени · O(1) памяти",
            "НОД не требует перебора делителей: gcd(a, b) = gcd(b, a % b). Остаток быстро уменьшает "
                + "числа, а когда второе число станет нулём, первое и будет ответом.",
            "Пока b != 0 сохраняйте temp = b.",
            "Заменяйте b на a % b, а a на temp.",
            "Когда b стал нулём, верните a.");

        TaskGuides.add("algo-is-power-of-two", "Побитовая проверка степени двойки",
            "O(1) времени · O(1) памяти",
            "У степени двойки ровно один единичный бит. Вычитание единицы инвертирует этот бит и все "
                + "младшие, поэтому n & (n - 1) обнуляет единственную единицу. Остаётся проверить n > 0.",
            "Отсеките ноль и отрицательные числа.",
            "Вычислите n & (n - 1).",
            "Верните true, только если результат равен нулю.");

        TaskGuides.add("algo-count-vowels", "Один проход и проверка символа",
            "O(n) времени · O(1) памяти",
            "Для подсчёта символов по условию достаточно одного прохода. Приведите строку к нижнему "
                + "регистру и проверяйте принадлежность через indexOf по строке гласных.",
            "Заведите счётчик и строку гласных.",
            "Пройдите по символам s.toLowerCase().toCharArray().",
            "Увеличивайте счётчик, если символ есть в строке гласных.");

        TaskGuides.add("algo-reverse-string", "Сборка строки с конца",
            "O(n) времени · O(n) памяти",
            "Разворот строки — это проход по индексам от последнего к нулевому. StringBuilder "
                + "избегает квадратичной конкатенации и делает решение линейным.",
            "Создайте StringBuilder.",
            "Идите циклом от s.length() - 1 до 0.",
            "Добавляйте каждый символ и верните builder.toString().");

        TaskGuides.add("algo-max-element", "Один проход с переменной-победителем",
            "O(n) времени · O(1) памяти",
            "Максимум ищется без сортировки: заведите лучший элемент и обновляйте его при встрече "
                + "большего. Отдельно обработайте null и пустой массив.",
            "Проверьте null и длину массива.",
            "Возьмите nums[0] как начальный максимум.",
            "Пройдите по остальным элементам и обновляйте максимум при num > best.");

        TaskGuides.add("algo-remove-value", "Фильтрация с сохранением порядка",
            "O(n) времени · O(n) памяти",
            "Удаление значения — это стабильная фильтрация: нужные элементы записываются в новый "
                + "список в исходном порядке, а ненужные пропускаются.",
            "Создайте список kept.",
            "Пройдите по nums и добавляйте только num != val.",
            "Перенесите kept в int[] и верните массив.");

        TaskGuides.add("algo-union-sorted", "Слияние двух указателей с дедупликацией",
            "O(n + m) времени · O(n + m) памяти",
            "Объединение сортированных массивов — это merge из merge sort. Дополнительно сравнивайте "
                + "очередное значение с последним добавленным, чтобы не плодить повторы.",
            "Заведите два указателя i и j и список результата.",
            "На каждом шаге выбирайте меньший из first[i] и second[j], при равенстве сдвигайте оба.",
            "Добавляйте значение, только если оно отличается от последнего в результате.");

        TaskGuides.add("algo-intersect-sorted", "Пересечение двух указателей",
            "O(n + m) времени · O(min(n, m)) памяти",
            "Для пересечения указатели идут навстречу равенству: меньший элемент не может встретиться "
                + "в другом массиве позже, поэтому его можно безопасно пропустить.",
            "Поставьте i = 0 и j = 0.",
            "Если значения равны — добавьте элемент и сдвиньте оба указателя.",
            "Иначе сдвигайте указатель с меньшим значением.");

        TaskGuides.add("algo-is-subsequence", "Жадный указатель по строке",
            "O(n) времени · O(1) памяти",
            "Подпоследовательность проверяется жадно: идём по t и как только встречаем очередной символ "
                + "s, переходим к следующему. Если дошли до конца s — ответ true.",
            "Заведите i = 0 для позиции в s.",
            "Идите по t, увеличивая i при совпадении с s.charAt(i).",
            "После цикла верните i == s.length().");

        TaskGuides.add("algo-max-consecutive-ones", "Счётчик текущей серии",
            "O(n) времени · O(1) памяти",
            "Для максимальной серии нужны два счётчика: текущая длина и лучшая длина. Ноль обнуляет "
                + "текущую серию, единица увеличивает её.",
            "Заведите best = 0 и current = 0.",
            "Для каждого числа увеличивайте current при единице и обновляйте best.",
            "При нуле сбрасывайте current в ноль.");

        TaskGuides.add("algo-factorial", "Накопительное произведение",
            "O(n) времени · O(1) памяти",
            "Факториал — это произведение всех чисел от 2 до n. Начинайте с единицы, чтобы корректно "
                + "обработать n = 0 и n = 1.",
            "Заведите result = 1.",
            "Идите циклом от 2 до n.",
            "На каждой итерации умножайте result на i и верните его.");

        TaskGuides.add("algo-fibonacci", "Две переменные вместо массива",
            "O(n) времени · O(1) памяти",
            "Для следующего числа Фибоначчи нужны только два предыдущих. Храните previous и current, "
                + "а на каждом шаге сдвигайте пару вперёд.",
            "Обработайте n < 2 отдельным возвратом.",
            "Заведите previous = 0 и current = 1.",
            "Для i от 2 до n считайте next и сдвигайте пару previous/current.");

        TaskGuides.add("algo-count-primes", "Решето Эратосфена",
            "O(n log log n) времени · O(n) памяти",
            "Решето вычёркивает кратные каждого простого числа. Начинать внутренний цикл можно с i * i, "
                + "потому что меньшие кратные уже вычеркнуты.",
            "Создайте boolean[] composite длины n.",
            "Для i от 2 до sqrt(n) вычёркивайте кратные, если i ещё не составное.",
            "Посчитайте невычеркнутые индексы от 2 до n - 1.");

        TaskGuides.add("algo-is-prime", "Перебор делителей до корня",
            "O(sqrt n) времени · O(1) памяти",
            "Если у числа есть делитель больше sqrt(n), то парный ему делитель меньше sqrt(n). "
                + "Поэтому достаточно проверить i от 2 до i * i <= n.",
            "Сразу верните false для n < 2.",
            "Идите i от 2, пока (long) i * i <= n.",
            "Если n % i == 0 — число составное, иначе после цикла верните true.");

        TaskGuides.add("algo-sorted-squares", "Два указателя с конца результата",
            "O(n) времени · O(n) памяти",
            "Квадраты отрицательных чисел растут к началу массива, поэтому самый большой квадрат "
                + "всегда на одном из краёв. Заполняйте результат с конца, сравнивая квадраты краёв.",
            "Заведите result длины nums.length и pos = n - 1.",
            "Сравнивайте квадраты nums[left] и nums[right].",
            "Записывайте больший квадрат в result[pos--] и двигайте соответствующий указатель.");

        TaskGuides.add("algo-average", "Сумма и деление на длину",
            "O(n) времени · O(1) памяти",
            "Среднее — это сумма, делённая на количество. Суммируйте в double, чтобы не потерять "
                + "дробную часть, а пустой массив обработайте отдельно.",
            "Проверьте null и пустой массив.",
            "Просуммируйте элементы в double.",
            "Разделите сумму на nums.length и верните результат.");

        TaskGuides.add("algo-first-unique-char", "Частотный массив и второй проход",
            "O(n) времени · O(1) памяти",
            "Сначала считаем частоты всех символов, затем проходим строку ещё раз и ищем первый символ "
                + "с частотой 1. Два линейных прохода лучше вложенных циклов.",
            "Создайте int[26] counts и заполните его по символам строки.",
            "Вторым проходом ищите символ с counts[ch - 'a'] == 1.",
            "Верните его индекс или -1, если уникальных нет.");

        TaskGuides.add("algo-count-words", "Нормализация и split",
            "O(n) времени · O(n) памяти",
            "Количество слов — это split по одному или нескольким пробелам после trim. "
                + "trim убирает пустые слова на краях, а regex \\s+ схлопывает внутренние пробелы.",
            "Сделайте trim входной строки.",
            "Для пустой строки сразу верните 0.",
            "Разбейте по \\s+ и верните длину массива.");

        TaskGuides.add("algo-capitalize-words", "Нормализация слов и Character.toUpperCase",
            "O(n) времени · O(n) памяти",
            "Сначала приведите каждое слово к нижнему регистру, затем поднимите только первый символ. "
                + "Так заглавные буквы внутри слова не сохранятся и результат будет предсказуемым.",
            "Сделайте trim и разбейте строку по \\s+.",
            "Для каждого слова возьмите lowercase-версию.",
            "Соберите слово из Character.toUpperCase(первый) и substring(1), склеив через пробел.");

        TaskGuides.add("algo-hamming-weight", "Сдвиг и маска единицы",
            "O(1) времени · O(1) памяти",
            "Вес Хэмминга — количество единичных битов. На каждой итерации проверяйте младший бит "
                + "через n & 1 и сдвигайте число беззнаково через >>>.",
            "Заведите count = 0.",
            "Пока n != 0 добавляйте n & 1 к count.",
            "Сдвигайте n >>>= 1 и верните count.");

        TaskGuides.add("algo-running-sum", "Накопительная сумма",
            "O(n) времени · O(n) памяти",
            "Нарастающая сумма — это один проход с аккумулятором. Каждый следующий результат "
                + "равен предыдущему плюс текущий элемент.",
            "Создайте result и sum = 0.",
            "Для каждого элемента прибавляйте его к sum.",
            "Записывайте sum в result[i].");

        TaskGuides.add("algo-pivot-index", "Сумма слева и справа",
            "O(n) времени · O(1) памяти",
            "Сначала считаем общую сумму. Затем идём слева направо: слева храним накопленную сумму, "
                + "а справа вычисляем как total - left - current.",
            "Посчитайте total.",
            "Заведите left = 0.",
            "Для каждого i проверяйте left == total - left - nums[i], затем добавляйте nums[i] в left.");

        TaskGuides.add("algo-count-occurrences", "Счётчик в одном проходе",
            "O(n) времени · O(1) памяти",
            "Для подсчёта вхождений достаточно одного цикла и счётчика. "
                + "Условие можно заменить на любое другое.",
            "Заведите count = 0.",
            "Пройдите по массиву.",
            "Увеличивайте count при равенстве target.");

        TaskGuides.add("algo-sum-even", "Сумма по предикату",
            "O(n) времени · O(1) памяти",
            "Сумма по условию — это один проход: проверяем предикат и добавляем подходящие элементы.",
            "Заведите sum = 0.",
            "Проверяйте num % 2 == 0.",
            "Прибавляйте подходящие числа к sum.");

        TaskGuides.add("algo-sum-odd", "Сумма по предикату",
            "O(n) времени · O(1) памяти",
            "Тот же шаблон, что для чётных, но условие num % 2 != 0. "
                + "Отрицательные нечётные тоже учитываются.",
            "Заведите sum = 0.",
            "Проверяйте нечётность через num % 2 != 0.",
            "Прибавляйте подходящие числа к sum.");

        TaskGuides.add("algo-range", "Минимум и максимум за один проход",
            "O(n) времени · O(1) памяти",
            "Размах — это max - min. Оба значения можно поддерживать одновременно, "
                + "не сортируя массив.",
            "Обработайте пустой массив.",
            "Возьмите первый элемент как min и max.",
            "Обновляйте оба значения на каждом следующем элементе.");

        TaskGuides.add("algo-contains-nearby-duplicate", "Скользящее окно через Set",
            "O(n) времени · O(k) памяти",
            "Нужно помнить только последние k элементов. Set хранит окно, "
                + "а при превышении размера из него удаляется элемент, вышедший из окна.",
            "Создайте Set<Integer> window.",
            "Если add вернул false — дубликат уже в окне.",
            "Если размер окна больше k, удаляйте nums[i - k].");

        TaskGuides.add("algo-three-consecutive-odds", "Счётчик серии",
            "O(n) времени · O(1) памяти",
            "Держите длину текущей серии нечётных. Чётное число обнуляет счётчик, "
                + "нечётное увеличивает; при трёх сразу возвращаем true.",
            "Заведите streak = 0.",
            "Для каждого числа увеличивайте streak или сбрасывайте в 0.",
            "Верните true, как только streak == 3.");

        TaskGuides.add("algo-replace-elements", "Обратный проход с максимумом",
            "O(n) времени · O(n) памяти",
            "Максимум справа удобно поддерживать, идя с конца: результат для i — текущий maxRight, "
                + "после чего maxRight обновляется значением nums[i].",
            "Заведите maxRight = -1.",
            "Идите с конца массива.",
            "Записывайте result[i] = maxRight, затем обновляйте maxRight через nums[i].");

        TaskGuides.add("algo-remove-duplicates-sorted", "Указатель записи в отсортированном массиве",
            "O(n) времени · O(1) дополнительной памяти",
            "В отсортированном массиве дубликаты стоят рядом. Указатель unique обозначает, "
                + "куда писать следующий уникальный элемент.",
            "Если массив пуст — верните пустой массив.",
            "Заведите unique = 1.",
            "При nums[i] != nums[unique - 1] записывайте nums[i] в nums[unique++].");

        TaskGuides.add("algo-count-positives", "Счётчик по знаку",
            "O(n) времени · O(1) памяти",
            "Для подсчёта по условию достаточно счётчика и одного прохода. Ноль не считается положительным.",
            "Заведите count = 0.", "Проверяйте num > 0.", "Увеличивайте счётчик при выполнении условия.");

        TaskGuides.add("algo-count-negatives", "Счётчик по знаку",
            "O(n) времени · O(1) памяти",
            "Симметрично положительным: условие num < 0. Ноль не относится ни к одной группе.",
            "Заведите count = 0.", "Проверяйте num < 0.", "Увеличивайте счётчик.");

        TaskGuides.add("algo-sum-positives", "Сумма по предикату",
            "O(n) времени · O(1) памяти",
            "Проверяем знак и добавляем только положительные значения.",
            "Заведите sum = 0.", "Проверяйте num > 0.", "Прибавляйте подходящие числа.");

        TaskGuides.add("algo-first-negative-index", "Ранний выход из цикла",
            "O(n) времени · O(1) памяти",
            "Как только найден первый подходящий элемент, дальше искать не нужно — возвращаем индекс сразу.",
            "Идите по индексам массива.", "Проверяйте nums[i] < 0.", "Верните i при первом совпадении, иначе -1.");

        TaskGuides.add("algo-min-index", "Поиск индекса минимума",
            "O(n) времени · O(1) памяти",
            "Храните не значение, а индекс лучшего элемента. Сравнивайте nums[i] с nums[best].",
            "Обработайте пустой массив.", "Возьмите best = 0.", "Обновляйте best при nums[i] < nums[best].");

        TaskGuides.add("algo-product", "Накопительное произведение",
            "O(n) времени · O(1) памяти",
            "Начинайте с 1, чтобы пустой массив дал нейтральное значение. Умножайте результат на каждый элемент.",
            "Заведите result = 1.", "Пройдите по массиву.", "Умножайте result на num.");

        TaskGuides.add("algo-is-sorted", "Сравнение соседних элементов",
            "O(n) времени · O(1) памяти",
            "Массив отсортирован, если каждый следующий элемент не меньше предыдущего. "
                + "Достаточно одного нарушения, чтобы вернуть false.",
            "Идите с индекса 1.", "Сравнивайте nums[i] и nums[i - 1].", "При убывании верните false, иначе true.");

        TaskGuides.add("algo-average-positive", "Сумма и количество",
            "O(n) времени · O(1) памяти",
            "Для среднего нужны две переменные: сумма и количество подходящих элементов. "
                + "Если count == 0, возвращаем 0.0.",
            "Заведите sum и count.", "Добавляйте только положительные значения.", "Делите sum на count с защитой от нуля.");

        TaskGuides.add("algo-count-digits", "Извлечение цифр",
            "O(log n) времени · O(1) памяти",
            "Количество цифр считается делением на 10 в цикле. Ноль — отдельный случай, у него одна цифра.",
            "Возьмите Math.abs(n).", "Для нуля верните 1.", "Считайте итерации value /= 10.");

        TaskGuides.add("algo-count-even", "Счётчик чётных",
            "O(n) времени · O(1) памяти",
            "Один проход и проверка остатка от деления на 2. Отрицательные чётные тоже считаются.",
            "Заведите count = 0.", "Проверяйте num % 2 == 0.", "Увеличивайте счётчик.");

        TaskGuides.add("algo-ast-eval", "Рекурсивный обход AST",
            "O(n) времени · O(h) памяти",
            "Префиксная запись — это сериализация абстрактного синтаксического дерева: оператор стоит "
                + "перед своими операндами. Рекурсивный разбор читает токен, а для оператора рекурсивно "
                + "вычисляет левое и правое поддерево.",
            "Разбейте выражение на токены и заведите индекс чтения.",
            "Если токен — оператор, рекурсивно вычислите два следующих поддерева.",
            "Если токен — число, верните его как лист дерева.");

        TaskGuides.practice("algo-two-sum-sorted",
            "p-two-sum-sorted", "p-two-sum-sorted", "p-two-sum-sorted");
        TaskGuides.practice("algo-palindrome-string",
            "p-palindrome-number", "p-reverse", "p-guard-string");
        TaskGuides.practice("algo-fizzbuzz",
            "p-count-even", "p-count-even", "p-frequency");
        TaskGuides.practice("algo-sum-digits",
            "p-digits-squares", "p-digits-squares", "p-sum");
        TaskGuides.practice("algo-gcd",
            "p-arithmetic-sum", "p-sum", "p-count-even");
        TaskGuides.practice("algo-is-power-of-two",
            "p-xor", "p-count-even", "p-binary-search");
        TaskGuides.practice("algo-count-vowels",
            "p-guard-string", "p-anagram", "p-count-even");
        TaskGuides.practice("algo-reverse-string",
            "p-reverse", "p-guard-string", "p-reverse");
        TaskGuides.practice("algo-max-element",
            "p-guard-int-array", "p-max", "p-one-pass-closest");
        TaskGuides.practice("algo-remove-value",
            "p-guard-int-array", "p-stable-partition", "p-remove-duplicates");
        TaskGuides.practice("algo-union-sorted",
            "p-merge", "p-remove-duplicates", "p-sort");
        TaskGuides.practice("algo-intersect-sorted",
            "p-merge", "p-two-sum-sorted", "p-sort");
        TaskGuides.practice("algo-is-subsequence",
            "p-guard-string", "p-two-sum-sorted", "p-prefix");
        TaskGuides.practice("algo-max-consecutive-ones",
            "p-guard-int-array", "p-one-pass-closest", "p-max");
        TaskGuides.practice("algo-factorial",
            "p-fib", "p-sum", "p-arithmetic-sum");
        TaskGuides.practice("algo-fibonacci",
            "p-fib", "p-fib", "p-fib");
        TaskGuides.practice("algo-count-primes",
            "p-sqrt", "p-count-even", "p-binary-search");
        TaskGuides.practice("algo-is-prime",
            "p-sqrt", "p-count-even", "p-binary-search");
        TaskGuides.practice("algo-sorted-squares",
            "p-sort", "p-two-sum-sorted", "p-stream-squares");
        TaskGuides.practice("algo-average",
            "p-guard-int-array", "p-sum", "p-arithmetic-sum");
        TaskGuides.practice("algo-first-unique-char",
            "p-frequency", "p-anagram", "p-guard-string");
        TaskGuides.practice("algo-count-words",
            "p-guard-string", "p-normalize-words", "p-frequency");
        TaskGuides.practice("algo-capitalize-words",
            "p-normalize-words", "p-stream-join", "p-sort");
        TaskGuides.practice("algo-hamming-weight",
            "p-xor", "p-count-even", "p-digits-squares");
        TaskGuides.practice("algo-running-sum",
            "p-guard-int-array", "p-sum", "p-sum");
        TaskGuides.practice("algo-pivot-index",
            "p-arithmetic-sum", "p-sum", "p-one-pass-closest");
        TaskGuides.practice("algo-count-occurrences",
            "p-guard-int-array", "p-count-even", "p-count-even");
        TaskGuides.practice("algo-sum-even",
            "p-guard-int-array", "p-count-even", "p-sum");
        TaskGuides.practice("algo-sum-odd",
            "p-guard-int-array", "p-count-even", "p-sum");
        TaskGuides.practice("algo-range",
            "p-guard-int-array", "p-max", "p-one-pass-closest");
        TaskGuides.practice("algo-contains-nearby-duplicate",
            "p-has-duplicate", "p-has-duplicate", "p-stream-page");
        TaskGuides.practice("algo-three-consecutive-odds",
            "p-guard-int-array", "p-count-even", "p-count-even");
        TaskGuides.practice("algo-replace-elements",
            "p-guard-int-array", "p-max", "p-rotate");
        TaskGuides.practice("algo-remove-duplicates-sorted",
            "p-remove-duplicates", "p-remove-duplicates", "p-stable-partition");
        TaskGuides.practice("algo-count-positives",
            "p-guard-int-array", "p-count-even", "p-count-even");
        TaskGuides.practice("algo-count-negatives",
            "p-guard-int-array", "p-count-even", "p-count-even");
        TaskGuides.practice("algo-sum-positives",
            "p-guard-int-array", "p-count-even", "p-sum");
        TaskGuides.practice("algo-first-negative-index",
            "p-guard-int-array", "p-count-even", "p-one-pass-closest");
        TaskGuides.practice("algo-min-index",
            "p-guard-int-array", "p-max", "p-one-pass-closest");
        TaskGuides.practice("algo-product",
            "p-guard-int-array", "p-sum", "p-sum");
        TaskGuides.practice("algo-is-sorted",
            "p-guard-int-array", "p-sort", "p-one-pass-closest");
        TaskGuides.practice("algo-average-positive",
            "p-guard-int-array", "p-sum", "p-arithmetic-sum");
        TaskGuides.practice("algo-count-digits",
            "p-digits-squares", "p-digits-squares", "p-count-even");
        TaskGuides.practice("algo-count-even",
            "p-guard-int-array", "p-count-even", "p-count-even");
        TaskGuides.practice("algo-ast-eval",
            "p-stack-brackets", "p-prefix", "p-sum");
    }

    private static void streams() {
        TaskGuides.add("stream-uppercase", "map с method reference",
            "O(n) времени · O(n) памяти",
            "map преобразует каждый элемент независимо. Для готового метода без аргументов удобно "
                + "передать ссылку String::toUpperCase — это читается короче лямбды.",
            "Откройте words.stream().",
            "Примените map(String::toUpperCase).",
            "Соберите результат через toList().");

        TaskGuides.add("stream-lengths", "map в вычисляемое значение",
            "O(n) времени · O(n) памяти",
            "Если нужно заменить объект его характеристикой, это map. Для длины строки ссылка "
                + "String::length возвращает int, который автоматически упакуется в Integer.",
            "Откройте поток строк.",
            "Примените map(String::length).",
            "Соберите список целых через toList().");

        TaskGuides.add("stream-sort-names", "Естественная сортировка",
            "O(n log n) времени · O(n) памяти",
            "sorted() без аргументов использует естественный порядок Comparable. Для строк это "
                + "лексикографический порядок, для чисел — возрастание.",
            "Откройте поток имён.",
            "Вызовите sorted().",
            "Соберите отсортированный список через toList().");

        TaskGuides.add("stream-positive-only", "filter по предикату",
            "O(n) времени · O(n) памяти",
            "filter оставляет только элементы, для которых предикат истинен. Он не меняет порядок "
                + "и не изменяет исходную коллекцию.",
            "Откройте numbers.stream().",
            "Добавьте filter(n -> n > 0).",
            "Соберите оставшиеся элементы через toList().");

        TaskGuides.add("stream-distinct", "distinct для устранения повторов",
            "O(n) времени · O(n) памяти",
            "distinct использует equals и сохраняет первое появление элемента. Для задач «уникальные "
                + "значения в исходном порядке» это готовый инструмент.",
            "Откройте поток чисел.",
            "Вызовите distinct().",
            "Соберите результат через toList().");

        TaskGuides.add("stream-count-long", "filter + count",
            "O(n) времени · O(1) памяти",
            "count — терминальная операция, которая возвращает long. Перед ней поставьте filter, "
                + "чтобы считать только подходящие элементы.",
            "Откройте поток слов.",
            "Отфильтруйте слова длиной не меньше minLength.",
            "Вызовите count() и верните long.");

        TaskGuides.add("stream-max-value", "max и Optional",
            "O(n) времени · O(1) памяти",
            "max возвращает Optional, потому что поток может быть пустым. Это заставляет явно "
                + "обработать отсутствие значения на уровне типов.",
            "Откройте поток чисел.",
            "Вызовите max(Integer::compareTo).",
            "Верните Optional как есть — пустой поток даст Optional.empty().");

        TaskGuides.add("stream-min-value", "min и Optional",
            "O(n) времени · O(1) памяти",
            "min симметричен max: возвращает Optional с наименьшим элементом. Для пустого потока "
                + "результат пустой, и это не нужно превращать в исключение.",
            "Откройте поток чисел.",
            "Вызовите min(Integer::compareTo).",
            "Верните Optional без orElse, чтобы сохранить пустоту.");

        TaskGuides.add("stream-average", "mapToInt и average",
            "O(n) времени · O(1) памяти",
            "IntStream избегает боксинга и умеет average(). Результат — OptionalDouble, поэтому "
                + "пустой поток нужно превратить в 0.0 через orElse.",
            "Откройте поток чисел.",
            "Примените mapToInt(Integer::intValue).",
            "Вызовите average().orElse(0.0).");

        TaskGuides.add("stream-join-words", "Collectors.joining",
            "O(n) времени · O(n) памяти",
            "joining собирает поток строк в одну строку с разделителем. Это эффективнее ручной "
                + "конкатенации и явно выражает намерение.",
            "Откройте поток слов.",
            "Вызовите collect(Collectors.joining(\", \")).",
            "Верните полученную строку.");

        TaskGuides.add("stream-any-negative", "anyMatch и короткое замыкание",
            "O(n) времени · O(1) памяти",
            "anyMatch останавливается на первом совпадении. Он подходит для вопроса «есть ли хотя бы "
                + "один элемент с условием» и возвращает boolean.",
            "Откройте поток чисел.",
            "Вызовите anyMatch(n -> n < 0).",
            "Верните boolean напрямую.");

        TaskGuides.add("stream-all-positive", "allMatch",
            "O(n) времени · O(1) памяти",
            "allMatch проверяет, что все элементы удовлетворяют предикату. Для пустого потока результат "
                + "true — это стандартное поведение логики «все».",
            "Откройте поток чисел.",
            "Вызовите allMatch(n -> n > 0).",
            "Верните результат.");

        TaskGuides.add("stream-none-empty", "noneMatch",
            "O(n) времени · O(1) памяти",
            "noneMatch — отрицание anyMatch: true, если ни один элемент не подходит под условие. "
                + "Здесь он проверяет, что пустых строк нет.",
            "Откройте поток строк.",
            "Вызовите noneMatch(String::isEmpty).",
            "Верните boolean.");

        TaskGuides.add("stream-first-even", "filter + findFirst",
            "O(n) времени · O(1) памяти",
            "findFirst возвращает первый элемент после фильтрации и тоже оборачивает результат "
                + "в Optional. Порядок потока сохраняется.",
            "Откройте поток чисел.",
            "Отфильтруйте чётные через n % 2 == 0.",
            "Вызовите findFirst() и верните Optional.");

        TaskGuides.add("stream-drop-first", "skip",
            "O(n) времени · O(n) памяти",
            "skip(n) отбрасывает первые n элементов. Для списков это безопасно и не меняет исходные "
                + "данные, а результат можно сразу собрать в новый список.",
            "Откройте поток чисел.",
            "Вызовите skip(1).",
            "Соберите остаток через toList().");

        TaskGuides.add("stream-first-three", "limit",
            "O(n) времени · O(n) памяти",
            "limit(n) обрезает поток после n элементов. Он не требует знать размер коллекции заранее "
                + "и корректно работает с короткими списками.",
            "Откройте поток чисел.",
            "Вызовите limit(3).",
            "Соберите результат через toList().");

        TaskGuides.add("stream-take-while-positive", "takeWhile",
            "O(n) времени · O(n) памяти",
            "takeWhile берёт префикс, пока условие истинно, и останавливается на первом нарушении. "
                + "В отличие от filter он не ищет подходящие элементы дальше по потоку.",
            "Откройте поток чисел.",
            "Вызовите takeWhile(n -> n > 0).",
            "Соберите префикс через toList().");

        TaskGuides.add("stream-drop-while-negative", "dropWhile",
            "O(n) времени · O(n) памяти",
            "dropWhile симметричен takeWhile: пропускает префикс, пока условие истинно, и возвращает "
                + "всё начиная с первого нарушения.",
            "Откройте поток чисел.",
            "Вызовите dropWhile(n -> n < 0).",
            "Соберите остаток через toList().");

        TaskGuides.add("stream-reverse-list", "Обратный индекс через IntStream",
            "O(n) времени · O(n) памяти",
            "Stream API не имеет встроенного reverse для списка. Надёжный способ — IntStream.range "
                + "по индексам и обращение к элементам с конца, не мутируя исходный список.",
            "Откройте IntStream.range(0, numbers.size()).",
            "Преобразуйте индекс в numbers.get(size - 1 - i) через mapToObj.",
            "Соберите список через toList().");

        TaskGuides.add("stream-characters", "chars и mapToObj",
            "O(n) времени · O(n) памяти",
            "String.chars() возвращает IntStream кодов символов. Чтобы получить обратно символы, "
                + "приведите int к char и оберните в String через mapToObj.",
            "Вызовите s.chars().",
            "В mapToObj преобразуйте код в String.valueOf((char) c).",
            "Соберите список через toList().");

        TaskGuides.add("stream-word-count", "groupingBy и counting",
            "O(n log n) времени · O(n) памяти",
            "Частоты — это groupingBy по самому слову с downstream-коллектором counting. "
                + "TreeMap в качестве фабрики сразу сортирует ключи.",
            "Откройте поток слов.",
            "Вызовите collect(groupingBy(word -> word, TreeMap::new, counting())).",
            "Верните полученную Map.");

        TaskGuides.add("stream-group-by-length", "groupingBy с классификатором длины",
            "O(n log n) времени · O(n) памяти",
            "Классификатор может быть любой функцией: здесь это String::length. TreeMap упорядочит "
                + "ключи, а downstream toList сохранит порядок слов внутри группы.",
            "Откройте поток слов.",
            "Сгруппируйте по String::length с TreeMap::new.",
            "Используйте Collectors.toList() как downstream.");

        TaskGuides.add("stream-longest-word", "max по компаратору",
            "O(n) времени · O(1) памяти",
            "Для поиска максимума по свойству используйте Comparator.comparingInt. max вернёт Optional, "
                + "потому что список может быть пустым.",
            "Откройте поток слов.",
            "Вызовите max(Comparator.comparingInt(String::length)).",
            "Верните Optional.");

        TaskGuides.add("stream-containing", "filter с contains",
            "O(n · m) времени · O(n) памяти",
            "contains проверяет подстроку за O(m). В сочетании с filter это даёт простой поиск слов "
                + "по фрагменту без ручных циклов.",
            "Откройте поток слов.",
            "Отфильтруйте word -> word.contains(part).",
            "Соберите результат через toList().");

        TaskGuides.add("stream-unique-tags", "flatMap + нормализация + distinct",
            "O(n log n) времени · O(n) памяти",
            "Список списков сначала расплющивается flatMap. Затем данные приводятся к каноническому "
                + "виду (trim, lowercase), и только после этого удаляются повторы.",
            "Откройте lists.stream() и вызовите flatMap(List::stream).",
            "Примените trim, toLowerCase, distinct и sorted.",
            "Соберите результат через toList().");

        TaskGuides.add("stream-join-numbers", "map в строку и joining",
            "O(n) времени · O(n) памяти",
            "joining работает только с потоком строк, поэтому числа сначала превращаются через "
                + "String::valueOf. Разделитель задаётся аргументом joining.",
            "Откройте поток чисел.",
            "Примените map(String::valueOf).",
            "Соберите через Collectors.joining(\"-\").");

        TaskGuides.add("stream-partition-even", "partitioningBy",
            "O(n) времени · O(n) памяти",
            "partitioningBy всегда возвращает две группы с ключами false и true. Это удобнее "
                + "groupingBy, когда условие ровно бинарное.",
            "Откройте поток чисел.",
            "Вызовите collect(partitioningBy(n -> n % 2 == 0)).",
            "Оберните результат в TreeMap, чтобы false шёл перед true.");

        TaskGuides.add("stream-sum-by-parity", "groupingBy + summingInt",
            "O(n log n) времени · O(n) памяти",
            "Группировка и агрегация совмещаются одним коллектором: классификатор задаёт ключ, "
                + "summingInt суммирует значения внутри каждой группы.",
            "Откройте поток чисел.",
            "Сгруппируйте по ключу even или odd с TreeMap::new.",
            "В качестве downstream используйте summingInt(Integer::intValue).");

        TaskGuides.add("stream-count-by-first-letter", "groupingBy по первой букве",
            "O(n log n) времени · O(n) памяти",
            "Ключом группы может быть подстрока. Важно сначала отбросить пустые строки, иначе "
                + "substring(0, 1) бросит исключение.",
            "Отфильтруйте пустые строки.",
            "Сгруппируйте по word.substring(0, 1) с TreeMap::new.",
            "Посчитайте элементы через counting().");

        TaskGuides.add("stream-sort-desc", "Обратный компаратор",
            "O(n log n) времени · O(n) памяти",
            "Comparator.reverseOrder() разворачивает естественный порядок. Для чисел это сортировка "
                + "по убыванию без ручного сравнения.",
            "Откройте поток чисел.",
            "Вызовите sorted(Comparator.reverseOrder()).",
            "Соберите результат через toList().");

        TaskGuides.add("stream-without-nulls", "filter(Objects::nonNull)",
            "O(n) времени · O(n) памяти",
            "null внутри коллекции ломает большинство операций. Первым шагом потока отфильтруйте "
                + "null через Objects::nonNull, чтобы дальше работать с гарантированно непустыми ссылками.",
            "Откройте поток значений.",
            "Вызовите filter(Objects::nonNull).",
            "Соберите результат через toList().");

        TaskGuides.add("stream-average-length", "mapToInt и average",
            "O(n) времени · O(1) памяти",
            "Средняя длина считается так же, как среднее чисел: mapToInt(String::length), "
                + "затем average. Пустой поток обрабатывается через orElse.",
            "Откройте поток слов.",
            "Примените mapToInt(String::length).",
            "Вызовите average().orElse(0.0).");

        TaskGuides.add("stream-top-k-words", "Частоты + сортировка entrySet",
            "O(n log n) времени · O(n) памяти",
            "Top-k по частоте — это двухэтапный шаблон: сначала Map частот, затем поток entrySet, "
                + "сортировка по значению и ключу, и limit(k).",
            "Соберите частоты через groupingBy и counting.",
            "Отсортируйте entrySet по значению по убыванию, затем по ключу.",
            "Возьмите limit(k) и соберите ключи в список.");

        TaskGuides.add("stream-flat-numbers", "flatMap для чисел",
            "O(n) времени · O(n) памяти",
            "flatMap разворачивает каждый список в поток и склеивает их. "
                + "Это тот же приём, что для строк, но с List<Integer>.",
            "Откройте lists.stream().", "Вызовите flatMap(List::stream).", "Соберите результат через toList().");

        TaskGuides.add("stream-count-starting-with", "filter + count",
            "O(n) времени · O(1) памяти",
            "prefix захватывается лямбдой. После filter остаются только подходящие слова, count считает их.",
            "Откройте поток слов.", "Отфильтруйте word.startsWith(prefix).", "Вызовите count().");

        TaskGuides.add("stream-all-longer-than", "allMatch с параметром",
            "O(n) времени · O(1) памяти",
            "Предикат allMatch может захватывать внешнюю переменную minLength. Пустой поток "
                + "по определению удовлетворяет условию «все».",
            "Откройте поток слов.",
            "Вызовите allMatch(word -> word.length() > minLength).",
            "Верните boolean.");

        TaskGuides.practice("stream-uppercase",
            "p-normalize-words", "p-normalize-words", "p-stream-join");
        TaskGuides.practice("stream-lengths",
            "p-stream-squares", "p-stream-filter", "p-normalize-words");
        TaskGuides.practice("stream-sort-names",
            "p-sort", "p-stream-distinct-sort", "p-normalize-words");
        TaskGuides.practice("stream-positive-only",
            "p-stream-filter", "p-stream-filter", "p-stream-filter");
        TaskGuides.practice("stream-distinct",
            "p-stream-distinct-sort", "p-stream-distinct-sort", "p-stream-distinct-sort");
        TaskGuides.practice("stream-count-long",
            "p-stream-filter", "p-guard-list", "p-frequency");
        TaskGuides.practice("stream-max-value",
            "p-max", "p-stream-filter", "p-stream-distinct-sort");
        TaskGuides.practice("stream-min-value",
            "p-max", "p-stream-filter", "p-stream-distinct-sort");
        TaskGuides.practice("stream-average",
            "p-stream-squares", "p-sum", "p-guard-list");
        TaskGuides.practice("stream-join-words",
            "p-stream-join", "p-stream-join", "p-normalize-words");
        TaskGuides.practice("stream-any-negative",
            "p-stream-filter", "p-count-even", "p-guard-list");
        TaskGuides.practice("stream-all-positive",
            "p-stream-filter", "p-guard-list", "p-count-even");
        TaskGuides.practice("stream-none-empty",
            "p-stream-filter", "p-guard-string", "p-guard-list");
        TaskGuides.practice("stream-first-even",
            "p-stream-filter", "p-count-even", "p-stream-page");
        TaskGuides.practice("stream-drop-first",
            "p-stream-page", "p-stream-page", "p-stream-filter");
        TaskGuides.practice("stream-first-three",
            "p-stream-page", "p-stream-page", "p-stream-page");
        TaskGuides.practice("stream-take-while-positive",
            "p-stream-filter", "p-stream-page", "p-stream-filter");
        TaskGuides.practice("stream-drop-while-negative",
            "p-stream-page", "p-stream-filter", "p-stream-filter");
        TaskGuides.practice("stream-reverse-list",
            "p-reverse", "p-stream-distinct-sort", "p-guard-list");
        TaskGuides.practice("stream-characters",
            "p-guard-string", "p-stream-filter", "p-reverse");
        TaskGuides.practice("stream-word-count",
            "p-stream-group", "p-frequency", "p-normalize-words");
        TaskGuides.practice("stream-group-by-length",
            "p-stream-group", "p-normalize-words", "p-stream-group");
        TaskGuides.practice("stream-longest-word",
            "p-max", "p-normalize-words", "p-stream-distinct-sort");
        TaskGuides.practice("stream-containing",
            "p-stream-filter", "p-guard-string", "p-prefix");
        TaskGuides.practice("stream-unique-tags",
            "p-stream-flatmap", "p-normalize-words", "p-stream-distinct-sort");
        TaskGuides.practice("stream-join-numbers",
            "p-stream-join", "p-stream-squares", "p-normalize-words");
        TaskGuides.practice("stream-partition-even",
            "p-stream-group", "p-count-even", "p-stream-group");
        TaskGuides.practice("stream-sum-by-parity",
            "p-stream-group", "p-count-even", "p-sum");
        TaskGuides.practice("stream-count-by-first-letter",
            "p-stream-group", "p-normalize-words", "p-frequency");
        TaskGuides.practice("stream-sort-desc",
            "p-sort", "p-stream-distinct-sort", "p-stream-distinct-sort");
        TaskGuides.practice("stream-without-nulls",
            "p-stream-filter", "p-guard-list", "p-normalize-words");
        TaskGuides.practice("stream-average-length",
            "p-stream-squares", "p-normalize-words", "p-stream-squares");
        TaskGuides.practice("stream-top-k-words",
            "p-frequency", "p-stream-group", "p-stream-page");
        TaskGuides.practice("stream-flat-numbers",
            "p-stream-flatmap", "p-stream-flatmap", "p-stream-flatmap");
        TaskGuides.practice("stream-count-starting-with",
            "p-stream-filter", "p-prefix", "p-frequency");
        TaskGuides.practice("stream-all-longer-than",
            "p-stream-filter", "p-guard-list", "p-normalize-words");
    }

    private static void trees() {
        TaskGuides.add("tree-sum-values", "Рекурсивная сумма по детям",
            "O(n) времени · O(h) памяти",
            "Сумма дерева — это значение узла плюс суммы левого и правого поддеревьев. "
                + "База — null, который даёт 0.",
            "Проверьте root == null и верните 0.",
            "Рекурсивно посчитайте сумму левого и правого поддерева.",
            "Сложите root.val с обеими суммами.");

        TaskGuides.add("tree-sum-even", "Сумма с локальным условием",
            "O(n) времени · O(h) памяти",
            "Чтобы суммировать только подходящие узлы, вычислите локальный вклад: значение или 0. "
                + "Затем прибавьте результаты детей.",
            "Обработайте null как 0.",
            "Посчитайте contribution: root.val для чётного узла, иначе 0.",
            "Верните contribution + сумму левого + сумму правого.");

        TaskGuides.add("tree-sum-odd", "Сумма с локальным условием",
            "O(n) времени · O(h) памяти",
            "Шаблон тот же, что для чётных: меняется только предикат. Такой каркас подходит для "
                + "любой суммы «только те узлы, которые...».",
            "Обработайте null как 0.",
            "Посчитайте contribution для нечётного root.val.",
            "Сложите вклад с результатами обоих детей.");

        TaskGuides.add("tree-max-value", "Рекурсивный максимум",
            "O(n) времени · O(h) памяти",
            "Максимум дерева — max из значения узла и максимумов поддеревьев. Для пустого поддерева "
                + "используйте сигнальное значение Integer.MIN_VALUE, а null-корень обработайте отдельно.",
            "Для null-корня верните 0.",
            "В helper для null возвращайте Integer.MIN_VALUE.",
            "Возвращайте max(node.val, max(left), max(right)).");

        TaskGuides.add("tree-min-value", "Рекурсивный минимум",
            "O(n) времени · O(h) памяти",
            "Минимум симметричен максимуму, но сигнальное значение для пустого поддерева — "
                + "Integer.MAX_VALUE. Это позволяет корректно работать с отрицательными значениями.",
            "Для null-корня верните 0.",
            "В helper для null возвращайте Integer.MAX_VALUE.",
            "Возвращайте min(node.val, min(left), min(right)).");

        TaskGuides.add("tree-sum-leaves", "Сумма с распознаванием листа",
            "O(n) времени · O(h) памяти",
            "Лист — узел, у которого оба ребёнка null. Именно его значение добавляется к сумме, "
                + "а внутренние узлы только передают рекурсию детям.",
            "Обработайте null как 0.",
            "Если оба ребёнка null — верните root.val.",
            "Иначе верните сумму листьев левого и правого поддеревьев.");

        TaskGuides.add("tree-max-leaf", "Максимум только по листьям",
            "O(n) времени · O(h) памяти",
            "Нужно ограничить выборку листьями. Передавайте текущий лучший результат вниз и "
                + "обновляйте его только в листовых узлах.",
            "Запустите helper с best = 0.",
            "В листе верните Math.max(best, node.val).",
            "Во внутреннем узле верните максимум из результатов двух детей.");

        TaskGuides.add("tree-min-leaf", "Минимум только по листьям",
            "O(n) времени · O(h) памяти",
            "Симметрично максимуму: начальное best — Integer.MAX_VALUE, а в листе берётся минимум. "
                + "Null-поддерево возвращает best без изменений.",
            "Запустите helper с best = Integer.MAX_VALUE.",
            "В листе верните Math.min(best, node.val).",
            "Во внутреннем узле верните минимум из результатов детей.");

        TaskGuides.add("tree-count-positive", "Счётчик с предикатом",
            "O(n) времени · O(h) памяти",
            "Для подсчёта по условию на каждом узле считается вклад 0 или 1, затем он складывается "
                + "с вкладами детей. Условие легко заменить на любое другое.",
            "Обработайте null как 0.",
            "Посчитайте contribution = root.val > 0 ? 1 : 0.",
            "Сложите contribution с результатами детей.");

        TaskGuides.add("tree-count-negative", "Счётчик с предикатом",
            "O(n) времени · O(h) памяти",
            "Тот же каркас, что и для положительных, но предикат root.val < 0. Ноль не считается "
                + "ни положительным, ни отрицательным.",
            "Обработайте null как 0.",
            "Посчитайте contribution для отрицательного значения.",
            "Верните contribution + count(left) + count(right).");

        TaskGuides.add("tree-count-greater", "Порог в рекурсии",
            "O(n) времени · O(h) памяти",
            "Порог target передаётся вниз как параметр. В BST можно было бы отсекать ветки, но для "
                + "обычного дерева нужен полный обход.",
            "Обработайте null как 0.",
            "Сравните root.val с target и получите 0 или 1.",
            "Сложите вклад с результатами левого и правого поддеревьев.");

        TaskGuides.add("tree-count-value", "Поиск с подсчётом",
            "O(n) времени · O(h) памяти",
            "В отличие от contains, здесь нельзя останавливаться на первом совпадении: нужно "
                + "просмотреть всё дерево и посчитать все вхождения.",
            "Обработайте null как 0.",
            "Добавьте 1, если root.val == target.",
            "Прибавьте результаты обоих детей.");

        TaskGuides.add("tree-has-even", "Поиск с коротким замыканием",
            "O(n) времени · O(h) памяти",
            "Вопрос «есть ли узел с условием» решается через ||. Как только условие выполнено, "
                + "остальные ветки можно не обходить.",
            "Обработайте null как false.",
            "Проверьте root.val % 2 == 0.",
            "Верните условие || hasEven(left) || hasEven(right).");

        TaskGuides.add("tree-has-odd", "Поиск с коротким замыканием",
            "O(n) времени · O(h) памяти",
            "Структура идентична hasEven, но проверяется нечётность. Короткое замыкание особенно "
                + "полезно, когда подходящий узел найден у корня.",
            "Обработайте null как false.",
            "Проверьте root.val % 2 != 0.",
            "Верните условие || hasOdd(left) || hasOdd(right).");

        TaskGuides.add("tree-all-even", "Проверка всех узлов",
            "O(n) времени · O(h) памяти",
            "Утверждение «все узлы чётные» — это условие корня && проверки левого && проверки правого. "
                + "Пустое дерево vacuously истинно.",
            "Обработайте null как true.",
            "Проверьте чётность root.val.",
            "Верните условие && allEven(left) && allEven(right).");

        TaskGuides.add("tree-count-full", "Узел с двумя детьми",
            "O(n) времени · O(h) памяти",
            "Полный узел — тот, у которого одновременно left != null и right != null. "
                + "Вклад считается локально и суммируется по всему дереву.",
            "Обработайте null как 0.",
            "Проверьте, что оба ребёнка не null.",
            "Прибавьте 1 при выполнении условия и продолжите рекурсию.");

        TaskGuides.add("tree-count-single-child", "Ровно один ребёнок",
            "O(n) времени · O(h) памяти",
            "Для «ровно один» удобно сравнить булевы значения: (left == null) != (right == null). "
                + "Если одно истинно, а другое нет — ребёнок ровно один.",
            "Обработайте null как 0.",
            "Вычислите single = (left == null) != (right == null).",
            "Сложите вклад single с результатами детей.");

        TaskGuides.add("tree-count-left-children", "Подсчёт непустых ссылок",
            "O(n) времени · O(h) памяти",
            "Задача считает не узлы, а рёбра: каждую непустую левую ссылку. Вклад узла — 1, "
                + "если root.left != null.",
            "Обработайте null как 0.",
            "Посчитайте contribution = left != null ? 1 : 0.",
            "Прибавьте результаты левого и правого поддеревьев.");

        TaskGuides.add("tree-count-right-children", "Подсчёт непустых ссылок",
            "O(n) времени · O(h) памяти",
            "Симметрично левым ссылкам: считаем root.right != null. Не забывайте, что ссылка "
                + "учитывается независимо от того, лист это или внутренний узел.",
            "Обработайте null как 0.",
            "Посчитайте contribution = right != null ? 1 : 0.",
            "Сложите contribution с результатами детей.");

        TaskGuides.add("tree-sum-left-leaves", "Рекурсия с флагом стороны",
            "O(n) времени · O(h) памяти",
            "Чтобы отличить левый лист, передавайте в рекурсию флаг isLeft. При вызове для левого "
                + "ребёнка он true, для правого — false.",
            "Запустите helper(root, false).",
            "В листе верните isLeft ? node.val : 0.",
            "Во внутреннем узле вызовите helper(left, true) и helper(right, false).");

        TaskGuides.add("tree-count-even-leaves", "Лист и чётность вместе",
            "O(n) времени · O(h) памяти",
            "Сначала проверяется, что узел — лист, и только потом чётность. Для внутренних узлов "
                + "просто суммируются результаты детей.",
            "Обработайте null как 0.",
            "Если оба ребёнка null — верните 1 для чётного значения, иначе 0.",
            "Иначе сложите результаты левого и правого поддеревьев.");

        TaskGuides.add("tree-count-odd-leaves", "Лист и чётность вместе",
            "O(n) времени · O(h) памяти",
            "Тот же шаблон, что и для чётных листьев, но условие root.val % 2 != 0. "
                + "Проверка на лист должна идти до проверки значения.",
            "Обработайте null как 0.",
            "Для листа верните 1 при нечётном значении.",
            "Для внутреннего узла сложите результаты детей.");

        TaskGuides.add("tree-preorder", "Pre-order обход",
            "O(n) времени · O(h) памяти",
            "Pre-order посещает узел до детей: корень, левое поддерево, правое. Аккумулятор-список "
                + "передаётся в helper, чтобы не склеивать списки на каждом шаге.",
            "Создайте result и вызовите helper(root, result).",
            "В helper добавьте node.val до рекурсии.",
            "Затем обойдите левого и правого ребёнка.");

        TaskGuides.add("tree-postorder", "Post-order обход",
            "O(n) времени · O(h) памяти",
            "Post-order посещает узел после детей: левое, правое, корень. Это полезно, когда ответ "
                + "для узла зависит от уже обработанных поддеревьев.",
            "Создайте result и вызовите helper(root, result).",
            "Сначала обойдите левого и правого ребёнка.",
            "Только потом добавьте node.val в result.");

        TaskGuides.add("tree-level-flat", "BFS с очередью",
            "O(n) времени · O(n) памяти",
            "Обход по уровням — это очередь: достаём узел, добавляем его значение и кладём детей "
                + "в конец. Без фиксации размера уровня получается плоский список.",
            "Создайте Queue и добавьте root, если он не null.",
            "Пока очередь не пуста — poll узел и добавьте его значение.",
            "Кладите непустых детей в очередь и верните результат.");

        TaskGuides.add("tree-sum-level", "Рекурсия с уменьшающимся уровнем",
            "O(n) времени · O(h) памяти",
            "Для суммы на уровне передавайте level вниз и уменьшайте его на каждом шаге. "
                + "Когда level == 0, узел находится на нужном уровне.",
            "Обработайте null как 0.",
            "Если level == 0 — верните root.val.",
            "Иначе вызовите рекурсию для детей с level - 1.");

        TaskGuides.add("tree-count-level", "Рекурсия с уменьшающимся уровнем",
            "O(n) времени · O(h) памяти",
            "Подсчёт на уровне аналогичен сумме, но вместо значения возвращается 1. "
                + "Уровень уменьшается при переходе к детям.",
            "Обработайте null как 0.",
            "Если level == 0 — верните 1.",
            "Иначе сложите результаты детей с level - 1.");

        TaskGuides.add("tree-depth-of-value", "Поиск с передачей глубины",
            "O(n) времени · O(h) памяти",
            "Глубина — это расстояние от корня. Передавайте её вниз, увеличивая на 1, и возвращайте "
                + "сразу при совпадении значения.",
            "Запустите helper(root, target, 0).",
            "При совпадении node.val == target верните текущую глубину.",
            "Иначе ищите в левом поддереве, затем в правом; если не нашли — верните -1.");

        TaskGuides.add("tree-search-bst", "Итеративный поиск в BST",
            "O(h) времени · O(1) памяти",
            "В BST не нужно обходить всё дерево: меньшее значение всегда слева, большее — справа. "
                + "Поэтому поиск идёт одним путём от корня к листу.",
            "Начните с node = root.",
            "Сравнивайте target с node.val и выбирайте левого или правого ребёнка.",
            "Верните значение при совпадении или -1, если дошли до null.");

        TaskGuides.add("tree-min-bst", "Крайний левый узел",
            "O(h) времени · O(1) памяти",
            "В BST минимальное значение находится в самом левом узле. Достаточно идти по left, "
                + "пока это возможно.",
            "Обработайте null-корень.",
            "Идите node = node.left, пока left != null.",
            "Верните node.val.");

        TaskGuides.add("tree-max-bst", "Крайний правый узел",
            "O(h) времени · O(1) памяти",
            "Максимум BST — самый правый узел. Спускайтесь по right, не проверяя остальные ветки.",
            "Обработайте null-корень.",
            "Идите node = node.right, пока right != null.",
            "Верните node.val.");

        TaskGuides.add("tree-invert-level", "Инверсия и BFS",
            "O(n) времени · O(n) памяти",
            "Инверсия дерева — это обмен left и right в каждом узле. После рекурсивной инверсии "
                + "остаётся вывести результат BFS-обходом.",
            "Рекурсивно поменяйте местами детей в каждом узле.",
            "Запустите очередь от корня.",
            "Соберите значения в порядке уровней и верните список.");

        TaskGuides.add("tree-same-structure", "Синхронная рекурсия двух деревьев",
            "O(n) времени · O(h) памяти",
            "Структура сравнивается параллельным обходом: на каждом шаге проверяются оба узла. "
                + "Случаи «оба null», «один null» и «оба есть» обрабатываются отдельно.",
            "Если оба узла null — структура совпадает.",
            "Если только один null — структура разная.",
            "Иначе рекурсивно сравните левых и правых детей.");

        TaskGuides.add("tree-sum-even-levels", "Сумма с уровнем в параметре",
            "O(n) времени · O(h) памяти",
            "Чётность уровня определяется по счётчику, который начинается с 0 у корня. "
                + "Значение добавляется только на чётных уровнях.",
            "Запустите helper(root, 0).",
            "Добавляйте node.val, если level % 2 == 0.",
            "Для детей вызывайте helper с level + 1.");

        TaskGuides.add("tree-sum-odd-levels", "Сумма с уровнем в параметре",
            "O(n) времени · O(h) памяти",
            "Симметрично чётным уровням: значение учитывается при level % 2 != 0. "
                + "Корень с уровнем 0 в сумму не попадает.",
            "Запустите helper(root, 0).",
            "Добавляйте node.val, если level % 2 != 0.",
            "Суммируйте результаты детей с level + 1.");

        TaskGuides.add("tree-count-greater-root", "Сравнение с корнем",
            "O(n) времени · O(h) памяти",
            "Значение корня нужно сохранить до рекурсии, потому что в поддеревьях корень уже "
                + "недоступен как отдельная переменная. Передавайте rootValue в helper.",
            "Для null-корня верните 0.",
            "Запомните root.val и запустите helper(root, rootValue).",
            "Считайте узлы со значением строго больше rootValue во всём дереве.");

        TaskGuides.practice("tree-sum-values",
            "p-tree-count", "p-tree-count", "p-sum");
        TaskGuides.practice("tree-sum-even",
            "p-tree-count-even", "p-tree-count", "p-sum");
        TaskGuides.practice("tree-sum-odd",
            "p-tree-count", "p-tree-count-even", "p-sum");
        TaskGuides.practice("tree-max-value",
            "p-tree-height", "p-tree-count", "p-max");
        TaskGuides.practice("tree-min-value",
            "p-tree-height", "p-tree-count", "p-max");
        TaskGuides.practice("tree-sum-leaves",
            "p-tree-leaves", "p-tree-count", "p-sum");
        TaskGuides.practice("tree-max-leaf",
            "p-tree-leaves", "p-tree-height", "p-max");
        TaskGuides.practice("tree-min-leaf",
            "p-tree-leaves", "p-tree-height", "p-max");
        TaskGuides.practice("tree-count-positive",
            "p-tree-count", "p-tree-count-even", "p-tree-all-positive");
        TaskGuides.practice("tree-count-negative",
            "p-tree-count", "p-tree-count-even", "p-tree-all-positive");
        TaskGuides.practice("tree-count-greater",
            "p-tree-count", "p-tree-bst-range", "p-tree-all-positive");
        TaskGuides.practice("tree-count-value",
            "p-tree-count", "p-tree-count-even", "p-tree-inorder");
        TaskGuides.practice("tree-has-even",
            "p-tree-all-positive", "p-tree-count-even", "p-tree-height");
        TaskGuides.practice("tree-has-odd",
            "p-tree-all-positive", "p-tree-count", "p-tree-height");
        TaskGuides.practice("tree-all-even",
            "p-tree-all-positive", "p-tree-count-even", "p-tree-all-positive");
        TaskGuides.practice("tree-count-full",
            "p-tree-count", "p-tree-height", "p-tree-count");
        TaskGuides.practice("tree-count-single-child",
            "p-tree-count", "p-tree-height", "p-tree-leaves");
        TaskGuides.practice("tree-count-left-children",
            "p-tree-count", "p-tree-count", "p-tree-height");
        TaskGuides.practice("tree-count-right-children",
            "p-tree-count", "p-tree-count", "p-tree-height");
        TaskGuides.practice("tree-sum-left-leaves",
            "p-tree-leaves", "p-tree-path-sum", "p-sum");
        TaskGuides.practice("tree-count-even-leaves",
            "p-tree-leaves", "p-tree-count-even", "p-tree-count");
        TaskGuides.practice("tree-count-odd-leaves",
            "p-tree-leaves", "p-tree-count", "p-tree-count-even");
        TaskGuides.practice("tree-preorder",
            "p-tree-inorder", "p-tree-count", "p-tree-height");
        TaskGuides.practice("tree-postorder",
            "p-tree-inorder", "p-tree-count", "p-tree-height");
        TaskGuides.practice("tree-level-flat",
            "p-tree-levels", "p-tree-levels", "p-tree-levels");
        TaskGuides.practice("tree-sum-level",
            "p-tree-levels", "p-tree-height", "p-sum");
        TaskGuides.practice("tree-count-level",
            "p-tree-levels", "p-tree-height", "p-tree-count");
        TaskGuides.practice("tree-depth-of-value",
            "p-tree-height", "p-tree-path-sum", "p-tree-height");
        TaskGuides.practice("tree-search-bst",
            "p-tree-bst-range", "p-tree-inorder", "p-binary-search");
        TaskGuides.practice("tree-min-bst",
            "p-tree-inorder", "p-tree-bst-range", "p-tree-bst-range");
        TaskGuides.practice("tree-max-bst",
            "p-tree-inorder", "p-tree-bst-range", "p-tree-bst-range");
        TaskGuides.practice("tree-invert-level",
            "p-tree-levels", "p-tree-count", "p-tree-levels");
        TaskGuides.practice("tree-same-structure",
            "p-tree-all-positive", "p-tree-all-positive", "p-tree-all-positive");
        TaskGuides.practice("tree-sum-even-levels",
            "p-tree-levels", "p-tree-height", "p-sum");
        TaskGuides.practice("tree-sum-odd-levels",
            "p-tree-levels", "p-tree-height", "p-sum");
        TaskGuides.practice("tree-count-greater-root",
            "p-tree-count", "p-tree-bst-range", "p-tree-all-positive");
    }
}
