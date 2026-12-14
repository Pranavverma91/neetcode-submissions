class Solution {
    private Map<String, Integer> ids = new HashMap<>();   
    private Map<Integer, Integer> count = new HashMap<>(); 
    private List<TreeNode> result = new ArrayList<>();

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        id(root);
        return result;
    }

    private int id(TreeNode node) {
        if (node == null) return 0;                       
        String key = id(node.left) + "," + node.val + "," + id(node.right);
        int myId = ids.computeIfAbsent(key, k -> ids.size() + 1);
        int seen = count.merge(myId, 1, Integer::sum);
        if (seen == 2) result.add(node);                   
        return myId;
    }
}