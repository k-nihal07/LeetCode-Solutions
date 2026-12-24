class Solution {
    public String simplifyPath(String p) {
        String[] s=p.split("/");
        Stack<String> st=new Stack<>();
        for(int i=0;i<s.length;i++){
          if(s[i].equals(".") || s[i].isEmpty())continue;
          else if(s[i].equals("..")){
            if(!st.isEmpty())st.pop();
          }
          else st.push(s[i]);
        }StringBuilder str1=new StringBuilder();
        for(String s2:st){
          str1.append("/").append(s2);
        }return str1.length()==0?"/":str1.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna