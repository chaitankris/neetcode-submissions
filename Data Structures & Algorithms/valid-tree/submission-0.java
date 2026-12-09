class Solution {

    public boolean dfs(int node, boolean[] visited, List<List<Integer>> adj, int parent){
        // Mark current node as visited immediately
        visited[node] = true;

        for(int neighbour : adj.get(node)){
            // Skip the edge we just came from
            if(neighbour == parent){
                continue ;
            }

             // If neighbor is already visited, we found a cycle
            if(visited[neighbour]){
                return false;
            }

             // Propagate false upward if a cycle is found deeper in the recursion
            if(!dfs(neighbour, visited, adj, node)){
                return false;
            }
        }

        return true;
    }

    public boolean validTree(int n, int[][] edges) {
        
        // 1. A valid tree with n nodes must have exactly n - 1 edges
        if (edges.length != n - 1) {
            return false;
        }

        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[n];

        // create adj list for the graph
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] p : edges){
            adj.get(p[0]).add(p[1]);
            adj.get(p[1]).add(p[0]);
        }

        // valid tree must be fully connected (only 1 connected component)
        if(!dfs(0, visited, adj, -1)){
            return false;
        }

        for(int i=0; i<n; i++){
            if(!visited[i]){
                return false;
            }
        }

        return true;
    }
}
