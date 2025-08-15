package Polimorphism;

public class Main {
    public static void main(String[] args) {
        Shapes shapes = new Shapes();
        Circule circule = new Circule();
        Triangle triangle = new Triangle();

        shapes.area();
        circule.area();
        triangle.triangle(20, 19);
        System.out.println(triangle.base + " " + triangle.height);
    }
}
