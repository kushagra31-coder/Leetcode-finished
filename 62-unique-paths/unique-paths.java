// 62. Unique Paths — Medium
// Pattern: DP grid
// Time: O(m * n), Space: O(n)
class Solution {
    public int uniquePaths(int m, int n) {
        // dp[j] = number of ways to reach the current row's column j.
        // First row and first column each have exactly 1 way.
        int[] dp = new int[n];
        java.util.Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
