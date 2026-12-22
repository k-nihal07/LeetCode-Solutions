class Solution {
    public int minDeletion(String s, int k) {
        int[] a=new int[26];int c=0,rm=0;
        Arrays.fill(a,0);
        for(char ch:s.toCharArray()){
            if(a[ch-'a']==0)c++;
            a[ch-'a']++;
        }
        while(c>k){
        int m=Integer.MAX_VALUE,mi=27;
           for(int i=0;i<26;i++)
           if(a[i]>0 && m>a[i]){
            m=a[i];
            mi=i;
           }rm+=a[mi];
           a[mi]=0;
           c--;
        }return rm;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna