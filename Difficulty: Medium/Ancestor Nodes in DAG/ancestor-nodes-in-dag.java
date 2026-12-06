class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size();
        ArrayList<ArrayList<Integer>> a=new ArrayList<>();
        for(int i=0;i<n;i++){
            a.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            boolean[] b=new boolean[n];
            Deque<Integer> c=new ArrayDeque<>();
            c.push(i);
            b[i]=true;
            while(!c.isEmpty()){
                int d=c.pop();
                for(int j:adj.get(d)){
                    if(!b[j]){
                        b[j]=true;
                        a.get(j).add(i);
                        c.push(j);
                    }
                }
            }
        }
        return a;
    }
}