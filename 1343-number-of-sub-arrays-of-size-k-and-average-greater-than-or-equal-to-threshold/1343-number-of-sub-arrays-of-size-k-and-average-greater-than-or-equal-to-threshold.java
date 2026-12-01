class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
         int gobalsum=0;
         int count=0;
        for(int i=0;i<k;i++){
            gobalsum=gobalsum+arr[i];
        }
          int avg=gobalsum/k;
            if(avg>=threshold){
                count++;
            }
        int currentsum=gobalsum;
        for(int i=k;i<arr.length;i++){
            currentsum=currentsum+arr[i]-arr[i-k];
           // gobalsum=Math.max(gobalsum,currentsum); 
            int avgs=currentsum/k;
            if(avgs>=threshold){
                count++;
            }
          // return count;

        }
        return count;
        
    }
}