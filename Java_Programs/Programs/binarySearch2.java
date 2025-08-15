// a normal binarySearch when the sorted arrays is Unknown(eihter in Increasing or Deceasing)

public class binarySearch2 {
    public static void main(String[] args) {
        int target = 12;
        System.out.println("Enter your target : "+target);
        int[] arr={-12,-10,-4,0,1,3,9,12,13,46,57,68,79,89,90};
        int ans = Search(arr,target);
        System.out.println("Entered target is "+ans);
    }
    static int Search(int[] arr, int target){
        int start=0;
        int end = arr.length-1;
        // find the array that is in ascending or descending
        boolean isAsc = arr[start]<arr[end];
        
        while(start<=end){
            int mid = start + ( end - start)/2;
            if(arr[mid]==target){
                return mid;
            }

            if(isAsc){
                if(target<arr[mid]){
                    end = mid -1;
                }
                else{
                    start = mid +1;
                }
            }
            else{
                if(target>arr[mid]){
                    end = mid -1;
                }
                else{
                    start = mid +1;
                }
            }
        }
        return -1;
    }

}
