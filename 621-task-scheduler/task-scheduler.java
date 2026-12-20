// 621. Task Scheduler (Medium)
// Pattern: greedy + heap counting — always run the most frequent remaining
// task first (max-heap of counts); a task that just ran waits in a cooldown
// queue for n intervals before it can re-enter the heap. Idle time is
// counted whenever the heap is empty but cooled-down tasks remain.
// Time: O(total tasks * log 26)   Space: O(26)
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) {
            freq[t - 'A']++;
        }
        // Max-heap of remaining counts.
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);
        for (int f : freq) {
            if (f > 0) {
                heap.offer(f);
            }
        }
        // Cooldown queue entries: {remaining count, time it becomes available}.
        Queue<int[]> cooldown = new ArrayDeque<>();
        int time = 0;
        while (!heap.isEmpty() || !cooldown.isEmpty()) {
            time++;
            if (!heap.isEmpty()) {
                int remaining = heap.poll() - 1;
                if (remaining > 0) {
                    cooldown.offer(new int[]{remaining, time + n});
                }
            }
            // Release tasks whose cooldown has expired.
            while (!cooldown.isEmpty() && cooldown.peek()[1] == time) {
                heap.offer(cooldown.poll()[0]);
            }
        }
        return time;
    }
}
