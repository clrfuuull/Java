import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Студент с датой рождения и форматированием даты по запросу. */
public class Student {
    private final String name;
    private final Date birthDate;

    public Student(String name, Date birthDate) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя студента не должно быть пустым.");
        }
        if (birthDate == null) {
            throw new IllegalArgumentException("Дата рождения не должна быть null.");
        }
        this.name = name;
        this.birthDate = new Date(birthDate.getTime());
    }

    /**
     * Допустимые значения style: short (короткий), medium (средний),
     * long/full (полный). Форматирование выполняется для русской локали.
     */
    public String formatBirthDate(String style) {
        int dateStyle;
        if (style == null) {
            style = "medium";
        }
        switch (style.trim().toLowerCase(Locale.ROOT)) {
            case "short":
            case "короткий":
                dateStyle = DateFormat.SHORT;
                break;
            case "long":
            case "full":
            case "полный":
                dateStyle = DateFormat.LONG;
                break;
            case "medium":
            case "средний":
            default:
                dateStyle = DateFormat.MEDIUM;
                break;
        }
        return DateFormat.getDateInstance(dateStyle, new Locale("ru", "RU")).format(birthDate);
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", дата рождения: " + formatBirthDate("full");
    }

    public static Date parseBirthDate(String value) throws ParseException {
        SimpleDateFormat parser = new SimpleDateFormat("dd.MM.yyyy");
        parser.setLenient(false);
        return parser.parse(value);
    }
}
