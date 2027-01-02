/*
 * 169. Majority Element (Easy)
 * Pattern: Boyer-Moore voting (candidate + counter)
 * Time: O(n)  Space: O(1) extra
 */
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            // A majority element occurs more than n / 2 times, so it
            // can never be fully cancelled out by all other values.
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
