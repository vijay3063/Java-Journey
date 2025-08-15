////Cycle Sort Algorithm Question, also Google Interview Questions
// import java.util.Arrays;
public class Prac_Qn8{
    public static void main(String[] args) {
        int[] arr = {1,1};
        cycle(arr);
        // System.out.println(Arrays.toString(arr));
        compare(arr);
        // System.out.println(ans);
    }
    static void compare(int[] arr){
        for(int i=0;i<=arr.length-1;i++){
            // int correct = i;
            if(i != arr[i]-1){
                System.out.print(i+1+" ");
            }
        }
    }
    static void cycle(int[] arr){
        int i=0;
        while(i<=arr.length-1){
            int correct = arr[i]-1;
            if(arr[i] != arr[correct]){
                    swap(arr, i, correct);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[] arr, int i, int correct){
        int temp = arr[i];
        arr[i] = arr[correct];
        arr[correct] = temp;
    }
}

// Note: Lecture is Cycle Sort - Amazom, Google, Microsoft Interview Questions, from this lecture re-write this question code.
// Bcz, there he used ArrayList concept! That's it.
// Happy Learing...