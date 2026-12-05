import java.util.Scanner;

/** Демонстрация передачи checked exception по цепочке вызовов до main(). */
public class ExceptionChainDemo {
    private final Scanner scanner = new Scanner(System.in);

    public void getKey() throws Exception {
        System.out.print("Введите ключ (пустая строка вызовет исключение): ");
        String key = scanner.nextLine();
        printDetails(key);
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            // Повторно выбрасываем исключение, передавая его выше по цепочке.
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {
        if (key == null || key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ExceptionChainDemo demo = new ExceptionChainDemo();
        try {
            demo.getKey();
        } catch (Exception e) {
            System.out.println("Исключение обработано в main(): " + e.getMessage());
        }
    }
}
