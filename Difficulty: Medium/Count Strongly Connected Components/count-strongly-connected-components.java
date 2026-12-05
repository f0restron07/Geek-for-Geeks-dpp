class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size();
        int[] a=new int[n],b=new int[n],c=new int[n];
        boolean[] d=new boolean[n];
        int e=0;
        for(int i=0;i<n;i++){
            if(d[i]){
                continue;
            }
            int f=0;
            c[f++]=i;
            d[i]=true;
            while(f>0){
                int g=c[f-1];
                if(a[g]<adj.get(g).size()){
                    int h=adj.get(g).get(a[g]++);
                    if(!d[h]){
                        d[h]=true;
                        c[f++]=h;
                    }
                }else{
                    b[e++]=g;
                    f--;
                }
            }
        }
        List<List<Integer>> l=new ArrayList<>();
        for(int i=0;i<n;i++){
            l.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j:adj.get(i)){
                l.get(j).add(i);
            }
        }
        int m=0;
        for(int i=n-1;i>=0;i--){
            int g=b[i];
            if(!d[g]){
                continue;
            }
            m++;
            int f=0;
            c[f++]=g;
            d[g]=false;
            while(f>0){
                int h=c[--f];
                for(int j:l.get(h)){
                    if(d[j]){
                        d[j]=false;
                        c[f++]=j;
                    }
                }
            }
        }
        return m;
    }
}