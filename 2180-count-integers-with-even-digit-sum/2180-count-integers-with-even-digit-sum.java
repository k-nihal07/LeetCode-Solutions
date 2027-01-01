class Solution {
    public int countEven(int num) {
        int ct=0;
        for(int i=1;i<=num;i++){
            int k=i,c=0;
            while(k>0){
              c+=(k%10);
              k/=10;
            }if(c%2==0)ct++;
        }return ct;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna