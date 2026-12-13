class Solution {
    public int candy(int[] r) {
        if(r.length==1)return 1;
        int[] c=new int[r.length];
        Arrays.fill(c,1);
       for(int i=1;i<r.length;i++){
        if(r[i]>r[i-1]){
            c[i]=c[i-1]+1;
        }
       }for(int i=r.length-2;i>=0;i--){
        if(r[i]>r[i+1]){
            c[i]=Math.max(c[i],c[i+1]+1);
        }
       }
        int ct=0;
        for(int i:c)ct+=i;
        return ct;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna