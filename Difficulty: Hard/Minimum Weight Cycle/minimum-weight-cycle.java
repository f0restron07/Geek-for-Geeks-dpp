class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n=adj.size(),a=(int)1e8,b=a;
        int[][] c=new int[n][n],d=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(c[i],a);
            for(int j=0;j<adj.get(i).size();j++){
                int e=adj.get(i).get(j).get(0);
                c[i][e]=Math.min(c[i][e],adj.get(i).get(j).get(1));
            }
            d[i]=c[i].clone();
        }
        for(int k=0;k<n;k++){
            for(int i=0;i<k;i++){
                for(int j=0;j<i;j++){
                    b=Math.min(b,d[i][j]+c[i][k]+c[k][j]);
                }
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    d[i][j]=Math.min(d[i][j],d[i][k]+d[k][j]);
                }
            }
        }
        return b;
    }
}