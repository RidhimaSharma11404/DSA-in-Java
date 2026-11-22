class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;

        int[] even = new int[n];
        int[] odd = new int[n];
        int[] res = new int[n];

        int e = 0, o = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                even[e] = nums[i];
                e++;
            } else {
                odd[o] = nums[i];
                o++;
            }
        }

        int k = 0;

        for (int i = 0; i < e; i++) {
            res[k] = even[i];
            k += 2;
        }

        k = 1;

        for (int i = 0; i < o; i++) {
            res[k] = odd[i];
            k += 2;
        }

        return res;
    }
}