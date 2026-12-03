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
    private Integer prev=null;
    private int min=Integer.MAX_VALUE;
    public int getMinimumDifference(TreeNode root) {
        prev=null;
        min=Integer.MAX_VALUE;
        fun(root);

        return min;
    }

     private void fun(TreeNode n){
        if(n==null)return;

        fun(n.left);

        if(prev!=null){
            int diff=Math.abs(prev - n.val);
            min=Math.min(min,diff);
        }

        prev=n.val;

        fun(n.right);
    }
}