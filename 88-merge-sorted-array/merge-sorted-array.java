/*
 * 88. Merge Sorted Array (Easy)
 * Pattern: two pointers from end (fill nums1 back to front)
 * Time: O(m + n)  Space: O(1) extra
 */
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;      // last real element in nums1
        int j = n - 1;      // last element in nums2
        int k = m + n - 1;  // write position in nums1

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
        // Any remaining nums1 prefix is already in place.
    }
}
