class Solution {

    public String encode(List<String> strs) {
        StringBuffer metadata = new StringBuffer();
        StringBuffer context = new StringBuffer();
        for(String s: strs){
            metadata.append(s.length()+"-");
            context.append(s);
        }
        metadata.append(';');
        // metadata.setCharAt(metadata.length()-1,';');

        String res = metadata.append(context).toString();

        // System.out.println(res);
        return res;
    }

    public List<String> decode(String str) {

        // System.out.println("decode initiated");
        ArrayList<String> arr = new ArrayList<>();
        if(str.length()==1){return arr;}

        String []metadata = (str.substring(0, str.indexOf(';'))).split("-");
        String context = str.substring(str.indexOf(';')+1);

        // System.out.println("metadata: "+ Arrays.toString(metadata));
        // System.out.println("context: "+ context);

        int start = 0;
        for(String len: metadata){
            int end = Math.min(start+Integer.parseInt(len), context.length());            
            arr.add(context.substring(start,end));
            start = end;
        }
        return arr;

    }
}
