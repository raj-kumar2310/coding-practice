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
    private int sum = 0;

    public int sumRootToLeaf(TreeNode root) {
        sum=0;
        StringBuilder sb = new StringBuilder();
        fun(root, sb);

        return sum;
    }

    private void fun(TreeNode n, StringBuilder sb) {
        if (n == null) {
            return;
        }
        sb.append(n.val);
        if (n.left == null && n.right == null) {
            sum+=Integer.parseInt(sb.toString(), 2);
        } else {
            fun(n.left, sb);
            fun(n.right, sb);

        }

        sb.deleteCharAt(sb.length() - 1);
    }
}