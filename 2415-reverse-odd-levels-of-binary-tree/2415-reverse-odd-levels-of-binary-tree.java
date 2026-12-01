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
    public TreeNode reverseOddLevels(TreeNode root) {
        if(root==null)return root;
        fun(root.left,root.right,1);
        return root;
    }
    static void fun(TreeNode left,TreeNode right,int lev){
        if(left==null || right==null)return;

        if(lev%2==1){
            int t=left.val;
            left.val=right.val;
            right.val=t;
        }

        fun(left.left,right.right,lev+1);
        fun(left.right,right.left,lev+1);
    }
}