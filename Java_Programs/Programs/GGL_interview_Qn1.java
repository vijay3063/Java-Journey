// Google interview Question
//Question: Split Array largest sum
//Given an array "arr" which contains of non-negatuve integers and an integer "m", you can split the array into m non-empty continues
//sub-arrays. Write an algorithm to minimize the largest among those m sub-arrays
// Example 1: Input: arr={7,2,5,10,8} and Output: 18
// Example 2: Input: arr={1,2,3,4,5} and Output: 9



public class GGL_interview_Qn1 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int m = 3;
        System.out.println("Enter your target : "+m);
        System.out.println(splitArray(arr, m));
    }

    static int splitArray(int[] arr, int m){
        int start =0;
        int end =0;

        for (int i=0;i<arr.length;i++){
            start = Math.max(start, arr[i]); //int the end of the loop this will contain the max item from the array
            end+= arr[i];
        }

        //binary search
        while(start< end){
            //try for the middle as potential ans
            int mid = start + (end-start)/2;

            //calculate how many pieces you can divide this in with this max sum
            int sum = 0;
            int pieces =1;
            for(int num : arr){
                if(sum + num > mid){
                    //you can not add this in this sub array, make new one
                    //say you add this num in new sub array, then sum = num
                    sum = num;
                    pieces++;
                }
                else{
                    sum+= num;
                }
            }

            if(pieces > m){
                start = mid +1;
            }
            else{
                end = mid;
            }
        }

        return end; //because both start == end
    }
}