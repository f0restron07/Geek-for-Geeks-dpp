class Solution {
    public boolean isTree(int V, int[][] edges) {
        if(edges.length!=V-1){
            return false;
        }
        int[] a=new int[V];
        for(int i=0;i<V;i++){
            a[i]=i;
        }
        for(int[] b:edges){
            int c=f(a,b[0]);
            int d=f(a,b[1]);
            if(c==d){
                return false;
            }
            a[c]=d;
        }
        return true;
    }
    int f(int[] a,int e){
        while(a[e]!=e){
            a[e]=a[a[e]];
            e=a[e];
        }
        return e;
    }
}