class Solution {
    public int nearestExit(char[][] m, int[] e) {
        int[][] v=new int[m.length][m[0].length];
        Queue<int[]> q=new ArrayDeque<>();
        q.offer(e);
        v[e[0]][e[1]]=1;
        int ct=0;
        while(!q.isEmpty()){
            int l=q.size();ct++;
            for(int i=0;i<l;i++){
            int[] f=q.poll();
            int dr[]={-1,0,1,0};
            int dc[]={0,1,0,-1};
            for(int k=0;k<4;k++){
                int nr=dr[k]+f[0],nc=dc[k]+f[1];
                if(nr<0||nc<0||nr>=m.length||nc>=m[0].length){
                    if(f[0]!=e[0] || f[1]!=e[1])return ct-1;
                    continue;
                }if(m[nr][nc]=='+'|| v[nr][nc]==1)continue;
                v[nr][nc]=1;
                q.offer(new int[]{nr,nc});
            }
            }
        }return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna