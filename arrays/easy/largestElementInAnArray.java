
import java.util.Scanner;


public class largestElementInAnArray {
    public static void largestElement( int arr[], int n ){

    }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("number of elements array should have");
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
    }
}
