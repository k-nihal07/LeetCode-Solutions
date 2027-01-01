class Solution {
    public int prefixCount(String[] words, String pref) {
        int c=0;
        for(String str:words){
            if(str.startsWith(pref))c++;
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna