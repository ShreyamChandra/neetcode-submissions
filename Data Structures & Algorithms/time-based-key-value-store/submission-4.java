class TimeMap {
    Map<String, String> valueMap;
    Map<String, TreeSet<Integer>> timestampMap;
    public TimeMap() {
        valueMap = new HashMap<>();
        timestampMap = new HashMap<>();

    }
    
    public void set(String key, String value, int timestamp) {
        valueMap.put(key+":"+timestamp, value);
        if(timestampMap.containsKey(key)){
            timestampMap.get(key).add(timestamp);
        }else{
            TreeSet<Integer> set = new TreeSet<>();
            set.add(timestamp);
            timestampMap.put(key,set);
        }
    }
    
    public String get(String key, int timestamp) {
        if(!timestampMap.containsKey(key)){
            return "";
        }
        // TreeSet<Integer>set = timestampMap.get(key);
        // System.out.println(set+":"+timestamp);
        // Integer timestampKey = set.floor(timestamp);
        Integer timestampKey = timestampMap.get(key).floor(timestamp);
        if(timestampKey!=null) {
            return valueMap.get(key+":"+timestampKey.intValue());
        }
        return "";
    }
}


/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */