class Solution {
    public int[][] colorGrid(int n, int m, int[][] s) {
        int[][] v=new int[n][m];
        Arrays.sort(s, (row1, row2) -> Integer.valueOf(row2[2]).compareTo(row1[2]));
        Queue<int[]> q=new ArrayDeque<>();
        for(int[] r:s){
            v[r[0]][r[1]]=r[2];
            q.offer(r);
        }
        while(!q.isEmpty()){
            int[] r=q.poll();
            int i=r[0],j=r[1],val=r[2];
            int[] dr={-1,0,1,0};
            int[] dc={0,1,0,-1};
            for(int k=0;k<4;k++){
              int nr=i+dr[k],nc=j+dc[k];
              if(nr<0||nc<0||nr>=v.length||nc>=v[0].length||v[nr][nc]!=0)continue;
              v[nr][nc]=val;
              q.offer(new int[]{nr,nc,val});
            }
        }return v;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna