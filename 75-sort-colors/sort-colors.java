/*
 * 75. Sort Colors (Medium)
 * Pattern: Dutch national flag (three pointers: low / mid / high)
 * Time: O(n)  Space: O(1) extra
 */
class Solution {
    public void sortColors(int[] nums) {
        int low = 0;              // next slot for 0
        int mid = 0;              // current element
        int high = nums.length - 1; // next slot for 2

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
                // Do not advance mid: the swapped-in value is unexamined.
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
