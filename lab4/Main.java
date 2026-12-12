import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private final String applicationTitle;
    private final Scanner scanner;

    private List<String> words;
    private List<Integer> numbers;
    private List<int[]> arrays;
    private List<List<Integer>> integerLists;

    public Main() {
        applicationTitle = "Лабораторная работа №4 — обобщенные типы";
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main application = new Main();
        application.run();
    }

    private void run() {
        printHeader();
        demonstrateBox();
        demonstrateComparable();
        demonstrateMaximum();
        readGenericTaskData();
        demonstrateFunction();
        demonstrateFilter();
        demonstrateReduce();
        demonstrateCollect();
        System.out.println("\nВсе задачи варианта 2 выполнены.");
    }

    private void printHeader() {
        System.out.println("====================================================");
        System.out.println(applicationTitle);
        System.out.println("Вариант 2");
        System.out.println("Все исходные данные вводятся с клавиатуры.");
        System.out.println("====================================================");
        System.out.println(this);
    }

    private void demonstrateBox() {
        printSection("ЗАДАНИЕ 1.1. ОБОБЩЕННАЯ КОРОБКА");
        Box<Integer> box = new Box<>();
        System.out.println("Создана пустая коробка: " + box);
        System.out.println("Коробка пуста: " + box.isEmpty());

        int value = readInt("Введите целое число для помещения в коробку (пример из задания — 3): ");
        box.put(value);
        System.out.println("После помещения значения: " + box);
        System.out.println("Коробка заполнена: " + box.isFull());
        System.out.println("Значение без извлечения: " + box.get());

        try {
            box.put(value);
        } catch (IllegalStateException exception) {
            System.out.println("Проверка исключения: " + exception.getMessage());
        }

        extractAndPrint(box);
        System.out.println("После извлечения коробка пуста: " + box.isEmpty());
        System.out.println("Состояние коробки: " + box);
    }

    private void extractAndPrint(Box<Integer> box) {
        System.out.println("Коробка передана в отдельный метод.");
        Integer extractedValue = box.take();
        System.out.println("Извлеченное значение: " + extractedValue);
    }

    private void demonstrateComparable() {
        printSection("ЗАДАНИЕ 1.3. СРАВНИМОЕ");
        double firstNumber = readDouble("Введите первое число для сравнения: ");
        double secondNumber = readDouble("Введите второе число для сравнения: ");

        ComparableValue first = new ComparableValue(firstNumber);
        ComparableValue second = new ComparableValue(secondNumber);

        System.out.println("Первый объект: " + first);
        System.out.println("Второй объект: " + second);
        int result = first.compare(second);
        System.out.println("Результат compare(): " + result);
        System.out.println("1 — первое значение больше, 0 — равны, -1 — первое значение меньше.");
    }

    private void demonstrateMaximum() {
        printSection("ЗАДАНИЕ 2.2. ПОИСК МАКСИМУМА");
        BoxAnalyzer analyzer = new BoxAnalyzer("Поиск максимального числового значения");
        System.out.println(analyzer);

        int count = readIntInRange("Сколько коробок с числами создать? ", 1, 50);
        List<Box<? extends Number>> boxes = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.println("Коробка №" + (i + 1) + ". Выберите тип числа:");
            System.out.println("1 — Integer, 2 — Long, 3 — Float, 4 — Double");
            int type = readIntInRange("Ваш выбор: ", 1, 4);

            switch (type) {
                case 1:
                    boxes.add(new Box<Integer>(readInt("Введите целое число: ")));
                    break;
                case 2:
                    boxes.add(new Box<Long>(readLong("Введите число типа Long: ")));
                    break;
                case 3:
                    boxes.add(new Box<Float>(readFloat("Введите число типа Float: ")));
                    break;
                case 4:
                    boxes.add(new Box<Double>(readDouble("Введите число типа Double: ")));
                    break;
                default:
                    throw new IllegalStateException("Недопустимый тип числа.");
            }
        }

        System.out.println("Создано коробок: " + boxes.size());
        System.out.println("Максимальное значение: " + analyzer.findMaximum(boxes));
    }

    private void readGenericTaskData() {
        printSection("ВВОД ДАННЫХ ДЛЯ ЗАДАНИЯ 3");
        System.out.println("Для демонстрации методов используются примеры из условия.");
        words = readStringList(3, "Введите три строки", new String[]{"qwerty", "asdfg", "zx"});
        numbers = readIntegerList(3, "Введите три целых числа", new int[]{1, -3, 7});
        arrays = readIntArrays();
        integerLists = convertArraysToLists(arrays);
    }

    private void demonstrateFunction() {
        printSection("ЗАДАНИЕ 3.1. ФУНКЦИЯ");
        FunctionTask task = new FunctionTask("Применение функции к каждому элементу списка");
        System.out.println(task);

        List<Integer> lengths = task.applyToAll(words, String::length);
        System.out.println("Длины строк " + words + ": " + lengths);

        List<Long> absoluteValues = task.applyToAll(numbers, value -> Math.abs((long) value));
        System.out.println("Числа после замены отрицательных на положительные " + numbers + ": " + absoluteValues);

        List<Integer> maximums = task.applyToAll(arrays, array -> {
            int maximum = array[0];
            for (int value : array) {
                if (value > maximum) {
                    maximum = value;
                }
            }
            return maximum;
        });
        System.out.println("Максимумы исходных массивов " + formatArrays(arrays) + ": " + maximums);
    }

    private void demonstrateFilter() {
        printSection("ЗАДАНИЕ 3.2. ФИЛЬТР");
        FilterTask task = new FilterTask("Отбор элементов по условию");
        System.out.println(task);

        List<String> longWords = task.filter(words, word -> word.length() >= 3);
        System.out.println("Строки длиной не менее трех символов: " + longWords);

        List<Integer> nonPositiveNumbers = task.filter(numbers, value -> value <= 0);
        System.out.println("Числа после удаления положительных элементов: " + nonPositiveNumbers);

        List<int[]> arraysWithoutPositive = task.filter(arrays, array -> {
            for (int value : array) {
                if (value > 0) {
                    return false;
                }
            }
            return true;
        });
        System.out.println("Массивы без положительных элементов: " + formatArrays(arraysWithoutPositive));
    }

    private void demonstrateReduce() {
        printSection("ЗАДАНИЕ 3.3. СОКРАЩЕНИЕ");
        ReduceTask task = new ReduceTask("Сведение списка к одному значению");
        System.out.println(task);

        String combined = task.reduce(words, "", (left, right) -> left + right);
        System.out.println("Объединенная строка: " + combined);

        Integer sum = task.reduce(numbers, 0, Integer::sum);
        System.out.println("Сумма чисел " + numbers + ": " + sum);

        List<Integer> sizes = new FunctionTask("Подсчет размеров вложенных списков")
                .applyToAll(integerLists, list -> list.size());
        Integer totalElements = task.reduce(sizes, 0, Integer::sum);
        System.out.println("Количество элементов во всех вложенных списках: " + totalElements);

        String emptyStringResult = task.reduce(Collections.<String>emptyList(), "", (left, right) -> left + right);
        Integer emptyNumberResult = task.reduce(Collections.<Integer>emptyList(), 0, Integer::sum);
        System.out.println("Проверка пустого списка строк: \"" + emptyStringResult + "\"");
        System.out.println("Проверка пустого списка чисел: " + emptyNumberResult);
    }

    private void demonstrateCollect() {
        printSection("ЗАДАНИЕ 3.4. КОЛЛЕКЦИОНИРОВАНИЕ");
        CollectTask task = new CollectTask("Формирование результирующих коллекций");
        System.out.println(task);

        List<Integer> valuesForGroups = readNonZeroIntegerList(3,
                "Введите три ненулевых целых числа для разделения на положительные и отрицательные",
                new int[]{1, -3, 7});
        List<List<Integer>> numberGroups = task.collect(
                valuesForGroups,
                () -> {
                    List<List<Integer>> result = new ArrayList<>();
                    result.add(new ArrayList<Integer>());
                    result.add(new ArrayList<Integer>());
                    return result;
                },
                (groups, value) -> groups.get(value > 0 ? 0 : 1).add(value)
        );
        System.out.println("Положительные числа: " + numberGroups.get(0));
        System.out.println("Отрицательные числа: " + numberGroups.get(1));

        List<String> stringsByLength = readStringList(4,
                "Введите четыре строки для группировки по длине",
                new String[]{"qwerty", "asdfg", "zx", "qw"});
        Map<Integer, List<String>> groupedByLength = task.collect(
                stringsByLength,
                LinkedHashMap::new,
                (groups, value) -> groups.computeIfAbsent(value.length(), key -> new ArrayList<String>()).add(value)
        );
        System.out.println("Строки, сгруппированные по длине: " + groupedByLength);

        List<String> stringsForSet = readStringList(4,
                "Введите четыре строки для создания набора без повторений",
                new String[]{"qwerty", "asdfg", "qwerty", "qw"});
        Set<String> uniqueStrings = task.collect(stringsForSet, LinkedHashSet::new, Set::add);
        System.out.println("Набор без одинаковых элементов: " + uniqueStrings);
    }

    private List<String> readStringList(int count, String title, String[] examples) {
        System.out.println("\n" + title + " (в условии пример: " + Arrays.toString(examples) + "):");
        List<String> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            result.add(readNonEmptyLine("Строка №" + (i + 1) + ": "));
        }
        return result;
    }

    private List<Integer> readIntegerList(int count, String title, int[] examples) {
        System.out.println("\n" + title + " (в условии пример: " + Arrays.toString(examples) + "):");
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            result.add(readInt("Число №" + (i + 1) + ": "));
        }
        return result;
    }

    private List<Integer> readNonZeroIntegerList(int count, String title, int[] examples) {
        System.out.println("\n" + title + " (пример: " + Arrays.toString(examples) + "):");
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int value;
            do {
                value = readInt("Число №" + (i + 1) + " (не равно 0): ");
                if (value == 0) {
                    System.out.println("Ноль не относится ни к положительным, ни к отрицательным числам. Введите другое значение.");
                }
            } while (value == 0);
            result.add(value);
        }
        return result;
    }

    private List<int[]> readIntArrays() {
        System.out.println("\nВвод массивов целых чисел для задач «Функция» и «Фильтр».");
        int arrayCount = readIntInRange("Количество массивов: ", 1, 20);
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < arrayCount; i++) {
            int length = readIntInRange("Количество элементов в массиве №" + (i + 1) + ": ", 1, 50);
            int[] array = new int[length];
            for (int j = 0; j < length; j++) {
                array[j] = readInt("Массив №" + (i + 1) + ", элемент №" + (j + 1) + ": ");
            }
            result.add(array);
        }
        return result;
    }

    private List<List<Integer>> convertArraysToLists(List<int[]> source) {
        List<List<Integer>> result = new ArrayList<>();
        for (int[] array : source) {
            List<Integer> row = new ArrayList<>();
            for (int value : array) {
                row.add(value);
            }
            result.add(row);
        }
        return result;
    }

    private String formatArrays(List<int[]> source) {
        List<String> result = new ArrayList<>();
        for (int[] array : source) {
            result.add(Arrays.toString(array));
        }
        return result.toString();
    }

    private int readInt(String prompt) {
        while (true) {
            String input = readNonEmptyLine(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: необходимо ввести целое число.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            String input = readNonEmptyLine(prompt);
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: необходимо ввести целое число типа Long.");
            }
        }
    }

    private float readFloat(String prompt) {
        while (true) {
            String input = readNonEmptyLine(prompt).replace(',', '.');
            try {
                float value = Float.parseFloat(input);
                if (Float.isFinite(value)) {
                    return value;
                }
                System.out.println("Ошибка: число должно быть конечным.");
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: необходимо ввести вещественное число.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String input = readNonEmptyLine(prompt).replace(',', '.');
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value)) {
                    return value;
                }
                System.out.println("Ошибка: число должно быть конечным.");
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: необходимо ввести вещественное число.");
            }
        }
    }

    private int readIntInRange(String prompt, int minimum, int maximum) {
        while (true) {
            int value = readInt(prompt);
            if (value >= minimum && value <= maximum) {
                return value;
            }
            System.out.println("Введите число от " + minimum + " до " + maximum + ".");
        }
    }

    private String readNonEmptyLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Ввод не должен быть пустым.");
        }
    }

    private void printSection(String title) {
        System.out.println("\n----------------------------------------------------");
        System.out.println(title);
        System.out.println("----------------------------------------------------");
    }

    @Override
    public String toString() {
        return "Приложение{" + applicationTitle + "}";
    }
}
