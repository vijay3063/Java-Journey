//Question : Find the Peak element of the Array.
// also additionally same solution for zig-zag array not even the sorted array(I mean say that this logic is very imp)
//2,4,9,10,12,14,18,19,20,30,40,50,60,70,80,90,100,17,15,11,7,5,1,0,-12
public class Prac_Qn4{
    public static void main(String[] args) {
        int[] arr = {2,4,9,10,12,14,18,19,20,30,40,50,60,70,80,90,100,17,15,11,7,5,1,0,-12};
        int ans = Function(arr);
        System.out.println(ans);
    }
    static int Function(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int mid = start + (end - start)/2;
            if(arr[mid]>arr[mid+1]){
                // you are in decreasing part of array
                // this may be the ans, but look at left
                // this is why end != mid - 1
                end = mid;
            }
            else{
                start = mid+1;
            }
            //in the end, start == end and pointing to the largest number bcz of the 2 checks above
            //start and end are always trying to find max element in the above in the above 2 checks
            //hence, when they are pointing to just one element, that is the max one because that is what the checks say
            //more eleboration: at every point of time for start and end, they have the best possible ans till that time
            //and if we are saying that only one item is remaining, hence cause of above line that is the best possible ans
        }
        return arr[start]; // return arr[end] because start and end are both are same
    }
}