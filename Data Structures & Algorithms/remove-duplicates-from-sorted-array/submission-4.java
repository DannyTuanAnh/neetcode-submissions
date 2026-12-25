class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 1) return 1;

        int first = nums[0];
        int n = 1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] != first){
                first = nums[i];
                nums[n++] = nums[i];
            }
        }

        return n;
    }
}