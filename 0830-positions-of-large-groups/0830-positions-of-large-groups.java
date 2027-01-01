class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> k=new ArrayList<>();
        int f=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            f=i;
            while(i<s.length() && c==s.charAt(i))i++;
            int l=i-1;
            if(l-f+1>=3){
                List<Integer>k1=new ArrayList<>();
                k1.add(f);
                k1.add(l);
                k.add(k1);
            }
            i=l;
        }

    return k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna