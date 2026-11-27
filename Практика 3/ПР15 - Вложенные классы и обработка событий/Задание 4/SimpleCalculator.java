import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Калькулятор с кнопочной панелью по образцу рисунка 15.10. */
public class SimpleCalculator extends JFrame {
    private final JTextField display = new JTextField("0");
    private double storedValue;
    private String pendingOperation;
    private boolean startNewNumber = true;

    public SimpleCalculator() {
        super("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(6, 6));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(4, 4, 6, 6));
        String[] labels = {"7", "8", "9", "/", "4", "5", "6", "*",
                "1", "2", "3", "-", "0", ".", "=", "+"};
        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
            button.addActionListener(event -> handle(label));
            buttons.add(button);
        }
        add(buttons, BorderLayout.CENTER);
        setSize(330, 330);
        setLocationRelativeTo(null);
    }

    private void handle(String key) {
        if (key.matches("[0-9]")) {
            if (startNewNumber || display.getText().equals("0")) {
                display.setText(key);
            } else {
                display.setText(display.getText() + key);
            }
            startNewNumber = false;
            return;
        }
        if (key.equals(".")) {
            if (startNewNumber) {
                display.setText("0.");
                startNewNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
            return;
        }
        if (key.equals("=")) {
            calculate();
            pendingOperation = null;
            startNewNumber = true;
            return;
        }
        calculate();
        storedValue = parseDisplay();
        pendingOperation = key;
        startNewNumber = true;
    }

    private void calculate() {
        if (pendingOperation == null) return;
        double second = parseDisplay();
        double result;
        switch (pendingOperation) {
            case "+":
                result = storedValue + second;
                break;
            case "-":
                result = storedValue - second;
                break;
            case "*":
                result = storedValue * second;
                break;
            case "/":
                if (second == 0) {
                    display.setText("Ошибка: /0");
                    pendingOperation = null;
                    startNewNumber = true;
                    return;
                }
                result = storedValue / second;
                break;
            default:
                return;
        }
        display.setText(format(result));
        storedValue = result;
    }

    private double parseDisplay() {
        try {
            return Double.parseDouble(display.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String format(double value) {
        if (value == (long) value) return Long.toString((long) value);
        return Double.toString(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleCalculator().setVisible(true));
    }
}
