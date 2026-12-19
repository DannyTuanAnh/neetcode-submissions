class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        HashSet<Integer> stores = new HashSet<>();

        for(int num : nums){
            stores.add(num);
        }

        List<Integer> candidate = new ArrayList<>();
        for(int num : nums){
            if(!stores.contains(num - 1)){
                candidate.add(num);
            }
        }

        int longest = 1;
        for(int e : candidate){
            int current = 1;
            while(stores.contains(e + 1)){
                current++;
                e++;
            }
            longest = Math.max(longest, current);
        }

        return longest;
    }
}
