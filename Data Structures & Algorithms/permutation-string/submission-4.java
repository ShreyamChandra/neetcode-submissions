class Solution {
    public boolean checkInclusion(String s1, String s2) {

        
        int len = s1.length(), n=s2.length();
        int [] freq1 = new int[26];
        int [] freq2 = new int[26];

        if(len>n){  return false;}

        for(int i=0; i<len;i++){
            int ch = (int)(s1.charAt(i)-'a');
            freq1[ch]++;

            ch  = (int)(s2.charAt(i)-'a');
            freq2[ch]++;
        }        

        for(int i=len-1; i<n; i++){

            //VALIDATION OF PERMUTATION
            boolean valid =true;
            for(int j=0;j<26;j++){
                if(freq1[j]!=freq2[j]){
                    valid=false;
                    break;
                }
            }            

            //RETURN TRUE IF VALID
            if(valid){  
                System.out.println(i);
                return true; 
            }

            //UPDATING SLINDING WINDOW
            
            if(i<n-1){
                
                int ch = (int)(s2.charAt(i-len+1)-'a');
                freq2[ch]--;

                ch = (int)(s2.charAt(i+1)-'a');
                freq2[ch]++;

            }
            

        }

        return false;
    }
}
