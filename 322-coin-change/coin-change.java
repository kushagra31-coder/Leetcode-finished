// 322. Coin Change — Medium
// Pattern: DP (unbounded knapsack)
// Time: O(amount * coins.length), Space: O(amount)
class Solution {
    public int coinChange(int[] coins, int amount) {
        // dp[a] = fewest coins to make amount a; amount + 1 acts as infinity
        // (no solution can use more than `amount` coins of value >= 1).
        int[] dp = new int[amount + 1];
        java.util.Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a && dp[a - coin] != amount + 1) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}
