class Solution {
    public int[] findMissingAndRepeatedValues(int[][] g) {
        Set<Integer> k=new HashSet<>();int s=0,u=0;
        for(int i=0;i<g.length;i++){
            for(int j=0;j<g[0].length;j++){
                if(!k.contains(g[i][j])){
                    k.add(g[i][j]);
                    s+=g[i][j];
                }else u=g[i][j];
            }
        }int n=g.length*g.length;
        return new int[]{u,((n*(n+1))/2)-s};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna