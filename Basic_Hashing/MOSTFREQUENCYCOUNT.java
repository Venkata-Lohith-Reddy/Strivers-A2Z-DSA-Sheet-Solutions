package Basic_Hashing;

import java.util.HashMap;
import java.util.Map;

public class MOSTFREQUENCYCOUNT {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 1, 2, 3, 2};

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length ; i++){

            int num = arr[i] ;
            map.put(num , map.getOrDefault(num , 0)+1);
        }
        System.out.println(map);
        int max= 0;
        int ans = 0;
        for(Map.Entry<Integer , Integer> entry : map.entrySet()){
            if(entry.getValue()>max){
                max = entry.getValue();
                ans = entry.getKey();
            }
        }
        System.out.println(max);
        System.out.println(ans);
    }
    
}
