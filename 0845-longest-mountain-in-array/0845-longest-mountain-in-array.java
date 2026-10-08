class Solution {
    public int longestMountain(int[] arr) {

        int ans = 0;

        for(int i = 1; i < arr.length - 1; i++) {

            // i is a peak
            if(arr[i] > arr[i-1] && arr[i] > arr[i+1]) {

                int left = i;
                int right = i;

                // go left
                while(left > 0 && arr[left] > arr[left-1]) {
                    left--;
                }

                // go right
                while(right < arr.length-1 && arr[right] > arr[right+1]) {
                    right++;
                }

                ans = Math.max(ans, right - left + 1);
            }
        }

        return ans;
    }
}