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
    // static int sum=0;
    public int sumOfLeftLeaves(TreeNode root) {
        int sum=fun(root);
        return sum;
    }

    static int fun(TreeNode n){
        if(n== null)return 0;

        int sum=0;

        if(n.left != null && n.left.left==null && n.left.right==null){
            sum+=n.left.val;
        }

        sum+=fun(n.left);
        sum+=fun(n.right);

        return sum;
    }
}