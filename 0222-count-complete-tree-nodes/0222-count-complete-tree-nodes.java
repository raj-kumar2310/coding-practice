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
    public int countNodes(TreeNode root) {

        return fun(root);
    }

    private int fun(TreeNode n){
        if(n==null)return 0;

        int l=lfun(n.left);
        int r=rfun(n.right);

        if(l==r){
            return ((2<<(l))-1);
        }

        return fun(n.left)+fun(n.right)+1;
    }

    private int rfun(TreeNode n){
        if(n==null)return 0;

       int c=0;

       while(n != null){
        c++;
        n=n.right;
       }

        return c;
    }
    private int lfun(TreeNode n){
        if(n==null)return 0;

       int c=0;

       while(n != null){
        c++;
        n=n.left;
       }

        return c;
    }
}