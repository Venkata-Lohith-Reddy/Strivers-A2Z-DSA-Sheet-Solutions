package Basic_Arrays;
import java.util.Scanner;
public class COUNTODDINARRAY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of an Array :");
        int n  = sc.nextInt();
        int[] arr = new int[n];
        int oddcount = 0;
        for(int i = 0; i < n ;i++){
            arr[i] = sc.nextInt();
            if(arr[i]%2 != 0){
                oddcount++;
            }
        }
        System.out.println("THE ODD COUNT IN THE ARRAY IS "+ oddcount);
    }
}
