public class ShapeUtils {
    public static void printArea(Circle c) {
        System.out.println("Площадь круга: " + c.area());
    }

    public static void printArea(Rectangle r) {
        System.out.println("Площадь круга: " + r.area());
    }

    public static void printArea(Shape s) {
        if (s instanceof Circle) {
            printArea((Circle) s);
        } else if (s instanceof Rectangle) {
            printArea((Rectangle) s);
        } else {
            System.out.println("Площадь неизвестной фигуры: " + s.area());
        }
    }
}
