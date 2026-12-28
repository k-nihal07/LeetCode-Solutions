class Solution {
    public int minLights(int[] l) {
        int[] a=new int[l.length];
        for(int i=0;i<l.length;i++){
            if(l[i]>0){
               int left=Math.max(0,i-l[i]);
               int right=Math.min(l.length-1,i+l[i]);
               a[left]=Math.max(a[left],right-left+1);
            }
        }int ct=0;
         int k=0,i=0;
                while(i<l.length){
                    k=Math.max(k,a[i]);
                    if(k==0){
                        k=3;
                        ct++;
                    }k--;
                    i++;
                }
        
        return ct;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna