import java.util.*;

public class ReplaceCharacter {

    // Precompute factorials up to 10
    static long[] fact = new long[11];

    static void computeFactorials() {
        fact[0] = 1;
        for (int i = 1; i <= 10; i++) {
            fact[i] = fact[i - 1] * i;
        }
    }

    // Calculate number of distinct permutations
    static long countPermutations(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        long res = fact[s.length()];
        for (int f : freq) {
            if (f > 1) {
                res /= fact[f];
            }
        }
        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        computeFactorials();

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            long best = Long.MAX_VALUE;
            String answer = s;

            // Try all (i, j)
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    char[] arr = s.toCharArray();
                    arr[i] = arr[j];
                    String candidate = new String(arr);

                    long perms = countPermutations(candidate);

                    if (perms < best) {
                        best = perms;
                        answer = candidate;
                    }
                }
            }

            System.out.println(answer);
        }

        sc.close();
    }
}
