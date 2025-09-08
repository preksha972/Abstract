import java.util.Scanner;

abstract class Shape {
    int length;
    int width;

    Shape(int length) {
        this.length = length;
        this.width = 0;
    }

    Shape(int length, int width) {
        this.length = length;
        this.width = width;
    }

    abstract void printArea();
}

class Rectangle extends Shape {
    Rectangle(int length, int width) {
        super(length, width);
    }

    @Override
    void printArea() {
        int area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
}

class Triangle extends Shape {
    Triangle(int length, int width) {
        super(length, width);
    }

    @Override
    void printArea() {
        double area = 0.5 * length * width;
        System.out.println("Area of Triangle: " + area);
    }
}

class Circle extends Shape {
    Circle(int radius) {
        super(radius);
    }

    @Override
    void printArea() {
        double area = Math.PI * length * length;
        System.out.println("Area of Circle: " + area);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the rectangle: ");
        int rectLength = scanner.nextInt();
        System.out.print("Enter the width of the rectangle: ");
        int rectWidth = scanner.nextInt();
        Shape rectangle = new Rectangle(rectLength, rectWidth);

        System.out.print("Enter the length of the triangle: ");
        int triLength = scanner.nextInt();
        System.out.print("Enter the height of the triangle: ");
        int triHeight = scanner.nextInt();
        Shape triangle = new Triangle(triLength, triHeight);

        System.out.print("Enter the radius of the circle: ");
        int radius = scanner.nextInt();
        Shape circle = new Circle(radius);

        rectangle.printArea();
        triangle.printArea();
        circle.printArea();

        scanner.close();
    }
}


