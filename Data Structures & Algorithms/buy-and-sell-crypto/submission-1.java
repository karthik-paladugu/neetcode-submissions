class Solution {
    public int maxProfit(int[] prices) {

        int lowestPrice = 0;
        int highestPrice = 0;
        int maxProfit = 0;
        for(int i = 0; i < prices.length - 1; i++) {
            if (prices[i] < prices[i + 1]) {
                if(lowestPrice > prices[i] || maxProfit < prices[i + 1] - prices[i])
                    lowestPrice = prices[i];
            
                highestPrice = prices[i+1];
                maxProfit = highestPrice - lowestPrice;
            }                
        }

        return highestPrice - lowestPrice;
        
    }
}
