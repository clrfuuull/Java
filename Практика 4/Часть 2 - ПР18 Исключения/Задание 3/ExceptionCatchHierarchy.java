import java.util.Scanner;

/** Обрабатывает ожидаемые ошибки отдельно и оставляет общий catch последним. */
public class ExceptionCatchHierarchy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");

        try {
            String input = scanner.next();
            int value = Integer.parseInt(input);
            System.out.println(2 / value);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: необходимо ввести целое число.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль невозможно.");
        } catch (Exception e) {
            // Общий обработчик для остальных исключений.
            System.out.println("Непредвиденная ошибка: " + e.getMessage());
        }
    }
}
