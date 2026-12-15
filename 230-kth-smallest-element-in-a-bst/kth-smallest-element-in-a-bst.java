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
    private int c=0,ans=-1;
    public int kthSmallest(TreeNode root, int k) {
        fun(root,k);
        return ans;
    }

    private void fun(TreeNode n,int k){
        if(n==null || c>=k)return;

        fun(n.left,k);
        c++;
        if(c==k)ans=n.val;
        fun(n.right,k);
    }
}