// 547. Number of Provinces — Medium
// Pattern: DFS (connected components on an adjacency matrix).
// Each unvisited city starts a new province; DFS marks every city
// directly or indirectly connected to it as part of the same province.
// Time: O(n^2), Space: O(n) for the visited array + recursion stack.

class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                provinces++;
                dfs(isConnected, i, visited);
            }
        }
        return provinces;
    }

    private void dfs(int[][] isConnected, int city, boolean[] visited) {
        visited[city] = true;
        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[city][j] == 1 && !visited[j]) {
                dfs(isConnected, j, visited);
            }
        }
    }
}
