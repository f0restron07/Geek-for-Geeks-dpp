class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int n=adj.size();
        int[] a=new int[n];
        Arrays.fill(a,-1);
        a[0]=0;
        ArrayDeque<Integer> b=new ArrayDeque<>();
        b.add(0);
        while(!b.isEmpty()){
            int c=b.poll();
            if(c==x){return a[c];}
            for(int i:adj.get(c)){
                if(a[i]==-1){a[i]=a[c]+1;b.add(i);}
            }
        }
        return -1;
    }
}