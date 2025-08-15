import java.util.Arrays;


public class Just {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        int[] ans = mergeSort(arr);
        System.out.println(Arrays.toString(ans));
    }

    static int[] mergeSort(int[] arr) {

        if(arr.length == 1) {
            return arr;
        }

        int m = arr.length / 2;

        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, m));
        int[] right = mergeSort(Arrays.copyOfRange(arr, m, arr.length));

        int[] merge = Merge(left, right);

        return merge;
    }

    static int[] Merge(int[] first, int[] second) {
        int i = 0;
        int j = 0;
        int k = 0;

        int[] ans = new int[first.length + second.length];

        while(i < first.length  &&  j < second.length) {
            if(first[i] < second[j]) {
                ans[k] = first[i];
                i++;
            } else {
                ans[k] = second[j];
                j++;
            }
            k++;
        }

        while(i < first.length) {
            ans[k] = first[i];
            k++;
            i++;
        }

        while(j < second.length) {
            ans[k] = second[j];
            k++;
            j++;
        }

        return ans;
    }
}