class Solution {
    public boolean isPathCrossing(String path) {
        Set<String> k=new HashSet<>();
        k.add("0,0");
        int x=0,y=0,i=0;
        for(char ch:path.toCharArray()){
            if(ch=='N'){
                y++;
            }else if(ch=='E'){
                x++;
            }else if(ch=='S'){
                y--;
            }else{
               x--;
            }if(k.contains(x+","+y))return true;
            else k.add(x+","+y);
        }return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna