// 190. Reverse Bits (Easy)
// Pattern: bit manipulation — build the answer left to right by shifting it
// up and appending n's lowest bit, 32 times (unsigned shift on n).
// Time: O(32) = O(1), Space: O(1)
class Solution {
    // you need treat n as an unsigned value
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n >>>= 1;
        }
        return result;
    }
}
