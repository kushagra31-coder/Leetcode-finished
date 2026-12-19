// 84. Largest Rectangle in Histogram (Hard)
// Pattern: monotonic stack — keep bar indices with heights in increasing
// order; when a shorter bar (or the sentinel 0 at the end) arrives, every
// taller bar is popped and its widest rectangle is height times the span
// between the new top of the stack and the current index.
// Time: O(n), Space: O(n)
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int best = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && cur < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                best = Math.max(best, height * (i - left - 1));
            }
            stack.push(i);
        }
        return best;
    }
}
