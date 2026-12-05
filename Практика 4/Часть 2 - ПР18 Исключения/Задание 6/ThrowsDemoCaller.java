/** Перехватывает исключение в вызывающем методе printMessage(). */
public class ThrowsDemoCaller {
    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Не удалось получить данные: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String key = args.length == 0 || "null".equalsIgnoreCase(args[0]) ? null : args[0];
        new ThrowsDemoCaller().printMessage(key);
    }
}
