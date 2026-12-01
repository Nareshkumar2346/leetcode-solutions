class Solution {
    public int findPeakElement(int[] nums) {
        int n=nums.length;
        int max=Integer.MIN_VALUE;
       
        for(int i=0;i<n;i++){
            if( nums[i]>max) max=nums[i];
        }
        int res=0;
        for(int i=0;i<n;i++){
            if(nums[i]==max) res= i;
        }
        return res;
    }
}