class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> k=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int d=Math.abs(nums[i])-1;
            if(nums[d]<0){
                k.add(d+1);
            }else{
                nums[d]=-nums[d];
            }
        }
        return k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna