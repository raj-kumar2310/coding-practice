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
    private int index;
    public TreeNode bstFromPreorder(int[] pre) {
        index=0;
        return fun(pre,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    private TreeNode fun(int[] pre,long min,long max){
        if(index >= pre.length)return null;

        int val=pre[index];
        if(val >= max || val <=min)return null;

        TreeNode n=new TreeNode(val);
        index++;

        n.left=fun(pre,min,n.val);
        n.right=fun(pre,n.val,max);

        return n;
    }
}