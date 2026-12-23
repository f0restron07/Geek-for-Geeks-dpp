class Solution{
    public ArrayList<Integer> largestPermutation(int[] arr){
        ArrayList<Integer> a=new ArrayList<>(),b=new ArrayList<>();
        int c=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=c){
                a.add(arr[i]);
                c=arr[i];
            }else{
                b.add(arr[i]);
            }
        }
        Collections.reverse(a);
        a.addAll(b);
        return a;
    }
}