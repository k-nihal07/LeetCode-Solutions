class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int p=(nums.length%2==0)?0:1;
        int[] e=new int[nums.length/2+p];
        int[] o=new int[nums.length/2];
        int j=0,k=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0)e[j++]=nums[i];
            else o[k++]=nums[i];
        }j=0;k=o.length-1;
        Arrays.sort(o);
        Arrays.sort(e);
        for(int i=0;i<nums.length;i++){
            if(i%2==0)nums[i]=e[j++];
            else nums[i]=o[k--];
        }return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna