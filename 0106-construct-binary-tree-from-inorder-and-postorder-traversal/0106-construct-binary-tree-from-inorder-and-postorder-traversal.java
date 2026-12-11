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
    public TreeNode buildTree(int[] in, int[] po) {
        if(in.length==0)return null;

        int r=po[po.length-1],index=-1;
        for(int i=0;i<in.length;i++){
            if(in[i]==r){
                index=i;
                break;
            }
        }

        TreeNode n=new TreeNode(r);

        n.left=buildTree(Arrays.copyOfRange(in,0,index),Arrays.copyOfRange(po,0,index));
        n.right=buildTree(Arrays.copyOfRange(in,index+1,in.length),Arrays.copyOfRange(po,index,po.length-1));

        return n;
    }
}