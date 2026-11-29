// LeetCode 215. Kth Largest Element in an Array (Medium)
// Pattern: Min-heap — keep only the k largest values in a heap of size k;
// the heap top is the kth largest. (Quickselect gives O(n) average time;
// the heap version is simpler and passes comfortably at O(n log k).)
// Time: O(n log k), Space: O(k)
import java.util.PriorityQueue;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}
