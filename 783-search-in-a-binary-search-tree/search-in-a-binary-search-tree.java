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
    private TreeNode h;

    public TreeNode searchBST(TreeNode root, int val) {
        h = null;
        fun(root, val);
        return h;
    }

    private void fun(TreeNode n, int val) {
        if (n == null)
            return;

        if (n.val == val) {
            h=n;
            return;
        } else if (n.val > val) {
            fun(n.left, val);
        } else {

            fun(n.right, val);
        }

    }
}