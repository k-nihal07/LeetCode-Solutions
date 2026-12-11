class Solution {
    public int findMaxFish(int[][] g) {
        int[][] a=new int[g.length][g[0].length];
        for(int[] r:a)Arrays.fill(r,0);
        int m=0;
        for(int i=0;i<g.length;i++){
            for(int j=0;j<g[0].length;j++){
                if(a[i][j]!=1 && g[i][j]>0){
                    m=Math.max(m,bfs(a,g,i,j));
                }
            }
        }return m;
    }private int bfs(int[][] a,int[][] g,int r,int c){
        a[r][c]=1;int s=0;
        Queue<int[]> q=new ArrayDeque<>();
        q.offer(new int[]{r,c});
        while(!q.isEmpty()){
            int[] f=q.poll();
            s+=g[f[0]][f[1]];
          int[] dr={-1,0,1,0};
          int[] dc={0,1,0,-1};
          for(int k=0;k<4;k++){
            int nr=f[0]+dr[k],nc=f[1]+dc[k];
            if(nr<0||nc<0||nr>=g.length||nc>=g[0].length||g[nr][nc]==0||a[nr][nc]==1)continue;
            a[nr][nc]=1;
            q.offer(new int[]{nr,nc});
          }
        }return s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna