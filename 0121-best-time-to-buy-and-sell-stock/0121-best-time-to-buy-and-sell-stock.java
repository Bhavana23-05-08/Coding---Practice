class Solution {
    public int maxProfit(int[] prices) {
       // int k = 0;
        int mProfit = 0;
        int minBuy = Integer.MAX_VALUE;
       /* for(int i=0;i<prices.length-1;i++){
            int buy = prices[i];
            if(i>0){
                if(prices[i-1]<prices[i]){
                    continue;
                }
            }
            for(int j=i+1;j<prices.length;j++){
                int sell = prices[j];
                if(sell>=buy && sell-buy>mProfit){
                    mProfit = sell-buy;
                }
            }
        }
        return mProfit;*/
        for(int price:prices){
            if(price < minBuy){
                minBuy = price;
            }
            if(price-minBuy > mProfit){
                mProfit = price-minBuy;
            }
        }
        return mProfit;
    }
}