package io.codearena.web;

/** Гайды к задачам про коллекции, мапы, Optional и утилиты. */
final class UsefulObjectCollectionGuides {

    private UsefulObjectCollectionGuides() {
    }

    static void register() {
        TaskGuides.addDetailed("obj-comparator-chain",
            "Нужно отсортировать пользователей по двум полям с разными направлениями. Подумайте, как "
                + "собрать Comparator из двух сравнений и не изменить исходный список.",
            "Comparator: comparingInt + reversed + thenComparing",
            "O(n log n) времени · O(n) памяти на копию",
            "Comparator.comparingInt извлекает числовой ключ, reversed разворачивает порядок, а "
                + "thenComparing добавляет второе условие при равенстве первого. Сортировка копии через "
                + "new ArrayList<>(users) не меняет входной список. Цепочка компараторов читается лучше, "
                + "чем ручной compare с if-ами.",
            "Можно отсортировать через Comparator.comparing(User::getAge, Comparator.reverseOrder()) "
                + "или написать compare вручную — результат тот же, но цепочка явнее показывает порядок "
                + "критериев.",
            "Отсортируйте копию списка по возрасту по убыванию и верните имена.",
            "Добавьте thenComparing по имени и верните итоговый список имён.");

        TaskGuides.addDetailed("obj-linkedhashmap-lru",
            "Кэш должен запоминать порядок обращений и вытеснять самый старый элемент. Подумайте, "
                + "какой режим LinkedHashMap и какой переопределённый метод это дают.",
            "LinkedHashMap: accessOrder и removeEldestEntry",
            "O(1) на операцию в среднем · O(capacity) памяти",
            "Конструктор LinkedHashMap(initialCapacity, loadFactor, accessOrder=true) поддерживает "
                + "порядок по последнему обращению: get перемещает ключ в конец. removeEldestEntry "
                + "вызывается при вставке и возвращает true, когда размер превысил capacity. Так получают "
                + "простой LRU-кэш без сторонних библиотек.",
            "Можно реализовать LRU на LinkedList и HashMap вручную — больше кода и легче ошибиться "
                + "с перемещением ключа при get.",
            "Создайте LinkedHashMap с accessOrder=true и вытеснением, обработайте только put и верните ключи.",
            "Обработайте также команды get и верните итоговые ключи через запятую.");

        TaskGuides.addDetailed("obj-treemap-navigable",
            "Нужно найти ближайшие цены снизу и сверху от target. Подумайте, какие навигационные методы "
                + "TreeMap возвращают такие ключи и что будет при отсутствии подходящей цены.",
            "TreeMap: floorKey, ceilingKey, firstKey, lastKey",
            "O(n log n) на построение · O(log n) на поиск",
            "TreeMap хранит ключи отсортированными в красно-чёрном дереве. floorKey возвращает "
                + "наибольший ключ <= target, ceilingKey — наименьший >= target, а если подходящего нет, "
                + "возвращается null. firstKey и lastKey дают края диапазона. Это основа для поиска "
                + "диапазонов и ближайших значений.",
            "Можно отсортировать массив и искать бинпоиском — быстрее по памяти, но TreeMap удобнее, "
                + "если данные добавляются и запросов много.",
            "Заполните TreeMap ценами и верните first и last.",
            "Добавьте floor и ceiling для target.");

        TaskGuides.addDetailed("obj-enummap-count",
            "Ключи — значения enum DayOfWeek. Подумайте, какая мапа хранит их компактно и гарантирует "
                + "порядок по объявлению enum.",
            "EnumMap: подсчёт по enum-ключам",
            "O(n) времени · O(7) памяти",
            "EnumMap использует массив по ordinal и работает быстрее HashMap. Итерация идёт в порядке "
                + "объявления enum независимо от порядка входных данных. merge(key, 1, Integer::sum) "
                + "увеличивает счётчик или создаёт его со значением 1.",
            "Можно использовать HashMap<DayOfWeek, Integer> и потом сортировать ключи — работает, "
                + "но EnumMap и быстрее, и сразу даёт нужный порядок.",
            "Посчитайте дни в EnumMap и верните counts.toString().",
            "Отформатируйте пары ДЕНЬ=количество через запятую с пробелом.");

        TaskGuides.addDetailed("obj-enumset-permissions",
            "Права — это небольшой фиксированный набор значений. Подумайте, какая коллекция компактно "
                + "хранит подмножество enum и поддерживает объединение и проверку всех элементов.",
            "EnumSet: объединение множеств прав",
            "O(число прав) времени · O(1) памяти",
            "EnumSet хранит битовую маску по enum-константам, итерация идёт в порядке объявления. "
                + "EnumSet.noneOf создаёт пустое множество, addAll объединяет, contains проверяет элемент, "
                + "containsAll — целое подмножество, allOf — полный набор. Это идеальный тип для флагов "
                + "и разрешений.",
            "Можно использовать HashSet<Permission> — но он тяжелее, не гарантирует порядок enum и "
                + "не даёт allOf/noneOf.",
            "Разберите обе строки в EnumSet и верните set.toString().",
            "Верните строку merged, hasAdmin и all.");

        TaskGuides.addDetailed("obj-optional-chain",
            "Город может быть null или строкой из пробелов. Подумайте, как построить цепочку "
                + "преобразований Optional и подставить значение по умолчанию.",
            "Optional: ofNullable, map, filter, orElse",
            "O(длина строки) времени · O(1) памяти",
            "Optional.ofNullable принимает null и превращает его в пустой Optional. map применяет "
                + "функцию только к непустому значению, filter отбрасывает неподходящие значения, "
                + "orElse возвращает запасное. Цепочка читается сверху вниз и не требует явных if (city != null).",
            "Можно написать if (city == null || city.isBlank()) return \"UNKNOWN\"; и вернуть "
                + "city.trim().toUpperCase() — короче для одной проверки, но Optional лучше "
                + "комбинируется с возвращаемыми Optional из репозиториев.",
            "Оберните city в Optional, обрежьте пробелы и верните значение или UNKNOWN без верхнего регистра.",
            "Добавьте перевод в верхний регистр через map(String::toUpperCase).");

        TaskGuides.addDetailed("obj-immutable-copy",
            "Нужно получить неизменяемые копии списка, множества и мапы. Подумайте, какие фабричные "
                + "методы возвращают копии и что происходит при попытке изменить такую коллекцию.",
            "Неизменяемые коллекции: List.copyOf, Set.copyOf, Map.copyOf",
            "O(n) времени · O(n) памяти",
            "List.copyOf, Set.copyOf и Map.copyOf создают неизменяемые снимки переданных коллекций. "
                + "Они не принимают null-элементы и бросают UnsupportedOperationException на add/put/remove. "
                + "Так защищают данные от случайного изменения после возврата из сервиса или сохранения "
                + "в поле конфигурации.",
            "Можно обернуть коллекцию через Collections.unmodifiableList — это представление над исходной "
                + "коллекцией: изменения оригинала будут видны, а copyOf создаёт именно копию.",
            "Создайте List.copyOf и Set.copyOf и верните список и размер множества.",
            "Добавьте Map.copyOf и проверку неизменяемости через try/catch UnsupportedOperationException.");

        TaskGuides.addDetailed("obj-collections-utils",
            "Часто нужны сортировка копии, поиск индекса, подсчёт частоты и разворот. Подумайте, какие "
                + "методы класса Collections делают это без ручных циклов.",
            "Collections: sort, binarySearch, frequency, reverse",
            "O(n log n) времени · O(n) памяти на копию",
            "Collections.sort сортирует список на месте, поэтому работаем с копией. binarySearch ищет "
                + "элемент в отсортированном списке за O(log n) и возвращает отрицательный индекс вставки, "
                + "если элемента нет. frequency считает повторы за один проход, reverse разворачивает "
                + "список. Все они — готовые операции для типовых задач над List.",
            "Можно использовать stream().filter().count() и stream().sorted() — читается иначе, но "
                + "часто создаёт больше промежуточных объектов; Collections компактнее для in-place операций.",
            "Отсортируйте копию списка и верните sorted и index через binarySearch.",
            "Добавьте frequency и reversed через Collections.reverse.");

        TaskGuides.addDetailed("obj-arrays-utils",
            "Массив нужно отсортировать, не меняя исходный, сравнить с другим и получить срез без первого "
                + "элемента. Подумайте, какие статические методы Arrays это делают.",
            "Arrays: copyOf, sort, toString, equals, copyOfRange",
            "O(n log n) времени · O(n) памяти на копии",
            "Arrays.copyOf создаёт независимую копию, sort сортирует её на месте, toString печатает "
                + "элементы в квадратных скобках. equals сравнивает длину и элементы по порядку, "
                + "copyOfRange берёт полуинтервал [from, to). Для пустого массива важно не выйти за границы "
                + "— Math.min(1, numbers.length) защищает срез.",
            "Можно использовать Arrays.stream и Collectors.joining — выразительнее для преобразований, "
                + "но для простых отчётов методы Arrays короче и не требуют стримов.",
            "Отсортируйте копию массива и верните sorted строкой.",
            "Добавьте equal через Arrays.equals и tail через Arrays.copyOfRange.");

        TaskGuides.addDetailed("obj-objects-utils",
            "Нужно безопасно сравнить две строки, подставить значение по умолчанию для null и выбрать "
                + "запасное значение. Подумайте, какие методы Objects избавляют от NPE.",
            "Objects: equals, toString, requireNonNullElse",
            "O(1) времени · O(1) памяти",
            "Objects.equals корректно обрабатывает null с обеих сторон. Objects.toString(obj, default) "
                + "возвращает строку или запасное значение. Objects.requireNonNullElse выбирает объект "
                + "или альтернативу, если первый null. Эти методы делают код null-safe без ручных проверок.",
            "Можно использовать тернарные операторы и String.valueOf — но легко забыть null-проверку; "
                + "Objects читается явнее и стандартизирован.",
            "Верните equal и first через Objects.equals и Objects.toString.",
            "Добавьте second через Objects.requireNonNullElse.");
    }
}
