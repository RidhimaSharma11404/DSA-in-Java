class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = nums[0];
        int currp = nums[0];
        int currn = nums[0];

        int max = nums[0];
        int min = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            total += num;

            currp = Math.max(num, currp + num);
            max = Math.max(max, currp);

            currn = Math.min(num, currn + num);
            min = Math.min(min, currn);
        }

        if (max < 0) {
            return max;
        }

        return Math.max(max, total - min);
    }
}