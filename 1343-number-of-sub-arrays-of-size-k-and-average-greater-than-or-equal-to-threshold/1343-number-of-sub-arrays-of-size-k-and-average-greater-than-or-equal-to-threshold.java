class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int n=nums.length;
        int count=0;
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            sum+=nums[i];


        }
        if (sum / k >= threshold) {
            count++;
        }
        
        
        int avg=0;
        for(int i=k;i<n;i++){
            sum+=nums[i];
            sum-=nums[i-k];
            
            avg=sum/k;
            if(avg>=threshold){
                count++;
            }
        }
        return count;
        
    }
}