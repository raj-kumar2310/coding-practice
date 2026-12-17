/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode n, TreeNode p, TreeNode q) {
        if(n==null)return null;

       while(n != null){
        if(n.val >p.val && n.val > q.val){
            n=n.left;
        }else if(n.val <p.val && n.val < q.val){
            n=n.right;
        }else{
            return n;
        }

       }

       return null;
    }
}