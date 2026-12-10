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
    public List<List<Integer>> pathSum(TreeNode n, int t) {
        List<List<Integer>>ans=new ArrayList<>();
        fun(n,t,ans,new ArrayList<Integer>());
        return ans;
    }

    private void fun(TreeNode n,int t,List<List<Integer>>ans,List<Integer>p){
        if(n==null)return;


        p.add(n.val);


        if(n.left==null && n.right==null && t-n.val ==0){
            ans.add(new ArrayList<>(p));
        }


        // System.out.println(p);
        fun(n.left,t-n.val,ans,p);
        fun(n.right,t-n.val,ans,p);
        p.removeLast();
    }
}