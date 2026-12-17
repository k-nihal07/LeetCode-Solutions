class Solution {
    public boolean isMonotonic(int[] nums) {
        if(nums.length==1)return true;
        int a=0,b=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]!=nums[i]){
                if(nums[i-1]>nums[i] && a==1)return false;
                if(nums[i-1]>nums[i])b=1;
                if(nums[i-1]<nums[i] && b==1)return false;
                if(nums[i-1]<nums[i])a=1;
            }
        }return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna