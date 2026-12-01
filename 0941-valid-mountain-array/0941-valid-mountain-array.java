class Solution {
    public boolean validMountainArray(int[] arr) {
        int n=arr.length;
        Boolean ans=false;
        if(n<3)  ans=false;
        int l=0, r= n-1;
        int max=Integer.MIN_VALUE;
       
        for(int i=0;i<n;i++){
            if( arr[i]>max) max=arr[i];
        }
        int res=0;
        for(int i=0;i<n;i++){
            if(arr[i]==max) res= i;
        }

        while (l<=r && n>2 && res !=n-1 && res!=0){
            if(l==r) {
                ans=true;
                break;
            }
            else if(arr[l]<arr[l+1]) l++;
            else if(arr[r]<arr[r-1]) r--;
             
            else {
                ans=false;
                break;
            }
        }
        return ans;
        
    }
}