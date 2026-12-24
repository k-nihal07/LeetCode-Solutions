class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] a=new int[nums.length];int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                a[j++]=nums[i];
                nums[i]=-1;
            }
        }for(int i:nums){
            if(i!=-1){
                a[j++]=i;
            }
        }return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna