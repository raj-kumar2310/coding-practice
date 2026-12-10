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
    private int sum=0;
    public int rangeSumBST(TreeNode root, int low, int high) {
        sum=0;
        fun(root,low,high);

        return sum;
    }
    private void fun(TreeNode n,int l,int h){
        if(n==null)return;

        if(n.val >=l && n.val <=h){
            sum+=n.val;
        }

        fun(n.left,l,h);
        fun(n.right,l,h);
    }
}