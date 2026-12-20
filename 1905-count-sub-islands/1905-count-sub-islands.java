class Solution {
    public int countSubIslands(int[][] g1, int[][] g2) {
        int[][] v=new int[g1.length][g1[0].length];
        int c=0;
        for(int i=0;i<g1.length;i++){
            for(int j=0;j<g1[0].length;j++){
                if(v[i][j]==0 && g2[i][j]==1){
                  Queue<int[]> q=new ArrayDeque<>();
                  q.offer(new int[]{i,j});
                  boolean t=(g1[i][j]==0);
                  while(!q.isEmpty()){
                    int[] f=q.poll();
                    int[] dr={-1,0,1,0};
                    int[] dc={0,1,0,-1};
                    for(int k=0;k<4;k++){
                        int nr=dr[k]+f[0],nc=dc[k]+f[1];
                        if(nr<0||nc<0||nr>=g1.length||nc>=g1[0].length||v[nr][nc]==1||g2[nr][nc]==0)continue;
                        if(g1[nr][nc]==0){
                            t=true;
                        }v[nr][nc]=1;
                        q.offer(new int[]{nr,nc});
                    }
                  }if(!t)c++;
                }
            }
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna