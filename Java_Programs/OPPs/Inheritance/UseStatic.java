
public class UseStatic {

    static int a = 3;
    static int b = 10;

    static void function(int x) {
        System.out.println("X =" + x);
        System.out.println("X =" + a);
        System.out.println("X =" + b);
    }

    // static void fun1(){
    //     System.out.println("Static black initialized");
    //     b = a * 4;
    // }

    public static void main(String[] args) {
        function(42);
    }
}

