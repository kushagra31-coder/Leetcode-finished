// LeetCode 230. Kth Smallest Element in a BST (Medium)
// Pattern: Inorder traversal — an inorder walk of a BST visits values in
// ascending order, so the kth visited node is the answer; stop early once found.
// Time: O(n) worst case, Space: O(h) recursion stack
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
    private int count;
    private int answer;

    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        inorder(root, k);
        return answer;
    }

    private void inorder(TreeNode node, int k) {
        if (node == null || count >= k) {
            return;
        }
        inorder(node.left, k);
        if (++count == k) {
            answer = node.val;
            return;
        }
        inorder(node.right, k);
    }
}
