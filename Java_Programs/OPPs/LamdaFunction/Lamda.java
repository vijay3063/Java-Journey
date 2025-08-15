package LamdaFunction;

import java.util.*;
import java.util.function.Consumer;

public class Lamda {
    public static void main(String[] args) {
        // int[] arr = {3, 4, 5, 43, 1};
        ArrayList<Integer> list = new ArrayList<>();
        for ( int i = 0; i < 5; i++) {
            list.add(i + 1);
        }
        
        // list.forEach((item) -> {
        //     System.out.println(item * 2);
        // });
        
        Consumer<Integer> fun = (item) -> System.out.println(item * 2);
        list.forEach(fun);
        
        Operation sum = (a, b) -> a + b;
        Operation prod = (a, b) -> a * b;
        Operation sub = (a, b) -> a - b;
        
        Lamda myCalculator = new Lamda();
        System.out.println(myCalculator.operate(2, 3, sum));
        System.out.println(myCalculator.operate(2, 3, prod));
        System.out.println(myCalculator.operate(2, 3, sub));
    }
    
    private int operate(int a, int b, Operation op) {
        return op.operation(a, b);
    }
}

interface Operation {
    int operation(int a,  int b);
}
