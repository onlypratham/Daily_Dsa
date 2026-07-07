
import java.util.Scanner;


public class rotateArray {
    public static void rotate(int arr[], int n){
        int temp = arr[0];

        for(int i = 1; i<n; i++){
            arr[i-1] = arr[i];
        }
        arr[n-1] = temp;

        for(int j = 0; j<n; j++){
            System.out.print(arr[j]);
            
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("how many rotations?");
        int num_of_rotations = sc.nextInt();

        for(int j = 0; j<num_of_rotations; j++){
            rotate(arr, n);
            System.out.print("\n");
        }

    }
}
