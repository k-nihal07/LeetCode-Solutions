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
class CBTInserter {
TreeNode k;
    public CBTInserter(TreeNode root) {
        k=root;
    }
    
    public int insert(int val) {
        Queue<TreeNode> q=new ArrayDeque<>();
        q.offer(k);
        while(!q.isEmpty()){
            int l=q.size();
            for(int i=0;i<l;i++){
                TreeNode t=q.poll();
                if(t.left!=null){
                    q.offer(t.left);
                }else {
                    TreeNode t1=new TreeNode(val);
                    t.left=t1;
                    return t.val;
                }
                if(t.right!=null)q.offer(t.right);
                else{
                    TreeNode t1=new TreeNode(val);
                    t.right=t1;
                    return t.val;
                }
            }
        }return -1;
    }
    
    public TreeNode get_root() {
        return k;
    }
}

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter obj = new CBTInserter(root);
 * int param_1 = obj.insert(val);
 * TreeNode param_2 = obj.get_root();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna