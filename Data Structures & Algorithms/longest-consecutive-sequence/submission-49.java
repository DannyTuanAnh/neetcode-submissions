class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        HashSet<Integer> stores = new HashSet<>();

        for(int num : nums){
            stores.add(num);
        }

        int longest = 0;
        for(int num : nums){
            if(!stores.contains(num - 1)){
                int count = 1;
                int j = num + 1;
                while(stores.contains(j)){
                    count++;
                    j++;
                }
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
