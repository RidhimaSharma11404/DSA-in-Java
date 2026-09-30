/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isCousins(TreeNode root, int x, int y) {

        int[] xInfo = find(root, x, 0, -1);
        int[] yInfo = find(root, y, 0, -1);

        return xInfo[0] == yInfo[0] &&
               xInfo[1] != yInfo[1];
    }

    public int[] find(TreeNode root, int target, int depth, int parent) {

        if (root == null) {
            return new int[]{-1, -1};
        }

        if (root.val == target) {
            return new int[]{depth, parent};
        }

        int[] left = find(root.left, target, depth + 1, root.val);

        if (left[0] != -1) {
            return left;
        }

        return find(root.right, target, depth + 1, root.val);
    }
}