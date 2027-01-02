class Solution {
    public String removeDigit(String n, char digit) {
        String m="";
        for(int i=0;i<n.length();i++){
            if(n.charAt(i)==digit){
                String c=n.substring(0,i)+n.substring(i+1);
                if(m.isEmpty()||c.compareTo(m)>0)m=c;
            }
        }return m;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna