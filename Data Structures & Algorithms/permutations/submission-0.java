class Solution {
    public void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public void backtrack(int[] nums,List<List<Integer>> res, int idx){
        if(idx == nums.length){
            List<Integer> cur = new ArrayList<>();
            for(int i: nums)    
                cur.add(i);
            res.add(cur);
            return;
        }

        for(int i=idx; i<nums.length; i++){
            swap(nums, idx, i);
            backtrack(nums, res, idx+1);
            swap(nums, idx, i);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, res, 0);
        return res;
    }
}
