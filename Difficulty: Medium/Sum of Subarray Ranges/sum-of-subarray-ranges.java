class Solution {
    public int subarrayRanges(int[] arr) {
        return (int)(f(arr,1)+f(arr,-1));
    }
    long f(int[] arr,int a) {
        int n=arr.length;
        int[] b=new int[n+1];
        long[] c=new long[n+1];
        long d=0;
        for(int i=1;i<=n;i++){
            int e=i-1;
            while(e>0&&a*arr[e-1]<=a*arr[i-1]){
                e=b[e];
            }
            b[i]=e;
            c[i]=c[e]+(long)(i-e)*a*arr[i-1];
            d+=c[i];
        }
        return d;
    }
}