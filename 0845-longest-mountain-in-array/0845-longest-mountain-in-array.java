class Solution {
    public int longestMountain(int[] arr) {
        int n=arr.length;
        int max=0;
        if(n<3) return 0;
        for(int i=1;i<n-1;i++){
            int temp=i;
            if(arr[i]>arr[i-1] && arr[i]>arr[i+1]){
                int l=temp,r=temp;
                Boolean res=false;
                Boolean left=false;
                Boolean right=false;
                while(l>=0 && r<n){
                    if(l>0 && arr[l]>arr[l-1]){
                        l--;
                        left=true;
                    }
                    else if(r<n-1 && arr[r]>arr[r+1]){
                        r++;
                        right=true;
                    }
                    else {
                        res=true;
                        break;
                    }
                }
                if( res && left && right){
                    int cou=(r-l)+1;
                    max=Math.max(max,cou);
                }
            }
        }
        return max;
    }
}