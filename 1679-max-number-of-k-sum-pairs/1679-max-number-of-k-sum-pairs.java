class Solution {
    public int maxOperations(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        int right=nums.length-1;
        int sum=0;
        Arrays.sort(nums);
        while(left<right){
          if(nums[left]+nums[right]==k){
            left++;
            right--;
            sum++;
          }else if(nums[left]+nums[right]<k){
            left++;

          }else{
            right--;
          }
        }
        return sum;
        
    }
}