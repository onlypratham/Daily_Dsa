import java.util.*;

public class sumOfnNatural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Number of digits you wnat sum of : ");
        int n = sc.nextInt();

        int sum = 0;
        for(int i=0; i<=n; i++){
            sum = sum + i;  
        }
        System.out.println(sum);

    }
}
