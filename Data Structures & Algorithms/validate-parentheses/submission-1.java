class Solution {
    public boolean isValid(String s) {
        Stack<Character>st=new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
             if( !st.isEmpty() && ((st.peek()=='(' && ch==')') || (st.peek()=='[' && ch==']') || (st.peek()=='{' && ch=='}'))){
               st.pop();
             }else{
                st.push(ch);
             }
             
        }
        return st.isEmpty();
    }
}
