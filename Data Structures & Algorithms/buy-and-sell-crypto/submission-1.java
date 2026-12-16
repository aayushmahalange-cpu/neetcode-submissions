class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice=prices[0];
        int profit=0;
        for(int i=1;i<prices.length;i++){
            int sell=prices[i];
            buyPrice=Math.min(buyPrice,sell);
            profit=Math.max(sell-buyPrice,profit);
        }
        return profit;
    }
}
