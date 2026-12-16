// 191. Number of 1 Bits (Easy)
// Pattern: bit tricks — n & (n - 1) clears the lowest set bit each round,
// so the loop runs once per set bit instead of once per bit position.
// Time: O(k) where k = number of set bits (<= 32), Space: O(1)
class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // drop the lowest set bit
            count++;
        }
        return count;
    }
}
