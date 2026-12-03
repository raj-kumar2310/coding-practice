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

    private int tilt=0;
    public int findTilt(TreeNode root) {
        fun(root);
        return tilt;
    }

    private int fun(TreeNode n){
        if(n==null)return 0;

        int l=fun(n.left);
        int r=fun(n.right);

        tilt+=Math.abs(r-l);

        return l+r+n.val;
    }
}