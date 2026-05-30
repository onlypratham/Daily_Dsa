import java.util.*;

public class CompositePermutation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();   // number of test cases

        while (t-- > 0) {

            int n = sc.nextInt();   // length of permutation

            // For n = 2 or 3, solution is impossible
            if (n == 2 || n == 3) {
                System.out.println(-1);
                continue;
            }

            ArrayList<Integer> odd = new ArrayList<>();
            ArrayList<Integer> even = new ArrayList<>();

            // Separate odd and even numbers
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0)
                    even.add(i);
                else
                    odd.add(i);
            }

            // Reverse both lists
            Collections.reverse(odd);
            Collections.reverse(even);

            // Print the permutation
            for (int x : odd)
                System.out.print(x + " ");
            for (int x : even)
                System.out.print(x + " ");

            System.out.println();
        }

        sc.close();
    }
}
