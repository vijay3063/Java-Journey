package Cloning;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human Kunal = new Human(20, "Vijay");
        // Human twin = new Human(Kunal);
        // System.out.println(twin.name);

        Human twin = (Human)Kunal.clone();
        System.out.println(twin.name);

        Kunal.name = "Kunal";

        System.out.println(Kunal.name);
        
    }
}

//Shallowing Copying