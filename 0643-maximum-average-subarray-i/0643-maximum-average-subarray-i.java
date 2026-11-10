class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        double avg=0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        maxSum = sum;
        for (int i = k; i < nums.length; i++) {
            sum+=nums[i];
            sum-=nums[i-k];
            maxSum=Math.max(maxSum,sum);
            
        }
        avg=(double)maxSum/k;
        return avg;
    }
}
