package Basic_Strings;
public class LARGESTODDNUMBERINSTRING {
    public static void main(String[] args) {
            String s = "135790";
            int end = -1;
            int start = 0;
            for(int i = s.length()-1;i >= 0 ; i--){

                if((s.charAt(i) - '0') % 2 != 0){
                    end = i;
                    break;
                }

            }
            while(start <= end && s.charAt(start) == '0'){
                start++;
            }
            if(end == -1){
                System.out.println("");
            }else{
                System.out.println(s.substring(start, end+1));
            }
        }
}
