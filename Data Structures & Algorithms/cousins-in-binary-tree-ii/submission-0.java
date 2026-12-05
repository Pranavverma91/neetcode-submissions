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
    public TreeNode replaceValueInTree(TreeNode root) {
        if (root == null) return null;

        root.val = 0; 
        List<TreeNode> level = new ArrayList<>();
        level.add(root);

        while (!level.isEmpty()) {
            int nextTotal = 0;
            for (TreeNode node : level) {
                if (node.left != null) nextTotal += node.left.val;
                if (node.right != null) nextTotal += node.right.val;
            }

            List<TreeNode> next = new ArrayList<>();
            for (TreeNode node : level) {
                int siblingSum = (node.left != null ? node.left.val : 0)
                               + (node.right != null ? node.right.val : 0);

                if (node.left != null) {
                    node.left.val = nextTotal - siblingSum;
                    next.add(node.left);
                }
                if (node.right != null) {
                    node.right.val = nextTotal - siblingSum;
                    next.add(node.right);
                }
            }

            level = next;
        }

        return root;
    }
}