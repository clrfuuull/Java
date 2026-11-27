import java.util.Random;

/** Измеряет секундомером сортировку выбором массива из 100 000 чисел. */
public class SelectionSortTiming {
    private static final int ARRAY_SIZE = 100_000;

    public static void main(String[] args) {
        int size = ARRAY_SIZE;
        if (args.length > 0) {
            try {
                size = Integer.parseInt(args[0]);
                if (size < 1) throw new NumberFormatException();
            } catch (NumberFormatException e) {
                System.out.println("Размер массива должен быть положительным целым числом.");
                return;
            }
        }
        int[] values = new int[size];
        Random random = new Random(42);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(1_000_000);
        }

        StopWatch watch = new StopWatch();
        watch.start();
        selectionSort(values);
        watch.stop();

        System.out.println("Количество элементов: " + values.length);
        System.out.println("Время сортировки выбором: " + watch.getElapsedTime() + " мс");
        System.out.println("Первые 10 элементов после сортировки:");
        for (int i = 0; i < Math.min(10, values.length); i++) {
            System.out.print(values[i] + (i == 9 ? "\n" : " "));
        }
    }

    private static void selectionSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) minIndex = j;
            }
            int temporary = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temporary;
        }
    }
}
