
import java.util.Scanner;

public class tcs_easy {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int idx =0; idx<n; idx++){
            arr[idx] = sc.nextInt();
        }
        
        int even = 0;
        int odd = 0;
        for(int i=0; i<n; i++){
            if(arr[i]%2 ==0){
                even = even +1 ;
            }
            else{
                odd = odd +1;
            }
        }
        if(odd == even){
            System.out.print(odd+even);
        }
        else{
            System.out.print("Invalid Input");
        }



 
    }
}
