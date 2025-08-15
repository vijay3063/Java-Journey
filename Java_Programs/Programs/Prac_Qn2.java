/*Question: Find the Mix.Wealth,(Basic of linearSearch - leetcode Problem) */

// import java.util.Scanner;

public class Prac_Qn2{
    public static void main(String[] args) {
        int[][] nums = {
            {1,2,3,4},{4,5,6,7},{3,4,5,6},{4,5,6,7}
        };
        int Max = MaxWealth(nums);
        System.out.println(Max);
    }
    static int MaxWealth(int[][] nums){
        int max=0;
        for(int row=0;row<nums.length;row++){
            int count=0;
            for(int col=0;col<nums[row].length;col++){
                count = count + nums[row][col];
            }
            int v = row+1;
            System.out.println("Customer "+v+" Wealth is "+count);
            if(max < count){
                max=count;
            }
            
        }
        return max;
    }
}

