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
    private int ans=0;
    public int sumNumbers(TreeNode root) {
        ans=0;
        fun(root,0);
        return ans;
    }

    private void fun(TreeNode n,int sum){
        if(n==null)return;
        sum=sum*10+n.val;

        if(leaf(n)){
            ans+=sum;
        }
        fun(n.left,sum);
        fun(n.right,sum);

        sum=sum%10;
        

    }

    private boolean leaf(TreeNode n){
        return (n.left==null)&&(n.right==null);
    }
}