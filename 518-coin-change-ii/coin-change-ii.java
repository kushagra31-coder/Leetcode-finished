// 518. Coin Change II (Medium)
// Pattern: DP (combinations) — unbounded knapsack, coin-outer loop so each
//          combination is counted once (order of coins does not matter).
// Time: O(amount * coins.length)   Space: O(amount)
class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1; // one way to make amount 0: use no coins
        for (int coin : coins) {
            for (int a = coin; a <= amount; a++) {
                dp[a] += dp[a - coin];
            }
        }
        return dp[amount];
    }
}
