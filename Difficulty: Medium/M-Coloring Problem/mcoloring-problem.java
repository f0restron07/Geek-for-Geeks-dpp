class Solution {
    int[] a;
    Integer[] b;
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n=adj.size();
        a=new int[n];
        b=new Integer[n];
        for(int i=0;i<n;i++){
            b[i]=i;
        }
        Arrays.sort(b,(c,d)->adj.get(d).size()-adj.get(c).size());
        return e(adj,m,0,0);
    }
    boolean e(ArrayList<ArrayList<Integer>> adj,int m,int f,int g){
        if(f==b.length){
            return true;
        }
        int h=b[f];
        for(int i=1;i<=Math.min(m,g+1);i++){
            boolean p=true;
            for(int j:adj.get(h)){
                if(a[j]==i){
                    p=false;
                    break;
                }
            }
            if(p){
                a[h]=i;
                if(e(adj,m,f+1,Math.max(g,i))){
                    return true;
                }
                a[h]=0;
            }
        }
        return false;
    }
}