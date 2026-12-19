// 45. Jump Game II (Medium)
// Pattern: greedy BFS levels — treat every index reachable with the current
// number of jumps as one level; track the farthest index reachable from that
// level, and when the scan reaches the level's end, take one more jump and
// extend the level to that farthest index.
// Time: O(n), Space: O(1)
class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int levelEnd = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == levelEnd) {
                jumps++;
                levelEnd = farthest;
            }
        }
        return jumps;
    }
}
