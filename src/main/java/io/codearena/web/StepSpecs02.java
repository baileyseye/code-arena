package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs02 {

    private StepSpecs02() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-count-words", List.of(
            new StepSpec("Проверить null и вернуть 0", "Если s == null, верните 0. Для остальных входов на этом шаге возвращайте заглушку 0.", """
                public static int countWords(String s) {
                    if (s == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Обрезать пробелы по краям", "Уберите пробелы по краям строки через String trimmed = s.trim(). Для остальных входов пока возвращайте заглушку 0.", """
                public static int countWords(String s) {
                    if (s == null) {
                        return 0;
                    }
                    String trimmed = s.trim();
                    return 0;
                }
                """),
            new StepSpec("Обработать пустую строку", "Если после trim строка пустая (trimmed.isEmpty()), верните 0. Для непустых строк пока возвращайте заглушку 0.", """
                public static int countWords(String s) {
                    if (s == null) {
                        return 0;
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Разбить строку по пробельным", "Разбейте обрезанную строку на слова по одному или нескольким пробельным символам в массив words. Пока возвращайте заглушку 0 — длину массива отдадим на следующем шаге.", """
                public static int countWords(String s) {
                    if (s == null) {
                        return 0;
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return 0;
                    }
                    String[] words = trimmed.split("\\\\s+");
                    return 0;
                }
                """),
            new StepSpec("Вернуть количество слов", "Верните words.length: после trim пустых слов в массиве не будет, поэтому длина массива равна количеству слов.", """
                public static int countWords(String s) {
                    if (s == null) {
                        return 0;
                    }
                    String trimmed = s.trim();
                    if (trimmed.isEmpty()) {
                        return 0;
                    }
                    String[] words = trimmed.split("\\\\s+");
                    return words.length;
                }
                """)
        ));

        specs.put("algo-evenodd", List.of(
            new StepSpec("Обработать null и пустой массив", "Если array == null или array.length == 0, верните new int[0]. Для непустого массива пока возвращайте пустой массив-заглушку.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Создать result и указатель pos", "Создайте int[] result = new int[array.length] и указатель записи int pos = 0. Пока верните result, заполненный нулями.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[array.length];
                    int pos = 0;
                    return result;
                }
                """),
            new StepSpec("Запустить первый проход по массиву", "Запустите первый проход for (int value : array) по всем элементам. Проверку нечётности и запись добавим на следующем шаге, пока верните result с нулями.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[array.length];
                    int pos = 0;
                    for (int value : array) {
                        // проверку нечётности добавит следующий шаг
                    }
                    return result;
                }
                """),
            new StepSpec("Записать нечётные в начало", "Внутри первого прохода при value % 2 != 0 записывайте число через result[pos++] = value. Пока верните новый массив нулей той же длины как заглушку — готовый result отдадим на последнем шаге.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[array.length];
                    int pos = 0;
                    for (int value : array) {
                        if (value % 2 != 0) {
                            result[pos++] = value;
                        }
                    }
                    return new int[array.length];
                }
                """),
            new StepSpec("Запустить второй проход по массиву", "Запустите второй проход for (int value : array): pos уже указывает на первый свободный индекс после нечётных. Чётные пока не записывайте, верните массив нулей как заглушку.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[array.length];
                    int pos = 0;
                    for (int value : array) {
                        if (value % 2 != 0) {
                            result[pos++] = value;
                        }
                    }
                    for (int value : array) {
                        // запись чётных добавит следующий шаг
                    }
                    return new int[array.length];
                }
                """),
            new StepSpec("Дописать чётные после нечётных", "Во втором проходе при value % 2 == 0 записывайте чётное через result[pos++] = value. Пример из гайда [1, 2, 3, 4, 5, 6] → [1, 3, 5, 2, 4, 6] относится к итоговому result, который вернётся на последнем шаге. Пока метод возвращает новый массив нулей той же длины как заглушку.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[array.length];
                    int pos = 0;
                    for (int value : array) {
                        if (value % 2 != 0) {
                            result[pos++] = value;
                        }
                    }
                    for (int value : array) {
                        if (value % 2 == 0) {
                            result[pos++] = value;
                        }
                    }
                    return new int[array.length];
                }
                """),
            new StepSpec("Вернуть готовый массив", "Верните result: все позиции заполнены, нечётные идут первыми, чётные — следом, а относительный порядок внутри групп сохранён.", """
                public static int[] reorderEvenOdd(int[] array) {
                    if (array == null || array.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[array.length];
                    int pos = 0;
                    for (int value : array) {
                        if (value % 2 != 0) {
                            result[pos++] = value;
                        }
                    }
                    for (int value : array) {
                        if (value % 2 == 0) {
                            result[pos++] = value;
                        }
                    }
                    return result;
                }
                """)
        ));

        specs.put("algo-min-index", List.of(
            new StepSpec("Вернуть -1 для пустого входа", "Если nums == null или nums.length == 0, верните -1. Для непустого массива пока возвращайте заглушку -1.", """
                public static int indexOfMin(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    return -1;
                }
                """),
            new StepSpec("Запомнить индекс первого элемента", "Возьмите индекс первого элемента за лучший: int best = 0. Пока возвращайте заглушку -1, не отдавая best.", """
                public static int indexOfMin(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int best = 0;
                    return -1;
                }
                """),
            new StepSpec("Пройти по остальным индексам", "Запустите цикл for (int i = 1; i < nums.length; i++) по остальным элементам. Сравнение добавим на следующем шаге, пока верните заглушку -1.", """
                public static int indexOfMin(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int best = 0;
                    for (int i = 1; i < nums.length; i++) {
                        // сравнение добавит следующий шаг
                    }
                    return -1;
                }
                """),
            new StepSpec("Обновлять best при меньшем значении", "В цикле сравнивайте строго: если nums[i] < nums[best], обновляйте best = i, чтобы при равенстве осталось первое вхождение. Пока верните заглушку -1 — возврат best будет на последнем шаге.", """
                public static int indexOfMin(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int best = 0;
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < nums[best]) {
                            best = i;
                        }
                    }
                    return -1;
                }
                """),
            new StepSpec("Вернуть индекс минимума", "После цикла верните best — индекс минимального элемента; при нескольких минимумах это самый первый из них.", """
                public static int indexOfMin(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return -1;
                    }
                    int best = 0;
                    for (int i = 1; i < nums.length; i++) {
                        if (nums[i] < nums[best]) {
                            best = i;
                        }
                    }
                    return best;
                }
                """)
        ));

        specs.put("algo-sorted-squares", List.of(
            new StepSpec("Вернуть пустой массив для пустого входа", "Если nums == null или nums.length == 0, верните new int[0]. Для непустого массива пока возвращайте пустой массив-заглушку.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    return new int[0];
                }
                """),
            new StepSpec("Создать массив результата", "Создайте int[] result = new int[nums.length] — длина ответа равна длине входа. Пока верните result, заполненный нулями.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    return result;
                }
                """),
            new StepSpec("Завести left, right и pos", "Заведите int left = 0, int right = nums.length - 1 и int pos = nums.length - 1 — два края и позицию записи с конца. Пока верните result с нулями.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int left = 0;
                    int right = nums.length - 1;
                    int pos = nums.length - 1;
                    return result;
                }
                """),
            new StepSpec("Считать квадраты краёв за одну итерацию", "В цикле while (left <= right) считайте квадраты краёв в long: (long) nums[left] * nums[left] и (long) nums[right] * nums[right]. Тело цикла пока выполняется один раз и завершается break, указатели не двигаются. Верните result с нулями.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int left = 0;
                    int right = nums.length - 1;
                    int pos = nums.length - 1;
                    while (left <= right) {
                        long leftSquare = (long) nums[left] * nums[left];
                        long rightSquare = (long) nums[right] * nums[right];
                        break;
                    }
                    return result;
                }
                """),
            new StepSpec("Записывать левый квадрат при перевесе", "Если квадрат левого края больше, записывайте result[pos--] = (int) leftSquare и сдвигайте left++. Иначе выходите из цикла через break, не двигая right. Пока верните новый массив нулей той же длины как заглушку.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int left = 0;
                    int right = nums.length - 1;
                    int pos = nums.length - 1;
                    while (left <= right) {
                        long leftSquare = (long) nums[left] * nums[left];
                        long rightSquare = (long) nums[right] * nums[right];
                        if (leftSquare > rightSquare) {
                            result[pos--] = (int) leftSquare;
                            left++;
                        } else {
                            break;
                        }
                    }
                    return new int[nums.length];
                }
                """),
            new StepSpec("Записывать правый квадрат в ветке иначе", "Иначе записывайте result[pos--] = (int) rightSquare и сдвигайте right--. Пока верните новый массив нулей той же длины как заглушку — возврат result будет на последнем шаге.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int left = 0;
                    int right = nums.length - 1;
                    int pos = nums.length - 1;
                    while (left <= right) {
                        long leftSquare = (long) nums[left] * nums[left];
                        long rightSquare = (long) nums[right] * nums[right];
                        if (leftSquare > rightSquare) {
                            result[pos--] = (int) leftSquare;
                            left++;
                        } else {
                            result[pos--] = (int) rightSquare;
                            right--;
                        }
                    }
                    return new int[nums.length];
                }
                """),
            new StepSpec("Вернуть массив квадратов", "Когда left > right, верните result — он заполнен квадратами по возрастанию.", """
                public static int[] sortedSquares(int[] nums) {
                    if (nums == null || nums.length == 0) {
                        return new int[0];
                    }
                    int[] result = new int[nums.length];
                    int left = 0;
                    int right = nums.length - 1;
                    int pos = nums.length - 1;
                    while (left <= right) {
                        long leftSquare = (long) nums[left] * nums[left];
                        long rightSquare = (long) nums[right] * nums[right];
                        if (leftSquare > rightSquare) {
                            result[pos--] = (int) leftSquare;
                            left++;
                        } else {
                            result[pos--] = (int) rightSquare;
                            right--;
                        }
                    }
                    return result;
                }
                """)
        ));

        specs.put("lc-threesum", List.of(
            new StepSpec("Создать result и обработать короткий вход", "Создайте List<List<Integer>> result = new ArrayList<>(); если nums == null или nums.length < 3, верните result. Для остальных входов пока возвращайте пустой result.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    return result;
                }
                """),
            new StepSpec("Отсортировать массив", "Отсортируйте массив через Arrays.sort(nums), чтобы дальше работать двумя указателями. Пока возвращайте пустой result.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    return result;
                }
                """),
            new StepSpec("Пропускать дубликаты первого элемента", "Запустите внешний цикл for (int i = 0; i < nums.length - 2; i++) и при i > 0 && nums[i] == nums[i - 1] делайте continue. Пока возвращайте пустой result — поиск троек начнём позже.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Завести указатели left и right", "Для текущего i поставьте int left = i + 1 и int right = nums.length - 1. Пока возвращайте пустой result, не запуская проверку пар.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                    }
                    return result;
                }
                """),
            new StepSpec("Считать сумму тройки в while", "В цикле while (left < right) считайте int sum = nums[i] + nums[left] + nums[right]. Тело while пока выполняется один раз и завершается break, указатели не двигаются. Верните пустой result.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[i] + nums[left] + nums[right];
                            break;
                        }
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять тройку при sum == 0", "Если sum == 0, добавляйте List.of(nums[i], nums[left], nums[right]) в result. После первой проверки пары для каждого i выходите из while через break, не двигая указатели. Метод на этом шаге возвращает пустой список-заглушку List.of().", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[i] + nums[left] + nums[right];
                            if (sum == 0) {
                                result.add(List.of(nums[i], nums[left], nums[right]));
                            }
                            break;
                        }
                    }
                    return List.of();
                }
                """),
            new StepSpec("Пропустить дубликаты и сдвинуть указатели", "При sum == 0 пропускайте дубликаты слева и справа циклами while, затем делайте left++ и right--. Если sum != 0, указатели не двигайте и выходите из while через break. Метод на этом шаге возвращает пустой список-заглушку List.of().", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[i] + nums[left] + nums[right];
                            if (sum == 0) {
                                result.add(List.of(nums[i], nums[left], nums[right]));
                                while (left < right && nums[left] == nums[left + 1]) {
                                    left++;
                                }
                                while (left < right && nums[right] == nums[right - 1]) {
                                    right--;
                                }
                                left++;
                                right--;
                            } else {
                                break;
                            }
                        }
                    }
                    return List.of();
                }
                """),
            new StepSpec("Двигать указатели при sum != 0", "Если sum < 0, сдвигайте left++, иначе right--; при sum == 0 по-прежнему пропускайте дубликаты и сдвигайте оба указателя. Пока верните пустой список-заглушку List.of(), не отдавая result.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[i] + nums[left] + nums[right];
                            if (sum == 0) {
                                result.add(List.of(nums[i], nums[left], nums[right]));
                                while (left < right && nums[left] == nums[left + 1]) {
                                    left++;
                                }
                                while (left < right && nums[right] == nums[right - 1]) {
                                    right--;
                                }
                                left++;
                                right--;
                            } else if (sum < 0) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                    }
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать список троек", "После циклов отсортируйте result по трём элементам через result.sort(...) с Integer.compare — это гарантирует лексикографический порядок троек. Готовый список пока не возвращайте, верните пустой список-заглушку List.of().", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[i] + nums[left] + nums[right];
                            if (sum == 0) {
                                result.add(List.of(nums[i], nums[left], nums[right]));
                                while (left < right && nums[left] == nums[left + 1]) {
                                    left++;
                                }
                                while (left < right && nums[right] == nums[right - 1]) {
                                    right--;
                                }
                                left++;
                                right--;
                            } else if (sum < 0) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                    }
                    result.sort((a, b) -> {
                        for (int i = 0; i < 3; i++) {
                            int cmp = Integer.compare(a.get(i), b.get(i));
                            if (cmp != 0) {
                                return cmp;
                            }
                        }
                        return 0;
                    });
                    return List.of();
                }
                """),
            new StepSpec("Вернуть список уникальных троек", "Верните result — все уникальные тройки, дающие в сумме 0, уже найдены и отсортированы лексикографически.", """
                public static List<List<Integer>> threeSum(int[] nums) {
                    List<List<Integer>> result = new ArrayList<>();
                    if (nums == null || nums.length < 3) {
                        return result;
                    }
                    Arrays.sort(nums);
                    for (int i = 0; i < nums.length - 2; i++) {
                        if (i > 0 && nums[i] == nums[i - 1]) {
                            continue;
                        }
                        int left = i + 1;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[i] + nums[left] + nums[right];
                            if (sum == 0) {
                                result.add(List.of(nums[i], nums[left], nums[right]));
                                while (left < right && nums[left] == nums[left + 1]) {
                                    left++;
                                }
                                while (left < right && nums[right] == nums[right - 1]) {
                                    right--;
                                }
                                left++;
                                right--;
                            } else if (sum < 0) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                    }
                    result.sort((a, b) -> {
                        for (int i = 0; i < 3; i++) {
                            int cmp = Integer.compare(a.get(i), b.get(i));
                            if (cmp != 0) {
                                return cmp;
                            }
                        }
                        return 0;
                    });
                    return result;
                }
                """)
        ));

        specs.put("os-order-sum-by-status", List.of(
            new StepSpec("Открыть поток и groupingBy", "Откройте orders.stream() и вызовите .collect(Collectors.groupingBy(...)) с временным классификатором. Готовую карту пока не возвращайте — верните пустой Map.of().", """
                public static Map<String, Integer> sumByStatus(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(order -> ""));
                    return Map.of();
                }
                """),
            new StepSpec("Задать ключ по статусу", "Передайте в groupingBy классификатор order -> order.status, чтобы ключом группы был статус заказа. Пока верните пустой Map.of().", """
                public static Map<String, Integer> sumByStatus(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(order -> order.status));
                    return Map.of();
                }
                """),
            new StepSpec("Использовать TreeMap как фабрику", "Добавьте фабрику TreeMap::new, чтобы статусы шли по алфавиту; downstream пока Collectors.toList(). Готовую карту пока не возвращайте — верните пустой Map.of().", """
                public static Map<String, Integer> sumByStatus(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.status,
                            TreeMap::new,
                            Collectors.toList()));
                    return Map.of();
                }
                """),
            new StepSpec("Суммировать amount в группах", "Замените downstream на Collectors.summingInt(order -> order.amount), чтобы суммировать стоимость заказов внутри каждой группы. Результат пока не возвращайте — верните пустой Map.of().", """
                public static Map<String, Integer> sumByStatus(List<Order> orders) {
                    orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.status,
                            TreeMap::new,
                            Collectors.summingInt(order -> order.amount)));
                    return Map.of();
                }
                """),
            new StepSpec("Вернуть карту сумм по статусам", "Верните результат collect с группировкой по статусу, фабрикой TreeMap::new и суммированием amount; пустой список заказов даст пустую карту.", """
                public static Map<String, Integer> sumByStatus(List<Order> orders) {
                    return orders.stream()
                        .collect(Collectors.groupingBy(
                            order -> order.status,
                            TreeMap::new,
                            Collectors.summingInt(order -> order.amount)));
                }
                """)
        ));

        specs.put("os-student-honors", List.of(
            new StepSpec("Отфильтровать студентов с оценкой 90+", "Откройте students.stream() и оставьте студентов через .filter(student -> student.grade >= 90) — граница включительная. Пока возвращайте пустой список List.of().", """
                public static List<String> honors(List<Student> students) {
                    students.stream()
                        .filter(student -> student.grade >= 90);
                    return List.of();
                }
                """),
            new StepSpec("Извлечь имена студентов", "Добавьте .map(student -> student.name), чтобы извлечь имена отобранных студентов. Пока возвращайте пустой список List.of().", """
                public static List<String> honors(List<Student> students) {
                    students.stream()
                        .filter(student -> student.grade >= 90)
                        .map(student -> student.name);
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать имена по алфавиту", "Добавьте .sorted(), чтобы отсортировать уже имена по алфавиту. Пока возвращайте пустой список List.of().", """
                public static List<String> honors(List<Student> students) {
                    students.stream()
                        .filter(student -> student.grade >= 90)
                        .map(student -> student.name)
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть имена отличников", "Соберите поток через .toList() и верните имена студентов с оценкой 90 и выше по алфавиту; пустой список или отсутствие отличников дадут пустой список.", """
                public static List<String> honors(List<Student> students) {
                    return students.stream()
                        .filter(student -> student.grade >= 90)
                        .map(student -> student.name)
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("os-user-all-active", List.of(
            new StepSpec("Открыть поток пользователей", "Откройте поток users.stream(). На этом шаге верните заглушку false, не проверяя пользователей.", """
                public static boolean allActive(List<User> users) {
                    users.stream();
                    return false;
                }
                """),
            new StepSpec("Проверить активность через allMatch", "Вызовите у потока .allMatch(user -> user.active) — проверка остановится на первом неактивном. Пока верните заглушку false, не отдавая результат проверки.", """
                public static boolean allActive(List<User> users) {
                    boolean result = users.stream().allMatch(user -> user.active);
                    return false;
                }
                """),
            new StepSpec("Вернуть результат allMatch", "Верните результат allMatch: пустой список даст true, а любой неактивный пользователь — false.", """
                public static boolean allActive(List<User> users) {
                    return users.stream().allMatch(user -> user.active);
                }
                """)
        ));

        specs.put("stream-drop-first", List.of(
            new StepSpec("Вернуть пустой список для null", "Если numbers == null, верните List.of(). Для непустого списка пока возвращайте пустой список-заглушку.", """
                public static List<Integer> dropFirst(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток чисел", "Откройте поток numbers.stream(). Пока возвращайте пустой список List.of().", """
                public static List<Integer> dropFirst(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream();
                    return List.of();
                }
                """),
            new StepSpec("Пропустить первый через skip", "Вызовите у потока .skip(1), чтобы пропустить первый элемент и оставить остальные в прежнем порядке. Пока возвращайте пустой список List.of().", """
                public static List<Integer> dropFirst(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    numbers.stream()
                        .skip(1);
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть оставшиеся элементы", "Соберите поток через .toList() и верните элементы без первого; для пустого списка и списка из одного элемента результат пустой.", """
                public static List<Integer> dropFirst(List<Integer> numbers) {
                    if (numbers == null) {
                        return List.of();
                    }
                    return numbers.stream()
                        .skip(1)
                        .toList();
                }
                """)
        ));

        specs.put("stream-longest-words", List.of(
            new StepSpec("Обработать null и пустой список", "Если words == null или words.isEmpty(), верните List.of(). Для непустого списка пока возвращайте пустой список-заглушку.", """
                public static List<String> longestWords(List<String> words) {
                    if (words == null || words.isEmpty()) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Найти максимальную длину слова", "Найдите максимальную длину слова: int max = words.stream().mapToInt(String::length).max().orElse(0). Пока возвращайте пустой список List.of().", """
                public static List<String> longestWords(List<String> words) {
                    if (words == null || words.isEmpty()) {
                        return List.of();
                    }
                    int max = words.stream().mapToInt(String::length).max().orElse(0);
                    return List.of();
                }
                """),
            new StepSpec("Оставить слова длины max", "Отфильтруйте слова длины max через .filter(w -> w.length() == max). Пока возвращайте пустой список List.of().", """
                public static List<String> longestWords(List<String> words) {
                    if (words == null || words.isEmpty()) {
                        return List.of();
                    }
                    int max = words.stream().mapToInt(String::length).max().orElse(0);
                    words.stream()
                        .filter(w -> w.length() == max);
                    return List.of();
                }
                """),
            new StepSpec("Убрать повторяющиеся слова", "Добавьте .distinct(), чтобы убрать повторы среди слов максимальной длины. Пока возвращайте пустой список List.of().", """
                public static List<String> longestWords(List<String> words) {
                    if (words == null || words.isEmpty()) {
                        return List.of();
                    }
                    int max = words.stream().mapToInt(String::length).max().orElse(0);
                    words.stream()
                        .filter(w -> w.length() == max)
                        .distinct();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать слова по алфавиту", "Добавьте .sorted(), чтобы отсортировать оставшиеся слова по алфавиту. Пока возвращайте пустой список List.of().", """
                public static List<String> longestWords(List<String> words) {
                    if (words == null || words.isEmpty()) {
                        return List.of();
                    }
                    int max = words.stream().mapToInt(String::length).max().orElse(0);
                    words.stream()
                        .filter(w -> w.length() == max)
                        .distinct()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть слова максимальной длины", "Соберите поток через .toList() и верните все слова максимальной длины без повторов, по алфавиту; пустой список даст пустой результат.", """
                public static List<String> longestWords(List<String> words) {
                    if (words == null || words.isEmpty()) {
                        return List.of();
                    }
                    int max = words.stream().mapToInt(String::length).max().orElse(0);
                    return words.stream()
                        .filter(w -> w.length() == max)
                        .distinct()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("stream-sort-names", List.of(
            new StepSpec("Вернуть пустой список для null", "Если names == null, верните List.of(). Для непустого списка пока возвращайте пустой список-заглушку.", """
                public static List<String> sortNames(List<String> names) {
                    if (names == null) {
                        return List.of();
                    }
                    return List.of();
                }
                """),
            new StepSpec("Открыть поток имён", "Откройте поток names.stream(). Пока возвращайте пустой список List.of().", """
                public static List<String> sortNames(List<String> names) {
                    if (names == null) {
                        return List.of();
                    }
                    names.stream();
                    return List.of();
                }
                """),
            new StepSpec("Отсортировать поток через sorted", "Вызовите .sorted() без компаратора — строки упорядочатся по естественному лексикографическому порядку Java, исходный список не изменится. Пока возвращайте пустой список List.of().", """
                public static List<String> sortNames(List<String> names) {
                    if (names == null) {
                        return List.of();
                    }
                    names.stream()
                        .sorted();
                    return List.of();
                }
                """),
            new StepSpec("Собрать и вернуть отсортированные имена", "Соберите поток через .toList() и верните имена по алфавиту; пустой список даст пустой результат.", """
                public static List<String> sortNames(List<String> names) {
                    if (names == null) {
                        return List.of();
                    }
                    return names.stream()
                        .sorted()
                        .toList();
                }
                """)
        ));

        specs.put("tree-count-value", List.of(
            new StepSpec("Вернуть 0 для пустого узла", "Если root == null, верните 0 — пустое поддерево вхождений не даёт. Для непустого узла пока возвращайте заглушку 0.", """
                public static int countValue(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Посчитать вклад текущего узла", "Определите вклад текущего узла: int contribution = root.val == target ? 1 : 0, без раннего выхода. Пока верните заглушку 0, не используя contribution.", """
                public static int countValue(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val == target ? 1 : 0;
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно обойти поддеревья", "Рекурсивно посчитайте вхождения в левом и правом поддеревьях: int left = countValue(root.left, target) и int right = countValue(root.right, target). Пока верните заглушку 0 — сложение будет на последнем шаге.", """
                public static int countValue(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val == target ? 1 : 0;
                    int left = countValue(root.left, target);
                    int right = countValue(root.right, target);
                    return 0;
                }
                """),
            new StepSpec("Сложить вклады и вернуть результат", "Верните contribution + left + right — так учитываются совпадения и у корня, и во всех узлах поддеревьев.", """
                public static int countValue(TreeNode root, int target) {
                    if (root == null) {
                        return 0;
                    }
                    int contribution = root.val == target ? 1 : 0;
                    int left = countValue(root.left, target);
                    int right = countValue(root.right, target);
                    return contribution + left + right;
                }
                """)
        ));

        specs.put("tree-level-flat", List.of(
            new StepSpec("Создать result и обработать null", "Создайте List<Integer> result = new ArrayList<>(); если root == null, верните пустой result. Для непустого дерева пока возвращайте result без элементов.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    return result;
                }
                """),
            new StepSpec("Создать очередь и добавить корень", "Создайте Queue<TreeNode> queue = new LinkedList<>() и положите в неё корень через queue.add(root). Пока верните пустой result.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    return result;
                }
                """),
            new StepSpec("Извлекать узлы в цикле", "Пока очередь не пуста (while (!queue.isEmpty())), извлекайте самый старый узел: TreeNode node = queue.poll(). Значения пока не добавляйте, верните пустой result.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        TreeNode node = queue.poll();
                    }
                    return result;
                }
                """),
            new StepSpec("Добавлять значение узла в result", "Внутри цикла добавляйте значение узла: result.add(node.val). Пока верните пустой список List.of() как заглушку — готовый result отдадим на последнем шаге.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        TreeNode node = queue.poll();
                        result.add(node.val);
                    }
                    return List.of();
                }
                """),
            new StepSpec("Добавлять левого ребёнка в очередь", "Если node.left != null, ставьте левого ребёнка в конец очереди через queue.add(node.left). Пока верните пустой список List.of() как заглушку.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        TreeNode node = queue.poll();
                        result.add(node.val);
                        if (node.left != null) {
                            queue.add(node.left);
                        }
                    }
                    return List.of();
                }
                """),
            new StepSpec("Добавлять правого ребёнка в очередь", "Если node.right != null, ставьте правого ребёнка в конец очереди через queue.add(node.right) — так обход пойдёт слева направо. Пока верните пустой список List.of() как заглушку, готовый result отдадим на последнем шаге.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        TreeNode node = queue.poll();
                        result.add(node.val);
                        if (node.left != null) {
                            queue.add(node.left);
                        }
                        if (node.right != null) {
                            queue.add(node.right);
                        }
                    }
                    return List.of();
                }
                """),
            new StepSpec("Вернуть обход по уровням", "Когда очередь опустеет, верните result — значения узлов в порядке BFS, уровень за уровнем, слева направо.", """
                public static List<Integer> levelOrderFlat(TreeNode root) {
                    List<Integer> result = new ArrayList<>();
                    if (root == null) {
                        return result;
                    }
                    Queue<TreeNode> queue = new LinkedList<>();
                    queue.add(root);
                    while (!queue.isEmpty()) {
                        TreeNode node = queue.poll();
                        result.add(node.val);
                        if (node.left != null) {
                            queue.add(node.left);
                        }
                        if (node.right != null) {
                            queue.add(node.right);
                        }
                    }
                    return result;
                }
                """)
        ));

        specs.put("tree-min-leaf", List.of(
            new StepSpec("Вернуть 0 для пустого дерева", "Если root == null, верните 0 — пустое дерево отдельный случай. Для непустого дерева пока возвращайте заглушку 0.", """
                public static int minLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Завести minLeafNode(node, best)", "Добавьте вспомогательный метод minLeafNode(node, best) с двумя параметрами: для null он возвращает переданный best, а публичный minLeaf вызывает его как minLeafNode(root, Integer.MAX_VALUE), чтобы отсутствующая ветка не стала минимумом. Для непустого узла вспомогательный метод пока возвращает заглушку 0.", """
                public static int minLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return minLeafNode(root, Integer.MAX_VALUE);
                }

                private static int minLeafNode(TreeNode node, int best) {
                    if (node == null) {
                        return best;
                    }
                    return 0;
                }
                """),
            new StepSpec("Возвращать значение листа с best", "Если node — лист (node.left == null && node.right == null), возвращайте Math.min(best, node.val) — при старте с Integer.MAX_VALUE это значение листа. Для внутренних узлов пока возвращайте заглушку 0.", """
                public static int minLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return minLeafNode(root, Integer.MAX_VALUE);
                }

                private static int minLeafNode(TreeNode node, int best) {
                    if (node == null) {
                        return best;
                    }
                    if (node.left == null && node.right == null) {
                        return Math.min(best, node.val);
                    }
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно обойти детей с параметром best", "Для внутреннего узла minLeafNode(node, best) рекурсивно получает ответы детей: int left = minLeafNode(node.left, best) и int right = minLeafNode(node.right, best), передавая best дальше. Пока верните заглушку 0 после вычисления.", """
                public static int minLeaf(TreeNode root) {
                    if (root == null) {
                        return 0;
                    }
                    return minLeafNode(root, Integer.MAX_VALUE);
                }

                private static int minLeafNode(TreeNode node, int best) {
                    if (node == null) {
                        return best;
                    }
                    if (node.left == null && node.right == null) {
                        return Math.min(best, node.val);
                    }
                    int left = minLeafNode(node.left, best);
                    int right = minLeafNode(node.right, best);
                    return 0;
                }
                """),
            new StepSpec("Вернуть минимум из minLeafNode(node, best)", "Двухаргументный вспомогательный метод minLeafNode(node, best) возвращает Math.min(left, right), а публичный minLeaf — 0 для root == null и результат minLeafNode(root, Integer.MAX_VALUE); значение внутреннего узла в минимуме не участвует.", """
                public static int minLeaf(TreeNode root) {
                    return root == null ? 0 : minLeafNode(root, Integer.MAX_VALUE);
                }

                private static int minLeafNode(TreeNode node, int best) {
                    if (node == null) {
                        return best;
                    }
                    if (node.left == null && node.right == null) {
                        return Math.min(best, node.val);
                    }
                    int left = minLeafNode(node.left, best);
                    int right = minLeafNode(node.right, best);
                    return Math.min(left, right);
                }
                """)
        ));

        specs.put("tree-sum-level", List.of(
            new StepSpec("Вернуть 0 для пустого дерева и уровня", "Если root == null или level < 0, верните 0 — на отсутствующем уровне сумма равна 0. Для остальных входов пока возвращайте заглушку 0.", """
                public static int sumLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    return 0;
                }
                """),
            new StepSpec("Вернуть значение корня на уровне 0", "Если level == 0, верните root.val — этот корень стоит на нужном уровне, глубже спускаться не нужно. Для level > 0 пока возвращайте заглушку 0.", """
                public static int sumLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    if (level == 0) {
                        return root.val;
                    }
                    return 0;
                }
                """),
            new StepSpec("Рекурсивно получить суммы детей", "Для level > 0 рекурсивно получите суммы детей на уровень ближе: int left = sumLevel(root.left, level - 1) и int right = sumLevel(root.right, level - 1). Пока верните заглушку 0 после вычисления.", """
                public static int sumLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    if (level == 0) {
                        return root.val;
                    }
                    int left = sumLevel(root.left, level - 1);
                    int right = sumLevel(root.right, level - 1);
                    return 0;
                }
                """),
            new StepSpec("Сложить суммы детей и вернуть", "Верните left + right — сумму значений узлов на заданном уровне; ветка, закончившаяся раньше, вернёт 0.", """
                public static int sumLevel(TreeNode root, int level) {
                    if (root == null || level < 0) {
                        return 0;
                    }
                    if (level == 0) {
                        return root.val;
                    }
                    int left = sumLevel(root.left, level - 1);
                    int right = sumLevel(root.right, level - 1);
                    return left + right;
                }
                """)
        ));
    }
}
