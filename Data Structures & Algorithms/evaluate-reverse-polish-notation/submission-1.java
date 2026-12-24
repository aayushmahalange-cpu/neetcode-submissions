class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String ch=tokens[i];
            if(ch.equals("+")){
                int op2=st.pop();
                int op1=st.pop();
                st.push(op1+op2);
            }else if(ch.equals("-")){
                int op2=st.pop();
                int op1=st.pop();
                st.push(op1-op2);
            }else if(ch.equals("*")){
                int op2=st.pop();
                int op1=st.pop();
                st.push(op1*op2);
            }else if(ch.equals("/")){
                int op2=st.pop();
                int op1=st.pop();
                st.push(op1/op2);
            }else{
                st.push(Integer.parseInt(tokens[i]));
            }
        }
        return st.peek();
    }
}
