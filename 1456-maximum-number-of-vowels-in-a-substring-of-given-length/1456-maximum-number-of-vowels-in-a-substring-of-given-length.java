class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int sum = 0;
        for (int i = 0; i < k; i++) {
            char c = s.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                sum++;
            }
        }
        int maxsum = sum;
        for (int j = k; j < s.length(); j++) {
            char c = s.charAt(j);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                sum++;
            }
            char left = s.charAt(j - k);

            if (left == 'a' || left == 'e' || left == 'i' ||
                    left == 'o' || left == 'u') {
                sum--;
            }

            // Update maximum
            maxsum = Math.max(maxsum, sum);
        }

        return maxsum;
    }
}
