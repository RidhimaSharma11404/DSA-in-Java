
class Solution {
    public int heightChecker(int[] heights) {
        int count = 0;
        int n = heights.length;

        int[] arr = heights.clone();
        Arrays.sort(arr);

        for (int i = 0; i < n; i++) {
            if (heights[i] != arr[i]) {
                count++;
            }
        }

        return count;
    }
}
