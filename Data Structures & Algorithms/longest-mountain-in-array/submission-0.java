class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length, best = 0;
        int i = 1;
        while (i < n - 1) {
            if (arr[i - 1] < arr[i] && arr[i] > arr[i + 1]) {      // i is a peak
                int l = i - 1;
                while (l > 0 && arr[l - 1] < arr[l]) l--;           // walk down the left slope
                int r = i + 1;
                while (r < n - 1 && arr[r] > arr[r + 1]) r++;       // walk down the right slope
                best = Math.max(best, r - l + 1);
                i = r;                                              // nothing inside [i, r) can start a longer mountain
            } else {
                i++;
            }
        }
        return best;
    }
}