// LeetCode 295. Find Median from Data Stream (Hard)
// Pattern: two heaps — max-heap for the lower half, min-heap for the upper half.
// Time: O(log n) per addNum, O(1) per findMedian; Space: O(n)
import java.util.*;

class MedianFinder {
    private PriorityQueue<Integer> maxHeap; // lower half (max on top)
    private PriorityQueue<Integer> minHeap; // upper half (min on top)

    public MedianFinder() {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        maxHeap.offer(num);
        minHeap.offer(maxHeap.poll());
        // Keep maxHeap the same size as minHeap, or one bigger.
        if (maxHeap.size() < minHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}
