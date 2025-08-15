// Google and Amazon Interview Question

public class RotatedSorted {
    public static void main(String[] args) {
        int target = 6;
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        // int ans = findPivot(arr);
        // System.out.println(ans);
        System.out.println(search(arr, target));
    }
    static int search(int[] arr, int target){
        int Pivot = findPivot(arr);
        //if you didn't find a pivot, it means the array in not rotated
        if(Pivot == -1){
            // Just do normal binarySeach
            return binarySearch(arr, target, 0, arr.length-1);
        }
        // if Pivot is found, you have found 2 asc sorted array
        if(arr[Pivot] == target){
            return Pivot;
        }
        if(target>=arr[0]){
            return binarySearch(arr, target, 0, Pivot-1);
        }
        return binarySearch(arr, target, Pivot+1, arr.length-1);
    }

//this is normal binarySearch
    static int binarySearch(int[] arr, int target, int start, int end){
        while(start<=end){
            int mid= start + (end-start)/2;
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
        return start;
    }


    //this code for find the Pivot number in the Array = 4,5,6,7,0,1,2,3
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
      