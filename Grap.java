import java.util.*;

public class Grap {
    private ArrayList<ArrayList<Integer>> adj;

    public Grap(int n){
        adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>()); 
        }
    }

    public void Print(){
        for (int i = 0; i < adj.size(); i++){
            System.out.println(i + " -> " + adj.get(i));
        }
    }

    public void createEdge(int u, int v){
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // Breadth First Search
    public void BFS(int start){
        boolean[] visited = new boolean[adj.size()];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS Traversal: ");

        while(!q.isEmpty()){
            int node = q.poll();
            System.out.print(node + " ");

            for(int neighbour : adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }
        System.out.println();
    }

    public void DFS(int start){
        boolean[] visited = new boolean[adj.size()];
        System.out.print("DFS Traversal: ");
        dfsUtil(start, visited);
        System.out.println();
    }

    private void dfsUtil(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        for(int v : adj.get(u)){
            if(!visited[v]){
                dfsUtil(v, visited);
            }
        }
    }

    public static void main(String[] args){
        Grap g = new Grap(5);

        g.createEdge(0, 1);
        g.createEdge(0, 2);
        g.createEdge(1, 3);
        g.createEdge(2, 4);

        g.Print();
        g.BFS(0);
        g.DFS(0);
    }
}
