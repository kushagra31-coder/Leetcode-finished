// 863. All Nodes Distance K in Binary Tree (Medium)
// Pattern: parent map + BFS — record each node's parent so the tree can be
//          traversed like an undirected graph, then BFS outward from the
//          target node and collect everything exactly k edges away.
// Time: O(n)   Space: O(n)
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        buildParentMap(root, null, parent);

        List<Integer> result = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        Set<TreeNode> visited = new HashSet<>();
        queue.offer(target);
        visited.add(target);
        int distance = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            if (distance == k) {
                for (TreeNode node : queue) {
                    result.add(node.val);
                }
                return result;
            }
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                TreeNode[] neighbours = {node.left, node.right, parent.get(node)};
                for (TreeNode next : neighbours) {
                    if (next != null && visited.add(next)) {
                        queue.offer(next);
                    }
                }
            }
            distance++;
        }
        return result;
    }

    private void buildParentMap(TreeNode node, TreeNode par,
                                Map<TreeNode, TreeNode> parent) {
        if (node == null) {
            return;
        }
        parent.put(node, par);
        buildParentMap(node.left, node, parent);
        buildParentMap(node.right, node, parent);
    }
}
