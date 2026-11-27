import java.awt.Color;
import java.awt.Graphics2D;

/** Абстрактная фигура: цвет, координаты и метод рисования. */
public abstract class Shape {
    protected final int x;
    protected final int y;
    protected final Color color;

    protected Shape(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public abstract void draw(Graphics2D graphics);
}
