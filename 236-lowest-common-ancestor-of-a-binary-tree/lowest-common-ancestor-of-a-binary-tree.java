// 236. Lowest Common Ancestor of a Binary Tree — Medium
// Pattern: DFS / recursion — a node is the LCA if it is p or q, or p and q
// are split across its two subtrees (or one is in a subtree and it is the other).
// Time: O(n), Space: O(h) recursion stack (O(n) worst case for a skewed tree)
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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
