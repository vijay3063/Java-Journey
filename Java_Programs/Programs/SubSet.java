import java.util.ArrayList;
public class SubSet {
    // public static void main(String[] args) {
    //     char ch = 'a';
    //     System.out.print("ASCII vaule of character : ");
    //     System.out.println(ch + 0);
    // }
    public static void main(String[] args) {
        // String string = "abc";
        System.out.println(subseqASCII("","abc"));
    }

    // static void subsets_OfString(String ans, String str){
    //     if(str.isEmpty()){
    //     System.out.println(ans);
    //     return;
    //     }
                
    //     char ch = str.charAt(0);
                
    //     subsets_OfString(ans+ch, str.substring(1));
    //     subsets_OfString(ans, str.substring(1));
    // }

    // static ArrayList<String> subseqRet(String ans, String str){
    //     if(str.isEmpty()){
    //     ArrayList<String> list = new ArrayList<>();
    //     list.add(ans);
    //     return list;
    //     }
                
    //     char ch = str.charAt(0);
                
    //     ArrayList<String> left = subseqRet(ans+ch, str.substring(1));
    //     ArrayList<String> right = subseqRet(ans, str.substring(1));

    //     left.addAll(right);
    //     return left;
    // }

    static ArrayList<String> subseqASCII(String ans, String str){
            if(str.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            // Avoid the Empty String
            if(!ans.isEmpty()){
                list.add(ans);
                return list;
            }
            else{
                return list;   
            }
            }
                    
            char ch = str.charAt(0);
                    
            ArrayList<String> left = subseqASCII(ans+ch, str.substring(1));
            ArrayList<String> mid = subseqASCII(ans, str.substring(1));
            ArrayList<String> right =subseqASCII(ans + (ch+0), str.substring(1));
            left.addAll(right);
            left.addAll(mid);
            return left;
        }

}

