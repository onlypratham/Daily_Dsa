import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    private static final long INF = Long.MAX_VALUE / 2;

    // A lightweight class to represent a graph edge
    static class Edge {
        int to;
        long weight;

        Edge(int to, long weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    // A pair structure for the PriorityQueue sorted by minimum distance
    static class NodePair implements Comparable<NodePair> {
        int vertex;
        long distance;

        NodePair(int vertex, long distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo( NodePair other) {
            return Long.compare(this.distance, other.distance);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        if (line == null) return;
        st = new StringTokenizer(line);

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // Using an array of ArrayLists for space efficiency
        ArrayList<Edge>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());
            adj[u].add(new Edge(v, w));
            adj[v].add(new Edge(u, w)); // Undirected graph
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        int[] parent = new int[n + 1];
        Arrays.fill(parent, -1);

        PriorityQueue<NodePair> pq = new PriorityQueue<>();

        // Start Dijkstra from vertex 1
        dist[1] = 0;
        pq.add(new NodePair(1, 0));

        while (!pq.isEmpty()) {
            NodePair curr = pq.poll();
            int u = curr.vertex;
            long d = curr.distance;

            // Skip obsolete pairs
            if (d > dist[u]) continue;
            if (u == n) break;

            for (Edge edge : adj[u]) {
                int v = edge.to;
                long weight = edge.weight;

                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.add(new NodePair(v, dist[v]));
                }
            }
        }

        // If vertex n is unreachable, print -1
        if (dist[n] == INF) {
            System.out.println("-1");
        } else {
            // Reconstruct the shortest path backwards
            ArrayList<Integer> path = new ArrayList<>();
            for (int v = n; v != -1; v = parent[v]) {
                path.add(v);
            }
            Collections.reverse(path);

            // Print path elements separated by space
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                sb.append(path.get(i));
                if (i < path.size() - 1) {
                    sb.append(" ");
                }
            }
            System.out.println(sb.toString());
        }
    }
}