// 41. First Missing Positive (Hard)
// Pattern: cyclic sort / in-place hashing — the answer lies in [1, n+1], so
//          place each value v in [1, n] at index v-1 by swapping. Afterwards
//          the first index i with nums[i] != i+1 gives the answer i+1; if
//          every slot is correct, the answer is n+1.
// Time: O(n)   Space: O(1)
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            // Keep swapping until nums[i] is out of range, already home,
            // or a duplicate of the value already sitting at its home.
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int j = nums[i] - 1;
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
