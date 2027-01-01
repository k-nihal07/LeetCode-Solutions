class Solution {
    public boolean isAcronym(List<String> words, String s1) {
        StringBuilder str=new StringBuilder();
        for(String s:words){
            str.append(s.charAt(0));
        }return (str.toString()).equals(s1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna