import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/** Текстовое окно с меню Файл, Правка, Справка и двумя кнопками. */
public class TextEditorMenu extends JFrame {
    private final JTextArea textArea = new JTextArea("Здесь можно вводить и редактировать текст.", 12, 40);

    public TextEditorMenu() {
        super("Hello Swing - текстовый редактор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(6, 6));
        setJMenuBar(createMenuBar());

        JButton button1 = new JButton("Button 1");
        JButton button2 = new JButton("Button 2");
        button1.addActionListener(event -> textArea.append("\nНажата кнопка 1."));
        button2.addActionListener(event -> textArea.append("\nНажата кнопка 2."));
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 8));
        buttons.add(button1);
        buttons.add(button2);

        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        setSize(560, 360);
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("Файл");
        JMenuItem save = new JMenuItem("Сохранить");
        JMenuItem exit = new JMenuItem("Выйти");
        save.addActionListener(event -> saveText());
        exit.addActionListener(event -> dispose());
        file.add(save);
        file.addSeparator();
        file.add(exit);

        JMenu edit = new JMenu("Правка");
        JMenuItem copy = new JMenuItem("Копировать");
        JMenuItem cut = new JMenuItem("Вырезать");
        JMenuItem paste = new JMenuItem("Вставить");
        copy.addActionListener(event -> textArea.copy());
        cut.addActionListener(event -> textArea.cut());
        paste.addActionListener(event -> textArea.paste());
        edit.add(copy);
        edit.add(cut);
        edit.add(paste);

        JMenu help = new JMenu("Справка");
        JMenuItem about = new JMenuItem("О программе");
        about.addActionListener(event -> JOptionPane.showMessageDialog(this,
                "Простой текстовый редактор на Java Swing.", "Справка", JOptionPane.INFORMATION_MESSAGE));
        help.add(about);

        bar.add(file);
        bar.add(edit);
        bar.add(help);
        return bar;
    }

    private void saveText() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Сохранить текст");
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                Files.write(file.toPath(), textArea.getText().getBytes(StandardCharsets.UTF_8));
                JOptionPane.showMessageDialog(this, "Файл сохранён: " + file.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Не удалось сохранить файл: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TextEditorMenu().setVisible(true));
    }
}
