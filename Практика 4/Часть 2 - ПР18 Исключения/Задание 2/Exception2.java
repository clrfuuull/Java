import java.util.Scanner;

/** Чтение целого числа, преобразование строки и деление 2 на введённое число. */
public class Exception2 {
    public void exceptionDemo() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = scanner.next();
        int value = Integer.parseInt(intString);
        System.out.println(2 / value);
    }

    public static void main(String[] args) {
        new Exception2().exceptionDemo();
    }
}
