class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n=adj.size(),a=-1,b=0;
        for(int i=0;i<n;i++){
            if(adj.get(i).size()%2==1){
                b++;
            }
            if(a==-1&&adj.get(i).size()>0){
                a=i;
            }
        }
        if(a==-1){
            return 2;
        }
        boolean[] c=new boolean[n];
        ArrayDeque<Integer> d=new ArrayDeque<>();
        d.push(a);
        c[a]=true;
        while(!d.isEmpty()){
            int e=d.pop();
            for(int j:adj.get(e)){
                if(!c[j]){
                    c[j]=true;
                    d.push(j);
                }
            }
        }
        for(int i=0;i<n;i++){
            if(adj.get(i).size()>0&&!c[i]){
                return 0;
            }
        }
        return b==0?2:b==2?1:0;
    }
}