// 721. Accounts Merge (Medium)
// Pattern: union-find (accounts sharing an email belong to the same person)
// Time: O(n * alpha(n) + m log m)  Space: O(n + m), n = accounts, m = total emails
import java.util.*;

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        // Map each email to the first account that owns it; union later owners in.
        Map<String, Integer> emailOwner = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);
                Integer owner = emailOwner.putIfAbsent(email, i);
                if (owner != null) union(parent, i, owner);
            }
        }

        // Group emails by the root account of their component.
        Map<Integer, TreeSet<String>> grouped = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            TreeSet<String> emails = grouped.computeIfAbsent(root, k -> new TreeSet<>());
            for (int j = 1; j < accounts.get(i).size(); j++) {
                emails.add(accounts.get(i).get(j));
            }
        }

        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<Integer, TreeSet<String>> entry : grouped.entrySet()) {
            List<String> merged = new ArrayList<>();
            merged.add(accounts.get(entry.getKey()).get(0)); // name
            merged.addAll(entry.getValue()); // emails already sorted, duplicates removed
            result.add(merged);
        }
        return result;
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
