class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length +1;
        int[] temp = new int[n];

        for(int i: nums){
            temp[i]++;
        }

        for(int i=0; i<n; i++){
            if(temp[i] == 0){
                return i;
            }
        }

        return -1;
    }
}
