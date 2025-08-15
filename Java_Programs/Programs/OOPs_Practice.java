class Student {
    int id;
    String name;

    void showDetails() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
    
}

public class OOPs_Practice {
    public static void main(String[] args) {
        Student s1 = new Student();  // create object

        s1.id = 101;           // using dot operator to set value
        s1.name = "Vijju";     // using dot operator to set value

        s1.showDetails();      // using dot operator to call method
    }
}
