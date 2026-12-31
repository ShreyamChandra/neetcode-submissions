class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        int n = nums.length;

        Arrays.sort(nums);

        for(int i =0; i<n-2; i++){
            if(i>0 && nums[i]==nums[i-1]){continue;}
            int l=i+1,r=n-1;
            while(l<r){

                int sum = nums[l]+nums[r];
                int target =nums[i]*-1;
                if(sum==target){
                    // ArrayList<Integer> arr = new ArrayList<>(List.of(nums[i],nums[l],nums[r]));
                    // arr.sort(Comparator.naturalOrder());
                    res.add(List.of(nums[i],nums[l],nums[r]));
                    l++; r--;
                }else if(sum < target){
                    l++;
                }else {r--;}

            }
        }

        return new ArrayList<>(res);
    }
}
