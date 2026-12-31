class Solution {
    public boolean isPalindrome(String s) {
        StringBuffer sb = new StringBuffer();
        String str = s.toLowerCase();

        for(int i =0 ;i < s.length(); i++){
            char c = str.charAt(i);
            if(('a'<=c && c<='z')||('0'<=c && c <='9')){sb.append(c);}
        }

        int l =0, r= sb.length()-1;
        while(l<r){
            if(sb.charAt(l++)!=sb.charAt(r--)){return false;}
        }

        return true;
    }
}
