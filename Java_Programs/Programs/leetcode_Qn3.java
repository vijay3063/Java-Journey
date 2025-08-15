//This question asked in Amazon and Microsoft Interviews using Cycle Sort Algorithm...
// import java.util.Arrays;
public class leetcode_Qn3 {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 4, 2, 2 };
        int ans = cycle(arr);
        // System.out.println(Arrays.toString(arr));
        System.out.println(ans);
    }

    static int cycle(int[] arr) {
        int i = 0;
        while (i <= arr.length - 1) {
            if (arr[i] != i + 1) {
                int correct = arr[i] - 1;
                if (arr[i] != arr[correct]) {
                    swap(arr, i, correct);
                } else {
                    return arr[i];
                }
            }
            else{
                i++;
            }
        }
        return -1;

        // find the repeated number in the Array
        // for(int index=0; index<=arr.length-1;i++){                1
        // if(arr[index] != index+1){
        // System.out.println(arr[index]);
        // }
        // }
        // System.out.println(arr[arr.length - 1]);                  2
    }

    static void swap(int[] arr, int i, int correct) {
        int temp = arr[i];
        arr[i] = arr[correct];
        arr[correct] = temp;
    }
}
