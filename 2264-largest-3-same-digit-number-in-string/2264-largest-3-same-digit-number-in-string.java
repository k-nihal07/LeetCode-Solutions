class Solution {
    public String largestGoodInteger(String num) {
        String c="",r="";
        for(int i=2;i<num.length();i++){
            char c1=num.charAt(i),c2=num.charAt(i-1),c3=num.charAt(i-2);
            if(c1==c2 && c2==c3 && c1==c3 ){
              int p=c1-'0';
              r=(""+c1+c2+c3);
              if(c.compareTo(r)<0)c=r;
            }r="";
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna