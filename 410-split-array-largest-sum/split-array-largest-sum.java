// 410. Split Array Largest Sum (Hard)
// Pattern: binary search on answer — feasibility is monotone in the cap on
// each subarray's sum (if a cap allows splitting into at most k subarrays,
// every larger cap does too), so binary-search the smallest cap whose greedy
// subarray count fits within k. Bounds: largest element .. total sum.
// Time: O(n * log sum(nums))   Space: O(1)
class Solution {
    public int splitArray(int[] nums, int k) {
        long lo = 0, hi = 0;
        for (int num : nums) {
            lo = Math.max(lo, num);
            hi += num;
        }
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (subarraysNeeded(nums, mid) <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private int subarraysNeeded(int[] nums, long cap) {
        int count = 1;
        long sum = 0;
        for (int num : nums) {
            if (sum + num > cap) {
                count++;
                sum = 0;
            }
            sum += num;
        }
        return count;
    }
}
