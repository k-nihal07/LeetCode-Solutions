class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder str=new StringBuilder();
        str.append(s.substring(0,spaces[0]));
        for(int i=1;i<spaces.length;i++){
            str.append(" ").append(s.substring(spaces[i-1],spaces[i]));
        }str.append(" ").append(s.substring(spaces[spaces.length-1]));
        return str.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna