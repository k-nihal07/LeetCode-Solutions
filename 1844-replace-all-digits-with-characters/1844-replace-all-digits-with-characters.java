class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i)) && i>0){
              char ch=s.charAt(i-1);
              ch=(char)((ch-'a'+(s.charAt(i)-'0')%26)+'a');
              str.append(ch);
            }else str.append(s.charAt(i));
        }return str.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna