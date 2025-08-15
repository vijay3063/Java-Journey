// Skipping the Particular Index or Particular Character
//In this Prac_Qn11, We have use substring (which is new(for me))
public class Prac_Qn11{

    public static void main(String[] args){
        String ans = skipApp_notApple("App is in Red Color");
        System.out.println(ans);
    }
    
    // static String skipCharacter(String str){
    //     if(str.isEmpty()){
    //         return "";
    //     }
    //     char ch = str.charAt(0);
        
    //     if(ch == 'a' || ch == 'A'){
    //         return skipCharacter(str.substring(1));
    //     } else{
    //         return ch + skipCharacter(str.substring(1));
    //     }
    // }

    // static String skipString(String str){
    //     if(str.isEmpty()){
    //         return "";
    //     }
        
        
    //     if(str.startsWith("Apple")){
    //         return skipString(str.substring(5));
    //     } else{
    //         return str.charAt(0)+skipString(str.substring(1));
    //     }
    // }

    static String skipApp_notApple(String str){
            if(str.isEmpty()){
                return "";
            }
            
            
            if(str.startsWith("App") && !str.startsWith("Apple")){
                return skipApp_notApple(str.substring(3));
            } else{
                return str.charAt(0) + skipApp_notApple(str.substring(1));
            }
     }
    
}

