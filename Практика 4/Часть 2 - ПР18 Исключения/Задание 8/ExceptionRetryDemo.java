import java.util.Scanner;

/** Обрабатывает ошибку внутри getKey() и даёт пользователю две попытки ввода. */
public class ExceptionRetryDemo {
    private final Scanner scanner = new Scanner(System.in);

    public void getKey() {
        int attempts = 0;
        final int maxAttempts = 2;

        while (attempts < maxAttempts) {
            attempts++;
            System.out.print("Введите ключ (попытка " + attempts + " из " + maxAttempts + "): ");
            String key = scanner.nextLine();

            try {
                printDetails(key);
                return;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                if (attempts < maxAttempts) {
                    System.out.println("Попробуйте ещё раз.");
                }
            }
        }

        System.out.println("Количество попыток исчерпано.");
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key.trim();
    }

    public static void main(String[] args) {
        new ExceptionRetryDemo().getKey();
    }
}
