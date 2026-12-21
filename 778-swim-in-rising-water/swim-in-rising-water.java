// 778. Swim in Rising Water (Hard)
// Pattern: Dijkstra on grid — the time needed for a path is the highest
// elevation on it, so always expand the lowest-elevation frontier cell
// (min-heap); the first time the target is popped, its elevation is the
// earliest time a path exists.
// Time: O(n^2 * log n)   Space: O(n^2)
import java.util.PriorityQueue;

class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];

        // {elevation, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int time = cur[0], r = cur[1], c = cur[2];
            if (r == n - 1 && c == n - 1) {
                return time;
            }
            for (int[] dir : dirs) {
                int nr = r + dir[0], nc = c + dir[1];
                if (nr < 0 || nr >= n || nc < 0 || nc >= n || visited[nr][nc]) {
                    continue;
                }
                visited[nr][nc] = true;
                pq.offer(new int[]{Math.max(time, grid[nr][nc]), nr, nc});
            }
        }
        return -1; // unreachable: grid is always fully connected
    }
}
