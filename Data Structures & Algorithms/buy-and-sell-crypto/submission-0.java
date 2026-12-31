class Solution {
    public int maxProfit(int[] prices) {

        int lowestPrice = 0;
        int highestPrice = 0;
        for(int i = 0; i < prices.length - 1; i++) {
            if (prices[i] < prices[i + 1]) {
                if(lowestPrice > prices[i] || lowestPrice == 0)
                    lowestPrice = prices[i];
            
                highestPrice = prices[i+1];
            }                
        }

        return highestPrice - lowestPrice;
        
    }
}
