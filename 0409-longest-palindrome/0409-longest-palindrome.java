class Solution {
    public int longestPalindrome(String s) {
        int n=s.length();
        int longest=0;
        int []freq=new int[128];
        for(int i=0;i<n;i++){
            freq[s.charAt(i)]++;

        }
        boolean odd=false;
        for(int i=0;i<128;i++){
            if(freq[i]%2==0){
                longest+=freq[i];
            }else{
                longest+=freq[i]-1;
                odd=true;
            }
        }
        if(odd){
            longest++;
        }
        return longest;

        
        
    }
}