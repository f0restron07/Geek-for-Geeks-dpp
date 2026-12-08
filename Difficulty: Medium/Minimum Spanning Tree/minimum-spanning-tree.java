class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n=adj.size(),a=0;
        int[] b=new int[n];
        boolean[] c=new boolean[n];
        Arrays.fill(b,Integer.MAX_VALUE);
        b[0]=0;
        for(int i=0;i<n;i++){
            int d=-1;
            for(int j=0;j<n;j++){
                if(!c[j]&&(d==-1||b[j]<b[d])){
                    d=j;
                }
            }
            c[d]=true;
            a+=b[d];
            for(int j=0;j<adj.get(d).size();j++){
                int e=adj.get(d).get(j).get(0),f=adj.get(d).get(j).get(1);
                if(!c[e]&&f<b[e]){
                    b[e]=f;
                }
            }
        }
        return a;
    }
}