// 1631. Path With Minimum Effort (Medium)
// Pattern: Dijkstra on grid — a path's cost is the largest absolute height
// difference along it, so always expand the cell reachable with the smallest
// effort so far (min-heap); the first time the target is popped is optimal.
// Time: O(m * n * log(m * n))   Space: O(m * n)
import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        int[][] effort = new int[rows][cols];
        for (int[] row : effort) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        effort[0][0] = 0;

        // {effort, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int curEffort = cur[0], r = cur[1], c = cur[2];
            if (r == rows - 1 && c == cols - 1) {
                return curEffort;
            }
            if (curEffort > effort[r][c]) {
                continue;
            }
            for (int[] dir : dirs) {
                int nr = r + dir[0], nc = c + dir[1];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                    continue;
                }
                int nextEffort = Math.max(curEffort,
                        Math.abs(heights[nr][nc] - heights[r][c]));
                if (nextEffort < effort[nr][nc]) {
                    effort[nr][nc] = nextEffort;
                    pq.offer(new int[]{nextEffort, nr, nc});
                }
            }
        }
        return effort[rows - 1][cols - 1];
    }
}
