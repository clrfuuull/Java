import java.util.Random;

/** Создаёт массив объектов Circle и находит круг с наибольшей площадью. */
public class CircleArrayLargest {
    public static void main(String[] args) {
        Circle[] circles = new Circle[10];
        Random random = new Random();

        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(1 + random.nextDouble() * 20);
        }

        int largestIndex = 0;
        System.out.printf("%-8s %-12s %-14s%n", "Круг", "Радиус", "Площадь");
        for (int i = 0; i < circles.length; i++) {
            Circle circle = circles[i];
            System.out.printf("%-8d %-12.2f %-14.2f%n", i + 1, circle.getRadius(), circle.getArea());
            if (circle.getArea() > circles[largestIndex].getArea()) {
                largestIndex = i;
            }
        }

        Circle largest = circles[largestIndex];
        System.out.printf("\nНаибольшая площадь у круга №%d: %.2f (радиус %.2f).%n",
                largestIndex + 1, largest.getArea(), largest.getRadius());
    }
}
