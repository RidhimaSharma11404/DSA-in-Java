class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n=strs.length;
        if(strs==null || n==0){
            return "";
        }
        Arrays.sort(strs);
        String first=strs[0];
        String second=strs[n-1];
        int i=0;
        int j=0;
        while(i<first.length() && j<second.length()){
            if(first.charAt(i)==second.charAt(i)){
                i++;
            }else{
                break;
            }

        }
        return first.substring(0,i);

    }
}