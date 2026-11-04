class Solution {
    public int minMoves2(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int mid=n/2;
        int target=nums[mid];
        int sum=0;
        for(int i=0;i<n;i++){

            sum+=Math.abs(nums[i]-target);
        }
        return sum;
        
    }
}