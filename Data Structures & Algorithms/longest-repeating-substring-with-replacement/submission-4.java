class Solution {
    public int characterReplacement(String s, int k) {
        int ans = 0, l=0, maxf=0, len=1, n = s.length();
        int [] freq = new int[26];

        for(int r=0; r< n; r++){

            int ch = (int)(s.charAt(r)-'A');
            maxf=Math.max(++freq[ch], maxf);

            while((r-l+1)-maxf >k){
                int cl = (int)(s.charAt(l)-'A');
                l++;
                freq[cl]--;
            }

            ans = Math.max(ans, r-l+1);

        }
        
        return ans;
    }
}
