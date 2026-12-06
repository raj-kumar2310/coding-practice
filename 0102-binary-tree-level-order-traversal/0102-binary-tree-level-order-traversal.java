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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode>q=new LinkedList<>();
        List<List<Integer>>ans=new ArrayList<>();

        if(root==null)return ans;

        q.add(root);

        while(!q.isEmpty()){
             List<Integer>lev=new ArrayList<>();
            int n=q.size();

            for(int i=0;i<n;i++){
                TreeNode t=q.poll();

                lev.add(t.val);

                if(t.left != null)q.add(t.left);
                if(t.right != null)q.add(t.right);
            }

            ans.add(lev);
        }

        return ans;
    }
}