class Solution {
    public int countGoodSubstrings(String s) {
        int n=s.length();
        int k=3;
        int count=0;
        for(int i=0;i<=n-k;i++){
            char a=s.charAt(i);
            char b=s.charAt(i+1);
            char c=s.charAt(i+2);
            if(a!=b && a!=c && b!=c){
                count++;
            }

        }
        return count;
        
    }
}