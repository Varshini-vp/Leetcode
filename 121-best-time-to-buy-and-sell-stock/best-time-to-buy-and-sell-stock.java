class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit=0,x=0;
        int minprice=prices[0];
        for (int i=1;i<prices.length;i++){
            if (prices[i]<minprice){
                minprice=prices[i];
            }
            x=prices[i]-minprice;
            if (x>maxProfit){
                maxProfit=x;
            }
        }
        return maxProfit;
    }
}