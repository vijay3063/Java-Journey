//find the first and last position of the target

import java.util.Arrays;
public class leetcode_Qn2 {
    public static void main(String[] args) {
        int target = 8;
        System.out.println("Enter your target : "+target);
        int[] arr = {5,7,7,8,8,9,10};
        int[] ans = Range(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] Range(int[] nums, int target){
        int[] ans = {-1,-1};
        //check for first occurance if target first
        int start= search(nums, target, true);
        int end = search(nums, target, false);

        ans[0] = start;
        ans[1] = end;

        return ans;
    }
    //5,7,7,8,8,9,10
    static int search(int[] nums, int target, boolean findStartIndex){
        int ans = -1;
        int start =0 ;
        int end  = nums.length-1;
        while(start<=end){
            int mid = start + (end - start) / 2 ;
            if(target<nums[mid]){
                end = mid - 1 ;
            }
            else if(target>nums[mid]){
                start = mid + 1 ;
            }
            else{
                ans = mid;
                if(findStartIndex){
                    end = mid-1;                  
                }
                else{
                    start = mid+1;
                }
            }
        }
        return ans;
    }
}
