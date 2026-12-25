// 128. Longest Consecutive Sequence (Medium)
// Pattern: hash set — put every value in a set, then only start counting
//          from a value whose predecessor is absent (a true sequence
//          start) and walk upward while the next value exists. Each value
//          is visited once as part of a walk, so the total stays linear.
// Time: O(n)   Space: O(n)
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int best = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) { // start of a sequence
                int length = 1;
                while (set.contains(num + length)) {
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }
}
