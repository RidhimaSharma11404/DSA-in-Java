class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int n = nums.length;
        int avg = 0;

        int count = 0;
        int sum = 0;
        for (int left = 0; left < k; left++) {
            sum += nums[left];

        }
        if (sum / k >= threshold) {
            count++;
        }

        for (int right = k; right < nums.length; right++) {
            sum = sum + nums[right] - nums[right - k];
            if (sum / k >= threshold) {
                count++;
            }

        }
        return count;

    }
}