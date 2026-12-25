class Solution {
    public int findNthTerm(int n, int[] arr) {
        int a=arr.length,b=1000000007;
        long c=1;
        for(int i=a;i<=n;i++){
            int d=i%a;
            if(d==0){
                c=1;
                for(int j=a-2;j>=0;j--){
                    arr[j]=(int)((long)arr[j]*arr[j+1]%b);
                }
            }
            arr[d]=(int)(c*arr[d]%b);
            c=c*arr[d]%b;
        }
        return arr[n%a];
    }
}