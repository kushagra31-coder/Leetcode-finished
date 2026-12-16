// 338. Counting Bits (Easy)
// Pattern: DP + bits — ans[i] = ans[i >> 1] + (i & 1): dropping the last
// bit of i gives a smaller number whose count is already known.
// Time: O(n), Space: O(n) for the answer array (O(1) extra)
class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}
