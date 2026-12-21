// 787. Cheapest Flights Within K Stops (Medium)
// Pattern: Bellman-Ford with limited edges — relax all flights k + 1 times
// (at most k stops means at most k + 1 edges), reading from a snapshot of the
// previous round so one round cannot chain extra edges.
// Time: O(k * E)   Space: O(n)
import java.util.Arrays;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        final int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] next = dist.clone();
            for (int[] flight : flights) {
                int from = flight[0], to = flight[1], price = flight[2];
                if (dist[from] != INF && dist[from] + price < next[to]) {
                    next[to] = dist[from] + price;
                }
            }
            dist = next;
        }
        return dist[dst] == INF ? -1 : dist[dst];
    }
}
