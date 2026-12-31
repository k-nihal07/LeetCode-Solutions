class Solution {
    public String[] findWords(String[] words) {
    List<String> s1=new ArrayList<>();
     Set<Character> k=new HashSet<>();
     String str="qwertyuiop";
     for(char c:str.toCharArray()){
        k.add(c);
     }Set<Character> k1=new HashSet<>();
     str="asdfghjkl";
     for(char c:str.toCharArray()){
        k1.add(c);
     }Set<Character> k2=new HashSet<>();
     str="zxcvbnm";
     for(char c:str.toCharArray()){
        k2.add(c);
     }for(String s:words){
        char first = Character.toLowerCase(s.charAt(0));
boolean t = k.contains(first), t1 = k1.contains(first), t2 = k2.contains(first);
        int i=0;
        while(t && i<s.length()){
         char ch=Character.toLowerCase(s.charAt(i++));
         if(!k.contains(ch)){
            t=false;
         }
        }while(t1 && i<s.length()){
         char ch=Character.toLowerCase(s.charAt(i++));
         if(!k1.contains(ch)){
            t1=false;
         }
        }while(t2 && i<s.length()){
         char ch=Character.toLowerCase(s.charAt(i++));
         if(!k2.contains(ch)){
            t2=false;
         }
        }if(i==s.length() && (t||t1||t2))s1.add(s);
     }
String[] st=new String[s1.size()];
int i=0;
for(String str1:s1)st[i++]=str1;
return st;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna