class Solution {
    public int longestConsecutive(int[] nums) {
        int longest=0;
        HashSet<Integer>set=new HashSet<>();
        int n=nums.length;
        for(int num:nums){
            set.add(num);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int streak=1;
                while(set.contains(num+streak)){
                    streak++;

                }
                longest=Math.max(longest,streak);
                

            }
            
        }
        return longest;
        
    }
}