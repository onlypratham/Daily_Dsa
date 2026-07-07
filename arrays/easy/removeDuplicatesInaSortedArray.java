
import java.util.Scanner;



public class removeDuplicatesInaSortedArray {
    public static void removeDuplicates(int arr[], int n){
        int i = 0;
        for(int j = 1; j<n; j++){
            if(arr[i] != arr[j]){
                arr[i+1] = arr[j];
                i++;
            }
        }
        System.out.print(i+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int idx = 0; idx < n; idx++) {
            arr[idx] = sc.nextInt();
            
        }

        removeDuplicates(arr, n);
    }
}
