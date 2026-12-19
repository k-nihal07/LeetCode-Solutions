class Solution {
    public String gcdOfStrings(String str1, String str2) {
        String s="";
            for(int j=0;j<str1.length() && j<str2.length();j++){
              String s1=str1.substring(0,j+1);
              int n1=str1.length()/s1.length(),n2=str2.length()/s1.length();
              StringBuilder st1=new StringBuilder();
              StringBuilder st2=new StringBuilder();
              while(n1--!=0)st1.append(s1);
              while(n2--!=0)st2.append(s1);
              if(st1.toString().equals(str1) && st2.toString().equals(str2))s=s1;
            }return s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna