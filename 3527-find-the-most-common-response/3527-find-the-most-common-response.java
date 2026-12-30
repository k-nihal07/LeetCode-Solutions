class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String,Integer> k=new HashMap<>();
        int m=0;
        for(List<String> l:responses){
            Set<String> k1=new HashSet<>();
            for(String s:l)k1.add(s);
            for(String s:k1){
                k.put(s,k.getOrDefault(s,0)+1);
                m=Math.max(m,k.get(s));
            }
        }List<String> l2=new ArrayList<>();
        for(String str:k.keySet()){
            if(k.get(str)==m)l2.add(str);
        }Collections.sort(l2);
        return l2.get(0);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna