import java.util.ArrayList;
public class GGL_interview_Qn2
{
	public static void main(String[] args) {
		pad("","9" );
        ArrayList<String> ans = padReturn("","9");
        // System.out.println();
        System.out.println(ans.size());
        System.out.println(padcount("","9" ));
	}
	
	static void pad(String p, String up){
	    if(up.isEmpty()){
	        System.out.println(p);
	        return;
	    }
	    
	    int digit = up.charAt(0) - '0';
	    for(int i=(digit-1)*3 ; i<digit*3 ; i++){
	        char ch = (char)('a'+i);
	        pad(p+ch, up.substring(1));
	    }
	}

	static ArrayList<String> padReturn(String p, String up){
	    if(up.isEmpty()){
	        ArrayList<String> list = new ArrayList<>();
	        list.add(p);
	        return list;
	    }
	    ArrayList<String> ans = new ArrayList<>();
	    int digit = up.charAt(0) - '0';
	    for(int i=(digit-1)*3 ; i<digit*3 ; i++){
	        char ch = (char)('a'+i);
	        ans.addAll(padReturn(p+ch, up.substring(1)));
	        
	    }
	    return ans;
	}
	
	static int padcount(String p, String up){
	    if(up.isEmpty()){
	        return 1;
	    }
	    int count = 0;
	    int digit = up.charAt(0) - '0';
	    for(int i=(digit-1)*3 ; i<digit*3 ; i++){
	        char ch = (char)('a'+i);
	        count = count + padcount(p+ch, up.substring(1));
	    }
	    return count;
	}
}

