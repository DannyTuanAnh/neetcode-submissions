class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for(int i = 0; i < prices.length - 1; i++){
            int a = prices[i];
            int b = prices[i+1];
            if(b > a) {
                profit = profit + (b-a);
            }
        }

        return profit;
    }
}