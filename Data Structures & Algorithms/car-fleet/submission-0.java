class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Integer idx[]=new Integer[position.length];
        for(int i=0;i<position.length;i++){
            idx[i]=i;
        }
        Arrays.sort(idx,(a,b)->position[b]-position[a]);
        int p[]=new int[position.length];
        int s[]=new int[speed.length];
        for(int i=0;i<position.length;i++){
            p[i]=position[idx[i]];
            s[i]=speed[idx[i]];
        }
        double arrival[]=new double[position.length];
        for(int i=0;i<arrival.length;i++){
            arrival[i]=(double)(target-p[i])/s[i];
        }
        Stack<Double>st=new Stack<>();
        for(int i=0;i<arrival.length;i++){
            if(st.isEmpty()||st.peek()<arrival[i]){
                st.push(arrival[i]);
            }
        }
        return st.size();
    }
}
