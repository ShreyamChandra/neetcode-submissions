class Solution {
    public int search(int[] nums, int target) {
        int rot = rotationValue(nums);
        int n = nums.length;

        int left =0, right = n -1, mid;

        while(left<right){
            mid=(left+right)/2;
            if(nums[(mid+rot)%n]<target){
                left = mid+1;
            }else{
                right = mid;
            }
        }   
        int res = (left+rot)%n;

        if(nums[res]==target)
            return res;
        
        return -1;

    }

    int rotationValue(int [] nums){
        int left =0, right = nums.length-1, mid;
        while(left<right){
            mid =(left+right)/2;
            if(nums[mid]>nums[right]){
                left = mid+1;
            }else{
                right = mid;
            }
        }
        return left;
    }
}
