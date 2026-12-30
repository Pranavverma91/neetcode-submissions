class Solution {
    public boolean canTransform(String start, String result) {
        if (start.length() != result.length()) return false;
        int n = start.length();
        int i = 0, j = 0;
        while (i < n || j < n) {
            while (i < n && start.charAt(i) == 'X') i++;     // next piece in start
            while (j < n && result.charAt(j) == 'X') j++;    // next piece in result
            if (i == n || j == n) return i == n && j == n;   // one ran out: the other must have too

            char c = start.charAt(i);
            if (c != result.charAt(j)) return false;          // pieces must match in order
            if (c == 'L' && i < j) return false;              // XL -> LX only moves an L left
            if (c == 'R' && i > j) return false;              // RX -> XR only moves an R right
            i++;
            j++;
        }
        return true;
    }
}