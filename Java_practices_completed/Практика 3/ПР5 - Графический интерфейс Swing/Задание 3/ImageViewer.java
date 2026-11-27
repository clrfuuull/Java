import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Отображает файл изображения, путь к которому передан в args[0]. */
public class ImageViewer extends JFrame {
    public ImageViewer(String imagePath) throws Exception {
        super("Просмотр изображения");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Image image = ImageIO.read(new File(imagePath));
        if (image == null) throw new IllegalArgumentException("Файл не является поддерживаемым изображением.");

        JPanel imagePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(image, 0, 0, this);
            }
        };
        imagePanel.setPreferredSize(new Dimension(image.getWidth(null), image.getHeight(null)));
        add(new JScrollPane(imagePanel), BorderLayout.CENTER);
        add(new JLabel(new File(imagePath).getAbsolutePath(), SwingConstants.CENTER), BorderLayout.SOUTH);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                String path;
                if (args.length > 0) {
                    path = args[0];
                } else {
                    JFileChooser chooser = new JFileChooser();
                    chooser.setDialogTitle("Выберите изображение");
                    if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
                    path = chooser.getSelectedFile().getAbsolutePath();
                }
                new ImageViewer(path).setVisible(true);
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(null,
                        "Не удалось открыть изображение: " + e.getMessage(), "Ошибка",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
