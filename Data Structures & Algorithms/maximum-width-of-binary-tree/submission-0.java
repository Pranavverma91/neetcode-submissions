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
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        int best = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> idx = new ArrayDeque<>();
        nodes.add(root);
        idx.add(0);
        while (!nodes.isEmpty()) {
            int size = nodes.size();
            int first = idx.peekFirst();          // leftmost index on this level
            int last = first;
            for (int i = 0; i < size; i++) {
                TreeNode node = nodes.poll();
                int cur = idx.poll() - first;      // re-base so indices stay small
                last = cur;
                if (node.left != null)  { nodes.add(node.left);  idx.add(2 * cur); }
                if (node.right != null) { nodes.add(node.right); idx.add(2 * cur + 1); }
            }
            best = Math.max(best, last + 1);       // last is relative to first, so width = last + 1
        }
        return best;
    }
}