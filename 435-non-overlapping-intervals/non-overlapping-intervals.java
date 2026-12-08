// 435. Non-overlapping Intervals — Medium
// Pattern: greedy by end time (activity selection)
// Time: O(n log n) (sorting), Space: O(1) extra
import java.util.Arrays;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length <= 1) {
            return 0;
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int removals = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                // Overlaps the last kept interval — drop it.
                removals++;
            } else {
                prevEnd = intervals[i][1];
            }
        }
        return removals;
    }
}
