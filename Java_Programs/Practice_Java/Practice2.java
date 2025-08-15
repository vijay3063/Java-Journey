//find the first and last position of target
// arr = {5,7,7,8,8,9,10}

import java.util.*;

public class Practice2 {

    public static void main(String[] args) {
        int[] arr = {5,7,7,8,8,9,10};
        int target = 8;
        int[] ans = findRange(arr, target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] findRange(int[] arr, int target) {
        int[] ans = new int[2];

        int left = findLocation(arr, target, true);
        int right = findLocation(arr, target, false);

        ans[0] = left;
        ans[1] = right;

        return ans;
    }

    static int findLocation(int[] arr, int target, boolean checkFront) {
        int ans = -1;
        int s = 0;
        int e = arr.length - 1;
        while (s <= e) {
            int m = s + (e - s) / 2;
            if (target < arr[m]) {
                e = m - 1;
            }
            else if (target > arr[m]) {
                s = m + 1;
            } 
            else {
                ans = m;
                if(checkFront) {
                    e = m - 1;
                } else {
                    s = m + 1;
                }
            }
        }
        return ans;
    }
}
