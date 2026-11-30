// LeetCode 70. Climbing Stairs (Easy)
// Pattern: DP — ways(n) = ways(n-1) + ways(n-2); keep only the last two values.
// Time: O(n), Space: O(1)
class Solution {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int prev2 = 1; // ways to reach step 1
        int prev1 = 2; // ways to reach step 2
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
