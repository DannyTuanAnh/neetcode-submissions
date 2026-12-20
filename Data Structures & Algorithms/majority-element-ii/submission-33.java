class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length/3;

        Integer num1 = null;
        Integer num2 = null;

        int count1 = 0;
        int count2 = 0;

        for(int num : nums){
            if(num1 != null && num1.intValue() == num){
                count1++;
            } else if(num2 != null && num2.intValue() == num){
                count2++;
            } else if(count1 == 0){
                num1 = num;
                count1++;
            } else if(count2 == 0){
                num2 = num;
                count2++;
            } else{
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;
        for(int num: nums){
            if (num1 != null && num == num1.intValue()){
                count1++;
            } else if(num2 != null && num == num2.intValue()){
                count2++;
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        if(count1 > n){
            result.add(num1);
        }

        if(count2 > n){
            result.add(num2);
        }

        return result;
        
    }
}