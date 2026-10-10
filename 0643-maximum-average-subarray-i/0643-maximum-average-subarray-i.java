class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
     
        int sum=0;
        int maxsum=0;
        int avg=0;
        for(int left=0;left<k;left++){
            sum+=nums[left];
        }
        maxsum=sum;
        for(int right=k;right<nums.length;right++){
            sum=sum+nums[right]-nums[right-k];
            maxsum=Math.max(maxsum,sum);
        }

        
        return (double)maxsum/k;
        
    }
}