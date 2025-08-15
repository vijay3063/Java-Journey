import java.util.*;

public class GreedyProblem_1 {
    public static void main(String[] args) {
        int[] arr = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int ans1 = maxArea(arr);
        System.out.println("Maximum water that can be contained: " + ans1);
        int ans2 = GreedySolution(arr);
        System.out.println("Maximum water that can be contained (Brute Force): " + ans2);
    }

    // Optimal Approach 
    public static int maxArea(int[] arr) {
        int i = 0, j = arr.length - 1;
        int MaxWater = 0;
        while (i != j) {
            int width = j - i;
            int height = Math.min(arr[i], arr[j]);
            int TotalWater = width * height;
            if (MaxWater < TotalWater) MaxWater = TotalWater;
            if (arr[i] > arr[j]) j--;
            else i++;
        }
        return MaxWater;
    }

    // Brute Force Approach
    public static int GreedySolution(int[] arr) {
        if (arr.length == 2) return Math.min(arr[0], arr[1]);
        int totalWater = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int width = j - i;
                int height = Math.min(arr[i], arr[j]);
                int maxWaterContains = width * height;
                if (totalWater < maxWaterContains) totalWater = maxWaterContains;
            }
        }
        return totalWater;
    }
}
