import java.awt.Color;
import java.awt.Graphics2D;

public class RectangleShape extends Shape {
    private final int width;
    private final int height;

    public RectangleShape(int x, int y, int width, int height, Color color) {
        super(x, y, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D graphics) {
        graphics.setColor(color);
        graphics.fillRect(x, y, width, height);
    }
}
