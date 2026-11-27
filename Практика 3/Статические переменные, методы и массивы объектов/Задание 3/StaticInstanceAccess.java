/** Исправленный пример: статический и обычный методы, экземпляр Circle. */
public class StaticInstanceAccess {
    public static void main(String[] args) {
        StaticInstanceAccess application = new StaticInstanceAccess();
        application.method1(); // Метод экземпляра вызывается через объект.
    }

    public void method1() {
        method2(); // Обычный метод может вызывать статический метод.
    }

    public static void method2() {
        Circle circle = new Circle(); // Создаём объект локально в статическом методе.
        System.out.println("Площадь круга: " + circle.getArea());
    }
}
