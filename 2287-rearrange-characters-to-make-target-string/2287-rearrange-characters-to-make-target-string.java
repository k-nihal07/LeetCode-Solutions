class Solution {
    public int rearrangeCharacters(String s, String target) {
        int c=0;
        int[] a=new int[26];
        for(char ch:s.toCharArray())a[ch-'a']++;
        boolean t=true;
        while(t){
            for(char ch:target.toCharArray()){
                if(a[ch-'a']==0)t=false;
                a[ch-'a']--;
            }if(t)c++;
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna