package Basic_Strings;
import java.util.HashMap;
public class ISOMORPHICSTRING {

    public static boolean isIsomorphic(String s, String t) {
        
        HashMap<Character, Character> map = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(int i = 0; i < s.length() ;i++){
            char a = s.charAt(i);
            char b = t.charAt(i);
            if(map.containsKey(a)){
                if (map.get(a) != b) {
                    return false;
                }
            }else{
                if(map.containsValue(b)){
                    return false;
                }else{
                    map.put(a, b);
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "Lohi";
        String t = "vais";
        System.out.println(isIsomorphic(s, t));
    }
}