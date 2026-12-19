class Solution {
    public int countIslands(int[][] g, int kt) {
        int[][] v=new int[g.length][g[0].length];
        for(int[] r:v)Arrays.fill(r,0);
        int c=0;
        for(int i=0;i<g.length;i++){
            for(int j=0;j<g[0].length;j++){
                if(v[i][j]==0 && g[i][j]!=0){
                    long c1=0;
                    v[i][j]=1;
                    c1+=g[i][j];
                    Queue<int[]> q=new ArrayDeque<>();
                    q.offer(new int[]{i,j});
                    while(!q.isEmpty()){
                        int f[]=q.poll();
                        int[] dr={-1,0,1,0};
                        int[] dc={0,1,0,-1};
                        for(int k=0;k<4;k++){
                            int nr=dr[k]+f[0],nc=dc[k]+f[1];
                            if(nr<0||nc<0||nr>=g.length||nc>=g[0].length||v[nr][nc]==1||g[nr][nc]==0)continue;
                            c1+=g[nr][nc];
                            v[nr][nc]=1;
                            q.offer(new int[]{nr,nc});
                        }
                    }c+=(c1%kt==0)?1:0;
                }
            }
        }
        return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna