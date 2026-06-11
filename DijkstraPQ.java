import java.util.*;

public class DijkstraPQ {

    public static int[] dijkstraPQ(ArrayList<ArrayList<int[]>> adj, int src) {

        int n = adj.size();
        final int INF = Integer.MAX_VALUE / 4;

        int[] dist = new int[n];
        Arrays.fill(dist, INF);

        dist[src] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0];
            int u = top[1];

            if (d != dist[u]) continue;

            ArrayList<int[]> nbrs = adj.get(u);
            for (int i = 0; i < nbrs.size(); i++) {
                int v = nbrs.get(i)[0];
                int w = nbrs.get(i)[1];

                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {

        int vertices = 5;
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < vertices; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(new int[]{1, 4});
        adj.get(0).add(new int[]{2, 1});

        adj.get(2).add(new int[]{1, 2});
        adj.get(2).add(new int[]{3, 4});

        adj.get(1).add(new int[]{3, 5});

        adj.get(3).add(new int[]{4, 3});

        int src = 0;

        int[] result = dijkstraPQ(adj, src);

        System.out.println("Shortest distances from source " + src + ":");
        for (int i = 0; i < result.length; i++) {
            System.out.println("Node " + i + " → " + result[i]);
        }
    }
}
