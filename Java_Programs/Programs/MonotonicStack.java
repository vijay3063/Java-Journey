import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class MonotonicStack {
    public static void main(String[] args) {
        int[] nums = {1,3,4,2};
        System.out.println(Arrays.toString(monotonicStack(nums)));
        int[] nums1 = {4,1,2}, nums2 = {1,3,4, 1,2};
        System.out.println(Arrays.toString(nextGreaterElement(nums1, nums2)));
    }

    public static int[] monotonicStack(int[] arr) {
        int l = arr.length;
        int[] result = new int[l];
        Stack<Integer> stack = new Stack<>();
        for (int i = l - 1; i >= 0; i--) {
            while(!stack.isEmpty() && stack.peek() < arr[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                stack.add(arr[i]);
                result[i] = -1;
                continue;
            }
            result[i] = stack.peek();
            stack.add(arr[i]);
        }
        return result;
    }

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int l = nums2.length;
        Map<Integer, Integer> numToNextGreater = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = l - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() < nums2[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                stack.add(nums2[i]);
                numToNextGreater.put(nums2[i], -1);
                continue;
            }
            numToNextGreater.put(nums2[i], stack.peek());
            stack.add(nums2[i]);
        }

        for (final int num : nums2) {
            if (numToNextGreater.containsKey(num)) {
                System.out.println(numToNextGreater.get(num));
            }
        }

        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            if (numToNextGreater.containsKey(nums1[i])) ans[i] = numToNextGreater.get(nums1[i]);
            else ans[i] =  -1;
        }
        return ans;
    }
}
