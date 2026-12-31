class Solution {
    public int possibleStringCount(String word) {
        int c=0,j=0;
        char ch=word.charAt(j);
        for(int i=1;i<word.length();i++){
            if(ch==word.charAt(i))continue;
            else{
              c+=(i-j-1);
              j=i;
              ch=word.charAt(j);
            }
        }c+=(word.length()-j-1);
        return c+1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna