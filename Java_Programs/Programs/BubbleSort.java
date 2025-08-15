import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {-1,7,-32,29,23,0,56,28,2,-45};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubble(int[] arr){
        // boolean swapped;
        //run the steps n-1 times
        for(int i=0; i<arr.length-1;i++){
            // swapped = false;
            //for each step, max item will come at thee last respective index
            for(int j=1;j<=arr.length-i-1;j++){
                //swap if the item is smaller than the previous item
                if(arr[j-1]>arr[j]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    // swapped = true;
                }
            }
            // if you did not swap for a particular value of i, it means thee array is sorted hance stop the program
            // if(swapped != true){
            //     break;
            // }
        }
    }
}
