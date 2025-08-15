// Find the Smallest Letter Greater Than Target : Given a character array letter that is sorted in non-ddecreasing order and a 
//character target, return the smallest character in the Array that is larger than target.
// Note :  that the latter wrap round.
// for ex : if target = 'z', and letters=['a','b'], the answer='a'.

public class leetcode_Qn1 {
    public static void main(String[] args) {
        char target = 'e';
        System.out.println("Enter your target : "+target);
        char[] arr = {'b','c','f','h','k'};
        char ans = Search(arr, target);
        System.out.print("Output : ");
        System.out.println(ans);
    }
    static char Search(char[] arr, char target){
        int start=0;
        int end= arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target<arr[mid]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return arr[start%arr.length];
    }
}
