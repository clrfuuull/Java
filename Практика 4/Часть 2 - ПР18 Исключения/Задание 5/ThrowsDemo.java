/** Демонстрация генерации и перехвата NullPointerException внутри метода. */
public class ThrowsDemo {
    public String getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            return "data for " + key;
        } catch (NullPointerException e) {
            System.out.println("Исключение обработано внутри getDetails(): " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        String key = args.length == 0 || "null".equalsIgnoreCase(args[0]) ? null : args[0];
        String result = demo.getDetails(key);
        if (result != null) {
            System.out.println(result);
        }
    }
}
