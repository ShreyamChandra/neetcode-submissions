class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length, l =0, r = n-1;
        int ans = 0;
        while(l<r){
            ans = Math.max(ans, (r-l)*Math.min(heights[l], heights[r]));

            if(heights[l]<heights[r]){
                l++;
            }else {r--;}
        }

        return ans;
    }
}
