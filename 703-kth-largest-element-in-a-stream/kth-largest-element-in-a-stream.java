// LeetCode 703. Kth Largest Element in a Stream (Easy)
// Pattern: Min-heap — keep only the k largest values seen so far; the heap
// top is always the kth largest, and add() just pushes and trims to size k.
// Time: O(log k) per add, Space: O(k)
import java.util.PriorityQueue;

class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> minHeap;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) {
            minHeap.poll();
        }
        return minHeap.peek();
    }
}
