class Solution {
    int reachableRooms(int n, int gates[][]) {
        List<Integer>[] a=new List[n+1],b=new List[n+1];
        for(int i=0;i<=n;i++){
            a[i]=new ArrayList<>();
            b[i]=new ArrayList<>();
        }
        for(int i=0;i<gates.length;i++){
            a[gates[i][0]].add(gates[i][1]);
            b[gates[i][1]].add(gates[i][0]);
        }
        boolean[] c=new boolean[n+1];
        int d=1;
        for(int i=1;i<=n;i++){
            if(!c[i]){
                d=i;
                bfs(b,i,c);
            }
        }
        if(bfs(b,d,new boolean[n+1])<n){
            return 0;
        }
        return bfs(a,d,new boolean[n+1]);
    }
    int bfs(List<Integer>[] e,int f,boolean[] g){
        ArrayDeque<Integer> h=new ArrayDeque<>();
        h.add(f);
        g[f]=true;
        int l=0;
        while(!h.isEmpty()){
            int m=h.poll();
            l++;
            for(int j=0;j<e[m].size();j++){
                int o=e[m].get(j);
                if(!g[o]){
                    g[o]=true;
                    h.add(o);
                }
            }
        }
        return l;
    }
}