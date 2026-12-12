class Solution {
    public int maxProfit(int[] prices) {
        // int left=0;
        // int right=1;
        // int maxProfit=0;
        // while(right<prices.length){
        //     if(prices[left]<prices[right]){
        //         maxProfit=Math.max(prices[right]-prices[left],maxProfit);
        //     }
        //     else{
        //         left=right;
        //     }
        //     right++;
        // }
        // return maxProfit;
        return maxProfit(prices,0,1,0);

    }
    public int maxProfit(int[] prices,int left,int right,int profit){
        if(right>=prices.length){
            return profit;
        }

        if(prices[left]<prices[right]){
           profit=Math.max(profit,prices[right]-prices[left]);
        }
        else{
            left=right;
        }
        return maxProfit(prices,left,right+1,profit);
    }
}