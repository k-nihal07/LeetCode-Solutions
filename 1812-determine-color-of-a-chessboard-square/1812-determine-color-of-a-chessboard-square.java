class Solution {
    public boolean squareIsWhite(String c) {
        int f1=c.charAt(0)-'a',f2=c.charAt(1)-'0';
       return ((f1+f2)%2==0);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna