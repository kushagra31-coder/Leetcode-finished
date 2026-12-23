// 1011. Capacity To Ship Packages Within D Days (Medium)
// Pattern: binary search on answer — feasibility is monotone in the ship
// capacity (if a capacity ships everything within days, every larger
// capacity does too), so binary-search the smallest capacity whose greedy
// day count fits. Bounds: heaviest single package .. total weight.
// Time: O(n * log sum(weights))   Space: O(1)
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w);
            hi += w;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (daysNeeded(weights, mid) <= days) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private int daysNeeded(int[] weights, int capacity) {
        int days = 1, load = 0;
        for (int w : weights) {
            if (load + w > capacity) {
                days++;
                load = 0;
            }
            load += w;
        }
        return days;
    }
}
