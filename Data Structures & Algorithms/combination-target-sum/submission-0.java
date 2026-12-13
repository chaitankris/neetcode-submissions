class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        helper(nums, res, target, new ArrayList<>(), 0 );
        return res;
    }

    public void helper(int[] nums, List<List<Integer>> res, int target, List<Integer> temp, int pos){
        if(target == 0){
            res.add(new ArrayList<>(temp));
            return ;
        }

        if(target < 0){
            return ;
        }

        for(int i=pos; i<nums.length; i++){
            temp.add(nums[i]);
            // Pass 'i' so we can reuse nums[i] multiple times, without looking backward
            helper(nums, res, target - nums[i], temp, i);
            temp.removeLast();
        }
    }
}
