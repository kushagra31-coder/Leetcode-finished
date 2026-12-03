// 416. Partition Equal Subset Sum — Medium
// Pattern: DP (0/1 knapsack)
// Time: O(n * sum), Space: O(sum)
class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        // An odd total can never be split into two equal halves.
        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;
        // dp[t] = whether some subset sums to t.
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int t = target; t >= num; t--) {
                dp[t] = dp[t] || dp[t - num];
            }
        }
        return dp[target];
    }
}
