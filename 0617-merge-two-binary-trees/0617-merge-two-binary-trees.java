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
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if(root1==null && root2==null)return root1;
        TreeNode t=new TreeNode();
        TreeNode t1=t;
        dfs(t1,root1,root2);
        return t;
    }private void dfs(TreeNode t,TreeNode root1,TreeNode root2){
        if(root1==null &&root2==null) return;
        t.val = (root1 == null ? 0 : root1.val) + (root2 == null ? 0 : root2.val);

        TreeNode l1 = (root1 != null) ? root1.left : null;
        TreeNode l2 = (root2 != null) ? root2.left : null;
        if (l1 != null || l2 != null) {
            t.left = new TreeNode();
            dfs(t.left, l1, l2);
        }

        TreeNode r1 = (root1 != null) ? root1.right : null;
        TreeNode r2 = (root2 != null) ? root2.right : null;
        if (r1 != null || r2 != null) {
            t.right = new TreeNode();
            dfs(t.right, r1, r2);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna