class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int max=0;
        int cou=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1) {
                cou++;
            max=Math.max(cou,max);

            }
            
            
            else if(nums[i]!=1){
                cou=0;
            }
        }
        return max;
    }
}