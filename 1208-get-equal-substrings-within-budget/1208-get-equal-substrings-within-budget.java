class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int n = s.length();
        int m = t.length();

        int left = 0;
        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {

            sum += Math.abs(s.charAt(i) - t.charAt(i));

            while (sum > maxCost) {
                sum -= Math.abs(s.charAt(left) - t.charAt(left));
                left++;
            }

            maxLen = Math.max(maxLen, i - left + 1);
        }

        return maxLen;
    }
}