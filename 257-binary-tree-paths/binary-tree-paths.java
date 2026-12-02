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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        fun(root, ans, sb);
        return ans;
    }

    static void fun(TreeNode n, List<String> ans, StringBuilder sb) {
        if (n == null) {
            return;
        }

        int len = sb.length();
        sb.append(n.val);

        if (n.left == null && n.right == null) {
            ans.add(sb.toString());

            // System.out.println(ans);
            
            } else {
            sb.append("->");
            fun(n.left, ans, sb);
            fun(n.right, ans, sb);
        }
        sb.setLength(len);
    }
}