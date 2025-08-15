// Find the Smallest Letter Greater Than Target : Given a character array letter that is sorted in non-decreasing order and a 
//character target, return the smallest character in the Array that is larger than target.
// Note :  that the latter wrap round.
// for ex : if target = 'z', and letters=['a','b'], the answer='a'.


public class Practice1 {
    public static void main(String[] args) {
        char[] arr = {'b','c','f','h','k'};
        char target = 'e';
        char ans = bs(arr, target);
        System.out.println(ans);
    }

    static char bs(char[] arr, char target) {
        int s = 0;
        int e = arr.length - 1;
        while (s <= e) {
            int m = s + (e - s) / 2;
            if(target < arr[m]) {
                e = m - 1;
            } else {
                s = m + 1;
            }
        }

        return arr[s%arr.length];
    }
}

