// 417. Pacific Atlantic Water Flow — Medium
// Pattern: DFS/BFS from the borders (reverse flow).
// Water flows from a cell to a neighbour of equal or lower height, so
// starting from each ocean and walking only to neighbours of equal or
// greater height finds exactly the cells that can drain into that ocean.
// A cell is an answer when it is reachable from both oceans.
// Time: O(m * n), Space: O(m * n).

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        // Pacific touches the top row and left column;
        // Atlantic touches the bottom row and right column.
        for (int r = 0; r < m; r++) {
            dfs(heights, r, 0, pacific);
            dfs(heights, r, n - 1, atlantic);
        }
        for (int c = 0; c < n; c++) {
            dfs(heights, 0, c, pacific);
            dfs(heights, m - 1, c, atlantic);
        }

        List<List<Integer>> ans = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    ans.add(List.of(r, c));
                }
            }
        }
        return ans;
    }

    private void dfs(int[][] heights, int r, int c, boolean[][] seen) {
        seen[r][c] = true;
        for (int[] d : DIRS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nr >= heights.length || nc < 0 || nc >= heights[0].length) {
                continue;
            }
            if (seen[nr][nc] || heights[nr][nc] < heights[r][c]) {
                continue;
            }
            dfs(heights, nr, nc, seen);
        }
    }
}
