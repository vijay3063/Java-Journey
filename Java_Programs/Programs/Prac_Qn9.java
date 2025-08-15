// Google Interview Questions asked in "Past"
import java.util.Arrays;

public class Prac_Qn9 {
    public static void main(String[] args) {
        int[][] arr = { {1,1,0}, 
                        {1,0,1}, 
                        {1,0,0}, 
                        {0,0,0} };
        int[][] ans = reverse(arr);
        System.out.println(Arrays.deepToString(ans));
    }
    static int[][] reverse(int[][] arr) {
        
        for(int r=0; r< arr.length; r++){
            int s = 0;
            int e = arr[r].length-1;
            while(s <= e){
                int temp = arr[r][s] ^ 1;
                arr[r][s] = arr[r][e] ^ 1;
                arr[r][e] = temp;
                s += 1;
                e -= 1;
            }
        }
        return arr;
    }
}
