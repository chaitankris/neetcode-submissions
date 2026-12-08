class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        List<List<Integer>> adj  = new ArrayList<>();
        for(int i=0; i< numCourses; i++){
            adj.add(new ArrayList<>());
        }

        // create a adj list & indgree count map;
        for(int[] p : prerequisites){
            indegree[p[0]]++;
            adj.get(p[1]).add(p[0]);
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }

        // If q is empty there is not vertex with indegree 0 so return false;
        if(q.isEmpty()) 
            return false;
        
        int count = 0;
        while(!q.isEmpty()){
            int ele = q.poll();
            count++;
            List<Integer> l = adj.get(ele);
            for(int i=0; i<l.size(); i++){
                indegree[l.get(i)]--;
                if(indegree[l.get(i)] == 0){
                    q.add(l.get(i));
                }
            }
        }

        return count == numCourses;
    }
}
