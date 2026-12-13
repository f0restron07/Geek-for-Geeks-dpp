class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size();
        int[] a=new int[n];
        int b=1,c=-1;
        for(int i=0;i<n;i++){
            int d=b,e=i;
            while(e!=-1&&a[e]==0){
                a[e]=b++;
                e=adj.get(e).isEmpty()?-1:adj.get(e).get(0);
            }
            if(e!=-1&&a[e]>=d){
                c=Math.max(c,b-a[e]);
            }
        }
        return c;
    }
}