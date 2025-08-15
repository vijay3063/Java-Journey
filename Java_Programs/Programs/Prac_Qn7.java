//Cycle Sort Algorithm Question, also Amazon Interview Questions
// Question: Find the Missing Number.
//Example: arr = {4,0,2,1} = {0,1} = {3,0,1} 

public class Prac_Qn7{
    public static void main(String[] args) {
        int[] arr = {4,0,2,1};
        cycle(arr);
        // System.out.println(Arrays.toString(arr));
        int ans = compare(arr);
        System.out.println(ans);
    }
    static int compare(int[] arr){
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i] != i){
                return i;
            }
        }
        return arr.length;
    }
    static void cycle(int[] arr){
        int i=0;
        while(i<=arr.length-1){
            int correct = arr[i];
            if(arr[i] == arr.length){
                i++;
            }
            else if(arr[i] != arr[correct]){
                    swap(arr, i, correct);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[] arr, int i, int correct){
        int temp = arr[i];
        arr[i] = arr[correct];
        arr[correct] = temp;
    }
}
