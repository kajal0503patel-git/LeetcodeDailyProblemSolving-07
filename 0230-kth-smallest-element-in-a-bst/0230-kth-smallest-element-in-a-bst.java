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
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;

        while (node != null || !stack.isEmpty()) {
            // Go as far left as possible (smaller values)
            while (node != null) {
                stack.push(node);
                node = node.left;
            }

            // Visit the next smallest node
            node = stack.pop();
            if (--k == 0) {
                return node.val;
            }

            // Then explore its right subtree
            node = node.right;
        }

        return -1; // Not reached, since 1 <= k <= n
    }
}