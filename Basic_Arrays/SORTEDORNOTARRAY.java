package Basic_Arrays;
import java.util.Scanner;
public class SORTEDORNOTARRAY {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter The Size Of an Array");
       int n = sc.nextInt();
       Boolean result = false;
       int[] arr = new int[n]; 
       for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();        
       }

       for(int i = 1 ; i < n; i++){
        if(arr[i] < arr[i-1]){
            result = true;
        }
       }
       
       if(result){
        System.out.println("The Array is Not Sorted");
       }else{
        System.out.println("The Array is Sorted");
       }
    }
}
