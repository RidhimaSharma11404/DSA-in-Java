
class Solution {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int ans = 0;

        for (int i = 0; i < n; i++) {
            HashSet<Integer> hash = new HashSet<>();

            for (int j = i; j < n; j++) {
                hash.add(nums.get(j));

                ans += hash.size() * hash.size();
            }
        }

        return ans;
    }
}
