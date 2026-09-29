class Solution {
    public List<Integer> rightSideView(TreeNode root) {

        ArrayList<Integer> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                TreeNode node = q.poll();

                // First node because right child is added first
                if (i == 0) {
                    ans.add(node.val);
                }

                if (node.right != null) {
                    q.offer(node.right);
                }

                if (node.left != null) {
                    q.offer(node.left);
                }
            }
        }

        return ans;
    }
}