package AccessControl;

public class Parent {

    protected String name;
    public int n;
    public int age;
    public double weight;

    public Parent() {
        this.name = "Vijay";
        this.n = 1;
        this.age = 20;
        this.weight = 60;
    }
    public Parent(Parent other) {
        this.name = other.name;
        this.n  = other.n;
        this.age = other.age;
        this.weight = other.weight;
    }

    public Parent(String name, int n, int age, double weight) {
        this.name = name;
        this.n = n;
        this.age = age;
        this.weight = weight;
    }
}
