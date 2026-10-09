class Solution {
    public int findPairs(int[] nums, int k) {
        int n=nums.length;
        int count=0;
        HashSet<Integer>set=new HashSet<>();
        HashSet<Integer>seen=new HashSet<>();
        for(int num:nums){
            if(set.contains(num)){
                seen.add(num);
            }
            set.add(num);
        }
        if(k==0){
            return seen.size();
        }
        for (int num : set) {
            if (set.contains(num + k)) {
                count++;
            }
        }
        return count;

        
    }
}