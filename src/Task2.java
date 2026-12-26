import java.util.Scanner;
class Point {
    Double x;
    Double y;

    public Point(Double x, Double y) {
        this.x = x;
        this.y = y;
    }
    public double distance(Point other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        double d = Math.sqrt((dx * dx) + (dy * dy));
        return d;
    }
}
public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double x1 = in.nextDouble();
        double y1 = in.nextDouble();
        double x2 = in.nextDouble();
        double y2 = in.nextDouble();
        Point a = new Point(x1, y1);
        Point b = new Point(x2, y2);
        System.out.printf("%.2f", a.distance(b));
    }
}