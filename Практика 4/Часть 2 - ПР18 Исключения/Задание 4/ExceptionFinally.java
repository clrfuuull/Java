import java.util.Scanner;

/** Вариант задания 2 с блоком finally. */
public class ExceptionFinally {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter an integer: ");
            String input = scanner.next();
            int value = Integer.parseInt(input);
            System.out.println("2 / " + value + " = " + (2 / value));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль.");
        } finally {
            System.out.println("Блок finally выполнен.");
        }
    }
}
