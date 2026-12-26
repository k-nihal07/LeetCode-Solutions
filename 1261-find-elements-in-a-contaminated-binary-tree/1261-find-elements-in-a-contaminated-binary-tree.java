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
class FindElements {
TreeNode t;
    public FindElements(TreeNode root) {
        t=new TreeNode(0);
        Queue<TreeNode> q=new ArrayDeque<>();
        Queue<TreeNode> q1=new ArrayDeque<>();
        q.offer(root);q1.offer(t);
        while(!q.isEmpty()){
            int l=q.size();
            for(int i=0;i<l;i++){
                TreeNode t1=q.poll(),t2=q1.poll();
                if(t1.left!=null){
                    t2.left=new TreeNode(t2.val*2+1);
                    q.offer(t1.left);
                    q1.offer(t2.left);
                }if(t1.right!=null){
                    t2.right=new TreeNode(t2.val*2+2);
                    q.offer(t1.right);
                    q1.offer(t2.right);
                }
            }
        }
        
    }
    
    public boolean find(int target) {
        if(t==null)return false;
        Queue<TreeNode> q=new ArrayDeque<>();
        q.offer(t);
        while(!q.isEmpty()){
            int l=q.size();
            for(int i=0;i<l;i++){
                TreeNode t1=q.poll();
                if(t1.val==target)return true;
                if(t1.left!=null)q.offer(t1.left);
                if(t1.right!=null)q.offer(t1.right);
            }
        }return false;
    }
}

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements obj = new FindElements(root);
 * boolean param_1 = obj.find(target);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna