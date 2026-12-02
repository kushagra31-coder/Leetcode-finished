// 139. Word Break — Medium
// Pattern: DP + set
// Time: O(n^2), Space: O(n)
class Solution {
    public boolean wordBreak(String s, java.util.List<String> wordDict) {
        // dp[i] = prefix s[0..i) can be segmented into dictionary words.
        java.util.Set<String> words = new java.util.HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && words.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
