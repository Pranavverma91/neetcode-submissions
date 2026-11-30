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
    public TreeNode reverseOddLevels(TreeNode root) {
        if (root == null) return root;

        dfs(root.left, root.right, 1);
        return root;
    }

    private void dfs(TreeNode a, TreeNode b, int level) {
        if (a == null || b == null) return; // reached below the leaves

        if (level % 2 == 1) {
            int temp = a.val;
            a.val = b.val;
            b.val = temp;
        }

        dfs(a.left, b.right, level + 1); // outer pair
        dfs(a.right, b.left, level + 1); // inner pair
    }
}