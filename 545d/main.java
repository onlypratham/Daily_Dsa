import java.util.*;
public class main {
    public static void satisfied_count(int[] customers , int n){
        int sum = 0;
        int count = 0;
        Arrays.sort(customers);
        for (int i = 0; i < n; i++) {
            if(sum <= customers[i]){
                count++;
                sum = sum+ customers[i];
            }
        
        }
        System.out.print(count);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int customers[] = new int[n];
        for(int i = 0; i<n; i++){
            customers[i] = sc.nextInt();
        }

        satisfied_count( customers, n);
    }
}
