class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n=arr.length;
        ArrayList<int[]> a=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(arr[i]>=k){
                a.add(new int[]{arr[i]-k,i});
            }
            a.add(new int[]{arr[i]+k,i});
        }
        a.sort((b,c)->b[0]-c[0]);
        int[] d=new int[n];
        int e=0,f=Integer.MAX_VALUE;
        for(int i=0,j=0;i<a.size();i++){
            if(d[a.get(i)[1]]++==0){
                e++;
            }
            while(e==n){
                f=Math.min(f,a.get(i)[0]-a.get(j)[0]);
                if(--d[a.get(j)[1]]==0){
                    e--;
                }
                j++;
            }
        }
        return f;
    }
}