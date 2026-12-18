// 739. Daily Temperatures (Medium)
// Pattern: monotonic stack — keep indices of days whose warmer day is not
// yet found, with temperatures in decreasing order; a warmer day resolves
// every colder day waiting on the stack.
// Time: O(n), Space: O(n)
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prev = stack.pop();
                answer[prev] = i - prev;
            }
            stack.push(i);
        }
        return answer;
    }
}
