class Solution {
    public int minimumOperations(String num) {
        boolean t10=false,t15=false;
        for(int i=num.length()-1;i>=0;i--){
            if(num.charAt(i)=='0'){
                if(t10)return num.length()-i-2;
                t10=true;
            }else if(num.charAt(i)=='5'){
                if(t10)return num.length()-i-2;
                t15=true;
            }else if((num.charAt(i)=='2' || num.charAt(i)=='7') && t15)return num.length()-i-2;
            
        }if(t10)return num.length()-1;
        return num.length();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna