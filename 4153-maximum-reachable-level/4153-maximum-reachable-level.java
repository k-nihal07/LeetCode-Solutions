class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<70 && t>=fastRate){
            t-=fastRate;
            x++;
        }while(x<100 && t>=slowRate){
            x++;
            t-=slowRate;
        }return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna