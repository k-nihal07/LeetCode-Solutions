class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer,Integer> k=new HashMap<>();
        for(int i:nums)k.put(i,k.getOrDefault(i,0)+1);
        int m=0;
        for(int i:k.keySet()){
            if(k.get(i)>m){
                m=k.get(i);
            }
        }List<Integer> k1=new ArrayList<>();
        for(int i:k.keySet())if(k.get(i)==m)k1.add(i);
        int c=Integer.MAX_VALUE;
        for(int i:k1)c=Math.min(c,check(i,nums));
        return c;
    }private int check(int a,int[] nums){
        int f=-1,l=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==a){
                if(f==-1)f=i;
                l=i;
            }
        }return l-f+1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna