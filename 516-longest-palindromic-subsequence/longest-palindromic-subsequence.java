// 516. Longest Palindromic Subsequence (Medium)
// Pattern: interval DP — dp[i][j] is the LPS length of s[i..j]. If the ends
//          match, they can both be taken: dp[i][j] = dp[i + 1][j - 1] + 2.
//          Otherwise drop one end: dp[i][j] = max(dp[i + 1][j], dp[i][j - 1]).
//          Fill by increasing interval length so smaller intervals are ready.
// Time: O(n^2)   Space: O(n^2)
class Solution {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = (len == 2) ? 2 : dp[i + 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }
}
