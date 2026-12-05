import java.util.Scanner;

/** Вычисляет сумму цифр числа только с помощью рекурсии и целочисленной арифметики. */
public class SumOfDigitsRecursive {
    public static long sumDigits(long number) {
        if (number < 0) {
            throw new IllegalArgumentException("Число должно быть натуральным или нулём");
        }
        if (number < 10) {
            return number;
        }
        return number % 10 + sumDigits(number / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите натуральное число N: ");
        long number = scanner.nextLong();
        System.out.println("Сумма цифр: " + sumDigits(number));
    }
}
