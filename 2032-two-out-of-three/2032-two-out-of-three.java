class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        List<Integer> k=new ArrayList<>();
        for(int i:nums1){
            if(!k.contains(i) && (search(nums2,i)||search(nums3,i)))k.add(i);
        }for(int i:nums2){
            if(!k.contains(i) && (search(nums1,i)||search(nums3,i)))k.add(i);
        }for(int i:nums3){
            if(!k.contains(i) && (search(nums2,i)||search(nums1,i)))k.add(i);
        }return k;
    }private boolean search(int[] a,int v){
        for(int i:a)if(i==v)return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna