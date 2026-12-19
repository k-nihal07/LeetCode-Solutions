class Solution {
    public boolean isPrefixString(String s, String[] w) {
        int i=0;
        for(String str:w){
          int c=i+str.length();
          if(c>s.length()||!s.substring(i,c).equals(str))return false;
          else i+=str.length();
          if(i==s.length())return true;
        }if(i==s.length())return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna