class Solution {
    public long zeroFilledSubarray(int[] arr) {
        long count = 0;
        long ans = 0;

        for (int num : arr) {
            if (num == 0) {
                count++;
                ans += count;
            } else {
                count = 0;
            }
        }

        return ans;
    }
}