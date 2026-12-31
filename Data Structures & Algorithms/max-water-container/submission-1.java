class Solution {
    public int maxArea(int[] height) {
     int n = height.length, l =0, r = n-1;
        int ans = 0;
        while(l<r){
            ans = Math.max(ans, (r-l)*Math.min(height[l], height[r]));
            int i = height[l], j = height[r];
            if(height[l]<height[r]){
                while(l<r && height[l++]<i);
            }else {
                while(l<r && height[r--]<j);
            }
        }

        return ans;
    
    }
}
