class Solution {
    public double[] internalAngles(int[] s) {
        Arrays.sort(s);
        if(s[0]<=0||s[1]<=0||s[2]<=0||s[0]+s[1]<=s[2]||s[1]+s[2]<=s[0]||s[0]+s[2]<=s[1])return new double[]{};
        double cos1=(s[1]*s[1]+s[2]*s[2]-s[0]*s[0])/(2.0*s[1]*s[2]);
        double cos2=(s[0]*s[0]+s[2]*s[2]-s[1]*s[1])/(2.0*s[0]*s[2]);
        double cos3=(s[1]*s[1]+s[0]*s[0]-s[2]*s[2])/(2.0*s[1]*s[0]);
        double[] a={Math.toDegrees(Math.acos(cos1)),Math.toDegrees(Math.acos(cos2)),Math.toDegrees(Math.acos(cos3))};
        Arrays.sort(a);
        return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna