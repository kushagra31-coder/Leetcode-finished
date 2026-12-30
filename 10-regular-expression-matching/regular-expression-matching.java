// 10. Regular Expression Matching (Hard)
// Pattern: 2D DP with '*' handling — dp[i][j] is true when the first i
//          characters of s match the first j characters of p. A plain
//          character or '.' matches one character. For "x*", either use it
//          zero times (dp[i][j - 2]) or, if x matches s[i - 1], consume one
//          character of s and stay on the star (dp[i - 1][j]).
// Time: O(m * n)   Space: O(m * n)
class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        // Empty s can only match patterns like "a*", "a*b*", ...
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    // Zero occurrences of the preceding element.
                    dp[i][j] = dp[i][j - 2];
                    // One or more, if the preceding element matches s[i - 1].
                    if (matches(s.charAt(i - 1), p.charAt(j - 2))) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                } else if (matches(s.charAt(i - 1), pc)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    private boolean matches(char sc, char pc) {
        return pc == '.' || pc == sc;
    }
}
