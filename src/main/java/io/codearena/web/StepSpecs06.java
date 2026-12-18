package io.codearena.web;

import java.util.List;
import java.util.Map;

final class StepSpecs06 {

    private StepSpecs06() {
    }

    static void register(Map<String, List<StepSpec>> specs) {
        specs.put("algo-ast-eval", List.of(
            new StepSpec("Проверить пустой ввод",
                "Обрежьте строку и проверьте пустой ввод: если expression равен null или после trim() пуст, верните 0. Для любого непустого выражения метод пока тоже возвращает заглушку 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Разбить выражение на токены",
                "Разбейте обрезанное выражение по пробелам в массив tokens через split с регулярным выражением \"\\\\s+\". Вычисления ещё нет, метод возвращает заглушку 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        return 0;
                    }
                    """),
            new StepSpec("Завести счётчик токенов",
                "Заведите общий изменяемый номер токена int[] pos = {0} — массив нужен, чтобы рекурсивные вызовы делили один счётчик. Метод по-прежнему возвращает заглушку 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return 0;
                    }
                    """),
            new StepSpec("Написать метод eval",
                "Добавьте вспомогательный метод eval(String[] tokens, int[] pos), который берёт очередной токен через tokens[pos[0]++] и пока возвращает 0. Главный метод всё ещё возвращает заглушку 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return 0;
                    }

                    private static int eval(String[] tokens, int[] pos) {
                        String token = tokens[pos[0]++];
                        return 0;
                    }
                    """),
            new StepSpec("Разобрать левый операнд",
                "Если очередной токен — оператор +, -, * или /, рекурсивно получите левый операнд вызовом eval(tokens, pos). Результат операции пока не считается, eval возвращает 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return 0;
                    }

                    private static int eval(String[] tokens, int[] pos) {
                        String token = tokens[pos[0]++];
                        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                            int left = eval(tokens, pos);
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Разобрать правый операнд",
                "После левого операнда рекурсивно получите правый вызовом eval(tokens, pos) — порядок вызовов важен для \"-\" и \"/\". eval по-прежнему возвращает заглушку 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return 0;
                    }

                    private static int eval(String[] tokens, int[] pos) {
                        String token = tokens[pos[0]++];
                        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                            int left = eval(tokens, pos);
                            int right = eval(tokens, pos);
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Выполнить операцию",
                "Верните результат операции в правильном порядке: для \"-\" это left - right, для \"/\" — left / right, для \"+\" и \"*\" — сумма и произведение. Числа на этом этапе ещё не разбираются, для них возвращается 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return 0;
                    }

                    private static int eval(String[] tokens, int[] pos) {
                        String token = tokens[pos[0]++];
                        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                            int left = eval(tokens, pos);
                            int right = eval(tokens, pos);
                            switch (token) {
                                case "+":
                                    return left + right;
                                case "-":
                                    return left - right;
                                case "*":
                                    return left * right;
                                default:
                                    return left / right;
                            }
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Разобрать число",
                "В ветке не-оператора разберите токен через Integer.parseInt(token) и верните число; одиночное \"-5\" тоже попадёт сюда. eval теперь считает выражение полностью, но главный метод пока возвращает заглушку 0.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return 0;
                    }

                    private static int eval(String[] tokens, int[] pos) {
                        String token = tokens[pos[0]++];
                        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                            int left = eval(tokens, pos);
                            int right = eval(tokens, pos);
                            switch (token) {
                                case "+":
                                    return left + right;
                                case "-":
                                    return left - right;
                                case "*":
                                    return left * right;
                                default:
                                    return left / right;
                            }
                        }
                        return Integer.parseInt(token);
                    }
                    """),
            new StepSpec("Вернуть результат вычисления",
                "В главном методе верните eval(tokens, pos) — рекурсия разберёт всё выражение. Для \"+ 2 * 3 4\" должно получиться 14, для \"* + 2 3 4\" — 20.",
                """
                    public static int evalPrefix(String expression) {
                        if (expression == null || expression.trim().isEmpty()) {
                            return 0;
                        }
                        String trimmed = expression.trim();
                        String[] tokens = trimmed.split("\\\\s+");
                        int[] pos = {0};
                        return eval(tokens, pos);
                    }

                    private static int eval(String[] tokens, int[] pos) {
                        String token = tokens[pos[0]++];
                        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                            int left = eval(tokens, pos);
                            int right = eval(tokens, pos);
                            switch (token) {
                                case "+":
                                    return left + right;
                                case "-":
                                    return left - right;
                                case "*":
                                    return left * right;
                                default:
                                    return left / right;
                            }
                        }
                        return Integer.parseInt(token);
                    }
                    """)
        ));

        specs.put("algo-contains-nearby-duplicate", List.of(
            new StepSpec("Проверить граничные входы",
                "Проверьте граничные входы: если nums равен null или k < 0, верните false. Для остальных входов пока возвращайте заглушку false.",
                """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        return false;
                    }
                    """),
            new StepSpec("Создать окно HashSet",
                "Создайте Set<Integer> window = new HashSet<>(), в котором будет храниться окно последних k элементов перед текущим. Метод пока возвращает заглушку false.",
                """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        Set<Integer> window = new HashSet<>();
                        return false;
                    }
                    """),
            new StepSpec("Пройти по массиву",
                "Добавьте цикл for (int i = 0; i < nums.length; i++) по индексам массива. Тело цикла пока пустое, метод возвращает заглушку false.",
                """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        Set<Integer> window = new HashSet<>();
                        for (int i = 0; i < nums.length; i++) {
                        }
                        return false;
                    }
                    """),
            new StepSpec("Удалять устаревший элемент",
                "Если i > k, удаляйте из окна устаревший элемент: window.remove(nums[i - k - 1]) — это делается до добавления текущего элемента в окно. После цикла по-прежнему возвращается заглушка false.",
                """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        Set<Integer> window = new HashSet<>();
                        for (int i = 0; i < nums.length; i++) {
                            if (i > k) {
                                window.remove(nums[i - k - 1]);
                            }
                        }
                        return false;
                    }
                    """),
            new StepSpec("Искать дубликат в окне",
                "После удаления устаревшего элемента при i > k пытайтесь добавить текущий через window.add(nums[i]): если метод вернул false, элемент уже есть среди последних k, сразу верните true. После цикла возвращается заглушка true — финальный return false добавим на следующем шаге.",
                """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        Set<Integer> window = new HashSet<>();
                        for (int i = 0; i < nums.length; i++) {
                            if (i > k) {
                                window.remove(nums[i - k - 1]);
                            }
                            if (!window.add(nums[i])) {
                                return true;
                            }
                        }
                        return true;
                    }
                    """),
            new StepSpec("Вернуть false после цикла",
                "После завершения цикла верните false — близких дубликатов не нашлось, в том числе при k = 0. Это финальное поведение метода.",
                """
                    public static boolean containsNearbyDuplicate(int[] nums, int k) {
                        if (nums == null || k < 0) {
                            return false;
                        }
                        Set<Integer> window = new HashSet<>();
                        for (int i = 0; i < nums.length; i++) {
                            if (i > k) {
                                window.remove(nums[i - k - 1]);
                            }
                            if (!window.add(nums[i])) {
                                return true;
                            }
                        }
                        return false;
                    }
                    """)
        ));

        specs.put("algo-first-negative-index", List.of(
            new StepSpec("Проверить null-массив",
                "Если nums равен null, верните -1. Для остальных массивов, включая пустой, пока тоже возвращается заглушка -1.",
                """
                    public static int firstNegativeIndex(int[] nums) {
                        if (nums == null) {
                            return -1;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Пройти по индексам",
                "Добавьте цикл for (int i = 0; i < nums.length; i++) для просмотра элементов слева направо. Тело цикла пока пустое, метод возвращает заглушку -1.",
                """
                    public static int firstNegativeIndex(int[] nums) {
                        if (nums == null) {
                            return -1;
                        }
                        for (int i = 0; i < nums.length; i++) {
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Вернуть индекс отрицательного",
                "Если nums[i] < 0, сразу верните i — это индекс первого отрицательного элемента слева направо. Если цикл завершился без отрицательных, пока возвращается заглушка 0 — финальный возврат -1 добавим на следующем шаге.",
                """
                    public static int firstNegativeIndex(int[] nums) {
                        if (nums == null) {
                            return -1;
                        }
                        for (int i = 0; i < nums.length; i++) {
                            if (nums[i] < 0) {
                                return i;
                            }
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Завершить поиск",
                "Если цикл завершился без отрицательных элементов, верните -1. Метод возвращает индекс первого отрицательного элемента или -1, если его нет.",
                """
                    public static int firstNegativeIndex(int[] nums) {
                        if (nums == null) {
                            return -1;
                        }
                        for (int i = 0; i < nums.length; i++) {
                            if (nums[i] < 0) {
                                return i;
                            }
                        }
                        return -1;
                    }
                    """)
        ));

        specs.put("algo-reverse", List.of(
            new StepSpec("Завести накопитель",
                "Заведите накопитель ответа int result = 0, в котором перевёрнутое число будет собираться по одной цифре. Пока метод возвращает этот накопитель, то есть 0.",
                """
                    public static int reverse(int x) {
                        int result = 0;
                        return result;
                    }
                    """),
            new StepSpec("Взять последнюю цифру",
                "Получите последнюю цифру числа как digit = x % 10; остаток сохраняет знак, поэтому у -139 будет -9. Результат пока остаётся заглушкой 0.",
                """
                    public static int reverse(int x) {
                        int result = 0;
                        int digit = x % 10;
                        return result;
                    }
                    """),
            new StepSpec("Добавить цифру в результат",
                "Приклейте цифру в конец результата: result = result * 10 + digit. Цикла ещё нет, поэтому метод возвращает только последнюю цифру исходного числа.",
                """
                    public static int reverse(int x) {
                        int result = 0;
                        int digit = x % 10;
                        result = result * 10 + digit;
                        return result;
                    }
                    """),
            new StepSpec("Собрать все цифры в цикле",
                "Отбрасывайте обработанную цифру через x = x / 10 и повторяйте извлечение и накопление в цикле while (x != 0), пока цифры не закончатся. Пока возвращается заглушка 0 — готовый result вернём на следующем шаге.",
                """
                    public static int reverse(int x) {
                        int result = 0;
                        while (x != 0) {
                            int digit = x % 10;
                            result = result * 10 + digit;
                            x = x / 10;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть перевёрнутое число",
                "Верните result: знак сохраняется сам благодаря % и /, ведущие нули отбрасываются, а для x = 0 цикл не выполнится и вернётся 0. Это финальное поведение метода.",
                """
                    public static int reverse(int x) {
                        int result = 0;
                        while (x != 0) {
                            int digit = x % 10;
                            result = result * 10 + digit;
                            x = x / 10;
                        }
                        return result;
                    }
                    """)
        ));

        specs.put("algo-sum-digits", List.of(
            new StepSpec("Взять модуль в long",
                "Возьмите модуль числа в long: long value = Math.abs((long) n) — знак не мешает, а Integer.MIN_VALUE не переполнит abs. Пока метод возвращает заглушку 0.",
                """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        return 0;
                    }
                    """),
            new StepSpec("Завести сумму цифр",
                "Заведите int-накопитель int sum = 0 для суммы цифр, как в эталонном решении. Метод пока возвращает заглушку 0.",
                """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        int sum = 0;
                        return 0;
                    }
                    """),
            new StepSpec("Извлечь последнюю цифру",
                "Если value > 0, извлеките последнюю цифру: int digit = (int) (value % 10). Цикла и накопления ещё нет, метод возвращает заглушку 0.",
                """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        int sum = 0;
                        if (value > 0) {
                            int digit = (int) (value % 10);
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Прибавить цифру к сумме",
                "Прибавляйте извлечённую цифру к int-сумме: sum += digit. Пока без цикла метод вернёт сумму только последней цифры, а для n = 0 — 0.",
                """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        int sum = 0;
                        if (value > 0) {
                            int digit = (int) (value % 10);
                            sum += digit;
                        }
                        return sum;
                    }
                    """),
            new StepSpec("Пройти по всем цифрам",
                "Отбрасывайте последнюю цифру делением value /= 10 и повторяйте извлечение и сложение в цикле while (value > 0), пока число не станет нулём. Пока возвращается заглушка 0 — готовую сумму отдадим на следующем шаге.",
                """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        int sum = 0;
                        while (value > 0) {
                            int digit = (int) (value % 10);
                            sum += digit;
                            value /= 10;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть сумму цифр",
                "Когда value станет 0, верните sum; для n = 0 цикл не выполнится и вернётся 0. Знак числа на сумму не влияет, это финальное поведение метода.",
                """
                    public static int sumDigits(int n) {
                        long value = Math.abs((long) n);
                        int sum = 0;
                        while (value > 0) {
                            int digit = (int) (value % 10);
                            sum += digit;
                            value /= 10;
                        }
                        return sum;
                    }
                    """)
        ));

        specs.put("lc-median", List.of(
            new StepSpec("Упорядочить длины массивов",
                "Если nums1.length > nums2.length, поменяйте массивы местами, чтобы искать разделение в меньшем массиве X, а второй Y был длиннее. Метод пока возвращает заглушку 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        return 0.0;
                    }
                    """),
            new StepSpec("Задать границы поиска",
                "Заведите m и n как длины упорядоченных массивов, half = (m + n + 1) / 2 — столько элементов в левой половине, а также low = 0 и high = m. Метод пока возвращает заглушку 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        return 0.0;
                    }
                    """),
            new StepSpec("Вычислить доли разбиения",
                "В цикле while (low <= high) считайте partX = (low + high) / 2 — сколько элементов берём из X, и partY = half - partX — сколько из Y. На этом этапе цикл прерывается после первого расчёта, а метод возвращает заглушку 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        while (low <= high) {
                            int partX = (low + high) / 2;
                            int partY = half - partX;
                            break;
                        }
                        return 0.0;
                    }
                    """),
            new StepSpec("Взять границы X",
                "Вычислите границы X: maxLeftX = partX == 0 ? Integer.MIN_VALUE : nums1[partX - 1] и minRightX = partX == m ? Integer.MAX_VALUE : nums1[partX]. Метод пока возвращает заглушку 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        while (low <= high) {
                            int partX = (low + high) / 2;
                            int partY = half - partX;
                            int maxLeftX = partX == 0 ? Integer.MIN_VALUE : nums1[partX - 1];
                            int minRightX = partX == m ? Integer.MAX_VALUE : nums1[partX];
                            break;
                        }
                        return 0.0;
                    }
                    """),
            new StepSpec("Взять границы Y",
                "Так же вычислите границы Y: maxLeftY = partY == 0 ? Integer.MIN_VALUE : nums2[partY - 1] и minRightY = partY == n ? Integer.MAX_VALUE : nums2[partY]. Метод пока возвращает заглушку 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        while (low <= high) {
                            int partX = (low + high) / 2;
                            int partY = half - partX;
                            int maxLeftX = partX == 0 ? Integer.MIN_VALUE : nums1[partX - 1];
                            int minRightX = partX == m ? Integer.MAX_VALUE : nums1[partX];
                            int maxLeftY = partY == 0 ? Integer.MIN_VALUE : nums2[partY - 1];
                            int minRightY = partY == n ? Integer.MAX_VALUE : nums2[partY];
                            break;
                        }
                        return 0.0;
                    }
                    """),
            new StepSpec("Вернуть медиану при разделении",
                "Если maxLeftX <= minRightY и maxLeftY <= minRightX, разделение найдено: при чётной сумме m + n верните среднее двух центральных значений, иначе Math.max(maxLeftX, maxLeftY). Если на первой итерации цикла разделение не найдено, цикл прерывается и возвращается заглушка 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        while (low <= high) {
                            int partX = (low + high) / 2;
                            int partY = half - partX;
                            int maxLeftX = partX == 0 ? Integer.MIN_VALUE : nums1[partX - 1];
                            int minRightX = partX == m ? Integer.MAX_VALUE : nums1[partX];
                            int maxLeftY = partY == 0 ? Integer.MIN_VALUE : nums2[partY - 1];
                            int minRightY = partY == n ? Integer.MAX_VALUE : nums2[partY];
                            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                                if ((m + n) % 2 == 0) {
                                    return ((double) Math.max(maxLeftX, maxLeftY)
                                        + Math.min(minRightX, minRightY)) / 2.0;
                                }
                                return Math.max(maxLeftX, maxLeftY);
                            }
                            break;
                        }
                        return 0.0;
                    }
                    """),
            new StepSpec("Сдвигать границы поиска",
                "Если maxLeftX > minRightY, из X взято слишком много — сдвиньте high = partX - 1, иначе low = partX + 1. Бинарный поиск находит разделение и возвращает медиану; после цикла пока возвращается заглушка 0.0.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        while (low <= high) {
                            int partX = (low + high) / 2;
                            int partY = half - partX;
                            int maxLeftX = partX == 0 ? Integer.MIN_VALUE : nums1[partX - 1];
                            int minRightX = partX == m ? Integer.MAX_VALUE : nums1[partX];
                            int maxLeftY = partY == 0 ? Integer.MIN_VALUE : nums2[partY - 1];
                            int minRightY = partY == n ? Integer.MAX_VALUE : nums2[partY];
                            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                                if ((m + n) % 2 == 0) {
                                    return ((double) Math.max(maxLeftX, maxLeftY)
                                        + Math.min(minRightX, minRightY)) / 2.0;
                                }
                                return Math.max(maxLeftX, maxLeftY);
                            } else if (maxLeftX > minRightY) {
                                high = partX - 1;
                            } else {
                                low = partX + 1;
                            }
                        }
                        return 0.0;
                    }
                    """),
            new StepSpec("Бросить исключение после цикла",
                "После цикла бросьте new IllegalArgumentException() — для корректных входов сюда попасть нельзя. Это финальное поведение метода.",
                """
                    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
                        if (nums1.length > nums2.length) {
                            int[] temp = nums1;
                            nums1 = nums2;
                            nums2 = temp;
                        }
                        int m = nums1.length;
                        int n = nums2.length;
                        int half = (m + n + 1) / 2;
                        int low = 0;
                        int high = m;
                        while (low <= high) {
                            int partX = (low + high) / 2;
                            int partY = half - partX;
                            int maxLeftX = partX == 0 ? Integer.MIN_VALUE : nums1[partX - 1];
                            int minRightX = partX == m ? Integer.MAX_VALUE : nums1[partX];
                            int maxLeftY = partY == 0 ? Integer.MIN_VALUE : nums2[partY - 1];
                            int minRightY = partY == n ? Integer.MAX_VALUE : nums2[partY];
                            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                                if ((m + n) % 2 == 0) {
                                    return ((double) Math.max(maxLeftX, maxLeftY)
                                        + Math.min(minRightX, minRightY)) / 2.0;
                                }
                                return Math.max(maxLeftX, maxLeftY);
                            } else if (maxLeftX > minRightY) {
                                high = partX - 1;
                            } else {
                                low = partX + 1;
                            }
                        }
                        throw new IllegalArgumentException();
                    }
                    """)
        ));

        specs.put("lc-pascal", List.of(
            new StepSpec("Проверить numRows и создать список",
                "Если numRows <= 0, верните пустой список; для положительного значения создайте List<List<Integer>> result = new ArrayList<>(). Пока метод возвращает этот пустой result.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        return result;
                    }
                    """),
            new StepSpec("Открыть внешний цикл по строкам",
                "В цикле for (int row = 0; row < numRows; row++) создавайте пустую строку List<Integer> current = new ArrayList<>(). Строки пока не добавляются в result, поэтому метод возвращает пустой список.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        for (int row = 0; row < numRows; row++) {
                            List<Integer> current = new ArrayList<>();
                        }
                        return result;
                    }
                    """),
            new StepSpec("Пройти по столбцам строки",
                "Добавьте внутренний цикл for (int col = 0; col <= row; col++) по элементам текущей строки. Строка пока остаётся пустой, а result — пустым списком.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        for (int row = 0; row < numRows; row++) {
                            List<Integer> current = new ArrayList<>();
                            for (int col = 0; col <= row; col++) {
                            }
                        }
                        return result;
                    }
                    """),
            new StepSpec("Заполнить края строки единицами",
                "Если col == 0 || col == row, добавляйте в current единицу. Средние элементы ещё не считаются, а готовые строки не складываются в result, поэтому метод возвращает пустой список.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        for (int row = 0; row < numRows; row++) {
                            List<Integer> current = new ArrayList<>();
                            for (int col = 0; col <= row; col++) {
                                if (col == 0 || col == row) {
                                    current.add(1);
                                }
                            }
                        }
                        return result;
                    }
                    """),
            new StepSpec("Заполнить внутренние ячейки нулями",
                "Иначе для внутренних ячеек добавляйте в current 0-заглушку — строки в result ещё не добавлены, поэтому result.get(row - 1) пока не вызываем. Готовые строки в ответ не складываются, метод возвращает пустой список.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        for (int row = 0; row < numRows; row++) {
                            List<Integer> current = new ArrayList<>();
                            for (int col = 0; col <= row; col++) {
                                if (col == 0 || col == row) {
                                    current.add(1);
                                } else {
                                    current.add(0);
                                }
                            }
                        }
                        return result;
                    }
                    """),
            new StepSpec("Собрать строки треугольника",
                "После внутреннего цикла добавляйте готовую строку в ответ через result.add(current), а для внутренних ячеек берите предыдущую строку result.get(row - 1) и складывайте previous.get(col - 1) + previous.get(col). Возврат пока заглушка — пустой список; финальный return result будет на следующем шаге.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        for (int row = 0; row < numRows; row++) {
                            List<Integer> current = new ArrayList<>();
                            for (int col = 0; col <= row; col++) {
                                if (col == 0 || col == row) {
                                    current.add(1);
                                } else {
                                    List<Integer> previous = result.get(row - 1);
                                    current.add(previous.get(col - 1) + previous.get(col));
                                }
                            }
                            result.add(current);
                        }
                        return List.of();
                    }
                    """),
            new StepSpec("Вернуть треугольник Паскаля",
                "После внешнего цикла верните result. Метод возвращает первые numRows строк треугольника Паскаля, для numRows = 0 — пустой список.",
                """
                    public static List<List<Integer>> generate(int numRows) {
                        if (numRows <= 0) {
                            return List.of();
                        }
                        List<List<Integer>> result = new ArrayList<>();
                        for (int row = 0; row < numRows; row++) {
                            List<Integer> current = new ArrayList<>();
                            for (int col = 0; col <= row; col++) {
                                if (col == 0 || col == row) {
                                    current.add(1);
                                } else {
                                    List<Integer> previous = result.get(row - 1);
                                    current.add(previous.get(col - 1) + previous.get(col));
                                }
                            }
                            result.add(current);
                        }
                        return result;
                    }
                    """)
        ));

        specs.put("lc-single-number", List.of(
            new StepSpec("Завести result",
                "Заведите int result = 0 — нейтральный элемент для XOR. Пока метод возвращает этот накопитель, то есть 0.",
                """
                    public static int singleNumber(int[] nums) {
                        int result = 0;
                        return result;
                    }
                    """),
            new StepSpec("Сложить все числа через XOR",
                "Пройдите по массиву циклом for (int num : nums) и на каждом шаге выполняйте result ^= num. Одинаковые пары взаимно уничтожатся, но возврат пока заглушка 0 — готовый result отдадим на следующем шаге.",
                """
                    public static int singleNumber(int[] nums) {
                        int result = 0;
                        for (int num : nums) {
                            result ^= num;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть одиночное число",
                "Верните result: по свойству a ^ a = 0 одинаковые пары обнуляются, а одиночное число остаётся. Это финальное поведение метода.",
                """
                    public static int singleNumber(int[] nums) {
                        int result = 0;
                        for (int num : nums) {
                            result ^= num;
                        }
                        return result;
                    }
                    """)
        ));

        specs.put("os-employee-departments", List.of(
            new StepSpec("Преобразовать сотрудников в отделы",
                "Откройте поток employees.stream() и извлеките отдел каждого сотрудника через .map(employee -> employee.department). Поток ещё не собирается в список, поэтому метод возвращает пустой список-заглушку.",
                """
                    public static List<String> departments(List<Employee> employees) {
                        employees.stream()
                            .map(employee -> employee.department);
                        return List.of();
                    }
                    """),
            new StepSpec("Убрать повторяющиеся отделы",
                "Добавьте к потоку .distinct(), чтобы повторяющиеся отделы исчезли. Результат пока не собирается, метод возвращает пустой список-заглушку.",
                """
                    public static List<String> departments(List<Employee> employees) {
                        employees.stream()
                            .map(employee -> employee.department)
                            .distinct();
                        return List.of();
                    }
                    """),
            new StepSpec("Отсортировать отделы",
                "Добавьте .sorted(), чтобы уникальные отделы шли по алфавиту. Поток всё ещё не собран, метод возвращает пустой список-заглушку.",
                """
                    public static List<String> departments(List<Employee> employees) {
                        employees.stream()
                            .map(employee -> employee.department)
                            .distinct()
                            .sorted();
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать список отделов",
                "Соберите поток через .toList() и верните результат. Пустой список сотрудников даст пустой список отделов.",
                """
                    public static List<String> departments(List<Employee> employees) {
                        return employees.stream()
                            .map(employee -> employee.department)
                            .distinct()
                            .sorted()
                            .toList();
                    }
                    """)
        ));

        specs.put("os-student-count-by-subject", List.of(
            new StepSpec("Открыть поток и groupingBy",
                "Откройте students.stream() и вызовите .collect(Collectors.groupingBy(...)) с временным классификатором по самому студенту. Готовую таблицу пока не возвращаем — метод отдаёт пустую заглушку Map.of().",
                """
                    public static Map<String, Long> countBySubject(List<Student> students) {
                        students.stream()
                            .collect(Collectors.groupingBy(student -> student));
                        return Map.of();
                    }
                    """),
            new StepSpec("Выбрать ключом предмет",
                "Сделайте классификатором поле предмета: student -> student.subject. Метод по-прежнему возвращает пустую Map-заглушку.",
                """
                    public static Map<String, Long> countBySubject(List<Student> students) {
                        students.stream()
                            .collect(Collectors.groupingBy(student -> student.subject));
                        return Map.of();
                    }
                    """),
            new StepSpec("Задать TreeMap как фабрику",
                "Передайте в groupingBy фабрику Map — TreeMap::new, чтобы предметы шли по алфавиту, а downstream пока оставьте Collectors.toList(). Возвращается пустая заглушка Map.of().",
                """
                    public static Map<String, Long> countBySubject(List<Student> students) {
                        students.stream()
                            .collect(Collectors.groupingBy(
                                student -> student.subject,
                                TreeMap::new,
                                Collectors.toList()));
                        return Map.of();
                    }
                    """),
            new StepSpec("Считать количество через counting",
                "Замените downstream на Collectors.counting(), чтобы значениями стали Long с количеством студентов по предмету. Метод всё ещё возвращает пустую заглушку Map.of().",
                """
                    public static Map<String, Long> countBySubject(List<Student> students) {
                        students.stream()
                            .collect(Collectors.groupingBy(
                                student -> student.subject,
                                TreeMap::new,
                                Collectors.counting()));
                        return Map.of();
                    }
                    """),
            new StepSpec("Вернуть таблицу подсчётов",
                "Верните собранную из потока Map<String, Long>; для пустого входа получится пустая TreeMap.",
                """
                    public static Map<String, Long> countBySubject(List<Student> students) {
                        return students.stream()
                            .collect(Collectors.groupingBy(
                                student -> student.subject,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """)
        ));

        specs.put("os-user-names", List.of(
            new StepSpec("Открыть поток пользователей",
                "Откройте users.stream(). Пока поток не преобразуется и не собирается, метод возвращает пустой список-заглушку.",
                """
                    public static List<String> userNames(List<User> users) {
                        users.stream();
                        return List.of();
                    }
                    """),
            new StepSpec("Извлечь имена пользователей",
                "Преобразуйте каждого пользователя в имя через .map(user -> user.name). Результат пока не собирается, метод возвращает пустой список-заглушку.",
                """
                    public static List<String> userNames(List<User> users) {
                        users.stream()
                            .map(user -> user.name);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать имена в список",
                "Соберите поток строк через .toList() и верните результат; пустой список пользователей даст пустой список имён.",
                """
                    public static List<String> userNames(List<User> users) {
                        return users.stream()
                            .map(user -> user.name)
                            .toList();
                    }
                    """)
        ));

        specs.put("os-user-sort-names-by-age", List.of(
            new StepSpec("Создать компаратор по возрасту и имени",
                "Создайте компаратор Comparator.comparingInt((User user) -> user.age).thenComparing(user -> user.name). Метод пока возвращает пустой список-заглушку.",
                """
                    public static List<String> namesByAge(List<User> users) {
                        Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age)
                            .thenComparing(user -> user.name);
                        return List.of();
                    }
                    """),
            new StepSpec("Отсортировать поток пользователей",
                "Откройте users.stream() и отсортируйте пользователей через .sorted(comparator). Поток ещё не отображается в имена и не собирается, метод возвращает пустой список-заглушку.",
                """
                    public static List<String> namesByAge(List<User> users) {
                        Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age)
                            .thenComparing(user -> user.name);
                        users.stream()
                            .sorted(comparator);
                        return List.of();
                    }
                    """),
            new StepSpec("Извлечь имена в порядке сортировки",
                "Добавьте .map(user -> user.name), чтобы получить имена уже в отсортированном порядке. Список пока не собирается, метод возвращает пустой список-заглушку.",
                """
                    public static List<String> namesByAge(List<User> users) {
                        Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age)
                            .thenComparing(user -> user.name);
                        users.stream()
                            .sorted(comparator)
                            .map(user -> user.name);
                        return List.of();
                    }
                    """),
            new StepSpec("Собрать отсортированные имена",
                "Соберите результат через .toList() и верните его; пустой список пользователей даст пустой результат.",
                """
                    public static List<String> namesByAge(List<User> users) {
                        Comparator<User> comparator = Comparator.comparingInt((User user) -> user.age)
                            .thenComparing(user -> user.name);
                        return users.stream()
                            .sorted(comparator)
                            .map(user -> user.name)
                            .toList();
                    }
                    """)
        ));

        specs.put("stream-group-by-length", List.of(
            new StepSpec("Проверить вход на null",
                "Если words равен null, верните пустую TreeMap. Для любого входа на этом этапе метод возвращает пустую TreeMap-заглушку.",
                """
                    public static Map<Integer, List<String>> groupByLength(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Открыть поток слов",
                "Откройте поток words.stream(). Поток пока не собирается, метод возвращает пустую TreeMap-заглушку.",
                """
                    public static Map<Integer, List<String>> groupByLength(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        words.stream();
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Сгруппировать слова по длине",
                "Сгруппируйте слова через Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()), но результат пока не возвращайте — отдайте пустую TreeMap-заглушку.",
                """
                    public static Map<Integer, List<String>> groupByLength(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        words.stream()
                            .collect(Collectors.groupingBy(
                                String::length,
                                TreeMap::new,
                                Collectors.toList()));
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Вернуть группы по длине",
                "Верните собранную Map: ключи-длины идут по возрастанию, слова внутри групп сохраняют порядок входа, а пустая строка попадает в группу 0.",
                """
                    public static Map<Integer, List<String>> groupByLength(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        return words.stream()
                            .collect(Collectors.groupingBy(
                                String::length,
                                TreeMap::new,
                                Collectors.toList()));
                    }
                    """)
        ));

        specs.put("stream-word-count", List.of(
            new StepSpec("Проверить слова на null",
                "Если words равен null, верните пустую TreeMap. Для любого входа пока возвращается пустая TreeMap-заглушка.",
                """
                    public static Map<String, Long> countWords(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Открыть поток слов",
                "Откройте поток words.stream(). Поток пока не собирается, метод возвращает пустую TreeMap-заглушку.",
                """
                    public static Map<String, Long> countWords(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        words.stream();
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Сгруппировать слова с подсчётом",
                "Примените Collectors.groupingBy(word -> word, TreeMap::new, Collectors.counting()), но результат пока не возвращайте — отдайте пустую TreeMap-заглушку.",
                """
                    public static Map<String, Long> countWords(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        words.stream()
                            .collect(Collectors.groupingBy(
                                word -> word,
                                TreeMap::new,
                                Collectors.counting()));
                        return new TreeMap<>();
                    }
                    """),
            new StepSpec("Вернуть частоты слов",
                "Верните собранную Map: ключи идут по алфавиту, значения типа Long содержат частоты слов, пустой список даёт пустую таблицу.",
                """
                    public static Map<String, Long> countWords(List<String> words) {
                        if (words == null) {
                            return new TreeMap<>();
                        }
                        return words.stream()
                            .collect(Collectors.groupingBy(
                                word -> word,
                                TreeMap::new,
                                Collectors.counting()));
                    }
                    """)
        ));

        specs.put("tree-depth-of-value", List.of(
            new StepSpec("Вызвать поиск с глубиной 0",
                "Публичный метод должен возвращать find(root, target, 0) — корень имеет глубину 0. Добавьте вспомогательный метод find-заглушку, который пока всегда возвращает -1.",
                """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        return -1;
                    }
                    """),
            new StepSpec("Добавить проверку на null",
                "В методе find, если node == null, верните -1 — значения в этой ветке нет. Для остальных узлов пока возвращается заглушка -1.",
                """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        if (node == null) {
                            return -1;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Проверить совпадение значения",
                "Если node.val == target, сразу верните переданную глубину depth — это глубина найденного узла. Если значение не совпало, пока возвращается заглушка -1.",
                """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        if (node == null) {
                            return -1;
                        }
                        if (node.val == target) {
                            return depth;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Искать в левом поддереве",
                "Иначе рекурсивно ищите значение в левом поддереве: int left = find(node.left, target, depth + 1), и верните полученный left. Правая ветка пока не просматривается.",
                """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        if (node == null) {
                            return -1;
                        }
                        if (node.val == target) {
                            return depth;
                        }
                        int left = find(node.left, target, depth + 1);
                        return left;
                    }
                    """),
            new StepSpec("Вернуть результат из левой ветки",
                "Если left != -1, верните left — нашли слева, правую ветку можно не смотреть. Если слева значения нет, пока возвращается заглушка -1.",
                """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        if (node == null) {
                            return -1;
                        }
                        if (node.val == target) {
                            return depth;
                        }
                        int left = find(node.left, target, depth + 1);
                        if (left != -1) {
                            return left;
                        }
                        return -1;
                    }
                    """),
            new StepSpec("Искать в правом поддереве",
                "Иначе верните find(node.right, target, depth + 1) — глубину из правой ветки или -1, если значения нет во всём дереве. Это финальное поведение метода.",
                """
                    public static int depthOfValue(TreeNode root, int target) {
                        return find(root, target, 0);
                    }

                    private static int find(TreeNode node, int target, int depth) {
                        if (node == null) {
                            return -1;
                        }
                        if (node.val == target) {
                            return depth;
                        }
                        int left = find(node.left, target, depth + 1);
                        if (left != -1) {
                            return left;
                        }
                        return find(node.right, target, depth + 1);
                    }
                    """)
        ));

        specs.put("tree-max-bst", List.of(
            new StepSpec("Проверить пустое дерево",
                "Если root равен null, верните 0 — пустое дерево отдельный случай. Для непустого дерева пока тоже возвращается заглушка 0.",
                """
                    public static int maxBst(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Завести указатель на узел",
                "Заведите указатель TreeNode node = root для спуска по дереву. Метод пока возвращает заглушку 0.",
                """
                    public static int maxBst(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        TreeNode node = root;
                        return 0;
                    }
                    """),
            new StepSpec("Спускаться вправо до конца",
                "Пока node.right != null, спускайтесь вправо: node = node.right — в BST справа только большие значения. Возвращайте пока заглушку 0.",
                """
                    public static int maxBst(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        TreeNode node = root;
                        while (node.right != null) {
                            node = node.right;
                        }
                        return 0;
                    }
                    """),
            new StepSpec("Вернуть максимум BST",
                "Верните node.val — значение самого правого узла, то есть максимум BST. Для пустого дерева возвращается 0.",
                """
                    public static int maxBst(TreeNode root) {
                        if (root == null) {
                            return 0;
                        }
                        TreeNode node = root;
                        while (node.right != null) {
                            node = node.right;
                        }
                        return node.val;
                    }
                    """)
        ));
    }
}
