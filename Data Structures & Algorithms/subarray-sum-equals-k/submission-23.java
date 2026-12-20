class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1);

        int sum = 0;
        int total = 0;
        for(int num : nums){
            sum += num;
            int key = sum - k;

            total += seen.containsKey(key) ? seen.get(key) : 0;
            
            seen.put(sum, seen.getOrDefault(sum, 0) + 1);
        }

        return total;
    }
}