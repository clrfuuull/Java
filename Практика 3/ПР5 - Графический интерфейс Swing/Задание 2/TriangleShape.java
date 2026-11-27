import java.awt.Color;
import java.awt.Graphics2D;

public class TriangleShape extends Shape {
    private final int size;

    public TriangleShape(int x, int y, int size, Color color) {
        super(x, y, color);
        this.size = size;
    }

    @Override
    public void draw(Graphics2D graphics) {
        graphics.setColor(color);
        int[] xs = {x, x + size / 2, x + size};
        int[] ys = {y + size, y, y + size};
        graphics.fillPolygon(xs, ys, 3);
    }
}
