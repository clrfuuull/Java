import java.awt.Color;
import java.awt.Graphics2D;

public class Circle extends Shape {
    private final int diameter;

    public Circle(int x, int y, int diameter, Color color) {
        super(x, y, color);
        this.diameter = diameter;
    }

    @Override
    public void draw(Graphics2D graphics) {
        graphics.setColor(color);
        graphics.fillOval(x, y, diameter, diameter);
    }
}
