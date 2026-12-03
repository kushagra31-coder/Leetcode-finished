// 91. Decode Ways — Medium
// Pattern: DP
// Time: O(n), Space: O(n)
class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        // dp[i] = number of ways to decode the first i characters.
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = s.charAt(0) == '0' ? 0 : 1;
        for (int i = 2; i <= n; i++) {
            char one = s.charAt(i - 1);
            char two = s.charAt(i - 2);
            if (one != '0') {
                dp[i] += dp[i - 1];
            }
            int pair = (two - '0') * 10 + (one - '0');
            if (pair >= 10 && pair <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }
}
