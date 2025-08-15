public class Prac_Qn5 {
    public static void main(String[] args){
        int[] arr = {0,1,2,4,5,6,7};
        System.out.println(countRotation(arr));
    }
    static int countRotation(int[] arr){
        int pivot = findPivot(arr);
        return pivot+1;
    }
// if Array is not having duplicate numbers;
    static int findPivot(int[] arr){
        int start =0;
        int end = arr.length -1;
        while(start<=end){
            int mid = start + (end - start)/2;
            //4 class cases over here
            if(mid < end && arr[mid]>arr[mid+1]){
                return mid;
            }
            if(mid > start && arr[mid]<arr[mid-1]){
                return mid;
            }
            if(arr[mid] <= arr[start]){
                end = mid-1;
            }
            else{
                start = mid +1;
            }
        }
        return -1;
    }
}
