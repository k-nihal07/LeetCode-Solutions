class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int[] p=new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
           p[i+1]=p[i]+arr[i];
        }int j=1,sum=0;
        while(j<=arr.length){
            for(int i=0;i<=arr.length-j;i++){
             sum+=p[i+j]-p[i];
            }j+=2;
        }return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna