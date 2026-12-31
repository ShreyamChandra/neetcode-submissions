class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int i2, n = numbers.length;

        for(int i=0; i<n;i++){
            
            i2 = find(numbers, target - numbers[i], i+1); //-1 if not found
            if(i2>=0){
                return new int[]{i+1, i2+1};
            }

        }

        return null;
    }


    int find(int [] nums, int target, int start){
        int l = start, r = nums.length;
        int mid = (l+r)/2;

        while(l<r){

            if(nums[mid] < target){ l = mid+1; }
            else { r = mid; }

            mid =(l+r)/2;
        }

        if(l<nums.length && nums[l]==target){ return l;}
        else {return -1;}
    }
}
