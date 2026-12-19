class Solution {
    public int numIslands(char[][] g) {
     int c=0;
        int[][] v=new int[g.length][g[0].length];
        for(int[] r:v)Arrays.fill(r,0);
        for(int i=0;i<v.length;i++){
            for(int j=0;j<v[0].length;j++){
            if(v[i][j]==0 && g[i][j]=='1'){
                c++;
            Queue<int[]> q=new ArrayDeque<>();
            v[i][j]=1;
            q.offer(new int[]{i,j});
            while(!q.isEmpty()){
                int[] f=q.poll();
                int[] dr={-1,0,1,0};
                int[] dc={0,1,0,-1};
                for(int k=0;k<4;k++){
                    int nr=dr[k]+f[0],nc=dc[k]+f[1];
                    if(nr<0||nc<0||nr>=g.length||nc>=g[0].length||g[nr][nc]=='0'||v[nr][nc]==1)
                        continue;
                    v[nr][nc]=1;
                    q.offer(new int[]{nr,nc});
                }
                }
            }
        } 
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna