class Solution {
    public int characterReplacement(String s, int k) {
        
        int next=-1, ans=1, n=s.length(), r;

        for(int i=0; i<n-1; i=next){

            r=i+1;
            int buffer = k;
            int len = 1;

            while(buffer>=0 && r<n){

                if((s.charAt(i)==s.charAt(r))){
                    len++;                    
                }else if(--buffer>=0){ 

                    len++;   
                }
                r++;
            }

            if(buffer>0){
                len+=buffer;
                len = Math.min(len, n);
            }
            ans = Math.max(ans, len);

            for(int j=i+1; j<n; j++){
                
                next = j;
                if(s.charAt(i)!=s.charAt(j)){
                    break;
                }

            }

        }
        return ans;
    }
}
