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
    private int m=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        fun(root);
        return m;
    }

    private int fun(TreeNode n){
        if(n==null)return 0;

        int l=fun(n.left);
        int r=fun(n.right);

        if(l<0)l=0;
        if(r<0)r=0;
        
        m=Math.max(m,l+r+n.val);

        return Math.max(l,r)+n.val;
    }
}