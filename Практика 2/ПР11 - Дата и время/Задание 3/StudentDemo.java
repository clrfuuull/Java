import java.util.Scanner;

public class StudentDemo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Имя студента: ");
            String name = scanner.nextLine();
            System.out.print("Дата рождения (дд.ММ.гггг): ");
            Student student = new Student(name, Student.parseBirthDate(scanner.nextLine().trim()));

            System.out.println(student);
            System.out.println("Короткий формат: " + student.formatBirthDate("short"));
            System.out.println("Средний формат:  " + student.formatBirthDate("medium"));
            System.out.println("Полный формат:   " + student.formatBirthDate("full"));
        } catch (Exception e) {
            System.out.println("Не удалось создать студента: " + e.getMessage());
        }
    }
}
