class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=0;i<presum.length;i++){
            a.add(i==0?presum[0]:presum[i]-presum[i-1]);
        }
        return a;
    }
}