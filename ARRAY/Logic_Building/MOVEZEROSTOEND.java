package ARRAY.Logic_Building;

import java.util.Arrays;

public class MOVEZEROSTOEND {
    public static void main(String[] args) {
        int[] arr ={1,6,0,5,0,0,6,8,6};
        int left = 0;
        int right = 0;
        int temp = 0;
        while( right < arr.length){
            if(arr[right] != 0){
                temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
            }
            right++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
