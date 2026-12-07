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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
        
        if(root==null)return ans;

        Deque<TreeNode>q=new LinkedList<>();

        q.add(root);
        boolean f=true;

        while(!q.isEmpty()){
            int n=q.size();
            List<Integer>level=new ArrayList<>();
            if(f){
                for(int i=0;i<n;i++){
                    TreeNode t=q.pollFirst();
                    level.add(t.val);

                    if(t.left != null)q.addLast(t.left);
                    if(t.right != null)q.addLast(t.right);
                }

                ans.add(level);
            }else{
                for(int i=0;i<n;i++){
                    TreeNode t=q.pollLast();
                    level.add(t.val);

                    if(t.right != null)q.addFirst(t.right);
                    if(t.left != null)q.addFirst(t.left);
                }

                ans.add(level);
            }

            f=!f;
        }


        return ans;
    }
    
}