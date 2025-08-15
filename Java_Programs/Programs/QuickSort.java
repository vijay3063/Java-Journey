import java.util.Arrays;

public class QuickSort{
    public static void main(String[] args){
        int[] arr = {10,80,30,90,40,50,70,100};
        sort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    // public static void main(String[] args){
    //     int[] arr = {10,80,30,90,40,50,70,100};
    //     // sort(arr, 0, arr.length-1);
    //     // System.out.println(Arrays.toString(arr));
    //     Arrays.sort(arr);
    //     System.out.println(Arrays.toString(arr));
    // }

    static void sort(int[] arr, int low, int hi){
        if(low >= hi){
            return;
        }
        
        int s = low;
        int e = hi;
        int m = s + (e - s)/2;
        int pivot = arr[m];
        
        while(s <= e){
            while(arr[s] < pivot){
                s++;
            }
            while(arr[e] > pivot){
                e--;
            }
            
            if(s <= e){
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }
        
        // now my pivot is at correct index, now please sort the remaining two halfs
        
        sort(arr, low, e);
        sort(arr, s, hi);
    }
}