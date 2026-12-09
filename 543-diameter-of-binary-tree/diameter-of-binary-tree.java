// 543. Diameter of Binary Tree — Easy
// Pattern: DFS — the diameter through a node is left height + right height;
// the answer is the largest such sum over all nodes.
// Time: O(n), Space: O(h) recursion stack (O(n) worst case for a skewed tree)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    // Returns the height (in edges) of the subtree rooted at node.
    private int height(TreeNode node) {
        if (node == null) {
            return -1;
        }
        int left = height(node.left);
        int right = height(node.right);
        diameter = Math.max(diameter, left + right + 2);
        return 1 + Math.max(left, right);
    }
}
