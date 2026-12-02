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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer>l=new ArrayList<>();
        fun(root,l);
        return l;
    }
    static void fun(TreeNode n,List<Integer>l){
        if(n==null)return;
        l.add(n.val);
        fun(n.left,l);
        // System.out.println(n.val);
        fun(n.right,l);

    }
}