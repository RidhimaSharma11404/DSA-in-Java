
class Solution {
    public long pickGifts(int[] gifts, int k) {
        int n = gifts.length;

        for (int i = 0; i < k; i++) {
            int max = 0;
            int index = 0;

            for (int j = 0; j < n; j++) {
                if (gifts[j] > max) {
                    max = gifts[j];
                    index = j;
                }
            }

            gifts[index] = (int) Math.sqrt(max);
        }

        long sum = 0;
        for (int num : gifts) {
            sum += num;
        }

        return sum;
    }
}
