/** Исходный вариант из методички: исключение не перехватывается. */
public class Exception1_Uncaught {
    public void exceptionDemo() {
        System.out.println(2 / 0);
    }

    public static void main(String[] args) {
        new Exception1_Uncaught().exceptionDemo();
    }
}
