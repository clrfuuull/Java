import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Выбор страны через JComboBox с выводом краткой информации. */
public class CountryInfoSelector extends JFrame {
    private final JLabel information = new JLabel("Выберите страну из списка.", SwingConstants.CENTER);

    public CountryInfoSelector() {
        super("Hello Swing - выбор страны");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        String[] countries = {"Australia", "China", "England", "Russia"};
        JComboBox<String> countryBox = new JComboBox<>(countries);
        countryBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                showCountry((String) countryBox.getSelectedItem());
            }
        });

        JPanel top = new JPanel();
        top.add(countryBox);
        information.setPreferredSize(new Dimension(360, 100));
        add(top, BorderLayout.NORTH);
        add(information, BorderLayout.CENTER);
        showCountry(countries[0]);
        setSize(430, 190);
        setLocationRelativeTo(null);
    }

    private void showCountry(String country) {
        String text;
        switch (country) {
            case "Australia":
                text = "Австралия — столица Канберра, валюта — австралийский доллар.";
                break;
            case "China":
                text = "Китай — столица Пекин, валюта — юань.";
                break;
            case "England":
                text = "Англия — часть Соединённого Королевства, столица — Лондон. Валюта - фунт стерлинг";
                break;
            case "Russia":
                text = "Россия — столица Москва, валюта — российский рубль.";
                break;
            default:
                text = "Информация отсутствует.";
                break;
        }
        information.setText("<html><div style='text-align:center;width:320px'>" + text + "</div></html>");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CountryInfoSelector().setVisible(true));
    }
}
