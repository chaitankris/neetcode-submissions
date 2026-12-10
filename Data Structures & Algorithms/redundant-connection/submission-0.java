class Solution {
    public int[] findRedundantConnection(int[][] edges) {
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

            public boolean union(int u, int v){
                int pu = find(u);
                int pv = find(v);

                if(pu == pv){
                    return false;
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
                return true;
            }
        }

        DSU d = new DSU(edges.length+1);

        for(int[] e: edges){
            if(!d.union(e[0],e[1])){
                return new int[] {e[0], e[1]};
            }
        }

        return new int[0];
    }
}
