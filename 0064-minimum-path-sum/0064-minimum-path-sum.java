class Solution {
    public int minPathSum(int[][] g) {
        int[][] m=new int[g.length][g[0].length];
        for(int[] r:m)Arrays.fill(r,-1);
        return pass(0,0,g,m);
    }private int pass(int i,int j,int[][] g,int[][] m){
        if(i==g.length-1 && j==g[0].length-1){
           return g[i][j];
        }if(m[i][j]!=-1)return m[i][j];
        int d=(i+1<g.length)?pass(i+1,j,g,m):Integer.MAX_VALUE;
        int r=(j+1<g[0].length)?pass(i,j+1,g,m):Integer.MAX_VALUE;
        return m[i][j]=g[i][j]+Math.min(d,r);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna