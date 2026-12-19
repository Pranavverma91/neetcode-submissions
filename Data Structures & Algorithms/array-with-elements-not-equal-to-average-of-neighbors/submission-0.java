class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[] res = new int[n];
        int small = 0, large = (n + 1) / 2;       
        for (int i = 0; i < n; i++) {
            res[i] = (i % 2 == 0) ? sorted[small++] : sorted[large++];
        }
        return res;
    }
}