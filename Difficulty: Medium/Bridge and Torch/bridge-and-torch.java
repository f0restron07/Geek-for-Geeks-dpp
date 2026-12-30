class Solution{
    public int minTime(int[] times){
        int n=times.length;
        if(n==1){
            return times[0];
        }
        Arrays.sort(times);
        int a=(n-2)*times[0];
        for(int i=1;i<n;i++){
            a+=times[i];
        }
        for(int i=n-2;i>1;i-=2){
            a-=Math.max(0,times[i]+times[0]-2*times[1]);
        }
        return a;
    }
}