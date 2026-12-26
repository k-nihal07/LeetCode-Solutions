class Solution {
    public String firstPalindrome(String[] words) {
        String s="";
        for(String s1:words)if(check(s1)){
            s=s1;break;
        }
        return s;
    }private boolean check(String str){
      StringBuilder s1=new StringBuilder();
      for(int i=str.length()-1;i>=0;i--){
        s1.append(str.charAt(i));
      }return str.equals(s1.toString());
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna