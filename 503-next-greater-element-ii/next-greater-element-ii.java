// 503. Next Greater Element II (Medium)
// Pattern: monotonic stack (circular) — scan the array twice (2n steps,
// index taken modulo n) so every element also sees the elements before it;
// the stack holds indices still waiting for a greater element, values in
// decreasing order.
// Time: O(n), Space: O(n)
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        Arrays.fill(answer, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < 2 * n; i++) {
            int cur = nums[i % n];
            while (!stack.isEmpty() && cur > nums[stack.peek()]) {
                answer[stack.pop()] = cur;
            }
            if (i < n) {
                stack.push(i);
            }
        }
        return answer;
    }
}
