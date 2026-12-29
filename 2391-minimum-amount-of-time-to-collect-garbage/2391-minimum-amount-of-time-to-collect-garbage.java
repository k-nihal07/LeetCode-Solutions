class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int s=0,lg=-1,lp=-1,lm=-1,sg=0,sp=0,sm=0,t=0;
        for(int i=0;i<garbage.length;i++){
            String str=garbage[i];
            s+=str.length();
            if(i>0)t+=travel[i-1];
            for(char ch:str.toCharArray()){
                if(ch=='M' && lm!=i){
                    lm=i;
                    sm=t;
                }else if(ch=='G' && lg!=i){
                    lg=i;
                    sg=t;
                }else if(ch=='P' && lp!=i){
                    lp=i;
                    sp=t;
                }
            }
        }
        return s+sg+sp+sm;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna