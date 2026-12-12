// 309. Best Time to Buy and Sell Stock with Cooldown (Medium)
// Pattern: DP state machine — hold / sold (just sold, cooldown next day) /
//          rest (not holding, free to buy). Transitions use yesterday's states.
// Time: O(n)   Space: O(1)
class Solution {
    public int maxProfit(int[] prices) {
        int hold = Integer.MIN_VALUE; // holding a share
        int sold = 0;                 // just sold today -> cooldown tomorrow
        int rest = 0;                 // not holding, allowed to buy
        for (int price : prices) {
            int prevSold = sold;
            sold = hold + price;                    // sell today
            hold = Math.max(hold, rest - price);    // keep holding or buy today
            rest = Math.max(rest, prevSold);        // stay resting or finish cooldown
        }
        return Math.max(sold, rest);
    }
}
