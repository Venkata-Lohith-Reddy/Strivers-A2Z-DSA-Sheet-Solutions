package Basic_Hashing;
import  java.util.*;
public class SUMOFMINANDMAXFREQ {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 3, 4, 4};

        int maxfreq = 0 ;
        int minfreq = Integer.MAX_VALUE;
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < arr.length ; i++){
            int num = arr[i] ;
            map.put(num , map.getOrDefault(num , 0)+1);
        }
        
        for(Map.Entry<Integer , Integer> entry : map.entrySet()){
            int freq = entry.getValue();
            if(freq > maxfreq){
                maxfreq = freq;
            }
            if( freq <minfreq ) {
                minfreq = freq;
            }
            
        }
        System.out.println(minfreq + maxfreq);
    }
}
