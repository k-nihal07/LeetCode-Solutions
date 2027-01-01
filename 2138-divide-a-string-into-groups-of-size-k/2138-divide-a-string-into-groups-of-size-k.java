class Solution {
    public String[] divideString(String s, int k, char fill) {
        String[] str=new String[(s.length()/k)+((s.length()%k==0)?0:1)];
        int i=0,j=0;
        while(i+k<s.length()){
            str[j++]=s.substring(i,i+k);
            i=i+k;
        }if(s.length()-i>0){
            str[j]=s.substring(i,s.length());
            int c=str[j].length();
            while(c++<k)str[j]+=fill;
        }return str;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna