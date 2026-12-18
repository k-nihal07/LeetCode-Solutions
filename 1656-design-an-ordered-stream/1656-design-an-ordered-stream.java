class OrderedStream {
String[] a;
int p=0;
    public OrderedStream(int n) {
        a=new String[n];
    }
    
    public List<String> insert(int i, String value) {
        a[i-1]=value;
        List<String> k=new ArrayList<>();
        while(p<a.length && a[p]!=null)k.add(a[p++]);
        return k;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream obj = new OrderedStream(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna