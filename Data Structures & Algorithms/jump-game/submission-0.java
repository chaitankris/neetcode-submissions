class Solution {
    public boolean canJump(int[] nums) {

        int maxReach = 0;
        for(int i=0; i<nums.length; i++){
            // If the current index is beyond the farthest we can reach, we're stuck
            if(maxReach < i){
                return false;
            }
            // Update the farthest index reachable from here
            maxReach = Math.max(maxReach, i+nums[i]);

            // Early exit if we can already reach the last index
            if(maxReach >= nums.length - 1){
                return true;
            }
        }

        return true;
    }
}
