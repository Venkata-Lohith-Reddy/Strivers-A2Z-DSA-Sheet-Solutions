package Basic_Strings;
public class LONGESTCOMMONPREFIX {
    public static String longestCommonPrefix(String[] words) {

        if (words == null || words.length == 0) {
            return "Null";
        }
        
        String first = words[0];
        
        for(int i = 0; i < first.length() ; i++){
            for (int j = 1; j < words.length; j++) {
                if(i >= words[j].length()){
                    return first.substring(0, i);
                }
                if (first.charAt(i) != words[j].charAt(i)) {
                        return first.substring(0, i);
                    }
            }
        }
        return first;
    }
    public static void main(String[] args) {
    String[] words = {};

    System.out.println(longestCommonPrefix(words));
}

}