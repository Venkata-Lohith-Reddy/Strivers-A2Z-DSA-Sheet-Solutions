package ARRAY.Fundamentals;

public class SECONDLARGESTELEMENTINARRAY {
    public static void main(String[] args) {
        int[] arr ={10,20,30,20,20,-1,2,-22};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i= 0 ;i < arr.length ;i++){
            if(largest < arr[i]){
                second = largest;
                largest = arr[i];
            }else if(arr[i] < largest  && arr[i] > second){
                second = arr[i];
            }
        }
        System.out.println(largest);
        System.out.println(second);
    }
}
