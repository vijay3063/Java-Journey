/*binarySearch for Ascending order*/

public class binarySearch {
    public static void main(String[] args) {
        int target = 7;
        System.out.println("Entered target is "+target);
        int[] arr = {2,4,9,10,12,14,18,19};
        int ans = Search(arr,target);
        System.out.println("And it's index value is "+ans);
    }
    static int Search(int[] arr, int target){
        int start=0;
        int end = arr.length-1;
        int mid=0;
        while(start<=end){
            mid= start + (end-start)/2;
            if(arr[mid]<target){
                start= mid+1;
            }
            else if(arr[mid]>target){
                end= mid-1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
