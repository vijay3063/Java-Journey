import java.util.*;

public class Practice5 {

    public static void main(String[] args) {
        int[][] mat = {{0,0,0},{0,1,0},{1,1,1}};
        int[][] ans = findRotation(mat);
        System.out.println(Arrays.deepToString(ans));
    }

    public static int[][] findRotation(int[][] mat) {
        int[][] ans = new int[mat.length][mat.length];

        int n = mat.length - 1;

        for (int i = 0; i <= n; i++) {
            int k = 0;
            for (int j = n; j >= 0; j--) {
                ans[i][k] = mat[j][i];
                k = k + 1;
            }
        }

        return ans;
    }

}
