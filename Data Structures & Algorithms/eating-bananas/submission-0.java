class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = 1000000000, mid=(low+high)/2;
        while(low<high){
            if(time(piles, mid)<=h){
                high = mid;
            }else {
                low = mid+1;
            }
            mid = (low+high)/2;
        }
        return low;
    }

    public int time(int[] piles, int k){
        int t= 0;
        for(int p: piles){
            t+=p/k;
            if(p%k>0){
                t++;
            }
        }
        return t;

    }
}
