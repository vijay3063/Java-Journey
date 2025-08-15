public class RS_withDuplicate {
    public static void main(String[] args) {
        
    }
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
            // if elements at middle, start, end are equal then just skip dulpicates
            if(arr[mid] == arr[start] && arr[mid] == arr[end]){
                // skip the duplicates
                // NOTE: what if these elements at start and end were the pivot?
                // check if start is pivot
                if(arr[start]>arr[start+1]){
                    return start;
                }
                start++;
                // check whether the end is pivot or not?
                if(arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;
            }
            // left side is sorted, so pivot should be in right
            else if((arr[start]<arr[mid]) || (arr[start]==arr[mid] && arr[mid]>arr[end])){
                start = mid + 1;
            }
            else{
                end = mid -1;
            }
        }
        return -1;
    }
}
