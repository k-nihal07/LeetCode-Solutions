class Solution {
    public boolean canAliceWin(int[] nums) {
        int f=0,f1=0;
        for(int i:nums){
            if(i<10)f+=i;
            else f1+=i;
        }return !(f==f1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna