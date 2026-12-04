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
    TreeNode p;
    int min=Integer.MAX_VALUE;
    public int minDiffInBST(TreeNode root) {
        fun(root);
        return min;
    }
    private void fun(TreeNode n){
        if(n==null)return;

        fun(n.left);
        if(p!=null){
            min=Math.min(min,Math.abs(p.val-n.val));
        }

        p=n;

        fun(n.right);
    }
}