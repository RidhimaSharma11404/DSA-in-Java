class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> list = new ArrayList<>();

        backtrack(0, candidates, target, new ArrayList<>(), list);

        return list;
    }

    public void backtrack(int index, int[] candidates, int target,
                          List<Integer> current,
                          List<List<Integer>> list) {

        if (target == 0) {
            list.add(new ArrayList<>(current));
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            if (candidates[i] > target) {
                continue;
            }

            current.add(candidates[i]);

            backtrack(i, candidates,
                      target - candidates[i],
                      current, list);

            current.remove(current.size() - 1);
        }
    }
}