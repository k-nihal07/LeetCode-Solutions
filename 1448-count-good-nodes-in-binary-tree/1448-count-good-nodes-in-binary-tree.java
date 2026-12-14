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
    public int goodNodes(TreeNode root) {
        return bfs(root,-10001,0);
    }private int bfs(TreeNode r,int m,int c){
        if(r==null)return 0;
        boolean t=(r.val>=m);
        int k=(t)?1:0;
        return bfs(r.left,(t)?r.val:m,(t)?c+1:c)+bfs(r.right,(t)?r.val:m,(t)?c+1:c)+k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna