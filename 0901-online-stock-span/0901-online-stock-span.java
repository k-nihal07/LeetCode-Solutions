class StockSpanner {
Deque<int[]> st;
    public StockSpanner() {
        st=new ArrayDeque<>();
    }
    
    public int next(int p) {
        int l=1;
        while(!st.isEmpty() && st.peek()[0]<=p){
            l+=st.pop()[1];
        }st.push(new int[]{p,l});
        return l;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna