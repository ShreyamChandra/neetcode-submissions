class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l =0, n=s.length(), ans=0;

        for(int i = 0; i < n; i++){

            int idx = s.indexOf(s.charAt(i),l,i);
            if(idx>=0){
                l=idx+1;
            }

            ans = Math.max(ans, i-l+1);
            

        }

        return ans;
    }
}
