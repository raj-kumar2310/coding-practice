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
    private int min;
    private int ans=-1;
    public int findSecondMinimumValue(TreeNode root) {
        min=root.val;
        fun(root);
        return ans;
    }

    private void fun(TreeNode n){
        if(n==null)return;

        if(n.val > min){
            if(ans==-1 || ans > n.val){
                ans=n.val;
                return;
            }
        }

        fun(n.left);
        fun(n.right);
    }
}