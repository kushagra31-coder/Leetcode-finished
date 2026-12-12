// 152. Maximum Product Subarray (Medium)
// Pattern: DP (max/min tracking) — a negative flips max and min, so track
//          both the largest and smallest product ending at each index.
// Time: O(n)   Space: O(1)
class Solution {
    public int maxProduct(int[] nums) {
        int best = nums[0];
        int curMax = nums[0];
        int curMin = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int fromMax = curMax * x;
            int fromMin = curMin * x;
            curMax = Math.max(x, Math.max(fromMax, fromMin));
            curMin = Math.min(x, Math.min(fromMax, fromMin));
            best = Math.max(best, curMax);
        }
        return best;
    }
}
