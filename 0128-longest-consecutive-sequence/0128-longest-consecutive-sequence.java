
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        int longest = 0;
        int streak = 0;

        for(int num : nums) {
            set.add(num);
        }

        for(int num : set) {

            if(!set.contains(num - 1)) {
                streak = 1;

                while(set.contains(num + streak)) {
                    streak++;
                }

                longest = Math.max(longest, streak);
            }
        }

        return longest;
    }
}
