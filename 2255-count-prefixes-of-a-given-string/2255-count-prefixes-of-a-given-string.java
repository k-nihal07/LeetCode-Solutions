class Solution {
    public int countPrefixes(String[] words, String st) {
        int c=0;
        for(String s:words){
           if(st.substring(0,Math.min(st.length(),s.length())).equals(s))c++;
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna