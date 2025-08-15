public class Main {
    public static void main(String args[]) {
        int[] arr = {1,3,2,4,3};
        System.out.println(minimumPairRemoval(arr));
    }
    
    public static int minimumPairRemoval(int[] nums) {
        int ans = function(nums, 0);

        return ans;
    }

    public static int function(int[] arr, int miniOp) {
        if (arr.length == 1) {
            return miniOp;
        }

        Boolean wrongOrder = checkOrder(arr);

        int[] nums = new int[arr.length - 1];
        if (wrongOrder) {
            int first = 0, second = 1;
            int miniValue = arr[first] + arr[second];
            for(int i = 1; i < arr.length; i++) {
                if(i == arr.length - 1) {
                    break;
                }

                if (miniValue > arr[i] + arr[i + 1]) {
                    first = i;
                    second = i + 1;
                    miniValue = arr[first] + arr[second];
                }

            }

            // int[] nums = new int[arr.length - 1];
            int i = 0;
            while(i < nums.length) {
                if (i == first) {
                    nums[i] = miniValue;
                    i = second + 1;
                    miniOp++;
                } else {
                    nums[i] = arr[i];
                    i++;
                }
            }
        } else {
            return miniOp;
        }

        return function(nums, miniOp);
    }

    public static boolean checkOrder(int[] arr) {
        int Element = arr[0];

        int i = 0;
        while(i < arr.length) {

            if (i == arr.length - 1) {
                break;
            }

            if (arr[i] > arr[i + 1]) {
                return true;
            } else {
                i++;
            }
        }
        
        return false;
    }
}