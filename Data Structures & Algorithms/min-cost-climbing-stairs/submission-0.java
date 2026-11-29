class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length +1;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return helper(cost,n-1, dp);
     }


     public int helper(int[] cost , int idx, int[] dp){
        if(idx < 0){
            return 0;
        }

        if(dp[idx] != -1){
           return dp[idx];
        }

        int price = idx == cost.length ? 0 : cost[idx];
        dp[idx] = price + Math.min(helper(cost, idx-1, dp), helper(cost, idx-2, dp));
        return dp[idx];
     }
}

// n =  dp[n] + Min (dp[n-1], dp[n-2])