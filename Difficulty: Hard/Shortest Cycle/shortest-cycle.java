class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size(),a=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int[] b=new int[n],c=new int[n];
            Arrays.fill(b,-1);
            ArrayDeque<Integer> d=new ArrayDeque<>();
            b[i]=0;c[i]=-1;d.add(i);
            while(!d.isEmpty()){
                int e=d.poll();
                for(int j:adj.get(e)){
                    if(b[j]==-1){
                        b[j]=b[e]+1;c[j]=e;d.add(j);
                    }else if(c[e]!=j){
                        a=Math.min(a,b[e]+b[j]+1);
                    }
                }
            }
        }
        return a==Integer.MAX_VALUE?-1:a;
    }
}