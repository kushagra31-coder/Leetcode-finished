// 990. Satisfiability of Equality Equations (Medium)
// Pattern: union-find (union all "==" pairs first, then any "!=" inside one set is a contradiction)
// Time: O(n * alpha(26))  Space: O(1) (26 variables)
class Solution {
    public boolean equationsPossible(String[] equations) {
        int[] parent = new int[26];
        for (int i = 0; i < 26; i++) parent[i] = i;

        // First pass: merge every pair forced to be equal.
        for (String eq : equations) {
            if (eq.charAt(1) == '=') {
                union(parent, eq.charAt(0) - 'a', eq.charAt(3) - 'a');
            }
        }
        // Second pass: an inequality inside one component can never hold.
        for (String eq : equations) {
            if (eq.charAt(1) == '!') {
                if (find(parent, eq.charAt(0) - 'a') == find(parent, eq.charAt(3) - 'a')) {
                    return false;
                }
            }
        }
        return true;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path halving
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int a, int b) {
        int ra = find(parent, a), rb = find(parent, b);
        if (ra != rb) parent[rb] = ra;
    }
}
