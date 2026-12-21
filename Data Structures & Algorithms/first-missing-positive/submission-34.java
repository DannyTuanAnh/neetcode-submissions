class Solution {
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        int n = nums.length;
        while (i < nums.length){
            int val = nums[i];
            if(val > 0 && val <= n && nums[val-1] != val){
                int temp = val;
                nums[i] = nums[val-1];
                nums[val-1] = temp;
            } else {
                i++;
            }
        }

        for(int j = 0; j < n; j++){
            if(nums[j] != j + 1){
                return j + 1;
            }
        }

        return n + 1;
    }
}