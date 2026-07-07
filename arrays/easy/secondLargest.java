import java.util.Scanner;

public class secondLargest {
    public static void secondlargestelement(int[] arr, int n){
        int largest = arr[0];
        for (int i = 0; i < n; i++) {
            if(arr[i]> largest){
                largest = arr[i];
            }
        }

        int secondlargest = -1;
        for (int idx = 0; idx < n; idx++) {
            if(arr[idx]>secondlargest && arr[idx] != largest){
                secondlargest = arr[idx];
            }
         
        }
        System.out.print(secondlargest);


    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int idx = 0; idx < n; idx++) {
           arr[idx] = sc.nextInt();
        }
        secondlargestelement(arr, n);
    }
}
