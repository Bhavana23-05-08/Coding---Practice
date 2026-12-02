class Solution {
    public boolean containsDuplicate(int[] nums) {
       /* int count=0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            count=0;
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
       return false;*/
       Arrays.sort(nums);
       for(int i=0;i<nums.length-1;i++){
        if(nums[i]==nums[i+1]){
            return true;
        }
       }
       return false;
    }
}