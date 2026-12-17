package Basic_Strings;
import java.util.Arrays;
import  java.util.*;
public class PALINDROMECHECK {
    public static boolean isPalindrome(String s){
        
        int left = 0;
        int right = s.length()-1;
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
        left++;
        right--;
        }
    return true;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("hannah"));
        System.out.println(isPalindrome("aabbaaa"));
        System.out.println(isPalindrome("level"));
        
    }
    
}
