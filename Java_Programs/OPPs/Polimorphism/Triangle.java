package Polimorphism;

public class Triangle extends Shapes {
    double base;
    double height;

    void area() {
        System.out.println("Area of Triangle is 0.5 * b * h");
    }

    void triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
}
