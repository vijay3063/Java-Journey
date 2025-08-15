import java.util.Arrays;
public class Prac_Qn10 {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1,0};
        bubble(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr, int length, int index, int maxValue){
        if(length  == 1){
            return;
        }
        if(index < length){
            // if(arr[maxValue] > arr[index]){
            //     maxValue =  index;
            // }
            // bubble(arr, length, index+1, maxValue);
            if(arr[index] > arr[maxValue]){
                bubble(arr, length, index+1, index);
            }
            else{
                bubble(arr, length, index+1, maxValue);
            }
        }
        else{
            int temp = arr[maxValue];
            arr[maxValue] = arr[length-1];
            arr[length-1] = temp; 
            bubble(arr, length-1, 0, 0);
        }
    }
}

