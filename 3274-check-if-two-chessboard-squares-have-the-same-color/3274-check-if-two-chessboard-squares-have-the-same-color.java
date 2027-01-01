class Solution {
    public boolean checkTwoChessboards(String c1, String c2) {
        int f1=c1.charAt(0)-'a',f2=c1.charAt(1)-'0',f3=c2.charAt(0)-'a',f4=c2.charAt(1)-'0';
        if((f1+f2)%2==(f3+f4)%2){
            return true;
        }return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna