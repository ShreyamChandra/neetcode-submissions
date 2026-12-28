class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        List<Integer> []sorted_freq = new List[nums.length+1];
        int [] res = new int[k];
        
        for(int n: nums){
            if(freqMap.containsKey(n)){
                int freq=freqMap.get(n)+1;
                freqMap.put(n,freq);
            }else{
                freqMap.put(n, 1);

            }
        }


        for(int num: freqMap.keySet()){
            int freq = freqMap.get(num);
            if(sorted_freq[freq]==null){
                sorted_freq[freq] = new ArrayList<>();
            }
            sorted_freq[freq].add(num);
        }

        int idx = 0;
        for(int i = nums.length; i>=0; i--){
            if(sorted_freq[i]!=null){
                for(int n:sorted_freq[i]){
                    res[idx++] = n;
                    if(idx==k){return res;}
                }
            }
        }

        return null;
    }
}
