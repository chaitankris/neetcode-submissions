class Solution {

    public int maxProfit(int[] prices) {
        int n = prices.length;
        int max = 0;

        if(n <= 1){
            return 0;
        }
        int idx = 0;
        int price = prices[0];

        for(int i=1; i<n; i++){
            if(i > idx && prices[i] > price){
                max = Math.max(max, prices[i] - price);
            }
            if(prices[i] < price){
                price= prices[i];
                idx = i;
            }
        }

        return max;
        
    }
}
