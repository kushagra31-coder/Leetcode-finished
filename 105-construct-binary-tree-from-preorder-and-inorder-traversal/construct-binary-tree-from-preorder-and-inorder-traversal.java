// 105. Construct Binary Tree from Preorder and Inorder Traversal (Medium)
// Pattern: recursion + index map — preorder[preStart] is the root; its
//          position in inorder splits left/right subtrees. A HashMap from
//          value to inorder index makes each split O(1).
// Time: O(n)   Space: O(n) for the index map (+ O(h) recursion stack)
import java.util.HashMap;
import java.util.Map;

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
    private int[] preorder;
    private Map<Integer, Integer> inorderIndex;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;
        this.inorderIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        return build(0, 0, inorder.length - 1);
    }

    private TreeNode build(int preStart, int inStart, int inEnd) {
        if (inStart > inEnd) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[preStart]);
        int mid = inorderIndex.get(root.val);
        int leftSize = mid - inStart;
        root.left = build(preStart + 1, inStart, mid - 1);
        root.right = build(preStart + 1 + leftSize, mid + 1, inEnd);
        return root;
    }
}
