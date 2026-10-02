class Solution {

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> list = new ArrayList<>();

        backtrack(0, nums, new ArrayList<>(), list);

        return list;
    }

    public void backtrack(int index, int[] nums,
                          List<Integer> current,
                          List<List<Integer>> list) {

        list.add(new ArrayList<>(current));

        for (int i = index; i < nums.length; i++) {

            // skip duplicate at same level
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }

            current.add(nums[i]);

            backtrack(i + 1, nums, current, list);

            current.remove(current.size() - 1);
        }
    }
}