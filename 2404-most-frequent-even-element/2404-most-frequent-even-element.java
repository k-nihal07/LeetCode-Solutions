class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer,Integer> k=new HashMap<>();
        for(int i:nums)k.put(i,k.getOrDefault(i,0)+1);
        int c=0,m=-1;
        for(int i:k.keySet()){
            if(i%2==0){
                if(k.get(i)==c)m=Math.min(i,m);
                if(k.get(i)>c){
                    c=k.get(i);
                    m=i;
                }
            }
        }return m;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna