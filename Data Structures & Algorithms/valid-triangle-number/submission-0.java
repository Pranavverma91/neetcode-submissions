class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int count = 0;
        for (int k = nums.length - 1; k >= 2; k--) {      // nums[k] is the largest side
            int i = 0, j = k - 1;
            while (i < j) {
                if (nums[i] + nums[j] > nums[k]) {
                    count += j - i;                        // every i' in [i, j-1] also works with j
                    j--;
                } else {
                    i++;                                   // nums[i] is too small even with the biggest partner
                }
            }
        }
        return count;
    }
}