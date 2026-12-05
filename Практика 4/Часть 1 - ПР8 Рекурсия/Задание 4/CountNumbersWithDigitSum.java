import java.math.BigInteger;
import java.util.Scanner;

/**
 * Считает количество k-значных натуральных чисел,
 * сумма цифр которых равна s.
 * Первую цифру выбираем из 1..9, остальные — из 0..9.
 */
public class CountNumbersWithDigitSum {
    public static BigInteger countKDigitNumbers(int k, int s) {
        if (k <= 0 || s < 0 || s > 9L * k) {
            return BigInteger.ZERO;
        }
        return count(k, s, true);
    }

    private static BigInteger count(int digitsLeft, int sumLeft, boolean firstDigit) {
        if (digitsLeft == 0) {
            return sumLeft == 0 ? BigInteger.ONE : BigInteger.ZERO;
        }
        if (sumLeft < 0 || sumLeft > 9L * digitsLeft) {
            return BigInteger.ZERO;
        }

        int firstAllowedDigit = firstDigit ? 1 : 0;
        BigInteger total = BigInteger.ZERO;
        for (int digit = firstAllowedDigit; digit <= 9; digit++) {
            total = total.add(count(digitsLeft - 1, sumLeft - digit, false));
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество цифр k: ");
        int k = scanner.nextInt();
        System.out.print("Введите требуемую сумму цифр s: ");
        int s = scanner.nextInt();

        System.out.println("Количество подходящих чисел: " + countKDigitNumbers(k, s));
    }
}
