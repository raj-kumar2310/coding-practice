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
    private TreeNode ans=null;
    public final TreeNode getTargetCopy(final TreeNode o, final TreeNode c, final TreeNode t) {
       fun(o,c,t);
       return ans;
    }

    private void fun(TreeNode o,TreeNode c,TreeNode t){
        if(o == null || c==null)return;

        fun(o.left,c.left,t);
        if(o==t){
            ans=c;
            return;
        }
        fun(o.right,c.right,t);

    }
}