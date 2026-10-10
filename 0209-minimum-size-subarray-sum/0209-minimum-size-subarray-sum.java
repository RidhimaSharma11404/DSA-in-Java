

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int left = 0;
        int sum = 0;
        int maxsum = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {
            sum += nums[right];

            while (sum >= target) {
                maxsum = Math.min(maxsum, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }

        return maxsum == Integer.MAX_VALUE ? 0 : maxsum;
    }
}
