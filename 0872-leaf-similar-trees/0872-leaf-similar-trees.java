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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> k1=new ArrayList<>();
        List<Integer> k2=new ArrayList<>();
        dfs(root1,k1);
        dfs(root2,k2);
        return (k1.equals(k2));
    }private void dfs(TreeNode r1,List<Integer> k){
        if(r1==null)return;
        if(r1.left==null && r1.right==null){k.add(r1.val);return;}
        dfs(r1.left,k);
        dfs(r1.right,k);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna