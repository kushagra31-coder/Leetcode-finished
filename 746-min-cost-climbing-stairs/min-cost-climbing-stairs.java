// 746. Min Cost Climbing Stairs — Easy
// Pattern: DP (Fibonacci-style, two variables)
// Time: O(n), Space: O(1)
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        // dp[i] = min cost to reach step i; can arrive from i-1 or i-2.
        // Only the previous two values are needed, so keep two variables.
        int prev2 = 0; // dp[i-2]
        int prev1 = 0; // dp[i-1]
        for (int i = 2; i <= cost.length; i++) {
            int cur = Math.min(prev1 + cost[i - 1], prev2 + cost[i - 2]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1; // dp[n] = min cost to reach the top
    }
}
