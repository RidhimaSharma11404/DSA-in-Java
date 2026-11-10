class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {

        int sum=0;
        double avg=0;
        int count=0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
            
            }
            avg=(double)sum/k;
            if(avg>=threshold){
                count++;
            }
            
        
        
        for (int i = k; i < nums.length; i++) {
            sum+=nums[i];
            sum-=nums[i-k];
           
            avg=(double)sum/k;
            if(avg>=threshold){
                count++;
            }

            
        }
        
        return count;
    }
}
