class Solution {
    public String largestNumber(int[] nums) {
        String[] ar=new String[nums.length];
        for(int i=0;i<nums.length;i++){
            ar[i]=String.valueOf(nums[i]);
        }Arrays.sort(ar,(a,b)->(b+a).compareTo(a+b));
        if(ar[0].equals("0"))return "0";
        StringBuilder str=new StringBuilder();
        for(String s1:ar){
            str.append(s1);
        }return str.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna