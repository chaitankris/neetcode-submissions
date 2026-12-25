class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (x,y) -> { return Integer.compare(x[0], y[0]);});
        // Min-heap storing {length, end} ordered by smallest length first
        PriorityQueue<int[]> pq = new PriorityQueue<>((x,y) -> { return Integer.compare(x[0], y[0]);});
        Map<Integer, Integer> res = new HashMap<>();
        int i = 0;
        for(int q: Arrays.stream(queries).sorted().toArray()){
            while(i < intervals.length && intervals[i][0] <= q){
                int l = intervals[i][0];
                int r = intervals[i][1];
                pq.offer(new int[]{r - l + 1, r});
                i++;
            }
            
            // As the heap contails all the interval, remove them if not covered by the condition
            while (!pq.isEmpty() && pq.peek()[1] < q) {
                pq.poll();
            }

            res.put(q,pq.isEmpty() ? -1 : pq.peek()[0] );
        }

        int[] ans = new int[queries.length];
        for(int j=0; j<queries.length; j++){
            ans[j] = res.get(queries[j]);
        }

        return ans;
    }
}
