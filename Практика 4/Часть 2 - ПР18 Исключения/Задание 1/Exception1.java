/** Демонстрация ArithmeticException и поведения деления double на ноль. */
public class Exception1 {
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted integer division by zero");
        }

        // Для double деление на ноль не выбрасывает ArithmeticException.
        System.out.println("2.0 / 0.0 = " + (2.0 / 0.0));
        System.out.println("0.0 / 0.0 = " + (0.0 / 0.0));
    }

    public static void main(String[] args) {
        new Exception1().exceptionDemo();
    }
}
