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
    public int minimumOperations(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int ops = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            int[] vals = new int[size];

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                vals[i] = node.val;
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            ops += minSwaps(vals);
        }

        return ops;
    }

    // minimum swaps to sort an array of distinct values
    private int minSwaps(int[] vals) {
        int n = vals.length;

        Integer[] order = new Integer[n];     // order[i] = original position of the i-th smallest
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Integer.compare(vals[a], vals[b]));

        boolean[] visited = new boolean[n];
        int swaps = 0;

        for (int i = 0; i < n; i++) {
            if (visited[i] || order[i] == i) continue; // already placed

            int len = 0, j = i;
            while (!visited[j]) {   // walk one cycle
                visited[j] = true;
                j = order[j];
                len++;
            }
            swaps += len - 1;
        }

        return swaps;
    }
}
