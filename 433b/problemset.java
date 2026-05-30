import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        // Fast input
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // Read n
        int n = Integer.parseInt(br.readLine());

        long[] v = new long[n];
        long[] u = new long[n];

        // Read array v
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            v[i] = Long.parseLong(st.nextToken());
            u[i] = v[i]; // copy for sorting
        }

        // Sort u
        Arrays.sort(u);

        // Prefix sums
        long[] prefV = new long[n + 1];
        long[] prefU = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            prefV[i] = prefV[i - 1] + v[i - 1];
            prefU[i] = prefU[i - 1] + u[i - 1];
        }

        // Read number of queries
        int m = Integer.parseInt(br.readLine());

        StringBuilder output = new StringBuilder();

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());

            int type = Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

            long ans;
            if (type == 1) {
                ans = prefV[r] - prefV[l - 1];
            } else {
                ans = prefU[r] - prefU[l - 1];
            }

            output.append(ans).append("\n");
        }

        System.out.print(output.toString());
    }
}
