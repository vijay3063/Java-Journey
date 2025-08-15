package BigInteger;

import java.math.BigDecimal;
import java.math.BigInteger;

class Main {

    public static void main(String[] args) {
        BD();
    }

    public static void BD() {
        double x = 0.03;
        double y = 0.04;
        double ans = y - x;
        System.out.println(ans);


        BigDecimal X = new BigDecimal("0.03");
        BigDecimal Y = new BigDecimal("0.04");
        BigDecimal ANS = Y.subtract(X);
        System.out.println(ANS);
    }

    public static void BI() {
        int a = 30;
        int b = 67;

        BigInteger A = BigInteger.valueOf(21);
        BigInteger B = BigInteger.valueOf(2147483647);
        int c = B.intValue();
        System.out.println(c);
        BigInteger C = new BigInteger("234563456");
        BigInteger X = new BigInteger("1");

        // constants
        BigInteger D = BigInteger.TEN;
        System.out.println(D);


        // addition
        BigInteger s = C.add(X);

        System.out.println(s);
        System.out.println(Integer.MAX_VALUE);
        System.out.println(C);

        // multiply
        System.out.println(A.multiply(B));

        //subtract
        BigInteger V = B.subtract(A);
        System.out.println(V);

        // devide
        BigInteger U = B.divide(A);
        System.out.println(U);


        if (X.compareTo(C) < 0) {
            System.out.println("YES");
        }

        // System.out.println(Factorial.fact(7));
    }
}
