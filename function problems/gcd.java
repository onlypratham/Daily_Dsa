import java.util.*;

public class gcd {
    public static void gcd_of_two_numbers(int a, int b){
        int hcf = 1;

        for (int i = 1; i <= Math.min(a, b); i++) {
            if(a % i == 0 && b % i == 0){
                hcf = i;
            }
        }

        System.out.println(hcf);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        gcd_of_two_numbers(a, b);
    }
}