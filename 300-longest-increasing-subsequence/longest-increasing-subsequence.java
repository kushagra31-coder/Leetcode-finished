// 300. Longest Increasing Subsequence — Medium
// Pattern: DP / binary search (patience sorting)
// Time: O(n log n), Space: O(n)
class Solution {
    public int lengthOfLIS(int[] nums) {
        // tails[i] = smallest possible tail of an increasing subsequence
        // of length i + 1 seen so far. tails is always strictly increasing,
        // so each new number is placed by binary search.
        int[] tails = new int[nums.length];
        int len = 0;
        for (int num : nums) {
            int pos = java.util.Arrays.binarySearch(tails, 0, len, num);
            if (pos < 0) {
                pos = -(pos + 1); // insertion point (first tail >= num)
            }
            tails[pos] = num;
            if (pos == len) {
                len++;
            }
        }
        return len;
    }
}
