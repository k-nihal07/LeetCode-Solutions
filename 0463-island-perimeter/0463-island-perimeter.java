class Solution {
    public int islandPerimeter(int[][] g) {
        int c=0;
        int[][] v=new int[g.length][g[0].length];
        for(int[] r:v)Arrays.fill(r,0);
        int[] r=check(v,g);
        Queue<int[]> q=new ArrayDeque<>();
        while(r[0]!=-1 && r[1]!=-1){
            v[r[0]][r[1]]=1;
            q.offer(r);
            while(!q.isEmpty()){
                int[] f=q.poll();
                int[] dr={-1,0,1,0};
                int[] dc={0,1,0,-1};
                for(int i=0;i<4;i++){
                    int nr=dr[i]+f[0],nc=dc[i]+f[1];
                    if(nr<0||nc<0||nr>=g.length||nc>=g[0].length||g[nr][nc]==0){
                        c++;
                        continue;
                    }if(v[nr][nc]==1)continue;
                    v[nr][nc]=1;
                    q.offer(new int[]{nr,nc});
                }
            }
            r=check(v,g);
        }return c;
    }private int[] check(int[][] v,int[][] g){
        for(int i=0;i<v.length;i++){
            for(int j=0;j<v[0].length;j++){
                if(v[i][j]==0 && g[i][j]==1)return new int[]{i,j};
            }
        }return new int[]{-1,-1};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna