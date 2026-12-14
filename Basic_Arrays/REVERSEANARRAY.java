package Basic_Arrays;
import java.util.Scanner;
public class REVERSEANARRAY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size :");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }

        int left = 0 ; 
        int right = n-1;
        int temp = 0;

        while(left < right){
            temp = arr[right];
            arr[right] = arr[left];
            arr[left] = temp;
            left++;
            right--;
        }

        for(int i = 0 ; i < n; i++){
            System.out.println(arr[i]);
        }


    }
}
