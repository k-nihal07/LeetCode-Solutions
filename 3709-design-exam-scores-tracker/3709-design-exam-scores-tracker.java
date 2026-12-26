class ExamTracker {
List<Integer> k;
List<Long> k1;
long s;
    public ExamTracker() {
        k=new ArrayList<>();
        k1=new ArrayList<>();
        s=0;
    }
    
    public void record(int time, int score) {
        k.add(time);
        s+=score;
        k1.add(s);
    }
    
    public long totalScore(int st, int et) {
        int u=search(st);
        int v=search1(et)-1;
        if(u>v)return 0;
        return k1.get(v)-((u>0)?k1.get(u-1):0);
    }private int search(int st){
        int l=0,r=k.size();
        while(l<r){
            int m=l+(r-l)/2;
            if(k.get(m)<st)l=m+1;
            else r=m;
        }return l;
    }private int search1(int st){
        int l=0,r=k.size();
        while(l<r){
            int m=l+(r-l)/2;
            if(k.get(m)<=st)l=m+1;
            else r=m;
        }return l;
    }
}

/**
 * Your ExamTracker object will be instantiated and called as such:
 * ExamTracker obj = new ExamTracker();
 * obj.record(time,score);
 * long param_2 = obj.totalScore(startTime,endTime);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna