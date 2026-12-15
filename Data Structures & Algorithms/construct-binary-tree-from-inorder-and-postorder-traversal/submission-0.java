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
    private int[] post;
    private Map<Integer, Integer> inIndex = new HashMap<>();   // value -> index in inorder
    private int postIdx;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        post = postorder;
        postIdx = postorder.length - 1;
        for (int i = 0; i < inorder.length; i++) inIndex.put(inorder[i], i);
        return build(0, inorder.length - 1);
    }

    private TreeNode build(int lo, int hi) {                   // inorder range [lo, hi]
        if (lo > hi) return null;
        TreeNode root = new TreeNode(post[postIdx--]);         // next root, taken from the back
        int mid = inIndex.get(root.val);
        root.right = build(mid + 1, hi);                       // right first: postorder is left, right, root
        root.left  = build(lo, mid - 1);
        return root;
    }
}