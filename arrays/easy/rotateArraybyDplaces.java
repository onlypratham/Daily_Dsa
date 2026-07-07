
import java.util.Scanner;

public class rotateArraybyDplaces {
    public static void rotatebyd(int arr[], int n, int d){
        d = d%n;
        int temp[] = new int[d];

        for(int tempidx = 0; tempidx<d; tempidx++){
            temp[tempidx] = arr[tempidx];
        }

        for(int i = d; i<n; i++){
            arr[i-d] = arr[i];
        }
        for( int j = n-d; j<n; j++){
            arr[j] = temp[j-(n-d)];
        }

        for(int k = 0; k<n; k++){
            System.out.print(arr[k]);
        }


    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("number of elements in array");

        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("input the elements");
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }


        System.out.print("number of rotations");
        int d = sc.nextInt();

        rotatebyd(arr, n, d);
    }
}
