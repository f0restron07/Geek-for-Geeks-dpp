class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n=s1.length(),a=s2.length(),b=0;
        for(int i=-a+1;i<n;i++){
            int c=0;
            for(int j=Math.max(0,i);j<n&&j-i<a;j++){
                if(s1.charAt(j)==s2.charAt(j-i)){
                    c++;
                    b=Math.max(b,c);
                }else{
                    c=0;
                }
            }
        }
        return b;
    }
}


