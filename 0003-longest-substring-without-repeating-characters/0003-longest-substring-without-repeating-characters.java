class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int left=0;
        int max=0;
        int length=0;
        HashSet<Character>set=new HashSet<>();
        for(int right=0;right<n;right++){
            char ch=s.charAt(right);
            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            length=right-left+1;
            max=Math.max(max,length);
            
        }
        return max;
        
    }
}