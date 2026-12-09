class Solution {
    public int[] findOrder(int n, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] in = new int[n];
        int[] res = new int[n];
        int idx = 0;
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] p: prerequisites){
            in[p[0]]++;
            adj.get(p[1]).add(p[0]);
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++){
            if(in[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            res[idx] = node;
            idx++;

            for(int i=0; i<adj.get(node).size(); i++){
                in[adj.get(node).get(i)]--;
                if(in[adj.get(node).get(i)] == 0){
                    q.add(adj.get(node).get(i));
                }
            }
        }

        return n==idx ? res : new int[0];

    }
}
