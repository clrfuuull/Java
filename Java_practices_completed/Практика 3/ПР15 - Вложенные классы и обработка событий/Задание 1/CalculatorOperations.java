import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Калькулятор четырёх арифметических операций для двух введённых чисел. */
public class CalculatorOperations extends JFrame {
    private final JTextField firstNumber = new JTextField(10);
    private final JTextField secondNumber = new JTextField(10);

    public CalculatorOperations() {
        super("Калькулятор операций");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        JPanel fields = new JPanel(new GridLayout(2, 2, 6, 6));
        fields.add(new JLabel("Первое число:"));
        fields.add(firstNumber);
        fields.add(new JLabel("Второе число:"));
        fields.add(secondNumber);

        JPanel buttons = new JPanel(new GridLayout(1, 4, 6, 6));
        addOperationButton(buttons, "+", (a, b) -> a + b);
        addOperationButton(buttons, "-", (a, b) -> a - b);
        addOperationButton(buttons, "×", (a, b) -> a * b);
        addOperationButton(buttons, "÷", (a, b) -> {
            if (b == 0) throw new ArithmeticException("На ноль делить нельзя.");
            return a / b;
        });

        add(fields, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        setSize(430, 170);
        setLocationRelativeTo(null);
    }

    private void addOperationButton(JPanel panel, String label, Operation operation) {
        JButton button = new JButton(label);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                calculate(operation);
            }
        });
        panel.add(button);
    }

    private void calculate(Operation operation) {
        try {
            double a = Double.parseDouble(firstNumber.getText().trim().replace(',', '.'));
            double b = Double.parseDouble(secondNumber.getText().trim().replace(',', '.'));
            double result = operation.apply(a, b);
            JOptionPane.showMessageDialog(this, "Результат: " + result,
                    "Вычисление", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Введите два корректных числа.",
                    "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
        } catch (ArithmeticException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Ошибка вычисления", JOptionPane.ERROR_MESSAGE);
        }
    }

    @FunctionalInterface
    private interface Operation {
        double apply(double a, double b);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorOperations().setVisible(true));
    }
}
