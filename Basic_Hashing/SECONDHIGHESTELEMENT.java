package Basic_Hashing;
import java.util.*;
public class SECONDHIGHESTELEMENT {
    public static void main(String[] args) {
        int[] arr = {4, 4, 5, 5, 6, 7};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length ; i++){

            int num = arr[i] ;
            map.put(num , map.getOrDefault(num , 0)+1);
        }
        System.out.println(map);
        int high = 0;
        int SecondHigh = 0 ;
        int ans = Integer.MAX_VALUE; 

        for(Map.Entry<Integer , Integer> entry : map.entrySet()){
            int frequ = entry.getValue();
            if(frequ > high){
                SecondHigh  = high;
                high = frequ;
            }else if(high > frequ && frequ > SecondHigh){
                SecondHigh = frequ;
            }
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == SecondHigh) {
                ans = Math.min(ans, entry.getKey());
            }
        }
        if (SecondHigh == 0) {
            System.out.println(-1);
        } else {
            System.out.println(ans);
        }
    }
}
