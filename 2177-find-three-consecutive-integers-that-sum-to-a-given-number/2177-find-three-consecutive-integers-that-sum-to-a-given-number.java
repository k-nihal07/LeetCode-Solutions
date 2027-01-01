class Solution {
    public long[] sumOfThree(long num) {
        long k=num/3;
        long f1=k-1,f2=k,f3=k+1;
        if(f1+f2+f3==num)return new long[]{f1,f2,f3};
        return new long[]{};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna