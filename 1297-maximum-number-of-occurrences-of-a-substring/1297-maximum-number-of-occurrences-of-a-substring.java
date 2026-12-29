class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        Map<Character,Integer> k=new HashMap<>();
        Map<String,Integer> k1=new HashMap<>();
        int l=0,c=0;
        for(int r=0;r<s.length();r++){
            k.put(s.charAt(r),k.getOrDefault(s.charAt(r),0)+1);
            while(r-l+1>minSize){
                char ch=s.charAt(l++);
                k.put(ch,k.getOrDefault(ch,0)-1);
                if(k.get(ch)==0)k.remove(ch);
            }if(r-l+1==minSize&& k.size()<=maxLetters){
                String str=s.substring(l,r+1);
               k1.put(str,k1.getOrDefault(str,0)+1);
               c=Math.max(k1.get(str),c);
            }
        }return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna