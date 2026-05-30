import java.util.*;
public class exponent {
    public static void x_power_n(int x, int n){
        int result = 1;
        for (int i = 0; i < n; i++) {
            result = result * x;
        }
        System.out.print(result);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        x_power_n(x,n);


    }
}
