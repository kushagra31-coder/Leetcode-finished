// 55. Jump Game — Medium
// Pattern: Greedy — track the farthest index reachable so far; if the
// current index ever lies beyond it, the last index can never be reached.
// Time: O(n), Space: O(1)
class Solution {
    public boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) {
                return false;
            }
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }
}
