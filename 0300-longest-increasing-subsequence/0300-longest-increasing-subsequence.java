class Solution {
    public int lengthOfLIS(int[] nums) {
    if(nums.length==1)return 1;
      List<Integer> k=new ArrayList<>();
      k.add(nums[0]);
      for(int i=1;i<nums.length;i++){
        if(k.get(k.size()-1)>=nums[i]){
            int l=0,r=k.size()-1;
            while(l<r){
                int m=l+(r-l)/2;
                if(k.get(m)<nums[i])l=m+1;
                else r=m;
            }k.set(l,nums[i]);
        }else k.add(nums[i]);
      }return k.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna