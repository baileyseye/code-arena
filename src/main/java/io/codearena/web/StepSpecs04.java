package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs04 {

    private StepSpecs04() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-binary-search", List.of(
            new StepSpec("Проверить null и пустой массив",
                "Если nums == null или nums.length == 0, верните -1. Для непустого массива пока верните -1 как заглушку.",
                """
                    public static int binarySearch(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return -1;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Завести границы left и right",
                "После проверки входа заведите границы поиска int left = 0 и int right = nums.length - 1. Поиск ещё не выполняется, поэтому верните -1 как заглушку.",
                """
                    public static int binarySearch(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return -1;
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        return -1;
                    }
                    """),
            new StepSpec("Вычислить середину mid в цикле",
                "В цикле while (left <= right) вычислите середину по безопасной формуле int mid = left + (right - left) / 2 и сразу верните -1 как заглушку — return внутри цикла не даёт ему зациклиться. Сравнение с target добавим на следующем шаге.",
                """
                    public static int binarySearch(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return -1;
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            return -1;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Вернуть mid при совпадении",
                "Добавьте проверку nums[mid] == target и при совпадении сразу верните mid. Если значение в середине не совпало, прервите цикл (break) и верните -1 как заглушку.",
                """
                    public static int binarySearch(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return -1;
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) {
                                return mid;
                            }
                            break;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Сдвигать границы к target",
                "После проверки середины сдвигайте границы: при nums[mid] < target увеличьте left = mid + 1, иначе уменьшите right = mid - 1. Для непустого массива после цикла без совпадения верните 0-заглушку; пустой массив по-прежнему сразу возвращает -1.",
                """
                    public static int binarySearch(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return -1;
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) {
                                return mid;
                            }
                            if (nums[mid] < target) {
                                left = mid + 1;
                            } else {
                                right = mid - 1;
                            }
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть -1 после цикла",
                "Когда цикл завершился без совпадения, верните -1 — значит, элемента target в массиве нет.",
                """
                    public static int binarySearch(int[] nums, int target) {
                        if (nums == null || nums.length == 0) {
                            return -1;
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) {
                                return mid;
                            }
                            if (nums[mid] < target) {
                                left = mid + 1;
                            } else {
                                right = mid - 1;
                            }
                        }
                        return -1;
                    }
                    """)
        ));

        specs.put("algo-intersect-sorted", List.of(
            new StepSpec("Проверить null у массивов",
                "Если first == null или second == null, верните new int[0] — с пустым массивом пересечение пусто. Для непустых массивов пока верните new int[0] как заглушку.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Завести указатели и список result",
                "Заведите указатели int i = 0 и int j = 0, а также список для общих элементов List<Integer> result = new ArrayList<>(). Результат ещё не собирается, поэтому верните new int[0] как заглушку.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        int i = 0;
                        int j = 0;
                        List<Integer> result = new ArrayList<>();
                        return new int[0];
                    }
                    """),
            new StepSpec("Открыть цикл сравнения",
                "Откройте цикл while (i < first.length && j < second.length): внутри цикла сравните first[i] == second[j] и сразу прервите цикл (break), после чего верните new int[0]. Ветки обработки появятся на следующих шагах.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        int i = 0;
                        int j = 0;
                        List<Integer> result = new ArrayList<>();
                        while (i < first.length && j < second.length) {
                            boolean equal = first[i] == second[j];
                            break;
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Добавлять совпадения в result",
                "Если first[i] == second[j], добавьте значение в result и сдвиньте оба указателя: i++ и j++. При несовпадении пока прервите цикл и верните new int[0] как заглушку.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        int i = 0;
                        int j = 0;
                        List<Integer> result = new ArrayList<>();
                        while (i < first.length && j < second.length) {
                            if (first[i] == second[j]) {
                                result.add(first[i]);
                                i++;
                                j++;
                            } else {
                                break;
                            }
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Сдвигать i при меньшем элементе",
                "Если first[i] < second[j], увеличьте только i++ — этот элемент из first уже не встретится в second правее. Ветку для first[i] > second[j] пока замените прерыванием цикла и верните new int[0] как заглушку.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        int i = 0;
                        int j = 0;
                        List<Integer> result = new ArrayList<>();
                        while (i < first.length && j < second.length) {
                            if (first[i] == second[j]) {
                                result.add(first[i]);
                                i++;
                                j++;
                            } else if (first[i] < second[j]) {
                                i++;
                            } else {
                                break;
                            }
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Сдвигать j при большем элементе",
                "Если first[i] > second[j], увеличьте только j++ — лишний элемент из second пропускается симметрично. Список result уже накапливает ответ, но пока верните new int[0] как заглушку.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        int i = 0;
                        int j = 0;
                        List<Integer> result = new ArrayList<>();
                        while (i < first.length && j < second.length) {
                            if (first[i] == second[j]) {
                                result.add(first[i]);
                                i++;
                                j++;
                            } else if (first[i] < second[j]) {
                                i++;
                            } else {
                                j++;
                            }
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Перенести result в массив",
                "После выхода из цикла создайте массив int[] out = new int[result.size()], перенесите в него элементы result по порядку и верните его. Числа уже идут по возрастанию.",
                """
                    public static int[] intersectSorted(int[] first, int[] second) {
                        if (first == null || second == null) {
                            return new int[0];
                        }
                        int i = 0;
                        int j = 0;
                        List<Integer> result = new ArrayList<>();
                        while (i < first.length && j < second.length) {
                            if (first[i] == second[j]) {
                                result.add(first[i]);
                                i++;
                                j++;
                            } else if (first[i] < second[j]) {
                                i++;
                            } else {
                                j++;
                            }
                        }
                        int[] out = new int[result.size()];
                        for (int k = 0; k < result.size(); k++) {
                            out[k] = result.get(k);
                        }
                        return out;
                    }
                    """)
        ));

        specs.put("algo-first-common", List.of(
            new StepSpec("Завести указатели",
                "Заведите int i = 0 для first и int j = 0 для second. Пока верните -1 как заглушку.",
                """
                    public static int firstCommon(int[] first, int[] second) {
                        int i = 0;
                        int j = 0;
                        return -1;
                    }
                    """),
            new StepSpec("Двигаться по массивам",
                "Запустите цикл while (i < first.length && j < second.length). Если first[i] < second[j], увеличивайте i++, иначе увеличивайте j++. Пока верните -1 как заглушку.",
                """
                    public static int firstCommon(int[] first, int[] second) {
                        int i = 0;
                        int j = 0;
                        while (i < first.length && j < second.length) {
                            if (first[i] < second[j]) {
                                i++;
                            } else {
                                j++;
                            }
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Вернуть первый общий элемент",
                "Если first[i] == second[j], это наименьший общий элемент — сразу верните его. Если цикл закончился без совпадений, верните -1.",
                """
                    public static int firstCommon(int[] first, int[] second) {
                        int i = 0;
                        int j = 0;
                        while (i < first.length && j < second.length) {
                            if (first[i] == second[j]) {
                                return first[i];
                            }
                            if (first[i] < second[j]) {
                                i++;
                            } else {
                                j++;
                            }
                        }
                        return -1;
                    }
                    """)
        ));

        specs.put("algo-merge-first-k", List.of(
            new StepSpec("Посчитать limit и проверить k",
                "Посчитайте int limit = Math.min(k, first.length + second.length). Если limit <= 0, верните new int[0]. Для остальных пока верните new int[0] как заглушку.",
                """
                    public static int[] firstK(int[] first, int[] second, int k) {
                        int limit = Math.min(k, first.length + second.length);
                        if (limit <= 0) {
                            return new int[0];
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Создать result и указатели",
                "Создайте int[] result = new int[limit] и заведите i = 0, j = 0, pos = 0. Пока верните result с нулями.",
                """
                    public static int[] firstK(int[] first, int[] second, int k) {
                        int limit = Math.min(k, first.length + second.length);
                        if (limit <= 0) {
                            return new int[0];
                        }
                        int[] result = new int[limit];
                        int i = 0;
                        int j = 0;
                        int pos = 0;
                        return result;
                    }
                    """),
            new StepSpec("Заполнить первые limit элементов",
                "В цикле while (pos < limit) выбирайте меньший из текущих элементов массивов или элемент из незакончившегося массива, записывайте его в result[pos++] и сдвигайте соответствующий указатель. Пока верните new int[0] как заглушку.",
                """
                    public static int[] firstK(int[] first, int[] second, int k) {
                        int limit = Math.min(k, first.length + second.length);
                        if (limit <= 0) {
                            return new int[0];
                        }
                        int[] result = new int[limit];
                        int i = 0;
                        int j = 0;
                        int pos = 0;
                        while (pos < limit) {
                            if (i >= first.length) {
                                result[pos++] = second[j++];
                            } else if (j >= second.length) {
                                result[pos++] = first[i++];
                            } else if (first[i] <= second[j]) {
                                result[pos++] = first[i++];
                            } else {
                                result[pos++] = second[j++];
                            }
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Вернуть result",
                "После выхода из цикла верните result — в нём первые limit элементов объединения по возрастанию.",
                """
                    public static int[] firstK(int[] first, int[] second, int k) {
                        int limit = Math.min(k, first.length + second.length);
                        if (limit <= 0) {
                            return new int[0];
                        }
                        int[] result = new int[limit];
                        int i = 0;
                        int j = 0;
                        int pos = 0;
                        while (pos < limit) {
                            if (i >= first.length) {
                                result[pos++] = second[j++];
                            } else if (j >= second.length) {
                                result[pos++] = first[i++];
                            } else if (first[i] <= second[j]) {
                                result[pos++] = first[i++];
                            } else {
                                result[pos++] = second[j++];
                            }
                        }
                        return result;
                    }
                    """)
        ));

        specs.put("algo-prefix", List.of(
            new StepSpec("Проверить null и пустой массив",
                "Если strs == null или strs.length == 0, верните пустую строку. Для непустого массива пока верните пустую строку как заглушку.",
                """
                    public static String longestCommonPrefix(String[] strs) {
                        if (strs == null || strs.length == 0) {
                            return "";
                        }
                        return "";
                    }
                    """),
            new StepSpec("Взять первую строку за эталон",
                "Сохраните первую строку массива в переменную String first = strs[0] — общий префикс не может быть длиннее неё. Поиск префикса ещё не начат, поэтому верните пустую строку как заглушку.",
                """
                    public static String longestCommonPrefix(String[] strs) {
                        if (strs == null || strs.length == 0) {
                            return "";
                        }
                        String first = strs[0];
                        return "";
                    }
                    """),
            new StepSpec("Пройти по символам эталона",
                "Пройдите циклом for (int i = 0; i < first.length(); i++) по позициям эталона, запоминая текущий символ char c = first.charAt(i). Сравнение с остальными строками появится дальше, пока верните пустую строку.",
                """
                    public static String longestCommonPrefix(String[] strs) {
                        if (strs == null || strs.length == 0) {
                            return "";
                        }
                        String first = strs[0];
                        for (int i = 0; i < first.length(); i++) {
                            char c = first.charAt(i);
                        }
                        return "";
                    }
                    """),
            new StepSpec("Сравнить символы со строками",
                "Во вложенном цикле for (int j = 1; j < strs.length; j++) проверяйте, что i < strs[j].length() и strs[j].charAt(i) == c; при первом несовпадении сразу верните first.substring(0, i). Если все строки прошли эталон целиком, пока верните пустую строку как заглушку.",
                """
                    public static String longestCommonPrefix(String[] strs) {
                        if (strs == null || strs.length == 0) {
                            return "";
                        }
                        String first = strs[0];
                        for (int i = 0; i < first.length(); i++) {
                            char c = first.charAt(i);
                            for (int j = 1; j < strs.length; j++) {
                                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                                    return first.substring(0, i);
                                }
                            }
                        }
                        return "";
                    }
                    """),
            new StepSpec("Вернуть эталон целиком",
                "Если внешний цикл завершился без несовпадений, верните first целиком — это и есть самый длинный общий префикс.",
                """
                    public static String longestCommonPrefix(String[] strs) {
                        if (strs == null || strs.length == 0) {
                            return "";
                        }
                        String first = strs[0];
                        for (int i = 0; i < first.length(); i++) {
                            char c = first.charAt(i);
                            for (int j = 1; j < strs.length; j++) {
                                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                                    return first.substring(0, i);
                                }
                            }
                        }
                        return first;
                    }
                    """)
        ));

        specs.put("algo-remove-duplicates-sorted", List.of(
            new StepSpec("Проверить null и пустой массив",
                "Если nums == null или nums.length == 0, верните new int[0]. Для непустого массива пока верните new int[0] как заглушку.",
                """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Завести счётчик unique",
                "Заведите int unique = 1 — первый элемент уже уникален и остаётся на месте 0. Копирование результата ещё впереди, поэтому верните new int[0] как заглушку.",
                """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        int unique = 1;
                        return new int[0];
                    }
                    """),
            new StepSpec("Пройти по остальным индексам",
                "Пройдите по остальным индексам циклом for (int i = 1; i < nums.length; i++). Проверок внутри цикла ещё нет, поэтому пока верните new int[0] как заглушку.",
                """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        int unique = 1;
                        for (int i = 1; i < nums.length; i++) {
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Сравнить с последним уникальным",
                "Внутри цикла сравнивайте текущий элемент с последним записанным уникальным: if (nums[i] != nums[unique - 1]). Само значение пока не записывайте — верните new int[0] как заглушку.",
                """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        int unique = 1;
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] != nums[unique - 1]) {
                            }
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Записать новый уникальный элемент",
                "Если элемент отличается от предыдущего уникального, запишите его на позицию unique и сдвиньте указатель: nums[unique] = nums[i]; unique++. Возврат результата добавим на следующем шаге, пока верните new int[0] как заглушку.",
                """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        int unique = 1;
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] != nums[unique - 1]) {
                                nums[unique] = nums[i];
                                unique++;
                            }
                        }
                        return new int[0];
                    }
                    """),
            new StepSpec("Вернуть копию первых unique",
                "Создайте массив int[] result = new int[unique] и скопируйте в него первые unique элементов из nums через System.arraycopy. Верните result — для [1, 1, 2, 2, 3] получится [1, 2, 3].",
                """
                    public static int[] removeDuplicatesSorted(int[] nums) {
                        if (nums == null || nums.length == 0) {
                            return new int[0];
                        }
                        int unique = 1;
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] != nums[unique - 1]) {
                                nums[unique] = nums[i];
                                unique++;
                            }
                        }
                        int[] result = new int[unique];
                        System.arraycopy(nums, 0, result, 0, unique);
                        return result;
                    }
                    """)
        ));

        specs.put("algo-two-sum-sorted", List.of(
            new StepSpec("Проверить null и длину массива",
                "Если nums == null или nums.length < 2, верните new int[]{-1, -1}. На подходящем по длине массиве пока тоже верните {-1, -1} как заглушку.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        return new int[]{-1, -1};
                    }
                    """),
            new StepSpec("Завести указатели left и right",
                "Заведите два указателя на концы массива: int left = 0 и int right = nums.length - 1. Поиск пары ещё не начат, поэтому верните new int[]{-1, -1} как заглушку.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        return new int[]{-1, -1};
                    }
                    """),
            new StepSpec("Считать сумму краёв в цикле",
                "В цикле while (left < right) считайте сумму краёв: int sum = nums[left] + nums[right]. После вычисления sum сразу прервите цикл (break), затем верните new int[]{-1, -1} как заглушку; сравнение с target добавим дальше.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[left] + nums[right];
                            break;
                        }
                        return new int[]{-1, -1};
                    }
                    """),
            new StepSpec("Вернуть индексы при совпадении",
                "Если sum == target, сразу верните new int[]{left, right} — это индексы искомой пары. Если сумма не совпала, прервите цикл (break) и верните new int[]{-1, -1} как заглушку.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[left] + nums[right];
                            if (sum == target) {
                                return new int[]{left, right};
                            }
                            break;
                        }
                        return new int[]{-1, -1};
                    }
                    """),
            new StepSpec("Двигать left при малой сумме",
                "Если sum < target, увеличьте left++, чтобы сумма выросла. Ветку для sum > target пока замените прерыванием цикла и верните new int[]{-1, -1} как заглушку.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[left] + nums[right];
                            if (sum == target) {
                                return new int[]{left, right};
                            }
                            if (sum < target) {
                                left++;
                            } else {
                                break;
                            }
                        }
                        return new int[]{-1, -1};
                    }
                    """),
            new StepSpec("Двигать right при большой сумме",
                "Иначе, когда sum > target, уменьшите right--, чтобы сумма стала меньше. После цикла пока верните new int[]{0, 0} как заглушку — возврат {-1, -1} добавим на следующем шаге.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[left] + nums[right];
                            if (sum == target) {
                                return new int[]{left, right};
                            }
                            if (sum < target) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                        return new int[]{0, 0};
                    }
                    """),
            new StepSpec("Вернуть -1, -1 при отсутствии пары",
                "Когда цикл закончился (left >= right), пары нет — верните new int[]{-1, -1}.",
                """
                    public static int[] twoSumSorted(int[] nums, int target) {
                        if (nums == null || nums.length < 2) {
                            return new int[]{-1, -1};
                        }
                        int left = 0;
                        int right = nums.length - 1;
                        while (left < right) {
                            int sum = nums[left] + nums[right];
                            if (sum == target) {
                                return new int[]{left, right};
                            }
                            if (sum < target) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                        return new int[]{-1, -1};
                    }
                    """)
        ));

        specs.put("os-product-names-by-category", List.of(
            new StepSpec("Отсортировать товары по названию",
                "Откройте products.stream() и отсортируйте товары по названию через .sorted((first, second) -> first.name.compareTo(second.name)), чтобы названия внутри категорий шли по алфавиту. Группировки ещё нет, поэтому верните пустую TreeMap как заглушку.",
                """
                    public static Map<String, List<String>> namesByCategory(List<Product> products) {
                        products.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name));
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Сгруппировать по категории",
                "Добавьте .collect(Collectors.groupingBy(product -> product.category)) с классификатором по категории. Группировка пока даёт товары, а не названия, поэтому верните пустую TreeMap как заглушку.",
                """
                    public static Map<String, List<String>> namesByCategory(List<Product> products) {
                        products.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(product -> product.category));
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Передать фабрику TreeMap::new",
                "Добавьте вторым аргументом groupingBy фабрику TreeMap::new, чтобы категории шли по алфавиту; третьим пока передайте Collectors.toList(). Названия ещё не извлекаются, поэтому верните пустую TreeMap как заглушку.",
                """
                    public static Map<String, List<String>> namesByCategory(List<Product> products) {
                        products.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                product -> product.category,
                                TreeMap::new,
                                Collectors.toList()));
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Собрать названия через mapping",
                "Замените третий аргумент Collectors.toList() на Collectors.mapping(product -> product.name, Collectors.toList()) и сохраните результат в Map<String, List<String>> result. Возврат результата добавим на следующем шаге, пока верните пустую TreeMap как заглушку.",
                """
                    public static Map<String, List<String>> namesByCategory(List<Product> products) {
                        Map<String, List<String>> result = products.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                product -> product.category,
                                TreeMap::new,
                                Collectors.mapping(product -> product.name, Collectors.toList())));
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Вернуть таблицу категорий",
                "Верните собранную Map<String, List<String>> result — пустой вход даст пустую таблицу TreeMap, а названия внутри категорий идут по алфавиту.",
                """
                    public static Map<String, List<String>> namesByCategory(List<Product> products) {
                        Map<String, List<String>> result = products.stream()
                            .sorted((first, second) -> first.name.compareTo(second.name))
                            .collect(Collectors.groupingBy(
                                product -> product.category,
                                TreeMap::new,
                                Collectors.mapping(product -> product.name, Collectors.toList())));
                        return result;
                    }
                    """)
        ));

        specs.put("os-user-average-age", List.of(
            new StepSpec("Открыть поток возрастов",
                "Откройте users.stream() и перейдите к возрастам через .mapToInt(user -> user.age), чтобы получить IntStream. Усреднение ещё не выполняется, поэтому верните 0.0 как заглушку.",
                """
                    public static double averageAge(List<User> users) {
                        users.stream()
                            .mapToInt(user -> user.age);
                        return 0.0;
                    }
                    """),
            new StepSpec("Вызвать average для среднего",
                "Добавьте к потоку возрастов вызов .average(), который вернёт OptionalDouble (пустой для пустого списка). Обработка пустого случая будет дальше, пока верните 0.0 как заглушку.",
                """
                    public static double averageAge(List<User> users) {
                        users.stream()
                            .mapToInt(user -> user.age)
                            .average();
                        return 0.0;
                    }
                    """),
            new StepSpec("Закрыть пустой случай orElse",
                "Закройте пустой случай через .orElse(0.0) и сохраните полученное значение double в переменную result. Возврат result добавим на следующем шаге, пока верните 0.0 как заглушку.",
                """
                    public static double averageAge(List<User> users) {
                        double result = users.stream()
                            .mapToInt(user -> user.age)
                            .average()
                            .orElse(0.0);
                        return 0.0;
                    }
                    """),
            new StepSpec("Вернуть средний возраст",
                "Верните сохранённый result — деление внутри average() вещественное, а не целочисленное, поэтому для возрастов 20 и 30 получится 25.0.",
                """
                    public static double averageAge(List<User> users) {
                        double result = users.stream()
                            .mapToInt(user -> user.age)
                            .average()
                            .orElse(0.0);
                        return result;
                    }
                    """)
        ));

        specs.put("os-user-count-active", List.of(
            new StepSpec("Отфильтровать активных пользователей",
                "Откройте users.stream() и оставьте только активных через .filter(user -> user.active). Подсчёт ещё не выполняется, поэтому верните 0L как заглушку.",
                """
                    public static long countActive(List<User> users) {
                        users.stream()
                            .filter(user -> user.active);
                        return 0L;
                    }
                    """),
            new StepSpec("Посчитать оставшиеся элементы",
                "Добавьте терминальную операцию .count(), которая вернёт long без создания промежуточного списка, и сохраните её в переменную count. Возврат count добавим на следующем шаге, пока верните 0L как заглушку.",
                """
                    public static long countActive(List<User> users) {
                        long count = users.stream()
                            .filter(user -> user.active)
                            .count();
                        return 0L;
                    }
                    """),
            new StepSpec("Вернуть количество активных",
                "Верните полученное количество — пустой список или отсутствие активных дадут 0L.",
                """
                    public static long countActive(List<User> users) {
                        long count = users.stream()
                            .filter(user -> user.active)
                            .count();
                        return count;
                    }
                    """)
        ));

        specs.put("stream-first-three", List.of(
            new StepSpec("Проверить null у списка",
                "Если numbers == null, верните пустой список List.of(). Для непустого списка пока верните List.of() как заглушку.",
                """
                    public static List<Integer> firstThree(List<Integer> numbers) {
                        if (numbers == null) {
                            return List.of();
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Открыть поток numbers.stream()",
                "Откройте поток numbers.stream(). Ограничение и сборка появятся дальше, поэтому пока верните List.of() как заглушку.",
                """
                    public static List<Integer> firstThree(List<Integer> numbers) {
                        if (numbers == null) {
                            return List.of();
                        }
                        numbers.stream();
                        return List.of();
                    }
                    """),
            new StepSpec("Ограничить поток через limit(3)",
                "Добавьте .limit(3) — поток остановится после первых трёх элементов, а если элементов меньше, останутся все существующие. Сборку результата добавим на следующем шаге, пока верните List.of() как заглушку.",
                """
                    public static List<Integer> firstThree(List<Integer> numbers) {
                        if (numbers == null) {
                            return List.of();
                        }
                        numbers.stream()
                            .limit(3);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать первые элементы в список",
                "Соберите поток через toList() и верните список — пустой вход даст пустой результат, а элементов будет не больше трёх.",
                """
                    public static List<Integer> firstThree(List<Integer> numbers) {
                        if (numbers == null) {
                            return List.of();
                        }
                        return numbers.stream()
                            .limit(3)
                            .toList();
                    }
                    """)
        ));

        specs.put("stream-second-salary", List.of(
            new StepSpec("Проверить null у зарплат",
                "Если salaries == null, верните Optional.empty(); пустой список обработается сам, потому что поток окажется пустым. Пока для любого входа верните Optional.empty() как заглушку.",
                """
                    public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                        if (salaries == null) {
                            return Optional.empty();
                        }
                        return Optional.empty();
                    }
                    """),
            new StepSpec("Открыть поток зарплат",
                "Откройте поток salaries.stream(). Обработка значений появится дальше, поэтому пока верните Optional.empty() как заглушку.",
                """
                    public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                        if (salaries == null) {
                            return Optional.empty();
                        }
                        salaries.stream();
                        return Optional.empty();
                    }
                    """),
            new StepSpec("Убрать повторы через distinct",
                "Добавьте .distinct(), чтобы убрать повторяющиеся зарплаты. Результат пока не выбирается, поэтому верните Optional.empty() как заглушку.",
                """
                    public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                        if (salaries == null) {
                            return Optional.empty();
                        }
                        salaries.stream()
                            .distinct();
                        return Optional.empty();
                    }
                    """),
            new StepSpec("Отсортировать по убыванию",
                "Отсортируйте уникальные зарплаты по убыванию через .sorted(Comparator.reverseOrder()). Результат ещё не выбирается, пока верните Optional.empty() как заглушку.",
                """
                    public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                        if (salaries == null) {
                            return Optional.empty();
                        }
                        salaries.stream()
                            .distinct()
                            .sorted(Comparator.reverseOrder());
                        return Optional.empty();
                    }
                    """),
            new StepSpec("Пропустить максимальную зарплату",
                "Добавьте .skip(1), чтобы пропустить максимальное значение и перейти ко второму по величине. Выбор первого оставшегося элемента будет на следующем шаге, пока верните Optional.empty() как заглушку.",
                """
                    public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                        if (salaries == null) {
                            return Optional.empty();
                        }
                        salaries.stream()
                            .distinct()
                            .sorted(Comparator.reverseOrder())
                            .skip(1);
                        return Optional.empty();
                    }
                    """),
            new StepSpec("Вернуть вторую зарплату",
                "Верните результат .findFirst() — если различных зарплат меньше двух, Optional будет пустым.",
                """
                    public static Optional<Integer> secondHighestSalary(List<Integer> salaries) {
                        if (salaries == null) {
                            return Optional.empty();
                        }
                        return salaries.stream()
                            .distinct()
                            .sorted(Comparator.reverseOrder())
                            .skip(1)
                            .findFirst();
                    }
                    """)
        ));

        specs.put("stream-uppercase", List.of(
            new StepSpec("Проверить null у списка",
                "Если words == null, верните пустой список List.of(). Для непустого списка пока верните List.of() как заглушку.",
                """
                    public static List<String> toUpperCase(List<String> words) {
                        if (words == null) {
                            return List.of();
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Открыть поток words.stream()",
                "Откройте поток words.stream(). Преобразование регистра и сборка появятся дальше, поэтому пока верните List.of() как заглушку.",
                """
                    public static List<String> toUpperCase(List<String> words) {
                        if (words == null) {
                            return List.of();
                        }
                        words.stream();
                        return List.of();
                    }
                    """),
            new StepSpec("Применить map к строкам",
                "Примените map(String::toUpperCase) — каждая строка преобразуется независимо, порядок и длина списка сохраняются. Сборку результата добавим на следующем шаге, пока верните List.of() как заглушку.",
                """
                    public static List<String> toUpperCase(List<String> words) {
                        if (words == null) {
                            return List.of();
                        }
                        words.stream()
                            .map(String::toUpperCase);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать строки в список",
                "Соберите результат терминальной операцией toList() и верните его — пустой список даст пустой результат.",
                """
                    public static List<String> toUpperCase(List<String> words) {
                        if (words == null) {
                            return List.of();
                        }
                        return words.stream()
                            .map(String::toUpperCase)
                            .toList();
                    }
                    """)
        ));

        specs.put("tree-has-odd", List.of(
            new StepSpec("Проверить пустой узел",
                "Если переданный узел root равен null, верните false — в пустом поддереве нечётных нет. Пока для непустого дерева верните false как заглушку.",
                """
                    public static boolean hasOdd(TreeNode root) {
                        if (root == null) {
                            return false;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Проверить значение корня",
                "Если root.val % 2 != 0 (отрицательные нечётные тоже подходят), сразу верните true. Если значение чётное, пока верните false как заглушку.",
                """
                    public static boolean hasOdd(TreeNode root) {
                        if (root == null) {
                            return false;
                        }
                        if (root.val % 2 != 0) {
                            return true;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Проверить левое поддерево",
                "Рекурсивно проверьте левое поддерево вызовом hasOdd(root.left) и сохраните результат в boolean left. Пока верните left — проверку правого поддерева добавим на следующем шаге.",
                """
                    public static boolean hasOdd(TreeNode root) {
                        if (root == null) {
                            return false;
                        }
                        if (root.val % 2 != 0) {
                            return true;
                        }
                        boolean left = hasOdd(root.left);
                        return left;
                    }
                    """),
            new StepSpec("Проверить правое поддерево",
                "Если left равен true, верните true; иначе верните hasOdd(root.right) — это равно hasOdd(root.left) || hasOdd(root.right).",
                """
                    public static boolean hasOdd(TreeNode root) {
                        if (root == null) {
                            return false;
                        }
                        if (root.val % 2 != 0) {
                            return true;
                        }
                        boolean left = hasOdd(root.left);
                        if (left) {
                            return true;
                        }
                        return hasOdd(root.right);
                    }
                    """)
        ));

        specs.put("tree-invert-level", List.of(
            new StepSpec("Проверить null и вернуть список",
                "Если root == null, верните пустой список — зеркалить нечего. Для непустого дерева пока верните пустой список как заглушку.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        return new ArrayList<>();
                    }
                    """),
            new StepSpec("Добавить базу рекурсии mirror",
                "Добавьте рекурсивную функцию mirror(node), которая при node == null сразу завершается через return. Само дерево ещё не зеркалится, метод пока возвращает пустой список.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        return new ArrayList<>();
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                    }
                    """),
            new StepSpec("Менять детей местами в mirror",
                "В функции mirror после проверки на null поменяйте детей местами: TreeNode temp = node.left; node.left = node.right; node.right = temp. Рекурсия по поддеревьям появится на следующем шаге, а метод пока возвращает пустой список.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        return new ArrayList<>();
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                    }
                    """),
            new StepSpec("Запустить рекурсию по поддеревьям",
                "После обмена детей рекурсивно вызовите mirror(node.left) и mirror(node.right), чтобы отразились все поддеревья. Корень ещё не передаётся в mirror, поэтому метод пока возвращает пустой список.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        return new ArrayList<>();
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """),
            new StepSpec("Отразить дерево и создать очередь",
                "Для непустого дерева вызовите mirror(root) — теперь дерево отражено, затем создайте List<Integer> result = new ArrayList<>() и пустую очередь Queue<TreeNode> queue = new LinkedList<>(). Обход ещё не начат, поэтому верните пустой result.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        mirror(root);
                        List<Integer> result = new ArrayList<>();
                        Queue<TreeNode> queue = new LinkedList<>();
                        return result;
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """),
            new StepSpec("Положить корень в очередь",
                "Положите корень в очередь вызовом queue.add(root). Обход очереди начнётся на следующих шагах, поэтому пока верните пустой result.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        mirror(root);
                        List<Integer> result = new ArrayList<>();
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        return result;
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """),
            new StepSpec("Извлекать узлы из очереди",
                "Пока очередь не пуста, извлекайте очередной узел через TreeNode node = queue.poll(). Значения ещё не добавляются в result, поэтому метод вернёт пустой список.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        mirror(root);
                        List<Integer> result = new ArrayList<>();
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            TreeNode node = queue.poll();
                        }
                        return result;
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """),
            new StepSpec("Добавлять значения в result",
                "Внутри обхода добавляйте значение извлечённого узла в result через result.add(node.val). Дети в очередь пока не кладутся, поэтому метод вернёт список только с корнем (или пустой для null).",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        mirror(root);
                        List<Integer> result = new ArrayList<>();
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.add(root);
                        while (!queue.isEmpty()) {
                            TreeNode node = queue.poll();
                            result.add(node.val);
                        }
                        return result;
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """),
            new StepSpec("Добавлять непустых детей в очередь",
                "Кладите в конец очереди непустых детей: сначала node.left, затем node.right — после зеркала порядок уже отражён. Обход наполняет result, но пока верните пустой список как заглушку — возврат result добавим на следующем шаге.",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        mirror(root);
                        List<Integer> result = new ArrayList<>();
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
                        return new ArrayList<>();
                    }

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """),
            new StepSpec("Вернуть результат BFS-обхода",
                "Когда очередь опустеет, верните result — для дерева [1, 2, 3] получится [1, 3, 2].",
                """
                    public static List<Integer> invertLevelOrder(TreeNode root) {
                        if (root == null) {
                            return new ArrayList<>();
                        }
                        mirror(root);
                        List<Integer> result = new ArrayList<>();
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

                    private static void mirror(TreeNode node) {
                        if (node == null) {
                            return;
                        }
                        TreeNode temp = node.left;
                        node.left = node.right;
                        node.right = temp;
                        mirror(node.left);
                        mirror(node.right);
                    }
                    """)
        ));

        specs.put("tree-sum-left-leaves", List.of(
            new StepSpec("Вызвать helper с флагом false",
                "Публичный метод должен возвращать результат вспомогательной функции collectLeftLeaves(root, false) — корень не является левым ребёнком, даже если он лист. На этом шаге helper пока возвращает 0 как заглушку.",
                """
                    public static int sumLeftLeaves(TreeNode root) {
                        return collectLeftLeaves(root, false);
                    }

                    private static int collectLeftLeaves(TreeNode node, boolean isLeft) {
                        return 0;
                    }
                    """),
            new StepSpec("Добавить базу для null",
                "В collectLeftLeaves(node, isLeft) если node == null, верните 0. Для непустого узла пока верните 0 как заглушку.",
                """
                    public static int sumLeftLeaves(TreeNode root) {
                        return collectLeftLeaves(root, false);
                    }

                    private static int collectLeftLeaves(TreeNode node, boolean isLeft) {
                        if (node == null) {
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Обработать лист дерева",
                "Если node — лист (node.left == null && node.right == null), верните isLeft ? node.val : 0. Для внутреннего узла пока верните 0 как заглушку.",
                """
                    public static int sumLeftLeaves(TreeNode root) {
                        return collectLeftLeaves(root, false);
                    }

                    private static int collectLeftLeaves(TreeNode node, boolean isLeft) {
                        if (node == null) {
                            return 0;
                        }
                        if (node.left == null && node.right == null) {
                            return isLeft ? node.val : 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Рекурсивно обойти детей узла",
                "Для внутреннего узла рекурсивно вызовите collectLeftLeaves(node.left, true) и collectLeftLeaves(node.right, false) — левый ребёнок получает true, правый false. Сумму пока не возвращайте, верните 0 как заглушку.",
                """
                    public static int sumLeftLeaves(TreeNode root) {
                        return collectLeftLeaves(root, false);
                    }

                    private static int collectLeftLeaves(TreeNode node, boolean isLeft) {
                        if (node == null) {
                            return 0;
                        }
                        if (node.left == null && node.right == null) {
                            return isLeft ? node.val : 0;
                        }
                        int left = collectLeftLeaves(node.left, true);
                        int right = collectLeftLeaves(node.right, false);
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть сумму вкладов детей",
                "Верните сумму двух вызовов — сумму левых листьев левого поддерева и всех подходящих листьев правого.",
                """
                    public static int sumLeftLeaves(TreeNode root) {
                        return collectLeftLeaves(root, false);
                    }

                    private static int collectLeftLeaves(TreeNode node, boolean isLeft) {
                        if (node == null) {
                            return 0;
                        }
                        if (node.left == null && node.right == null) {
                            return isLeft ? node.val : 0;
                        }
                        int left = collectLeftLeaves(node.left, true);
                        int right = collectLeftLeaves(node.right, false);
                        return left + right;
                    }
                    """)
        ));

        specs.put("tree-sum-values", List.of(
            new StepSpec("Проверить null и вернуть 0",
                "Если переданный узел root равен null, верните 0 — пустое дерево и пустая ветка вклада не дают. Для непустого узла пока верните 0 как заглушку.",
                """
                    public static int sumValues(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Получить сумму левого поддерева",
                "Получите сумму левого поддерева рекурсивным вызовом int left = sumValues(root.left). Пока верните 0 как заглушку — правый обход и сложение появятся дальше.",
                """
                    public static int sumValues(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int left = sumValues(root.left);
                        return 0;
                    }
                    """),
            new StepSpec("Получить сумму правого поддерева",
                "Получите сумму правого поддерева вызовом int right = sumValues(root.right). Значение узла пока не прибавляется, верните 0 как заглушку.",
                """
                    public static int sumValues(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int left = sumValues(root.left);
                        int right = sumValues(root.right);
                        return 0;
                    }
                    """),
            new StepSpec("Сложить узел и поддеревья",
                "Верните root.val + left + right — значение текущего узла плюс обе суммы; для дерева [1, 2, 3] получится 6.",
                """
                    public static int sumValues(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        int left = sumValues(root.left);
                        int right = sumValues(root.right);
                        return root.val + left + right;
                    }
                    """)
        ));
    }
}
