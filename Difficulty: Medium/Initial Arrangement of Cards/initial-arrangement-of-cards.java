class Solution {
    public ArrayList<Integer> rotation(int n) {
        int a=1,b=0;
        while(a<n){
            a*=2;
        }
        int[] c=new int[2*a];
        Integer[] d=new Integer[n];
        for(int i=0;i<n;i++){
            c[a+i]=1;
        }
        for(int i=a-1;i>0;i--){
            c[i]=c[2*i]+c[2*i+1];
        }
        for(int i=1;i<=n;i++){
            b=(b+i)%(n-i+1);
            int e=1,f=b;
            while(e<a){
                c[e]--;
                e*=2;
                if(f>=c[e]){
                    f-=c[e];
                    e++;
                }
            }
            c[e]=0;
            d[e-a]=i;
        }
        return new ArrayList<>(Arrays.asList(d));
    }
}