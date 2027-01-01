class Solution {
    public long waysToBuyPensPencils(int total, int c1, int c2) {
        long c=0;
        for(int x=0;x<=total;x+=c1)c+=(total-x)/c2+1;
        return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna