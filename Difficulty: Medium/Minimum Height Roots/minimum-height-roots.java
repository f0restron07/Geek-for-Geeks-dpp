class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size();
        int[] a=new int[n];
        int b=0;
        for(int k=0;k<2;k++){
            Arrays.fill(a,-2);
            a[b]=-1;
            ArrayDeque<Integer> c=new ArrayDeque<>();
            c.add(b);
            while(!c.isEmpty()){
                b=c.poll();
                for(int i:adj.get(b)){
                    if(a[i]==-2){
                        a[i]=b;
                        c.add(i);
                    }
                }
            }
        }
        ArrayList<Integer> d=new ArrayList<>();
        for(int i=b;i!=-1;i=a[i]){
            d.add(i);
        }
        int e=d.size();
        ArrayList<Integer> f=new ArrayList<>();
        f.add(d.get(e/2));
        if(e%2==0){
            f.add(d.get(e/2-1));
        }
        return f;
    }
}