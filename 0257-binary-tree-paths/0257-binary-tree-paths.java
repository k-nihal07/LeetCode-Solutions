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
        List<String> k=new ArrayList<>();
        dfs(root,k,""+root.val);
        return k;
    }private void dfs(TreeNode r,List<String> k,String s){
        if(r.left==null&&r.right==null){
            k.add(s);
        }if(r.left!=null){
            dfs(r.left,k,s+"->"+r.left.val);
        }if(r.right!=null){
            dfs(r.right,k,s+"->"+r.right.val);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna