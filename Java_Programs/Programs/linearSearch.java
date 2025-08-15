//a normal linearSearch in the given Array with time complexcity O(n).

import java.util.Scanner;
public class linearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Target : ");
        int target = sc.nextInt();
        System.out.print("Enter your Array : ");
        int[] arr = new int[10];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int ans = linearsearch(arr , target);
        System.out.println(ans);

        sc.close();
    }
    static int linearsearch(int[] arr, int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
