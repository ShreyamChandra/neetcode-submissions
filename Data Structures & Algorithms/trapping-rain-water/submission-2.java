class Solution {
    public int trap(int[] height) {
        int water = 0, idx = -1, n= height.length;
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for(int i=0; i<n-1; i++){

            if(height[i]>height[i+1]){  stack.addFirst(i);  }
            else if( height[i]<height[i+1]){
                
                // System.out.println("i: "+i+"; is stack empty: "+stack.isEmpty());
                if(stack.isEmpty()){    continue; }

                int lastHeight = height[i];
                do{
                    
                    // System.out.println(stack);
                    
                    idx = stack.peekFirst(); stack.pollFirst();    
                    int h_diff = Math.min(height[i+1], height[idx]) - lastHeight;
                    int v_diff = i-idx;

                    water+= h_diff*v_diff;
                    // System.out.println(water);

                    lastHeight = Math.min(height[i+1], height[idx]);

                }while(!stack.isEmpty() && height[idx]<height[i+1]);  

                stack.addFirst(height[idx]>height[i+1]?idx:i+1);              

            }            

        }

        return water;
    }
}
