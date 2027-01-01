class Solution {
    public int[] evenOddBit(int n) {
        String s=Integer.toBinaryString(n);int c=0,e=0,o=0;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)=='1' && c%2==0)e++;
            if(s.charAt(i)=='1' && c%2!=0)o++;
            c++;
        }return new int[]{e,o};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna