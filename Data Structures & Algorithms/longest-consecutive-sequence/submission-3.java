class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int ans = 0;
        int idx = Integer.MIN_VALUE;

        for(int n: nums){
            set.add(n);
        }

        for(int n: set){
            if((!set.contains(n-1))){

                int cnt =0;
                idx = n;
                
                while(set.contains(idx++)){
                    cnt++;
                }  

                ans = Math.max(ans, cnt);              

            }            
        }

        return ans;
    }
}
