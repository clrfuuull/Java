import java.util.Scanner;

/** Проверяет простоту числа рекурсивным перебором делителей. */
public class PrimeCheckRecursive {
    public static boolean isPrime(long number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        return isPrime(number, 3);
    }

    private static boolean isPrime(long number, long divisor) {
        // Эквивалент divisor * divisor > number, но без риска переполнения.
        if (divisor > number / divisor) {
            return true;
        }
        if (number % divisor == 0) {
            return false;
        }
        return isPrime(number, divisor + 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите натуральное число n > 1: ");
        long number = scanner.nextLong();
        System.out.println(isPrime(number) ? "YES" : "NO");
    }
}
