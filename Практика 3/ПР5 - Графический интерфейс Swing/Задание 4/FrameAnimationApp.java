import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/** Покадровая анимация из изображений frames/frame-01.png ... frame-06.png. */
public class FrameAnimationApp extends JFrame {
    public FrameAnimationApp(String[] paths) {
        super("Покадровая анимация");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        List<Image> frames = loadFrames(paths);
        AnimationPanel panel = new AnimationPanel(frames);
        add(panel, BorderLayout.CENTER);
        add(new JLabel("Анимация из " + frames.size() + " кадров", SwingConstants.CENTER), BorderLayout.SOUTH);
        setSize(520, 300);
        setLocationRelativeTo(null);

        Timer timer = new Timer(120, event -> panel.nextFrame());
        timer.start();
    }

    private static List<Image> loadFrames(String[] paths) {
        List<Image> images = new ArrayList<>();
        try {
            if (paths.length > 0) {
                for (String path : paths) images.add(ImageIO.read(new File(path)));
            } else {
                for (int i = 1; i <= 6; i++) {
                    images.add(ImageIO.read(new File("frames", String.format("frame-%02d.png", i))));
                }
            }
            images.removeIf(image -> image == null);
        } catch (Exception e) {
            images.clear();
        }
        if (images.isEmpty()) {
            throw new IllegalStateException("Не найдены кадры. Запустите приложение из папки задания 4.");
        }
        return images;
    }

    private static class AnimationPanel extends JPanel {
        private final List<Image> frames;
        private int currentFrame;

        AnimationPanel(List<Image> frames) {
            this.frames = frames;
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(480, 240));
        }

        void nextFrame() {
            currentFrame = (currentFrame + 1) % frames.size();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Image image = frames.get(currentFrame);
            int x = (getWidth() - image.getWidth(this)) / 2;
            int y = (getHeight() - image.getHeight(this)) / 2;
            g.drawImage(image, x, y, this);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new FrameAnimationApp(args).setVisible(true);
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(null, e.getMessage(), "Ошибка", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
