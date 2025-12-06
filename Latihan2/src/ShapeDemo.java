import java.util.ArrayList;
import java.util.List;


abstract class Shape {
    abstract double area();
}


class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}


class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

public class ShapeDemo {

    public static void main(String[] args) {

      
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));        
        shapes.add(new Rectangle(4, 6));  
        shapes.add(new Circle(3));        

        
        double totalArea = 0;

        System.out.println("=== Polymorphism: Area Calculation ===");
        for (Shape s : shapes) {
            double area = s.area();   
            System.out.println("Area: " + area);
            totalArea += area;
        }

        System.out.println("------------------------------");
        System.out.println("Total Area: " + totalArea);
    }
}
