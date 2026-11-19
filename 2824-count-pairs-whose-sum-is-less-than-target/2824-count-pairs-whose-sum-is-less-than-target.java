class Solution {
    public int countPairs(List<Integer> nums, int limit) {
        Collections.sort(nums);
        int count=0;
        int n=nums.size();
        int left=0;
        int right=n-1;
        int sum=0;
        while(left<right){
            if(nums.get(left)+nums.get(right)<limit){
                count+=right-left;
                left++;
            }else{
                right--;
            }

        }
        return count;
        
    }
}