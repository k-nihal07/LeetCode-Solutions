class Solution {
    public int secondHighest(String s) {
        int r=-1,r1=-1;
        for(char c:s.toCharArray()){
            if(c>='0'&& c<='9'){
                int k=c-'0';
                if(k>r){
                    r1=r;
                    r=k;
                }else if(r>k && r1<k)r1=k;
            }
        }return r1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna