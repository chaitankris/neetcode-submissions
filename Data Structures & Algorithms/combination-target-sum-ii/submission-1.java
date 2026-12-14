class Solution {
    public void helper(
        int[] candidates, List<List<Integer>> res, int target, List<Integer> temp, int pos) {
        if (target == 0) {
            res.add(new ArrayList<>(temp));
            return;
        }

        if (target < 0) {
            return;
        }

        for (int i = pos; i < candidates.length; i++) {
            if (i > pos && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if(target < candidates[i]){
                break;
            }
            temp.add(candidates[i]);
            helper(candidates, res, target - candidates[i], temp, i + 1);
            temp.removeLast();
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        helper(candidates, res, target, new ArrayList<>(), 0);
        return new ArrayList<>(res);
    }
}
