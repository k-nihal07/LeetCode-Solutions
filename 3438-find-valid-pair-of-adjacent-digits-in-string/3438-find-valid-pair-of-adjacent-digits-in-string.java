class Solution {
    public String findValidPair(String s) {
        int[] a=new int[10];
        for(char c:s.toCharArray())a[c-'0']++;
        String str="";
        for(int i=1;i<s.length();i++){
            char ch1=s.charAt(i-1),ch2=s.charAt(i);
            if(ch1!=ch2 && a[ch1-'0']==ch1-'0' && ch2-'0'==a[ch2-'0'])return s.substring(i-1,i+1);
        }
        return str;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna