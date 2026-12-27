class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int a=Math.max(1,n-1-(r-l));
        if(r-a<l){
            return new int[]{-1};
        }
        int[] b=new int[n];
        for(int i=0;i<n;i++){
            b[i]=r-Math.abs(i-a);
        }
        return b;
    }
}