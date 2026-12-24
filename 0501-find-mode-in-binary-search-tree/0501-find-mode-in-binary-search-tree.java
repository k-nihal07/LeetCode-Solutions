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
    public int[] findMode(TreeNode root) {
        Map<Integer,Integer> k=new HashMap<>();
        dfs(root,k);
        Map<Integer,List<Integer>> k1=new HashMap<>();
        int c=0;
        for(int i:k.keySet()){
            if(c<k.get(i))c=k.get(i);
            if(!k1.containsKey(k.get(i)))k1.put(k.get(i),new ArrayList<>());
            k1.get(k.get(i)).add(i);
        }int[] a=new int[k1.get(c).size()];
        for(int i=0;i<k1.get(c).size();i++)a[i]=k1.get(c).get(i);
      return a;
    }private void dfs(TreeNode r,Map<Integer,Integer> k){
        if(r==null)return;
            k.put(r.val,k.getOrDefault(r.val,0)+1);
            dfs(r.left,k);
            dfs(r.right,k);
        }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna