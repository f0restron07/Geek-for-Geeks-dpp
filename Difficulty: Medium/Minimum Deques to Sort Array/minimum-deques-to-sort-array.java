class Solution {
    public int minDeques(int[] arr) {
        Map<Integer,Integer> a=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            a.put(arr[i],i);
        }
        Arrays.sort(arr);
        int b=1,c=n;
        boolean d=false;
        for(int i:arr){
            int e=a.get(i);
            if(e>c){
                d=true;
            }else if(d){
                b++;
                d=false;
            }
            c=e;
        }
        return b;
    }
}