class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> k=new ArrayList<>();
        for(String str:words){
            String[] s=str.split("\\"+separator);
            for(String s1:s)if(!s1.isEmpty())k.add(s1);
        }return k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna