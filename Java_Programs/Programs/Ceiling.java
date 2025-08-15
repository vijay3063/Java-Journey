// Ceiliing a number form the given Array,
// Ceiling(arr[2,4,9,14,18],target=14)= 14,
// Ceiling(arr[2,4,9,14,18],target=15)= 16;
// Ceiling : It is a real number is the Smallest Element in Array greater than or equal to target

public class Ceiling {
    public static void main(String[] args) {
        int target = 11;
        System.out.println("Enter your target : "+target);
        int[] arr = {-12,-10,-4,0,1,3,9,12,13,46,57,68,79,89,90};
        int ans = Search(arr, target);
        System.out.print("This is your Ceiling : ");
        System.out.println(ans);
    }
    static int Search(int[] arr,int target){
        if(target>arr[arr.length-1]){
            return -1;
        }
        int start =0;
        int end = arr.length-1;
        int mid=0;
        while(start<=end){
            mid = start + (end - start)/2;
            if(arr[mid]>target){
                end=mid-1;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else if(arr[mid]==target){
                return arr[mid];
            }
            else{
                return arr[start];
            }
        }
        return arr[start];
    }
}
