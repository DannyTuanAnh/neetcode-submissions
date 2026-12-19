class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = nums[0];
        int product = 1;
        for(int i = 0; i < nums.length; i++){
            result[i] = product;
            product *= nums[i];
        }

        product = 1;
        for(int j = nums.length - 2; j >= 0; j--){
            int temp = result[j];
            product *= nums[j + 1];
            result[j] = product * temp;   
        }

        return result;
    }
}  
