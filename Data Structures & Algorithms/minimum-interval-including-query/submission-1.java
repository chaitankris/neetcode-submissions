class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // Sort intervals by start time so we can sweep left-to-right
        Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));

        // Min-heap storing {length, end}, ordered by smallest length first
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));

        // Maps each query value to its shortest covering interval length
        // Safe for duplicate queries because identical q values share the same answer
        Map<Integer, Integer> res = new HashMap<>();
        int i = 0;

        // Iterate over a sorted copy so the original queries array order stays intact
        for (int q : Arrays.stream(queries).sorted().toArray()) {
            // Push every interval that starts at or before q
            while (i < intervals.length && intervals[i][0] <= q) {
                int l = intervals[i][0];
                int r = intervals[i][1];
                pq.offer(new int[] {r - l + 1, r});
                i++;
            }

            // Lazy deletion: pop expired intervals (end < q) only when they reach the top;
            // expired entries deeper in the heap cannot beat the valid top and get popped later
            while (!pq.isEmpty() && pq.peek()[1] < q) {
                pq.poll();
            }

            res.put(q, pq.isEmpty() ? -1 : pq.peek()[0]);
        }

        // Rebuild answers in the original query order
        int[] ans = new int[queries.length];
        for (int j = 0; j < queries.length; j++) {
            ans[j] = res.get(queries[j]);
        }

        return ans;
    }
}
