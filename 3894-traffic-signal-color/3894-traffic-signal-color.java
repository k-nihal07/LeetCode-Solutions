class Solution {
    public String trafficSignal(int t) {
        if(t==0)return "Green";
        else if(t==30)return "Orange";
        else if(t>30 && t<=90)return "Red";
        return "Invalid";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna