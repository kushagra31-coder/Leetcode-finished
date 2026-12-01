// 213. House Robber II — Medium
// Pattern: DP (circular — rob/skip on two linear ranges)
// Time: O(n), Space: O(1)
class Solution {
    public int rob(int[] nums) {
        // First and last houses are adjacent (circle), so either
        // rob houses [0, n-2] or houses [1, n-1] — never both ends.
        if (nums.length == 1) {
            return nums[0];
        }
        return Math.max(robRange(nums, 0, nums.length - 2),
                        robRange(nums, 1, nums.length - 1));
    }

    // Classic House Robber on the linear range [start, end].
    private int robRange(int[] nums, int start, int end) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = start; i <= end; i++) {
            int cur = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
