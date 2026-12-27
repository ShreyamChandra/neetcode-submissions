class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();
        for(String s:strs){

            char [] ch = s.toCharArray();
            Arrays.sort(ch);
            String sorted_s = new String(ch);

            if(map.containsKey(sorted_s)){
                map.get(sorted_s).add(s);
            }else{
                map.put(sorted_s,new ArrayList(List.of(s)));
            }
        }

        for(List<String> l: map.values()){
            res.add(l);
        }

        return res;
    }
}
