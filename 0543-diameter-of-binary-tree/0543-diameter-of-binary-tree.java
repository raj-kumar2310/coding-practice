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
    private int dia=Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode root) {
        dia=Integer.MIN_VALUE;
        int d=fun(root);
        return dia;
    }

    private int fun(TreeNode n){
        if(n==null)return 0;

        int l=fun(n.left);
        int r=fun(n.right);

        dia=Math.max(dia,l+r);

        return Math.max(l,r)+1;
    }

}