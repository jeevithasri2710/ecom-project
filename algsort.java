import java.util.*;

public class algsort {

    ArrayList<ArrayList<Integer>> adj;  

    public algsort(int n) {
        adj = new ArrayList<>();       

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);            
    }

    public ArrayList<Integer> topologicalSortKahn() {

        int n = adj.size();
        int[] indeg = new int[n];

        for (int u = 0; u < n; u++) {
            ArrayList<Integer> nbrs = adj.get(u);
            for (int i = 0; i < nbrs.size(); i++) {
                int v = nbrs.get(i);
                indeg[v]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indeg[i] == 0) q.offer(i);
        }

        ArrayList<Integer> order = new ArrayList<>();

        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            ArrayList<Integer> nbrs = adj.get(u);
            for (int i = 0; i < nbrs.size(); i++) {
                int v = nbrs.get(i);
                indeg[v]--;
                if (indeg[v] == 0) q.offer(v);
            }
        }

        return order;
    }

    public static void main(String[] args) {

        algsort g = new algsort(6);

        g.addEdge(5, 2);
        g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(4, 1);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        System.out.println(g.topologicalSortKahn());
    }
}
