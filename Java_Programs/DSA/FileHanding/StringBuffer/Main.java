import java.text.DecimalFormat;
import java.util.*;
class Main {
    public static void main(String[] args) {

        // constructor 1
        StringBuffer sb = new StringBuffer();
        // System.out.println(sb.capacity());

        // constructor 2
        StringBuffer sb2 = new StringBuffer("Masirapa_Vijay_Vardhan");

        // constructor 3
        StringBuffer sb3 = new StringBuffer(30);

        
        sb.append("WeMakeDevs");
        sb.append(" is nice");

        // sb.insert(2, " NITians ");

        // sb.replace(1, 5, "Vardhan");

        // sb.delete(1, 5);
        
        // sb.reverse();

        String s = sb.toString();
        // System.out.println(s);

        // Random random = new Random();
        // System.out.println(random.nextFloat());


        // removing white spaces
        String sentence = "HI n jsdjv  j  v j  jsd fjsdf  ";
        System.out.println(sentence.replaceAll("\\s", ""));


        // split
        String arr = "Masirapa Vijay vardhan  Ravi Teja";
        String[] names = arr.split("  ");
        System.out.println(Arrays.toString(names));

        // rounding off
        DecimalFormat df = new DecimalFormat("00.0000");
        System.out.println(df.format(7.289));

    }
}

