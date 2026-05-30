import java.util.*;

public class p_n_zero {

    public static void positive_negative_zero(int n, int[] numbers){
        int positive = 0;
        int zeros = 0;
        int negative = 0;

        for (int i = 0; i < n; i++) {

            if(numbers[i] == 0){
                zeros++;
            } else if(numbers[i] > 0){
                positive++;
            } else {
                negative++;
            }
        }

        System.out.println("positive : " + positive);
        System.out.println("negative : " + negative);
        System.out.println("zeros : " + zeros);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of elements
        int[] numbers = new int[n];

        // taking input
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        positive_negative_zero(n, numbers);
    }
}