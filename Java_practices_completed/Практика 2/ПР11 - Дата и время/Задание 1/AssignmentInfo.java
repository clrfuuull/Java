import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/** Выводит автора, дату получения задания и время сдачи программы. */
public class AssignmentInfo {
    private static final SimpleDateFormat FORMAT = new SimpleDateFormat("dd.MM.yyyy HH:mm");

    public static void main(String[] args) {
        FORMAT.setLenient(false);
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Фамилия разработчика: ");
            String surname = scanner.nextLine().trim();
            if (surname.isEmpty()) {
                surname = "Не указана";
            }

            System.out.print("Дата и время получения задания (дд.ММ.гггг ЧЧ:мм): ");
            String receivedText = scanner.nextLine().trim();
            Date receivedDate = FORMAT.parse(receivedText);

            // Последняя дата и время фиксируются в момент выполнения программы.
            Date submittedDate = new Date();

            System.out.println("\nРазработчик: " + surname);
            System.out.println("Задание получено: " + FORMAT.format(receivedDate));
            System.out.println("Задание сдано:    " + FORMAT.format(submittedDate));
        } catch (ParseException e) {
            System.out.println("Неверный формат даты. Используйте дд.ММ.гггг ЧЧ:мм.");
        }
    }
}
