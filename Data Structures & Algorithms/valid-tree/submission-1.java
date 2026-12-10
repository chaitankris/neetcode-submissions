class Solution {
    // using DSU
    class Dsu{
        int components;
        int v;
        int[] parent;
        int[] rank;

        public Dsu(int v){
            this.v = v;
            parent = new int[v];
            rank = new int[v];
            components = v;
            for(int i=0; i<v; i++){
                parent[i] = i;
                rank[i] = 0;
            }
        }

        public int find(int x){
            if(parent[x] != x){
                // Path compression
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        public boolean union(int u, int v){
            int parU = find(u);
            int parV = find(v);

            if(parU == parV){
                // parent of u & v are same that means there is a cycle;
                return false;
            }
            
            
            if(rank[parU] == rank[parV]){
                parent[parV] = parU;
                rank[parU]++;
            }else if( rank[parU] > rank[parV]){
                parent[parV] = parU;
                rank[parU] += rank[parV];
            }else{
                parent[parU] = parV;
                rank[parV] += rank[parU];
            }
            components--;
            return true;
        }

        public int components() {
            return components;
        }

    }

    public boolean validTree(int n, int[][] edges) {
        // for tree number of edges should be # of nodes -1;
        if(edges.length != n-1 ){
            return false;
        }

        Dsu d = new Dsu(n);

        for(int[] e : edges){
            if(!d.union(e[0], e[1])){
                return false;
            }
        }

        // A valid tree should have only one connected component
        return d.components == 1;
    }
}
