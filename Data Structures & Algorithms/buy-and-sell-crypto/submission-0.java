class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0, l =0, r=1, n= prices.length;

        for(int i =1; i<n; i++){

            if(prices[i]<prices[l]){
                l=i;
            }else{
                ans = Math.max(prices[i]-prices[l],ans);
            }
        }

        return ans;

    }
}
