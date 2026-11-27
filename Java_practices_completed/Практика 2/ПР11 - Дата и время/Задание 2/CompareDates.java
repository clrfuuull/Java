import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/** Сравнивает введённую дату и время с текущим системным временем. */
public class CompareDates {
    public static void main(String[] args) {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        format.setLenient(false);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите дату и время (дд.ММ.гггг ЧЧ:мм): ");
            Date entered = format.parse(scanner.nextLine().trim());
            Date now = new Date();

            System.out.println("Введённая дата: " + format.format(entered));
            System.out.println("Текущая дата:   " + format.format(now));
            int comparison = entered.compareTo(now);
            if (comparison < 0) {
                System.out.println("Введённые дата и время находятся в прошлом.");
            } else if (comparison > 0) {
                System.out.println("Введённые дата и время находятся в будущем.");
            } else {
                System.out.println("Введённые дата и время совпадают с текущими.");
            }
        } catch (ParseException e) {
            System.out.println("Ошибка: введите дату в формате дд.ММ.гггг ЧЧ:мм.");
        }
    }
}
