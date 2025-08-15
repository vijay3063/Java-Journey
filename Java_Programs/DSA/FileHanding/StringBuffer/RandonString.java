import java.util.Random;

public class RandonString {

    public static void main(String[] args) {
        System.out.println(genareato(26));
    }

    static String genareato(int size) {
        StringBuffer sb = new StringBuffer(size);

        Random random = new Random();

        for (int i = 0; i < size; i++) {
            int randomChar = 97 + (int)(random.nextFloat() * 26);
            sb.append((char)randomChar + " ");
        }

        return sb.toString().toUpperCase();
    }
}
