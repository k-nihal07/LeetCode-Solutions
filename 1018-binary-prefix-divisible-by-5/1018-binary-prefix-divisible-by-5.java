class Solution {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> k=new ArrayList<>();
        int r=0;
        for(int i:nums){
            r=(r*2+i)%5;
            k.add(r==0);
        }return k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna