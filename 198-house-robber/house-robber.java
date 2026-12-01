// 198. House Robber — Medium
// Pattern: DP (rob / skip)
// Time: O(n), Space: O(1)
class Solution {
    public int rob(int[] nums) {
        // At each house, either skip it (keep previous best) or rob it
        // (previous best excluding the adjacent house + this house).
        int prev2 = 0; // best up to house i-2
        int prev1 = 0; // best up to house i-1
        for (int num : nums) {
            int cur = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
