// 221. Maximal Square (Medium)
// Pattern: 2D DP — dp[j] is the side length of the largest all-1 square
//          whose bottom-right corner is the current cell. A '1' cell can
//          extend a square only as far as its top, left and top-left
//          neighbours all allow: 1 + min(top, left, topLeft).
//          One row plus a saved top-left value is enough.
// Time: O(m * n)   Space: O(n)
class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] dp = new int[n + 1];
        int best = 0;
        for (int i = 1; i <= m; i++) {
            int topLeft = 0;
            for (int j = 1; j <= n; j++) {
                int top = dp[j];
                if (matrix[i - 1][j - 1] == '1') {
                    dp[j] = 1 + Math.min(top, Math.min(dp[j - 1], topLeft));
                    best = Math.max(best, dp[j]);
                } else {
                    dp[j] = 0;
                }
                topLeft = top;
            }
        }
        return best * best;
    }
}
