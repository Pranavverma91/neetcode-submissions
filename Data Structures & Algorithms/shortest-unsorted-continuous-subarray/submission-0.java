class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int end = -1, start = 0;
        int max = nums[0], min = nums[n - 1];
        for (int i = 1; i < n; i++) {
            max = Math.max(max, nums[i]);
            if (nums[i] < max) end = i;                 // out of place: something larger came before it
            min = Math.min(min, nums[n - 1 - i]);
            if (nums[n - 1 - i] > min) start = n - 1 - i;   // out of place: something smaller comes after it
        }
        return end - start + 1;                          // end = -1 and start = 0 gives 0 when sorted
    }
}