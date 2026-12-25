class Solution {
    public boolean canChange(String start, String target) {
        int n = start.length();
        int i = 0, j = 0;
        while (i < n || j < n) {
            while (i < n && start.charAt(i) == '_') i++;     // next piece in start
            while (j < n && target.charAt(j) == '_') j++;    // next piece in target
            if (i == n || j == n) return i == n && j == n;   // one ran out: the other must have too

            char c = start.charAt(i);
            if (c != target.charAt(j)) return false;          // pieces must match in order
            if (c == 'L' && i < j) return false;              // an L can only move left
            if (c == 'R' && i > j) return false;              // an R can only move right
            i++;
            j++;
        }
        return true;
    }
}