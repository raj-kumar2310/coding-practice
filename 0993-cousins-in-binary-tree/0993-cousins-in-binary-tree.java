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
    public boolean isCousins(TreeNode root, int x, int y) {
        // System.out.println(depth(root,x,0));
        // System.out.println(depth(root,y,0));

        // System.out.println(family(root, x, y));

        return (depth(root,x,0)==depth(root,y,0) && !(family(root,x,y)));
    }

    private boolean family(TreeNode n, int a, int b) {
        if (n == null){
            return false;
        }

        boolean fam= ((n.left != null && n.right!=null)&&((n.left.val == a && n.right.val == b) || (n.left.val == b && n.right.val == a)));

        return (family(n.left, a, b))||(family(n.right, a, b) || fam);

    }

    private int depth(TreeNode n, int a,int l) {
        if (n == null)
            return -1;

        if (n.val == a)
            return l;

        int lev = depth(n.left, a,l+1);

        if(lev!=-1)return lev;

        return depth(n.right, a,l+1);

    }
}