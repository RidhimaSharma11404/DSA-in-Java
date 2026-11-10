class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        int left=0;
        int right=n-1;
        while(left<=right){
            char cleft=s.charAt(left);
            char cright=s.charAt(right);
            if(!Character.isLetterOrDigit(cleft)){
                left++;
                continue;

            }
            if(!Character.isLetterOrDigit(cright)){
                right--;
                continue;
            }
            if(Character.toLowerCase(cleft)!=Character.toLowerCase(cright)){
                return false;
                
                
            }
            left++;
            right--;
            
        }
        return true;
        
        
    }
}