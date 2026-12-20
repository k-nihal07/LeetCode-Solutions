class Solution {
    public long subArrayRanges(int[] nums) {
        	long s=0;
		for(int i=0;i<nums.length;i++){
		    int min=nums[i],max=nums[i];
		    for(int j=i+1;j<nums.length;j++){
		        if(nums[j]>max)max=nums[j];
		        if(nums[j]<min)min=nums[j];
		        s+=max-min;
		    }
		}return s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna