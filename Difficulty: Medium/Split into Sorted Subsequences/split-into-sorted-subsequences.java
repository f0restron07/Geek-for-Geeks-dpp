class Solution{
    public int minDecreasingSub(ArrayList<Integer> arr){
        int n=arr.size(),a=0;
        for(int i=0;i<n;i++){
            int b=arr.get(i),c=0,d=a;
            while(c<d){
                int e=(c+d)/2;
                if(arr.get(e)>b){
                    d=e;
                }else{
                    c=e+1;
                }
            }
            arr.set(c,b);
            if(c==a){
                a++;
            }
        }
        return a;
    }
}