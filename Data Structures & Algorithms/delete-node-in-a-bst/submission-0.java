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
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode parent = null, curr = root;

        // stage 1: search
        while (curr != null && curr.val != key) {
            parent = curr;
            curr = key < curr.val ? curr.left : curr.right;
        }

        if (curr == null) return root; // key not present

        // stage 2: delete
        TreeNode replacement;
        if (curr.left == null) {
            replacement = curr.right;
        } else if (curr.right == null) {
            replacement = curr.left;
        } else {
            TreeNode successor = curr.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            successor.left = curr.left;   
            replacement = curr.right;
        }

        if (parent == null) return replacement; 

        if (parent.left == curr) {
            parent.left = replacement;
        } else {
            parent.right = replacement;
        }

        return root;
    }
}