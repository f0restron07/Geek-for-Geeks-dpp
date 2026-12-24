class Solution{
    public int longestEqualK(int[] arr,int k){
        int a=0;
        long b=0;
        ArrayDeque<Integer> c=new ArrayDeque<>();
        for(int i=0;i<arr.length;i++){
            b+=arr[i];
            while(!c.isEmpty()&&arr[c.peekLast()]<=arr[i]){
                c.pollLast();
            }
            c.addLast(i);
            long d=(long)arr[c.peekFirst()]*(i-a+1)-b;
            if(d>k){
                b-=arr[a];
                if(c.peekFirst()==a){
                    c.pollFirst();
                }
                a++;
            }
        }
        return arr.length-a;
    }
}