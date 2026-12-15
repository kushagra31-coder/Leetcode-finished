// 136. Single Number (Easy)
// Pattern: XOR (a ^ a = 0 and a ^ 0 = a, so paired values cancel out)
// Time: O(n)  Space: O(1)
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}
