class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] a=new int[n];
        for(int[] i:intervals){
            a[i[0]]+=i[2];
            if(i[1]+1<n){
                a[i[1]+1]-=i[2];
            }
        }
        for(int i=1;i<n;i++){
            a[i]+=a[i-1];
        }
        return a;
    }
}