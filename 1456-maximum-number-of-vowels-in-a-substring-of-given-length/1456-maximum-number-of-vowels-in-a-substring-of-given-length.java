class Solution {
    public int maxVowels(String s, int k) {
        int n=s.length();
        String vol="aeiou";
        int max=0;
        int cou=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(vol.indexOf(ch)!=-1) cou++;
        }
        max=cou;
        for(int i=k;i<n;i++){
            char ch=s.charAt(i);
            char ch1=s.charAt(i-k);
            if(vol.indexOf(ch)!=-1) cou++;
            if(vol.indexOf(ch1)!=-1) cou--;
            max=Math.max(max,cou);
            if(max==k)return k;
        }
        
        return max;
    }
}