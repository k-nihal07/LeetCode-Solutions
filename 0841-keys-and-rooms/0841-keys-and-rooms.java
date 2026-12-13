class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Set<Integer> k=new HashSet<>();
        Queue<List<Integer>> q=new ArrayDeque<>();
        q.offer(rooms.get(0));int c=1;
        while(!q.isEmpty()){
            int l=q.size();
            for(int i=0;i<l;i++){
                List<Integer> l1=q.poll();
                for(int x:l1){
                    if(x==0)c=0;
                    if(!k.contains(x)){
                        k.add(x);
                        q.offer(rooms.get(x));
                    }
                }
            }
        }
        return (k.size()+c==rooms.size());
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna