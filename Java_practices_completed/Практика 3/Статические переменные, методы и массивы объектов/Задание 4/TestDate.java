import java.text.SimpleDateFormat;
import java.util.Date;

/** Исправление: перед обращением к элементам массив Date нужно создать объекты. */
public class TestDate {
    public static void main(String[] args) {
        Date[] dates = new Date[10];
        for (int i = 0; i < dates.length; i++) {
            dates[i] = new Date();
        }

        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        System.out.println("Первый элемент массива: " + format.format(dates[0]));
        System.out.println("toString(): " + dates[0].toString());
    }
}
