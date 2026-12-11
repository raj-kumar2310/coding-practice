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
    public TreeNode buildTree(int[] pre, int[] in) {
        if(pre.length==0)return null;

        int r=pre[0],index=-1;

        for(int i=0;i<in.length;i++){
            if(r==in[i]){
                index=i;
                break;
            }
        }

        TreeNode n=new TreeNode(r);
        n.left=buildTree(Arrays.copyOfRange(pre,1,index+1),Arrays.copyOfRange(in,0,index));
        n.right=buildTree(Arrays.copyOfRange(pre,index+1,pre.length),Arrays.copyOfRange(in,index+1,in.length));

        return n;

    }
}