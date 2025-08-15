import java.util.Arrays;

public class Practice4 {
    public static void main(String[] args) {
        // int[][] arr = {{1,2,3,4,5}, {16,17,18,19,6}, {15,24,25,20,7}, {14,23,22,21,8}, {13,12,11,10,9}};
        int[][] arr = {{1,2,3,4,5,6}, {12,11,10,9,8,7}};
        int[] num = new int[arr.length * arr[0].length];
        int[] ans = fun(arr, 0, 0, arr[0].length - 1, arr.length - 1, 0, num);
        System.out.println(Arrays.toString(ans));
    }

    public static int[] fun(int[][] arr, int top, int left, int right, int down, int a, int[] ans) {

        for (int i = left; i <= right; i++) {
            ans[a] = arr[top][i];
            a += 1;
        } top += 1;

        for (int i = top; i <= down; i++) {
            ans[a] = arr[i][right];
            a += 1;
        } right -= 1;

        for (int i = right; i >= left; i--) {
            ans[a] = arr[down][i];
            a += 1;
        } down -= 1;

        for (int i = down; i >= top; i--) {
            ans[a] = arr[i][left];
            a += 1;
        } left += 1;

        if(!isEmpty(ans)) {
            fun(arr,top,left,right,down, a, ans);
        }

        return ans;
    }

    public static boolean isEmpty(int[] ans) {
        for (int i = 0; i < ans.length; i++) {
            if (ans[i] == 0) {
                return false;
            }
        }

        return true;
    }
}
