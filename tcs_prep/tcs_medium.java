
import java.util.Scanner;

public class tcs_medium {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int total_tickets = sc.nextInt();
        int arr[] = new int[total_tickets];
        for(int idx = 0; idx<total_tickets; idx++){
            arr[idx] = sc.nextInt();
        }

        
        int tickets_taken = sc.nextInt();
        int arr2[]= new int[tickets_taken];
        for(int i = 0; i<tickets_taken; i++){
            arr2[i] = sc.nextInt();

        }
        int output = 0;
        for( int index = 0; index<total_tickets; index++){
            for(int secondIndex =0; secondIndex<tickets_taken; secondIndex++){
                if(arr2[secondIndex] == arr[index]){
                    output = output*10+arr2[secondIndex]%10;
                }
            }
        }
        if(output == tickets_taken){
        System.out.print(output);

        }
        else{
            System.out.print(-1);
        }
    } 
}
