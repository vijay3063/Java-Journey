import java.util.Arrays;
public class leetcode_Qn6{
    public static void main(String[] args){
        int[] arr = {5,2,-1,-3,-32,1,3};
        cycle(arr);
        System.out.println(Arrays.toString(arr));
        int ans = cycle(arr);
        System.out.println(ans);
    }
    static int cycle(int[] arr){
        int i =0;
        while(i<arr.length){
            int correct = arr[i]-1;
            if(arr[i]<=0){
                i++;
            }
            else if(arr[i]>arr.length){
                i++;
            }
            else if(arr[i] != arr[correct]){
                swap(arr, i, correct);
            }
            else{
                i++;
            }
        }
        
        //just find the first positive missing Number
        for(int index=0;index<arr.length;index++){
            if(arr[index] != index+1){
                return index+1;
            }
        }
        return arr.length+1;
    }
    static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
}