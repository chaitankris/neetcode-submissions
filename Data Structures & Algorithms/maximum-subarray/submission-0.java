class Solution {
    public int maxSubArray(int[] nums) {
        int start = 0;
        int sum = 0, max = Integer.MIN_VALUE;
        for(int end = 0; end < nums.length ; end++){
            sum += nums[end];
            max = Math.max(max, sum);
            if(sum <= 0 ){
                sum = 0;
            }
        }
        return max;
    }
}
