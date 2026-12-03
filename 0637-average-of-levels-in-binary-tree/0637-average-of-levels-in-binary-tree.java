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
    public List<Double> averageOfLevels(TreeNode root) {
        
        return fun(root);
    }

    static List<Double> fun(TreeNode n){
        List<Double>ans=new ArrayList<>();

        if(n==null)return ans;

        Queue<TreeNode>q=new LinkedList<>();

        q.add(n);

        while(!q.isEmpty()){
            int s=q.size();
            double sum=0;

            for(int i=0;i<s;i++){
                TreeNode t=q.poll();
                sum+=t.val;

                if(t.left != null){
                    q.add(t.left);
                }
                if(t.right != null){
                    q.add(t.right);
                }
            }
            ans.add(sum/s);
        }

        return ans;

    }
}