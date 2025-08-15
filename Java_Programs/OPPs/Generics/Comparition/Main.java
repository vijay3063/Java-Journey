package Generics.Comparition;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student vijay = new Student(29, 90.9f);
        Student suman  = new Student(23, 98.75f);
        Student ravi  = new Student(25, 99.05f);
        Student bhagya  = new Student(1, 95.00f);
        Student nagu  = new Student(7, 83.94f);

        Student[] list = {vijay, suman, ravi, bhagya, nagu};

        System.out.println(Arrays.toString(list));

        Arrays.sort(list);

        System.out.println(Arrays.toString(list));

        if(vijay.compareTo(suman) > 0) {
            System.out.println("Vijay has more marks");
        } else {
            System.out.println("Suman has more marks");
        }
    }
}
