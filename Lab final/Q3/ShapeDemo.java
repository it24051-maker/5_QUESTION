interface Drawable {
    void draw();
}

abstract class Shape {
    abstract double area();
}

class Circle extends Shape implements Drawable {
    private double radius;

    Circle(double r) { radius = r; }

    @Override
    double area() { return Math.PI * radius * radius; }

    @Override
    public void draw() { System.out.println("Drawing Circle"); }
}

class Rectangle extends Shape implements Drawable {
    private double length, width;

    Rectangle(double l, double w) { length = l; width = w; }

    @Override
    double area() { return length * width; }

    @Override
    public void draw() { System.out.println("Drawing Rectangle"); }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());

        Drawable d1 = new Circle(5);
        Drawable d2 = new Rectangle(4, 6);

        d1.draw();
        d2.draw();
    }
}
