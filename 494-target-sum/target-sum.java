// 494. Target Sum — Medium
// Pattern: DP (subset-sum counting) — choosing + for a subset P and - for the
// rest gives sum(P) = (total + target) / 2, so count subsets hitting that sum.
// Time: O(n * total), Space: O(total)
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int num : nums) total += num;
        if (Math.abs(target) > total || ((total + target) & 1) != 0) {
            return 0;
        }
        int need = (total + target) / 2;
        int[] dp = new int[need + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int j = need; j >= num; j--) {
                dp[j] += dp[j - num];
            }
        }
        return dp[need];
    }
}
