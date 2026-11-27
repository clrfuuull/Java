import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;

/** Создаёт объекты Date и Calendar из введённых пользователем значений. */
public class DateCalendarInput {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Год: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Месяц (1-12): ");
            int month = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Число: ");
            int day = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Часы (0-23): ");
            int hour = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Минуты (0-59): ");
            int minute = Integer.parseInt(scanner.nextLine().trim());

            Calendar calendar = new GregorianCalendar();
            calendar.clear();
            calendar.setLenient(false);
            calendar.set(year, month - 1, day, hour, minute, 0);
            calendar.getTime(); // Принудительная проверка введённой даты.

            Date date = calendar.getTime();
            SimpleDateFormat output = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
            System.out.println("Объект Date: " + output.format(date));
            System.out.println("Объект Calendar: " + output.format(calendar.getTime()));
            System.out.println("Год из Calendar: " + calendar.get(Calendar.YEAR));
            System.out.println("Месяц из Calendar: " + (calendar.get(Calendar.MONTH) + 1));
            System.out.println("День из Calendar: " + calendar.get(Calendar.DAY_OF_MONTH));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: необходимо вводить целые числа.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: введена некорректная дата или время.");
        }
    }
}
