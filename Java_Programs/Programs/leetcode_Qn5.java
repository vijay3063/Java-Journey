// Question is SetMissMatch in the given Array:
// Examples : 1)Input arr ={1,2,2,4} and Output = [2,3]
//            2)Input arr ={1,1} and Output = [1,2]

import java.util.Arrays;
public class leetcode_Qn5 {
    public static void main(String[] args){
        int[] arr = {1,1
        };
        int[] ans = cycle(arr);
        System.out.println("These are repeated and missimng of that index number respectivily = "+Arrays.toString(ans));
    }
    static int[] cycle(int[] arr){
        int i=0;
        while(i < arr.length){
            int correct = arr[i]-1;
            if(arr[i] != arr[correct]){
                swap(arr, i, correct);
            }
            else{
                i++;
            }
        }

        //just find the repeating number and missing number of that index
        for(int index=0;index<arr.length;index++){
            if(arr[index] != index+1){
                return new int[]{arr[index], index+1};
            }
        }
        return new int[]{-1,-1};
    }
    static void swap(int[] arr, int i, int correct) {
        int temp = arr[i];
        arr[i] = arr[correct];
        arr[correct] = temp;
    }
}
