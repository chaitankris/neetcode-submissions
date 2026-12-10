class Solution {
    public int countComponents(int n, int[][] edges) {
        // Disjoint set | union-find
        class DSU{
            int v;
            int components;
            int[] parent;
            int[] rank;

            public DSU(int v){
                this.v = v;
                components = v;
                parent = new int[v];
                rank = new int[v];
                for(int i=0; i<v; i++){
                    parent[i] = i;
                    rank[i] = 0;
                }
            }

            public int getComponents(){
                return components;
            }

            public int find(int node){
                if(parent[node] != node){
                    // path compression
                    parent[node] = find(parent[node]); 
                }

                return parent[node];
            }

            public void union(int u, int v){
                int pu = find(u);
                int pv = find(v);

                if(pu == pv){
                    return;
                }

                if(rank[pu] == rank[pv]){
                    parent[pv] = pu;
                    rank[pu]++;
                }else if( rank[pu] > rank[pv]){
                    parent[pv] = pu;
                    rank[pu] += rank[pv];
                }else {
                    parent[pu] = pv;
                    rank[pv] += rank[pu];
                }
                components--;
                return;
            }
        }

        DSU d = new DSU(n);

        for(int[] e: edges){
            d.union(e[0], e[1]);
        }

        return d.getComponents();
    }
}
