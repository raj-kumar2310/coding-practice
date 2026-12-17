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
    private class Pair {
        int num;
        TreeNode n;

        Pair(int num, TreeNode n) {
            this.num = num;
            this.n = n;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        if (root == null)
            return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, root));
        int ans = 0, f = 0, l = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            int n = q.peek().num;

            for (int i = 0; i < size; i++) {
                Pair p = q.poll();
                TreeNode node = p.n;
                int cnum =  p.num-n;

                if (i == 0)
                    f = cnum;
                if (i == size - 1)
                    l = cnum;

                if (node.left != null)
                    q.add(new Pair((cnum * 2) + 1, node.left));
                if (node.right != null)
                    q.add(new Pair((cnum * 2) + 2, node.right));
            }

            ans = Math.max(ans, l - f + 1);
        }

        return ans;
    }
}