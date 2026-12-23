// 4. Median of Two Sorted Arrays (Hard)
// Pattern: binary search partition — binary-search how many of the left half
// come from the shorter array; the rest come from the other array. A valid
// partition has every left element <= every right element, so the median is
// read off the four border values.
// Time: O(log min(m, n))   Space: O(1)
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Binary-search over the shorter array.
        if (nums1.length > nums2.length) {
            int[] tmp = nums1;
            nums1 = nums2;
            nums2 = tmp;
        }
        int m = nums1.length, n = nums2.length;
        int half = (m + n + 1) / 2; // size of the combined left half
        int lo = 0, hi = m;
        while (lo <= hi) {
            int i = lo + (hi - lo) / 2; // elements taken from nums1
            int j = half - i;           // elements taken from nums2

            int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (left1 <= right2 && left2 <= right1) {
                int maxLeft = Math.max(left1, left2);
                if ((m + n) % 2 == 1) {
                    return maxLeft;
                }
                int minRight = Math.min(right1, right2);
                return (maxLeft + minRight) / 2.0;
            } else if (left1 > right2) {
                hi = i - 1; // took too many from nums1
            } else {
                lo = i + 1; // took too few from nums1
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted");
    }
}
