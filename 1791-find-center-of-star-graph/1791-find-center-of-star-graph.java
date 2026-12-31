class Solution {
    public int findCenter(int[][] e) {
        if(e[0][0]==e[1][0]||e[1][1]==e[0][0])return e[0][0];
        else if(e[0][1]==e[1][0]||e[1][1]==e[0][1])return e[0][1];
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna