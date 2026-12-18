class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int c1=0,c2=0;
        for(int i:nums1)if(search(nums2,i))c1++;
        for(int i:nums2)if(search(nums1,i))c2++;
        return new int[]{c1,c2};
    }private boolean search(int[] a,int v){
        for(int i:a)if(i==v)return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna