class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int n=adj.size();
        int[] a=new int[n+1];
        Arrays.fill(a,Integer.MAX_VALUE);
        a[dest]=0;
        PriorityQueue<int[]> b=new PriorityQueue<>((c,d)->c[0]-d[0]);
        b.add(new int[]{0,dest});
        while(!b.isEmpty()){
            int[] e=b.poll();
            if(e[0]>a[e[1]]){
                continue;
            }
            for(ArrayList<Integer> f:adj.get(e[1]-1)){
                if(e[0]+f.get(1)<a[f.get(0)]){
                    a[f.get(0)]=e[0]+f.get(1);
                    b.add(new int[]{a[f.get(0)],f.get(0)});
                }
            }
        }
        ArrayList<Integer> g=new ArrayList<>();
        if(a[src]==Integer.MAX_VALUE){
            g.add(-1);
            return g;
        }
        int h=src;
        g.add(h);
        while(h!=dest){
            int l=n+1;
            for(ArrayList<Integer> f:adj.get(h-1)){
                if(a[f.get(0)]!=Integer.MAX_VALUE&&a[f.get(0)]+f.get(1)==a[h]&&f.get(0)<l){
                    l=f.get(0);
                }
            }
            h=l;
            g.add(h);
        }
        return g;
    }
}