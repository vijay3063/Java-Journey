//a noormal linearSearch in the String Arrays with time complexcity of O(n).
import java.util.Scanner;

public class linearSearch2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "Vijay";
        String name = "Vardhar";
        System.out.print("Enter your target to Search : ");
        char target = sc.next().trim().charAt(0);
        System.out.print("In Search1 : ");
        System.out.println(Search1(str,target));
        System.out.print("in Search2 : ");
        System.out.println(Search2(name,target));

        sc.close();

    }
    static boolean Search2(String str, char target){
        if(str.length()==0){
            return false;
        }
        for(char ch : str.toCharArray()){
            if(ch == target){
                return true;
            }
        }
        return false;
    }
    static boolean Search1(String str, char target){
        if(str.length()==0){
            return false;
        }
        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }
        }
        return false;
    }
}