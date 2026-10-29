
import java.util.HashMap;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n = nums.length;

        if (n < 2) {
            return false;
        }

        HashMap<Integer, Integer> hp = new HashMap<>();
        hp.put(0, -1);

        int prefix = 0;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            int rem = prefix % k;

            if (!hp.containsKey(rem)) {
                hp.put(rem, i);
            } else {
                int len = i - hp.get(rem);

                if (len >= 2) {
                    return true;
                }
            }
        }

        return false;
    }
}
