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

        if(n.val==p.val || n.val==q.val)return n;

        TreeNode l=lowestCommonAncestor(n.left,p,q);
        TreeNode r=lowestCommonAncestor(n.right,p,q);

        if(l!=null&& r!=null)return n;

        return (l==null)?r:l;
    }
}