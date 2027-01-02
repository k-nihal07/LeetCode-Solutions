class Solution {
    public boolean isValidSerialization(String preorder) {
        String s[]=preorder.split(",");
        int r=1;
        for(String s1:s){
          r--;
          if(r<0)return false;
          if(!s1.equals("#"))r+=2;
        }return r==0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna