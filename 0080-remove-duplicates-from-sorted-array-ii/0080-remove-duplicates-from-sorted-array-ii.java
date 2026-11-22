class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        int k = 0;

        for (int num : nums) {
            if (map.getOrDefault(num, 0) < 2) {
                map.put(num, map.getOrDefault(num, 0) + 1);
                nums[k] = num;
                k++;
            }
        }

        return k;
    }
}