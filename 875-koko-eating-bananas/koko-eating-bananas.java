// 875. Koko Eating Bananas (Medium)
// Pattern: binary search on answer — feasibility is monotone in the eating
// speed k (if k works, every larger speed works), so binary-search the
// smallest k whose total hours, sum of ceil(pile / k), fits within h.
// Time: O(n * log maxPile)   Space: O(1)
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 1;
        for (int pile : piles) {
            hi = Math.max(hi, pile);
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canFinish(piles, h, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + speed - 1L) / speed; // ceil division
            if (hours > h) {
                return false;
            }
        }
        return hours <= h;
    }
}
