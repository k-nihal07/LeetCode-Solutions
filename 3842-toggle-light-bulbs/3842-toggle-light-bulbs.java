class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        List<Integer> k=new ArrayList<>();
        for(int i:b){
            if(k.contains(i)){
              k.remove(k.indexOf(i));
            }else k.add(i);
        }
        Collections.sort(k);
        return k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna