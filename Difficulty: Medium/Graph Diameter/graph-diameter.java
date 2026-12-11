class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size(),a=n,b=0;
        int[] c=new int[n];
        ArrayDeque<Integer> d=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            c[i]=adj.get(i).size();
            if(c[i]==1){d.add(i);}
        }
        while(a>2){
            int e=d.size();
            a-=e;
            b++;
            for(int i=0;i<e;i++){
                int f=d.poll();
                for(int j:adj.get(f)){
                    if(--c[j]==1){d.add(j);}
                }
            }
        }
        return 2*b+(a==2?1:0);
    }
}