class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            for(int j:adj.get(i)){
                a[j]++;
            }
        }
        ArrayDeque<Integer> b=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(a[i]==0){
                b.add(i);
            }
        }
        int c=0;
        while(!b.isEmpty()){
            int d=b.poll();
            c++;
            for(int j:adj.get(d)){
                if(--a[j]==0){
                    b.add(j);
                }
            }
        }
        return c<n;
    }
}
