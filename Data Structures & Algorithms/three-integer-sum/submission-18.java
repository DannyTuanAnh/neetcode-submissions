class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for(int num : nums){
            System.out.println(num);
        }

        for(int a = 0; a < nums.length - 2; a++){
            if(nums[0] > 0) break;

            if(a > 0 && nums[a] == nums[a - 1]){
                continue;
            }

            int left = a + 1;
            int right = nums.length - 1;

            while(left < right){
                int sum = nums[a] + nums[left] + nums[right];

                if(sum == 0){
                    result.add(List.of(nums[a], nums[left], nums[right]));
                    left++;
                    right--;

                    while(left < right && nums[left] == nums[left - 1]) left++;
                } else if(sum < 0){
                    left++;
                } else{
                    right--;
                }
            }
        }

        return result;
    }
}
