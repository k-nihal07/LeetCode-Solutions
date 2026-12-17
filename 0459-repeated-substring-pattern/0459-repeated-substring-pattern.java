class Solution {
    public boolean repeatedSubstringPattern(String s) {
        Set<String> set=new HashSet<>();
        for(int i=1;i<=s.length()/2;i++){
          if(s.length()%i==0){
            String str=s.substring(0,i);
            StringBuilder s1=new StringBuilder();
            int k=s.length()/i;
            while(k-->0)s1.append(str);
            if(s1.toString().equals(s))return true;
          }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna