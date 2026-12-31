class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> k=new ArrayList<>();
        Map<Integer,Integer> k1=new HashMap<>();
        for(int i:nums){
            k1.put(i,k1.getOrDefault(i,0)+1);
            if(k1.get(i)==2)k.add(i);
        }return k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna