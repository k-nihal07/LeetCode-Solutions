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
    public boolean isEvenOddTree(TreeNode root) {
        int c=0;
        Queue<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            int l=q.size();int p;
            if(c%2==0)p=0;
            else p=1000001;
            for(int i=0;i<l;i++){
              TreeNode t=q.poll();
              if((c%2==1 && (t.val>=p || t.val%2==1))||(c%2==0 && (t.val<=p || t.val%2==0)))return false;
              p=t.val;
              if(t.left!=null)q.offer(t.left);
              if(t.right!=null)q.offer(t.right);
            }c++;
        }return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna