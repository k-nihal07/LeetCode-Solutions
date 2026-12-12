class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
          if(nums[i]<0){
            int t=nums[i];
            nums[i]=Math.abs(t);
          }
        }Arrays.sort(nums);
        int n=nums.length-1;
        return (long)nums[n]*nums[n-1]*(100000L);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna