// 1584. Min Cost to Connect All Points (Medium)
// Pattern: MST (Prim) — grow a minimum spanning tree from point 0, always
// adding the cheapest edge from the tree to a point outside it (min-heap
// of {cost, point}); Manhattan distance is the edge weight.
// Time: O(n^2 * log n)   Space: O(n^2)
import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] inTree = new boolean[n];
        // {cost to connect, point index}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0});
        int total = 0;
        int added = 0;

        while (added < n) {
            int[] cur = pq.poll();
            int cost = cur[0], u = cur[1];
            if (inTree[u]) {
                continue;
            }
            inTree[u] = true;
            total += cost;
            added++;
            for (int v = 0; v < n; v++) {
                if (!inTree[v]) {
                    int dist = Math.abs(points[u][0] - points[v][0])
                             + Math.abs(points[u][1] - points[v][1]);
                    pq.offer(new int[]{dist, v});
                }
            }
        }
        return total;
    }
}
