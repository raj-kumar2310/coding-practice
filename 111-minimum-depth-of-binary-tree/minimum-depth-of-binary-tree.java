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
    public int minDepth(TreeNode root) {
        return depth(root);
    }

    static int depth(TreeNode n){
        if(n==null)return 0;

        int l=depth(n.left);
        int r=depth(n.right);

        if(n.left==null || n.right==null)return Math.max(l,r)+1;

        return Math.min(l,r)+1;
    }
}