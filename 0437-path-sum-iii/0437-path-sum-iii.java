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
    int c=0;
    public int pathSum(TreeNode root, int t) {
        dfs(root,new ArrayList<>(),t);
        return c;
    }private void dfs(TreeNode r,List<Integer> k,int t){
      if(r==null){
        return ;
      }k.add(r.val);
      check(k,t);
        dfs(r.left,k,t);
        dfs(r.right,k,t);
        k.remove(k.size()-1);
    }private void check(List<Integer> k,int t){
        long s=0;
        for(int i=k.size()-1;i>=0;i--){
           s+=k.get(i);
              if(s==t)c++;
            }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna