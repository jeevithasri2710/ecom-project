// Undirected Graph - Detect Cycle using BFS

boolean hasCycleBFS(List<List<Integer>> adj) {

    int n = adj.size();
    boolean[] visited = new boolean[n];
    int[] parent = new int[n];

    // Initialize parent array
    for (int i = 0; i < n; i++)
        parent[i] = -1;

    Queue<Integer> q = new LinkedList<>();

    // BFS for every connected component
    for (int s = 0; s < n; s++) {

        if (visited[s]) continue;

        visited[s] = true;
        parent[s] = -1;
        q.offer(s);

        while (!q.isEmpty()) {

            int u = q.poll();
            System.out.println("[TRACE] BFS pop: " + u + " queue=" + q);

            List<Integer> neighbors = adj.get(u);

            for (int vi = 0; vi < neighbors.size(); vi++) {

                int v = neighbors.get(vi);

                // If not visited → visit
                if (!visited[v]) {
                    visited[v] = true;
                    parent[v] = u;

                    System.out.println(
                        "[TRACE] visit " + v +
                        " parent[" + v + "]=" + parent[v]
                    );

                    q.offer(v);
                }
                // If visited and not parent → cycle found
                else if (parent[u] != v) {
                    System.out.println(
                        "[TRACE] found visited non-parent neighbor u=" + u +
                        " v=" + v + " parent[u]=" + parent[u]
                    );
                    return true;   // CYCLE FOUND
                }
            }
        }
    }

    return false;  // No cycle in any component
}
