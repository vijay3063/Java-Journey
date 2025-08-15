package Generics.Comparition;

public class Student implements Comparable<Student>{
    int rollno;
    float marks;

    public Student(int rollno, float marks) {
        this.rollno = rollno;
        this.marks = marks;
    }

    public String toString() {
        // return "Student --> {" + " rollno = " + rollno +", marks = " + marks + "}";
        return marks + " ";
    }

    @Override 
    public int compareTo(Student o) {
        int diff =  (int)(this.marks - o.marks);

        return diff;
    }
}
