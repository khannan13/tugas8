
abstract class Shape {
    public abstract double area();
}


class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}


class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}


class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}


public class ShapeTest {
    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(7),
            new Rectangle(5, 10),
            new Triangle(8, 6)
        };

        for (Shape s : shapes) {
            System.out.println("Luas: " + s.area());
        }
    }
}