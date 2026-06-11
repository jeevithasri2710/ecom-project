import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class topologicalSortKahn {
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

    
}
