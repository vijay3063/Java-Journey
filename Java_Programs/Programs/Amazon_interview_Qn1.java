import java.util.ArrayList;
public class Amazon_interview_Qn1 
{
    public static void main(String[] args){
        Die("", 4);
        ArrayList<String> ans = DieReturn("", 4); //prints the Outputs
        System.out.println(ans.size()); // pritns the Size of the ArrayList
        System.out.println(DieCount("", 4)); // prints the Count of the Outputs
    }
    
    static void Die(String p, int target){
        if(target == 0){
            System.out.println(p);
            return;
        }
        
        for(int i=1; i<=6 && i<=target; i++){
            Die((p+i), target-i);
        }
    }
    
    static ArrayList<String> DieReturn(String p, int target){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for(int i=1; i<=6 && i<=target; i++){
            list.addAll(DieReturn((p+i), target-i));
        }
        return list;
    }
    
    static int DieCount(String p, int target){
        if(target == 0){
            return 1;
        }
        int count = 0;
        for(int i=1; i<=6 && i<=target; i++){
            count =  count + DieCount((p+i), target-i);
        }
        return count;
    }
}
