class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int[][] a=new int[nums1.length][2];
        for(int i=0;i<nums1.length;i++){
            a[i][0]=nums1[i];
            a[i][1]=nums2[i];
        }Arrays.sort(a,(x,y)->Integer.compare(y[1],x[1]));
        Queue<Integer> q=new PriorityQueue<>();
        long s=0, ans=0;
        for(int[] p:a){
          q.offer(p[0]);
          s+=p[0];
          if(q.size()>k)s-=q.poll();
          if(q.size()==k)ans=Math.max(ans,s*p[1]);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna