// 287. Find the Duplicate Number (Medium)
// Pattern: Floyd cycle detection — treat nums as a linked list where index i
//          points to nums[i]. The duplicate value is the entrance of the
//          cycle this walk creates: phase 1 finds a meeting point inside the
//          cycle with slow/fast pointers, phase 2 restarts one pointer at the
//          start and steps both together to land on the cycle entrance.
// Time: O(n)   Space: O(1), and the array is not modified
class Solution {
    public int findDuplicate(int[] nums) {
        // Phase 1: slow moves 1 step, fast moves 2, until they meet in the cycle.
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: one pointer from the start, one from the meeting point,
        // both 1 step at a time — they meet at the cycle entrance (duplicate).
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
