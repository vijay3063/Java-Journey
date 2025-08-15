package ExpectionHandling;

import java.lang.ArithmeticException;

public class Main {
    public static void main(String[] args) {
        int a = 34;
        int b = 0;
        try {
            // int c = a/b;
            // System.out.println(c);
            // System.out.println(divide(a, b));
            String name = "VIjay";
            if(name.equals("Vijay")) {   
                throw new MyException("My name is Vijay");
            }
        } catch (MyException e){
            System.out.println(e.getMessage());
        } catch (ArithmeticException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println("Just Exception");
        } finally {
            System.out.println("jkkfdjgkdkfgdjfgdf");
        }
    }

    static int divide( int a, int b) throws ArithmeticException{
        if(b == 0) {
            throw new ArithmeticException("please don't give 0 as dinominator!");
        }

        return a / b;
    }
}
