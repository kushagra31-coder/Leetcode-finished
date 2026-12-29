// 120. Triangle (Medium)
// Pattern: DP bottom-up — start from the last row and fold upward;
//          dp[j] is the cheapest path from the cell below-left/below-right
//          pair, so each cell adds itself to min(dp[j], dp[j + 1]).
//          One array suffices because only the row below is needed.
// Time: O(n^2)   Space: O(n)
import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            List<Integer> row = triangle.get(i);
            for (int j = 0; j < row.size(); j++) {
                dp[j] = row.get(j) + Math.min(dp[j], dp[j + 1]);
            }
        }
        return dp[0];
    }
}
