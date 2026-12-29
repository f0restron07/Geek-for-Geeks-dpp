class Solution {
    public int minSubsets(int[] arr) {
        java.util.Arrays.sort(arr);
        int n=arr.length,a=0;
        for(int i=0;i<n;i++){
            if(arr[i]==arr[i-a]){
                a++;
            }
        }
        return a;
    }
}