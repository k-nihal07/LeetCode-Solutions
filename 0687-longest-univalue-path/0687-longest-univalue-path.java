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
    int c=Integer.MIN_VALUE;
    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return c==Integer.MIN_VALUE?0:c;
    }private int dfs(TreeNode r){
        if(r==null)return 0;
        int l=dfs(r.left);
        int r1=dfs(r.right);
        int lp=(r.left!=null && r.val==r.left.val)?l+1:0;
        int rp=(r.right!=null && r.val==r.right.val)?r1+1:0;
        c=Math.max(c,lp+rp);
        return Math.max(lp,rp);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna