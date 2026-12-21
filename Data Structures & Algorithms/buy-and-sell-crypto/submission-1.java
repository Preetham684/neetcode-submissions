class Solution {
    public int maxProfit(int[] prices) {
        //Using sliding Window
        int left = 0;
        int right = 1;
        int maxProfit = 0;

        while(right < prices.length){
            if(prices[right] < prices[left]){
                left = right;
            } else{
                int currentProfit = prices[right] - prices[left];

                if(maxProfit < currentProfit){
                    maxProfit = currentProfit;
                }
            }

            right++;

        }

        return maxProfit;
    }
}
