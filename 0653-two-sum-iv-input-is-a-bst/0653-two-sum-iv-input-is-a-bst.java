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
    public boolean findTarget(TreeNode root, int k) {
        return fun(root,k,new HashSet<Integer>());
    }

    private boolean fun(TreeNode n,int k,HashSet<Integer>s){
        if(n==null)return false;

        if(s.contains(k-n.val))return true;

        s.add(n.val);

        return fun(n.left,k,s)||fun(n.right,k,s);
    }
}