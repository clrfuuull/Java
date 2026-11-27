/** Пример правильного использования static в заданном классе Test. */
public class StaticModifiers {
    private int count;

    // main обязан быть static, так как JVM вызывает его без создания объекта.
    public static void main(String[] args) {
        StaticModifiers test = new StaticModifiers();
        test.count = 5;
        System.out.println("Количество: " + test.getCount());
        System.out.println("Факториал 5: " + factorial(5));
    }

    // Метод работает с полем экземпляра count, поэтому он не static.
    public int getCount() {
        return count;
    }

    // Метод не обращается к полям объекта, поэтому его можно сделать static.
    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Факториал отрицательного числа не определён.");
        int result = 1;
        for (int i = 1; i <= n; i++) result *= i;
        return result;
    }
}
