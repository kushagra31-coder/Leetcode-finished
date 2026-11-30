// LeetCode 973. K Closest Points to Origin (Medium)
// Pattern: Max-heap — keep the k closest points in a heap of size k,
// ordered by squared distance from the origin; the farthest of the k
// sits on top and gets evicted when a closer point arrives.
// Time: O(n log k), Space: O(k)
import java.util.PriorityQueue;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(distSq(b), distSq(a)));
        for (int[] p : points) {
            maxHeap.offer(p);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        return maxHeap.toArray(new int[0][]);
    }

    private int distSq(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }
}
