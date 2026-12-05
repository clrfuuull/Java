import java.util.Scanner;

/** Альтернативный вариант задания 7: обработка исключения в printDetails(). */
public class ExceptionChainHandled {
    private final Scanner scanner = new Scanner(System.in);

    public void getKey() {
        System.out.print("Введите ключ (пустая строка вызовет исключение): ");
        String key = scanner.nextLine();
        printDetails(key);
    }

    public void printDetails(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            System.out.println("Исключение обработано в printDetails(): " + e.getMessage());
        }
    }

    private String getDetails(String key) throws Exception {
        if (key == null || key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        new ExceptionChainHandled().getKey();
    }
}
