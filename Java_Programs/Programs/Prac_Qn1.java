/*Question: Find Even Number of the Digit in given numbers,(Basic of linearSearch - leetcode Problem) */


public class Prac_Qn1{
    public static void main(String[] args) {
        int[] nums = {18,124,9,1769,98,1};
        System.out.println(findNumbers(nums));
    }
    static int findNumbers(int[] nums){
        int count =0;
        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            if(even(num)){
                count++;
            }
        }
        return count;
    }
    static boolean even(int num){
        int numberofDigits = digits(num);
        return numberofDigits%2==0;
    }
    static int digits(int num){
        int n = num;
        int count = 0;
        while(n>0){
            count++;
            n/=10;
        }
        return count;
    }
}