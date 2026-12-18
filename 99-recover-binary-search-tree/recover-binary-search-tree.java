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
    TreeNode pre;
    TreeNode f;
    TreeNode s;
    public void recoverTree(TreeNode root) {
        pre=null;
        f=null;
        s=null;

        fun(root);
        // System.out.println(f.val);
        // System.out.println(s.val);

        int t=f.val;
        f.val=s.val;
        s.val=t;
        
    }
    private void fun(TreeNode n){
        if(n==null)return;
        fun(n.left);

        if(pre != null && pre.val > n.val){
            if(f==null)f=pre;
            s=n;
        }

        pre=n;

        fun(n.right);
    }
}