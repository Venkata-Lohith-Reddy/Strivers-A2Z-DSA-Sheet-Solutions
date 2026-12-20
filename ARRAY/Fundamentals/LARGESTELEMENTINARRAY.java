package ARRAY.Fundamentals;

public class LARGESTELEMENTINARRAY {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5,6,5,4,3,2,3,4,33,4};
        int largest = 0;
        for(int i= 0 ;i < arr.length ;i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }
        System.out.println(largest);
    }
    
}
