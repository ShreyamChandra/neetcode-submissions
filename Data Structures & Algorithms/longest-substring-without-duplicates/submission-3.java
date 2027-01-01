class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l =0, n=s.length(), ans=1;

        if(n==0){
            return 0;
        }

        for(int i = 0; i < n; i++){

            int idx = s.indexOf(s.charAt(i),l,i);
            if(idx>=0){
                l=idx+1;
            }else {
                
            ans = Math.max(ans, i-l+1);            

            }

        }

        return ans;
    
    }
}
