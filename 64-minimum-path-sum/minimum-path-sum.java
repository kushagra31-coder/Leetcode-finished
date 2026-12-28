// 64. Minimum Path Sum (Medium)
// Pattern: grid DP — dp[j] holds the cheapest cost to reach the current
//          cell; each cell can only be entered from the top or the left,
//          so dp[j] = grid[i][j] + min(dp[j] from above, dp[j-1] from left).
//          A single row is enough because only the previous row matters.
// Time: O(m * n)   Space: O(n)
class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + grid[0][j];
        }
        for (int i = 1; i < m; i++) {
            dp[0] += grid[i][0];
            for (int j = 1; j < n; j++) {
                dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1]);
            }
        }
        return dp[n - 1];
    }
}
