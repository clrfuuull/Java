import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** Рисует 20 случайных фигур, созданных на основе абстрактного Shape. */
public class RandomShapesApp extends JPanel {
    private final List<Shape> shapes = new ArrayList<>();

    public RandomShapesApp() {
        setBackground(Color.WHITE);
        Random random = new Random();
        for (int i = 0; i < 20; i++) {
            int size = 25 + random.nextInt(65);
            int x = random.nextInt(650 - size);
            int y = random.nextInt(390 - size);
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            switch (random.nextInt(3)) {
                case 0:
                    shapes.add(new Circle(x, y, size, color));
                    break;
                case 1:
                    shapes.add(new RectangleShape(x, y, size, size / 2 + 10, color));
                    break;
                default:
                    shapes.add(new TriangleShape(x, y, size, color));
                    break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2 = (Graphics2D) graphics.create();
        for (Shape shape : shapes) shape.draw(g2);
        g2.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("20 случайных фигур");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new RandomShapesApp());
            frame.setSize(680, 440);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
