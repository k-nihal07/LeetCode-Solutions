class SmallestInfiniteSet {
Queue<Integer> q;
    public SmallestInfiniteSet() {
        q=new PriorityQueue<>();
        for(int i=1;i<=1000;i++)q.offer(i);
    }
    
    public int popSmallest() {
       return q.poll();
    }
    
    public void addBack(int num) {
        if(!q.contains(num))q.offer(num);
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna