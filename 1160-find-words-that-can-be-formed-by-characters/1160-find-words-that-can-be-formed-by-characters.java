class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] a=new int[26];int c=0;
        for(char ch:chars.toCharArray())a[ch-'a']++;
        for(String str:words){
            int[] b=new int[26];
            boolean t=true;
            for(char ch:str.toCharArray()){
                b[ch-'a']++;
                if(b[ch-'a']>a[ch-'a'])t=false;
            }if(t)c+=str.length();
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna