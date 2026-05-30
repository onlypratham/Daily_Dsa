import java.util.*;

public class Main {
    public static void fined(int[] entering, int[] exiting, int n){
        Set<Integer> skipped = new HashSet<>();
        int i = 0, j = 0;
        int finedCars = 0;

        while(j < n){
            if(entering[i] == exiting[j]){
                i++;
                j++;
            } else if(skipped.contains(entering[i])){
                i++; // already processed earlier
            } else {
                skipped.add(exiting[j]);
                finedCars++;
                j++;
            }
        }

        System.out.println(finedCars);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] entering = new int[n];
        int[] exiting = new int[n];

        for(int i = 0; i < n; i++){
            entering[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++){
            exiting[i] = sc.nextInt();
        }

        fined(entering, exiting, n);
    }
}