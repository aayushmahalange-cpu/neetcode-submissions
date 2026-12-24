class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int nls[]=new int[n];
        int nrs[]=new int[n];
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nls[i]=-1;
            }else{
                nls[i]=st.peek();
            }
            st.push(i);
        }
        st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nrs[i]=n;
            }else{
                nrs[i]=st.peek();
            }
            st.push(i);
        }
        int maxans=-1;
        for(int i=0;i<n;i++){
            maxans=Math.max(maxans,heights[i]*(nrs[i]-nls[i]-1));
        }
        return maxans;
    }
}
