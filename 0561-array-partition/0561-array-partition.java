class Solution {
    public int arrayPairSum(int[] nums) {
        if(nums.length%2!=0){
            return 0;
        }
        int n=nums.length;
        int part=0;
        Arrays.sort(nums);
        for(int i=0;i<n-1;i+=2){
            part+=Math.min(nums[i],nums[i+1]);
            
        }
        return part;

        
    }
}