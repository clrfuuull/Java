/** Разбор допустимости обращений к полям и методам класса F. */
public class StaticAccessQuiz {
    static class F {
        int i;
        static String s;
        void imethod() { System.out.println("Вызван метод экземпляра imethod()"); }
        static void smethod() { System.out.println("Вызван статический метод smethod()"); }
    }

    public static void main(String[] args) {
        F f = new F();
        f.i = 10;
        F.s = "Общее статическое поле";

        // 1. System.out.println(f.i); — допустимо: поле экземпляра через объект.
        System.out.println("1) f.i = " + f.i);
        // 2. System.out.println(f.s); — допустимо, но статическое поле лучше вызывать через F.
        System.out.println("2) f.s = " + f.s);
        // 3. f.imethod(); — допустимо: метод экземпляра через объект.
        f.imethod();
        // 4. f.smethod(); — допустимо синтаксически, но рекомендуется F.smethod().
        f.smethod();
        // 5. System.out.println(F.i); — недопустимо: i не является статическим.
        // 6. System.out.println(F.s); — допустимо: статическое поле класса.
        System.out.println("6) F.s = " + F.s);
        // 7. F.imethod(); — недопустимо: для метода экземпляра нужен объект.
        // 8. F.smethod(); — допустимо: статический метод вызывается через имя класса.
        F.smethod();

        System.out.println("\nИтог: допустимы пункты 1, 2, 3, 4, 6 и 8.");
        System.out.println("Пункты 5 и 7 недопустимы без обращения к конкретному объекту.");
    }
}
