import java.util.Scanner;

public class medium {
    public static void nextGreater(int arr[], int n){
        for(int i = 0; i<n; i++){
            for(int j = i+1; j<n; j++){
                if(arr[i]< arr[j]){
                    System.out.print(arr[j]);
                    break;
                }
                else{
                    System.out.print(-1);
                }
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < n ; i++) {
            arr[i] = sc.nextInt();
        }

        nextGreater(arr, n);

        }
    
}
